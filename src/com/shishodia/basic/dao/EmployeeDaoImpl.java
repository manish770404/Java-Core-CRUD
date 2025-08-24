//package com.shishodia.basic.dao;
//import java.sql.Connection;
//import java.sql.DriverManager;
//import java.sql.PreparedStatement;
//import java.sql.SQLException;
//import com.shishodia.basic.model.Employee;
//public class EmployeeDaoImpl implements EmployeeDao 
//{
//	private Connection connection;
//	private String sql;
//	private PreparedStatement preparedStatement;
//	
//	public EmployeeDaoImpl() throws ClassNotFoundException,SQLException
//	{
//		String driverName="com.mysql.cj.jdbc.Driver";
//		String url="jdbc:mysql://@localhost:3306/manish";
//		String userName="root";
//		String userPassword=""
//				+ "";
//		Class.forName(driverName);	
//		connection = DriverManager.getConnection(url, userName, userPassword);
//	}
//	@Override
//	public String addRecord(Employee employee) throws SQLException
//	{
//		sql = "insert into employee values(?,?,?)";
//		preparedStatement = connection.prepareStatement(sql);
//		preparedStatement.setInt(1, employee.getEmpNo());
//		preparedStatement.setString(2, employee.getEmpName());
//		preparedStatement.setDouble(3, employee.getEmpSal());
//		Integer count = preparedStatement.executeUpdate();
//		return count + " record Addedd";
//	}
//	
	
//
//}



package com.shishodia.basic.dao;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;
import com.shishodia.basic.model.Employee;

public class EmployeeDaoImpl implements EmployeeDao {

    private Connection connection;
    private PreparedStatement ps;
    private String sql;

    public EmployeeDaoImpl() throws ClassNotFoundException, SQLException {
        String driverName = "com.mysql.cj.jdbc.Driver";
        String url = "jdbc:mysql://localhost:3306/manish";
        String userName = "root";
        String userPassword = "Akansha@12345";
        Class.forName(driverName);
        connection = DriverManager.getConnection(url, userName, userPassword);
    }

    @Override
    public String addRecord(Employee employee) throws SQLException {
        sql = "INSERT INTO employee VALUES(?,?,?)";
        ps = connection.prepareStatement(sql);
        ps.setInt(1, employee.getEmpNo());
        ps.setString(2, employee.getEmpName());
        ps.setDouble(3, employee.getEmpSal());
        int count = ps.executeUpdate();
        return count + " record(s) added";
    }

    @Override
    public String updateRecord(Employee employee) throws SQLException {
        sql = "UPDATE employee SET empName=?, empSal=? WHERE empNo=?";
        ps = connection.prepareStatement(sql);
        ps.setString(1, employee.getEmpName());
        ps.setDouble(2, employee.getEmpSal());
        ps.setInt(3, employee.getEmpNo());
        int count = ps.executeUpdate();
        return count + " record(s) updated";
    }

    @Override
//    public String deleteRecord(Integer empNo) throws SQLException {
    public String deleteRecord(int empNo) throws SQLException {
        sql = "DELETE FROM employee WHERE empNo=?";
        ps = connection.prepareStatement(sql);
        ps.setInt(1, empNo);
        int count = ps.executeUpdate();
        return count + " record(s) deleted";
    }

    @Override
    public Employee findRecord(int empNo) throws SQLException {
        sql = "SELECT * FROM employee WHERE empNo=?";
        ps = connection.prepareStatement(sql);
        ps.setInt(1, empNo);
        ResultSet rs = ps.executeQuery();
        if (rs.next()) {
            return new Employee(rs.getInt(1), rs.getString(2), rs.getDouble(3));
        }
        return null;
    }

    @Override
    
    // employee employee =Null;
    
    public List<Employee> findAllRecords() throws SQLException {  ///
        List<Employee> list = new ArrayList<>();
        sql = "SELECT * FROM employee";
        ps = connection.prepareStatement(sql);
        ResultSet rs = ps.executeQuery();
        while (rs.next()) {
            list.add(new Employee(rs.getInt(1), rs.getString(2), rs.getDouble(3)));
        }
        return list;
    }
    
    //public List<Employee> findAllRecords() throws SQL Exception
//    List<Employee> list newArrayList<
  
    
    
    
    
    
    
    
    
}
