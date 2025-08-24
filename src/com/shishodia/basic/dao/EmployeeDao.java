//package com.shishodia.basic.dao;
//import java.sql.SQLException;
//
//import com.shishodia.basic.model.Employee;
//
//public interface EmployeeDao 
//{
//	String addRecord(Employee employee)  throws  SQLException;
//}

package com.shishodia.basic.dao;

import java.sql.SQLException;
import java.util.List;
import com.shishodia.basic.model.Employee;

public interface EmployeeDao {
    String addRecord(Employee employee) throws SQLException;
    String updateRecord(Employee employee) throws SQLException;
    String deleteRecord(int empNo) throws SQLException;
    Employee findRecord(int empNo) throws SQLException;// passing model class as a return type while searching or (performing find record)for a record of that table
    List<Employee> findAllRecords() throws SQLException; // when you want to find all record you have to enclose ot intocollection
}
