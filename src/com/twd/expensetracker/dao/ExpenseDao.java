package com.twd.expensetracker.dao;

import java.sql.Connection;
import java.sql.Date;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.ArrayList;

import com.twd.expensetracker.bean.ExpenseBean;

public class ExpenseDao {

//	public ExpenseBean save(ExpenseBean bean, Connection con) {
//		String sql= "INSERT INTO exp(date, category, amount, info) VALUES(?, ?,?,?)";
//		try(PreparedStatement ps=con.prepareStatement(sql))
//        {
//        ps.setString(1, bean.getDate());
//        ps.setString(2, bean.getCategory());
//        ps.setString(3, bean.getAmount());
//        ps.setString(4, bean.getInfo());
//        ps.executeUpdate();
//        System.out.println("Save");
//        
//        //bean.setMsg("Data save");
//        }
//        catch (Exception e) {
//			e.printStackTrace();
//		}
//		
//		
//		String sql2= "SELECT * FROM exp WHERE MONTH(date)= MONTH(?)";
//		int thisAmount=Integer.parseInt(bean.getAmount());
//		System.out.println(thisAmount);
//		try(PreparedStatement ps2=con.prepareStatement(sql2))
//        {
//			int ans=0;
//			System.out.println(bean.getDate());
//			ps2.setString(1, bean.getDate());
//			System.out.println("hii");
//			try(ResultSet rs= ps2.executeQuery(sql2)){
//				
//				while(rs.next()) {
//					int x=rs.getInt("amount");
//					System.out.println(x);
//					if(x<0)
//						ans=ans-x;
//						else
//						ans=ans+x;
//				}
//				
//			}
//			if((ans+thisAmount)>500)
//				System.out.println("Halfway through your expenditure");
//			return bean;
//        
//        //bean.setMsg("Data save");
//        }
//        catch (Exception e) {
//			e.printStackTrace();
//		}
//
//		return bean;
//	}

	
	
	public ExpenseBean save(ExpenseBean bean, Connection con) {
		String sql= "INSERT INTO exp(date, category, amount, info) VALUES(?, ?,?,?)";
		//String sql2= "SELECT * FROM exp WHERE MONTH(date) = MONTH(?)";
		
		try
        {
		PreparedStatement ps=con.prepareStatement(sql);
		//PreparedStatement ps2=con.prepareStatement(sql2);
        ps.setString(1, bean.getDate());
        ps.setString(2, bean.getCategory());
        ps.setString(3, bean.getAmount());
        ps.setString(4, bean.getInfo());
        ps.executeUpdate();
       // ps2.setString(1, bean.getDate());
       
//        int ans=0;
//        try(ResultSet rs= ps2.executeQuery(sql2)){
//			
//			while(rs.next()) {
//				int x=rs.getInt("amount");
//				System.out.println(x);
//				if(x<0)
//					ans=ans-x;
//					else
//					ans=ans+x;
//			}
			
		}
//        int thisAmount=Integer.parseInt(bean.getAmount());
//		if((ans+thisAmount)>500)
//			System.out.println("Halfway through your expenditure");
//		return bean;
//        }
        catch (Exception e) {
			e.printStackTrace();
		}
		return bean;
	}
	
	
	
	
	
        

	
	
	
	
		
		
		
		
		//System.out.println(thisAmount);
	

	public ArrayList<ExpenseBean> retrieve(Connection con) {
		
		String sql="SELECT * From exp ORDER BY date ASC ";
		ArrayList<ExpenseBean>list=new ArrayList();
		try(PreparedStatement ps=con.prepareStatement(sql)){
			try(ResultSet rs= ps.executeQuery(sql)){
				while(rs.next()) {
					ExpenseBean bean=new ExpenseBean();
					bean.setDate(rs.getString("date"));
					bean.setCategory(rs.getString("category"));
					bean.setAmount(rs.getString("amount"));
					bean.setInfo(rs.getString("info"));
					list.add(bean);
				}
				return list;
			}
			
		}
		catch(Exception e){
			e.printStackTrace();
		}
		return null;
	}



	public int calculate(Connection con) {
		// TODO Auto-generated method stub
		//String l="4";
		String sql="SELECT * From exp";
		int ans=0;
		try(PreparedStatement ps=con.prepareStatement(sql)){
			try(ResultSet rs= ps.executeQuery(sql)){
				while(rs.next()) {
					int x=rs.getInt("amount");
					if(x<0)
						ans=ans-x;
						else
						ans=ans+x;
				}
				return ans;
			}
			
		}
		catch(Exception e){
			e.printStackTrace();
		}
		return 0;
	}



	


	public int monthexpense(Connection con, int m) {
		// TODO Auto-generated method stub
		//String m=bean.getMonth();
		String sql="SELECT * From exp WHERE MONTH(date)="+ m;
		int ans=0;
		try(PreparedStatement ps=con.prepareStatement(sql)){
			try(ResultSet rs= ps.executeQuery(sql)){
				while(rs.next()) {
					int x=rs.getInt("amount");
					if(x<0)
					ans=ans-x;
					else
					ans=ans+x;
				}
				return ans;
			}
			
		}
		catch(Exception e){
			e.printStackTrace();
		}
		return 0;
	}



	public ArrayList<ExpenseBean> monthtransactions(Connection con, int m) {
		// TODO Auto-generated method stub
		String sql="SELECT * From exp WHERE MONTH(date)="+m+ " ORDER BY date ASC";
		ArrayList<ExpenseBean>list=new ArrayList();
		try(PreparedStatement ps=con.prepareStatement(sql)){
			try(ResultSet rs= ps.executeQuery(sql)){
				while(rs.next()) {
					ExpenseBean bean=new ExpenseBean();
					bean.setDate(rs.getString("date"));
					bean.setCategory(rs.getString("category"));
					bean.setAmount(rs.getString("amount"));
					bean.setInfo(rs.getString("info"));
					list.add(bean);
				}
				return list;
			}
			
		}
		catch(Exception e){
			e.printStackTrace();
		}
		return null;
		
	}















	public int amntLeft(ExpenseBean bean, Connection con) {
		// TODO Auto-generated method stub
		//String sql= "INSERT INTO exp(date, category, amount, info) VALUES(?, ?,?,?)";
		String sql2= "SELECT * FROM exp WHERE MONTH(date) = MONTH(?)";
		
		try
        {
		//PreparedStatement ps=con.prepareStatement(sql);
		PreparedStatement ps2=con.prepareStatement(sql2);
        
		ps2.setDate(1, Date.valueOf(bean.getDate()));


       
        int ans=0;
        System.out.println("Value in funt" + ans);
        try(ResultSet rs2= ps2.executeQuery()){
			
			while(rs2.next()) {
				int x=rs2.getInt("amount");
				System.out.println(x);
				if(x<0)
					ans=ans-x;
					else
					ans=ans+x;
			}
			
		}
        return ans;
      }
        catch (Exception e) {
			e.printStackTrace();
		}
		//return bean;
		
		return 0;
	}



}

	


