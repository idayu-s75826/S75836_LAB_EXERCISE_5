<%-- 
    Document   : payroll_view
    Created on : May 12, 2026, 4:05:12 PM
    Author     : Alia Idayu
--%>

<%@ page contentType="text/html" pageEncoding="UTF-8" %>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>

<!DOCTYPE html>
<html>
<head>
    <meta charset="UTF-8">
    <title>Employee Payroll Display System</title>
    <style>
        body {
            font-family: Arial, sans-serif;
            margin: 30px;
        }

        h2 {
            text-align: center;
        }

        table {
            width: 80%;
            margin: auto;
            border-collapse: collapse;
        }

        th, td {
            border: 1px solid #000;
            padding: 10px;
            text-align: center;
        }

        th {
            background-color: #f2f2f2;
        }

        .senior {
            color: green;
            font-weight: bold;
        }

        .junior {
            color: blue;
            font-weight: bold;
        }
    </style>
</head>
<body>

    <h2>Employee Payroll Display System</h2>

    <table>
        <tr>
            <th>Employee ID</th>
            <th>Name</th>
            <th>Department</th>
            <th>Basic Salary (RM)</th>
            <th>Status</th>
        </tr>

        <c:forEach var="emp" items="${employeeList}">
            <tr>
                <td>${emp.empId}</td>
                <td>${emp.name}</td>
                <td>${emp.department}</td>
                <td>${emp.basicSalary}</td>
                <td>
                    <c:choose>
                        <c:when test="${emp.basicSalary >= 3000}">
                            <span class="senior">Senior</span>
                        </c:when>
                        <c:otherwise>
                            <span class="junior">Junior</span>
                        </c:otherwise>
                    </c:choose>
                </td>
            </tr>
        </c:forEach>
    </table>

</body>
</html>