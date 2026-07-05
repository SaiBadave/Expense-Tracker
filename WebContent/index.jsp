<%@page import="java.util.List"%>
<%@ page language="java" contentType="text/html; charset=ISO-8859-1"
    pageEncoding="ISO-8859-1"%>
<!DOCTYPE html>
<html ng-app="myApp">
<head>
<meta charset="ISO-8859-1">
<title>Expense Tracker</title>

<link href="https://fonts.googleapis.com/css2?family=Pacifico&display=swap" rel="stylesheet">


<link href="https://fonts.googleapis.com/css2?family=Poppins:wght@300;500;700&display=swap" rel="stylesheet">
<script src="https://ajax.googleapis.com/ajax/libs/angularjs/1.6.9/angular.min.js"></script>
<script src="myscript.js"></script>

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
        width: 100%;
        max-width: 600px;
        text-align: center;
    }

    h1 {
        margin-bottom: 30px;
    font-size: 36px;
    color: #ffde59;
    font-family: 'Pacifico', cursive;
    }

    label {
        display: block;
        margin-top: 18px;
        margin-bottom: 6px;
        font-weight: 500;
        color: #e0e0e0;
    }

    input[type="text"],
    input[type="date"],
    input[type="number"] {
        width: 80%;
        padding: 12px 16px;
        border: none;
        border-radius: 10px;
        font-size: 16px;
        margin-bottom: 15px;
        text-align: center;
        font-family: 'Poppins', sans-serif;
    }
    .blink {
	  animation: blinker 1s linear infinite;
	  color: yellow;
	}

	@keyframes blinker {
	  50% {
	    opacity: 0;
	  }
	}
    

    .radio-group {
        display: flex;
        justify-content: center;
        flex-wrap: wrap;
        gap: 20px;
        margin-top: 10px;
        margin-bottom: 20px;
    }

    .radio-group label {
        color: #ddd;
        font-weight: 400;
    }

    input[type="radio"] {
        margin-right: 5px;
    }

    input[type="submit"] {
        background-color: #ffde59;
        border: none;
        padding: 12px 20px;
        border-radius: 10px;
        font-size: 16px;
        font-weight: 600;
        cursor: pointer;
        margin: 10px 5px;
        color: #222;
        font-family: 'Poppins', sans-serif;
        transition: all 0.3s ease;
    }

    input[type="submit"]:hover {
        background-color: #ffe97f;
        transform: scale(1.05);
        box-shadow: 0 0 10px #ffde5980;
    }
</style>
</head>
<body ng-controller="myCtrl">
    <div class="container">
        <h1>&#129689; Expense Tracker &#129689;</h1>

        <form action="ExpenseServlet" method="post">
        
             <%
               
                
                Integer leftout = 0;
                if (session.getAttribute("left") != null) {
                    leftout = (Integer) session.getAttribute("left");
                }
             
                 
                 

            %>
            <label for="date">Date:</label>
            <input type="date" name="date" id="date">

            <label>Category:</label>
            <div class="radio-group">
                <div>
                    <input type="radio" value="grocery" name="category" id="grocery">
                    <label for="grocery">Grocery</label>
                </div>
                <div>
                    <input type="radio" name="category" value="food" id="food">
                    <label for="food">Food</label>
                </div>
                <div>
                    <input type="radio" name="category" value="stationary" id="stationary">
                    <label for="stationary">Stationary</label>
                </div>
                <div>
                    <input type="radio" name="category" value="travel" id="travel">
                    <label for="travel">Travel</label>
                </div>
            </div>

            <label for="amount">Amount: &#128184;</label>
            <input type="text" name="amount" id="amount">

            <label for="info">Additional Info: &#129534;</label>
            <input type="text" name="info" id="info">

            <input type="submit" name="action" value="save"><br>
             <input type="submit" name="action" value="Show Balance"><br>
            <span class="blink">Rs. <%=leftout %> left for the month</span><br>
            
            
            <input type="submit" name="action" value="Show all expenses" ng-click="showall()">
            <input type="submit" name="action" value="Total Expense" ng-click="showallexp()" >
            

            <label for="month">Enter Month:</label>
            <input type="number" name="month" id="month" min="1" max="12"  >
            <input type="submit" name="action" value="Month Expense" ng-click="showmonthexp()">
            <input type="submit" name="action" value="Month Transactions" ng-click="showmonth()" >
             
            

            
        </form>
    </div>
</body>
</html>
