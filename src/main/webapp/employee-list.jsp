<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<%@ page import="java.util.List"%>
<%@ page import="com.example.model.Employee"%>
<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c" %>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Insert title here</title>
</head>
<body>

<h2>Employees List</h2>
<hr>
<table border="1">
<tr><th>EMPNO</th><th>ENAME</th><th>SAL</th><th>DEPTNO</th></tr>
<c:forEach var="e" items="${employees}">
<tr>
<td><c:out value="${e.empno}"/></td>
<td><c:out value="${e.ename}"/></td>
<td><c:out value="${e.sal}"/></td>
<td><c:out value="${e.deptno}"/> </td>
</tr>
</c:forEach>
</table>

<a href ="controller?action=new">Add New Employee</a>
</body>
</html>