package com.twd.expensetracker.serviceinterface;

import java.util.ArrayList;

import com.twd.expensetracker.bean.ExpenseBean;

public interface ExpenseInterface {

	ExpenseBean save(ExpenseBean bean);

	ArrayList<ExpenseBean> show(ExpenseBean bean);

	int calculate(ExpenseBean bean);

	int monthexpense(ExpenseBean bean, int m);

	ArrayList<ExpenseBean> monthtransactions(ExpenseBean bean, int m);

	int amntLeft(ExpenseBean bean);

	

}
