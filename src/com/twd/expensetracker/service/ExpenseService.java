package com.twd.expensetracker.service;

import java.sql.Connection;
import java.util.ArrayList;

import com.twd.expensetracker.bean.ExpenseBean;
import com.twd.expensetracker.serviceinterface.ExpenseInterface;

import com.twd.expensetracker.connection.DbConnection;
import com.twd.expensetracker.dao.ExpenseDao;

public class ExpenseService implements ExpenseInterface{
	ExpenseDao dao=new ExpenseDao();

	@Override
	public ExpenseBean save(ExpenseBean bean) {

		try(Connection con=DbConnection.dbConnection())
		{
			bean=dao.save(bean,con);
		}
		catch (Exception e) {
			e.printStackTrace();
		}
		return bean;
		
	}

	
	

	@Override
	public ArrayList<ExpenseBean> show(ExpenseBean bean) {
		// TODO Auto-generated method stub
		try(Connection con=DbConnection.dbConnection())
		{
			return dao.retrieve(con);
		}
		catch(Exception e) {
			e.printStackTrace();
		}
		return null;
	}




	@Override
	public int calculate(ExpenseBean bean) {
		// TODO Auto-generated method stub
		try(Connection con=DbConnection.dbConnection())
		{
			return dao.calculate(con);
		}
		catch(Exception e) {
			e.printStackTrace();
		}
		
		return 0;
	}




	@Override
	public int monthexpense(ExpenseBean bean, int m) {
		// TODO Auto-generated method stub
		try(Connection con=DbConnection.dbConnection())
		{
			return dao.monthexpense(con,m);
		}
		catch(Exception e) {
			e.printStackTrace();
		}
		return 0;
	}




	@Override
	public ArrayList<ExpenseBean> monthtransactions(ExpenseBean bean, int m) {
		// TODO Auto-generated method stub
		try(Connection con=DbConnection.dbConnection())
		{
			return dao.monthtransactions(con,m);
		}
		catch(Exception e) {
			e.printStackTrace();
		}
		return null;
	}




	@Override
	public int amntLeft(ExpenseBean bean) {
		try(Connection con=DbConnection.dbConnection())
		{
			return dao.amntLeft(bean,con);
		}
		catch(Exception e) {
			e.printStackTrace();
		}
		return 0;
	}





}


