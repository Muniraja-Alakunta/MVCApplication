package com.example.controller;

import java.io.IOException;
import java.util.List;

import com.example.model.Employee;
import com.example.model.EmployeeDAO;

import jakarta.servlet.RequestDispatcher;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

//controller class
@WebServlet("/controller")
public class EmployeeController extends HttpServlet {
  
  @Override
  protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
	
	  String action = req.getParameter("action");
	  if( "new".equals(action)) {
		  RequestDispatcher dispatcher = req.getRequestDispatcher("employee-form.jsp");
		  dispatcher.forward(req, resp);
	  }
	  else {
		  RequestDispatcher dispatcher = req.getRequestDispatcher("employee-list.jsp");
		  EmployeeDAO dao = new EmployeeDAO();
		  List<Employee> empList = dao.getAllEmployees();
		  req.setAttribute("employees", empList);
		  dispatcher.forward(req, resp);
	  }
 }
    @Override
	protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
	
    	    int empno = Integer.parseInt(req.getParameter("empno"));
    	    String ename = req.getParameter("ename");
    	    double sal = Double.parseDouble(req.getParameter("sal"));
    	    int deptno = Integer.parseInt(req.getParameter("deptno"));
    	    
    	    Employee newEmp = new Employee();
    	    newEmp.setEmpno(empno);
    	    newEmp.setEname(ename);
    	    newEmp.setSal(sal);
    	    newEmp.setDeptno(deptno);
    	    
    	    EmployeeDAO dao = new EmployeeDAO();
    	    dao.addEmployee(newEmp);
    	    
    	    resp.sendRedirect("index.jsp");
	}
}
