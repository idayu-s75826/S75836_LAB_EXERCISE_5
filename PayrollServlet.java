/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/JSP_Servlet/Servlet.java to edit this template
 */
package com.lab.controller;

import com.lab.bean.Employee;
import java.io.IOException;
import java.util.ArrayList;
import javax.servlet.RequestDispatcher;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

@WebServlet("/PayrollServlet")
public class PayrollServlet extends HttpServlet {

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        ArrayList<Employee> list = new ArrayList<>();

        Employee e1 = new Employee();
        e1.setEmpId("E001");
        e1.setName("Ali");
        e1.setDepartment("IT");
        e1.setBasicSalary(4500.00);
        list.add(e1);

        Employee e2 = new Employee();
        e2.setEmpId("E002");
        e2.setName("Siti");
        e2.setDepartment("HR");
        e2.setBasicSalary(2800.00);
        list.add(e2);

        Employee e3 = new Employee();
        e3.setEmpId("E003");
        e3.setName("John");
        e3.setDepartment("Finance");
        e3.setBasicSalary(3200.00);
        list.add(e3);

        Employee e4 = new Employee();
        e4.setEmpId("E004");
        e4.setName("Aisyah");
        e4.setDepartment("Marketing");
        e4.setBasicSalary(2500.00);
        list.add(e4);

        Employee e5 = new Employee();
        e5.setEmpId("E005");
        e5.setName("Kumar");
        e5.setDepartment("Operations");
        e5.setBasicSalary(5000.00);
        list.add(e5);

        request.setAttribute("employeeList", list);

        RequestDispatcher dispatcher =
                request.getRequestDispatcher("payroll_view.jsp");
        dispatcher.forward(request, response);
    }
}