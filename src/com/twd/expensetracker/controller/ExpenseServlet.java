package com.twd.expensetracker.controller;

import java.io.IOException;
import java.time.LocalDate;
import java.util.ArrayList;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;

import com.twd.expensetracker.bean.ExpenseBean;
import com.twd.expensetracker.service.ExpenseService;
import com.twd.expensetracker.serviceinterface.ExpenseInterface;

/**
 * Servlet implementation class ExpenseServlet
 */
@WebServlet("/ExpenseServlet")
public class ExpenseServlet extends HttpServlet {
	private static final long serialVersionUID = 1L;
       
    /**
     * @see HttpServlet#HttpServlet()
     */
    public ExpenseServlet() {
        super();
        // TODO Auto-generated constructor stub
    }

	/**
	 * @see HttpServlet#doGet(HttpServletRequest request, HttpServletResponse response)
	 */
	protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		// TODO Auto-generated method stub
		response.getWriter().append("Served at: ").append(request.getContextPath());
	}

	/**
	 * @see HttpServlet#doPost(HttpServletRequest request, HttpServletResponse response)
	 */
	protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		ExpenseBean bean=new ExpenseBean();
		ExpenseInterface ctrl=new ExpenseService();
		HttpSession session=request.getSession();
		ArrayList<ExpenseBean>list=new ArrayList<>();
		
		try {
			String action =request.getParameter("action");
			String date =request.getParameter("date");
			String category =request.getParameter("category");
			String amount =request.getParameter("amount");
			String info = request.getParameter("info");
			String month=request.getParameter("month");	
			
			//System.out.println(info);
			
			
			bean.setDate(date);
			bean.setCategory(category);
			bean.setAmount(amount);
			bean.setInfo(info);
			
			if(action.equals("Show Balance")) {
			ExpenseBean bean2=new ExpenseBean();
			LocalDate today = LocalDate.now();
			String dateStr = today.toString();
			System.out.println(dateStr);
        	bean2.setDate(dateStr);
        	int ans=ctrl.amntLeft(bean2);
        	int left=3000-ans;
        	response.sendRedirect("index.jsp");
        	session.setAttribute("left", left);
			}
			
			
			else if(action.equals("save")) {
            	
				ExpenseBean bean2=new ExpenseBean();
            	bean=ctrl.save(bean);
            	 bean2=new ExpenseBean();
            	bean2.setDate(date);
            	 int ans=ctrl.amntLeft(bean2);
            	 int left=3000-ans;
            	System.out.println(left);
            	response.sendRedirect("index.jsp");
            	session.setAttribute("bean", bean);
            	session.setAttribute("left", left);
            	
           
            }
			if(action.equals("Show all expenses")) {
				list= ctrl.show(bean);
				response.sendRedirect("pg2.jsp");
				session.setAttribute("list", list);
			}
			if(action.equals("Total Expense")) {
				int t=0;
				 t=ctrl.calculate(bean);
				response.sendRedirect("pg2.jsp");
				session.setAttribute("t", t);
				System.out.println(t);
				System.out.println(t);
			}
			if(action.equals("Month Expense")) {
					//bean.setMonth(month);
					int expen=0;
					String mnth=request.getParameter("month");
					int m=Integer.parseInt(mnth);
					expen= ctrl.monthexpense(bean,m);
					response.sendRedirect("pg2.jsp");
					System.out.println(expen);
					 
					System.out.println(3000-expen +" left more");
					int left=3000-expen;
					
					session.setAttribute("expen", expen);
					
				
			}
			if(action.equals("Month Transactions")) {
					ArrayList<ExpenseBean>list2=new ArrayList<>();
					String mnth=request.getParameter("month");
					int m=Integer.parseInt(mnth);
					list2= ctrl.monthtransactions(bean,m);
					response.sendRedirect("pg2.jsp");
					session.setAttribute("list2", list2);
			}
			
		}catch (Exception e) {
            e.printStackTrace();
    }
	}

}
