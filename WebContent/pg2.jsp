<%@page import="java.util.ArrayList"%>
<%@page import="java.util.List"%>
<%@page import="com.twd.expensetracker.bean.ExpenseBean"%>
<%@ page language="java" contentType="text/html; charset=ISO-8859-1"
    pageEncoding="ISO-8859-1"%>
<!DOCTYPE html>
<html ng-app="myApp">
<head>
<script src="https://ajax.googleapis.com/ajax/libs/angularjs/1.6.9/angular.min.js"></script>
<script src="myscript.js"></script>
<meta charset="ISO-8859-1">
<title>Expense List</title>

<!-- Google Fonts (no charset impact) -->
<link href="https://fonts.googleapis.com/css2?family=Poppins:wght@300;500;700&display=swap" rel="stylesheet">

<style>
    body {
        font-family: 'Poppins', sans-serif;
        background: linear-gradient(to right, #8e2de2, #4a00e0);
        color: #fff;
        margin: 0;
        padding: 0;
        display: flex;
        justify-content: center;
        align-items: center;
        min-height: 100vh;
    }

    .container {
        background-color: #1e1e2f;
        padding: 40px 50px;
        border-radius: 20px;
        box-shadow: 0 10px 30px rgba(0, 0, 0, 0.3);
        max-width: 800px;
        width: 90%;
        text-align: center;
    }

    table {
        width: 100%;
        border-collapse: collapse;
        margin-top: 20px;
        color: #fff;
    }

    th, td {
        border: 1px solid #555;
        padding: 12px;
        font-size: 15px;
    }

    th {
        background-color: #2e2e4f;
        font-weight: 600;
    }

    tr:nth-child(even) {
        background-color: #2d2d3f;
    }

    tr:hover {
        background-color: #3a3a5f;
    }

    h1 {
        margin-top: 30px;
        font-size: 24px;
        color: #ffde59;
    }
</style>
</head>
<body ng-controller="myCtrl">
    <div class="container">
        <h1>&#129689; Expense Report &#129689;</h1>

        <table ng-show="uppertable">
            <tr>
                <th>Sr. No</th>
                <th>Date</th>
                <th>Category</th>
                <th>Amount</th>
                <th>Information</th>
            </tr>
            <%
                ArrayList<ExpenseBean> list = (ArrayList) session.getAttribute("list");
                if (list == null) {
                    list = new ArrayList<>();
                }
              
                Integer ans = 0;
                if (session.getAttribute("expen") != null) {
                    ans = (Integer) session.getAttribute("expen");
                }

                Integer tot = 0;
                if (session.getAttribute("t") != null) {
                    tot = (Integer) session.getAttribute("t");
                }
                
                Integer leftout = 0;
                if (session.getAttribute("left") != null) {
                    leftout = (Integer) session.getAttribute("left");
                }
             
                 
                 

                for (int i = 0; i < list.size(); i++) {
                    ExpenseBean bean1 = list.get(i);
            %>
            <tr>
                <td><%= i + 1 %></td>
                <td><%= bean1.getDate() %></td>
                <td><%= bean1.getCategory() %></td>
                <td><%= bean1.getAmount() %></td>
                <td><%= bean1.getInfo() %></td>
            </tr>
            <%
                }
            %>
        </table>
		 <h1 ng-show="totspnt">Total Expense: Rs. <%= tot %></h1><br><br>
        
        <table ng-show="lowertable">
            <tr>
                <th>Sr. No</th>
                <th>Date</th>
                <th>Category</th>
                <th>Amount</th>
                <th>Information</th>
            </tr>
            <%
                ArrayList<ExpenseBean> list2 = (ArrayList) session.getAttribute("list2");
                if (list2 == null) {
                    list2 = new ArrayList<>();
                }
               

                for (int i = 0; i < list2.size(); i++) {
                    ExpenseBean bean2 = list2.get(i);
            %>
            <tr>
                <td><%= i + 1 %></td>
                <td><%= bean2.getDate() %></td>
                <td><%= bean2.getCategory() %></td>
                <td><%= bean2.getAmount() %></td>
                <td><%= bean2.getInfo() %></td>
            </tr>
            <%
                }
            %>
        </table>
        
       <h1 ng-show="mnthspnt">Total for Month: Rs. <%= ans %></h1>
       <h3 ng-show="mnthspnt">Rs. <%=leftout %> left for the month</h3><br><br>
       <a href="index.jsp">Go to previous page</a>
    </div>
    
</body>
</html>
