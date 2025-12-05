package com.example.model;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.Statement;
import java.util.ArrayList;
import java.util.List;

public class EmployeeDAO {

	private static Connection conn;
	private static PreparedStatement pstmt;
	private static Statement stmt;

	static {
		try {
			Class.forName("com.mysql.cj.jdbc.Driver");//optional
			conn = DriverManager.getConnection("jdbc:mysql://localhost:3306/test", "root", "root");
			stmt = conn.createStatement();
			pstmt = conn.prepareStatement("INSERT INTO EMP (EMPNO, ENAME, SAL, DEPTNO) VALUES(?, ?, ?, ?)");
		} catch (Exception ex) {
			ex.printStackTrace();
		}
	}

	public List<Employee> getAllEmployees() {

		List<Employee> empList = new ArrayList<>();
		try {
			ResultSet rs = stmt.executeQuery("SELECT EMPNO, ENAME, SAL, DEPTNO FROM EMP");
			while (rs.next()) {
				Employee e = new Employee();
				e.setEmpno(rs.getInt(1));
				e.setEname(rs.getString(2));
				e.setSal(rs.getDouble(3));
				e.setDeptno(rs.getInt(4));
				empList.add(e);
			}
			rs.close();
		} catch (Exception ex) {
			ex.printStackTrace();
		}
		return empList;

	}
	public void addEmployee( Employee emp ) {
		try {
			pstmt.setInt(1, emp.getEmpno());
			pstmt.setString(2, emp.getEname());
			pstmt.setDouble(3, emp.getSal());
			pstmt.setInt(4,emp.getDeptno());
			pstmt.executeUpdate();
		}catch ( Exception ex ) {
			ex.printStackTrace();
		}
	}
}
