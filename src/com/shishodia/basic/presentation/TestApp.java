//package com.shishodia.basic.presentation;
//import java.sql.SQLException;
//import java.util.Scanner;
//
//import com.shishodia.basic.dao.EmployeeDao;
//import com.shishodia.basic.dao.EmployeeDaoImpl;
//import com.shishodia.basic.model.Employee;
//
//public class TestApp 
//{
//	public static void main(String[] args) 
//	{
//		Scanner scanner = new Scanner(System.in);
//		System.out.println("Enter the No:");
//		Integer empNo = scanner.nextInt();
//		
//		System.out.println("Enter the Name:");
//		String empName = scanner.next();
//		
//		System.out.println("Enter the Sal:");
//		Double empSal = scanner.nextDouble();
//		
//		Employee employee = new Employee();
//		employee.setEmpNo(empNo);
//		employee.setEmpName(empName);
//		employee.setEmpSal(empSal);
//		
//		
//		
//		try
//		{
//			EmployeeDao employeeDao = new EmployeeDaoImpl();
//			String msg = employeeDao.addRecord(employee);
//			System.out.println(msg);
//		}
//		catch(ClassNotFoundException e)
//		{
//			e.printStackTrace();
//		}
//		catch(SQLException e)
//		{
//			e.printStackTrace();
//		}
//		
//		
//	}
//}

package com.shishodia.basic.presentation;

import java.sql.SQLException;
import java.util.List;
import java.util.Scanner;
import com.shishodia.basic.dao.EmployeeDao;
import com.shishodia.basic.dao.EmployeeDaoImpl;
import com.shishodia.basic.model.Employee;

public class TestApp {
    public static void main(String[] args) {
        try (Scanner sc = new Scanner(System.in)) {
            EmployeeDao employeeDao = new EmployeeDaoImpl();
            int choice;

            do {
                System.out.println("\n--- Employee Management System ---");
                System.out.println("1. Add Record");
                System.out.println("2. Update Record");
                System.out.println("3. Delete Record");
                System.out.println("4. Find Record");
                System.out.println("5. Find All Records");
                System.out.println("6. Exit");
                System.out.print("Enter your choice: ");
                choice = sc.nextInt();

                switch (choice) {
                
                
                    case 1:
                        System.out.print("Enter Emp No: ");
                        int no = sc.nextInt();
                        System.out.print("Enter Name: ");
                        String name = sc.next();
                        System.out.print("Enter Salary: ");
                        double sal = sc.nextDouble();
                        System.out.println(employeeDao.addRecord(new Employee(no, name, sal)));
                        break;
              
                    case 2:
                    	
                    	
                        System.out.print("Enter Emp No to Update: ");
                        no = sc.nextInt();
                        System.out.print("Enter New Name: ");
                        name = sc.next();
                        System.out.print("Enter New Salary: ");
                        sal = sc.nextDouble();
                        System.out.println(employeeDao.updateRecord(new Employee(no, name, sal)));
                        break;

                    case 3:
                        System.out.print("Enter Emp No to Delete: ");
                        no = sc.nextInt();
                        System.out.println(employeeDao.deleteRecord(no));
                        break;

                    case 4:
                        System.out.print("Enter Emp No to Find: ");
                        no = sc.nextInt();
                        Employee emp = employeeDao.findRecord(no);
                        System.out.println(emp != null ? emp : "Employee not found");
                        break;

                    case 5:
                        List<Employee> list = employeeDao.findAllRecords();
                        list.forEach(System.out::println);
                        break;

                    case 6:
                        System.out.println("Exiting...");
                        break;

                    default:
                        System.out.println("Invalid choice! Try again.");
                }

            } while (choice != 6);

        } catch (ClassNotFoundException | SQLException e) {
            e.printStackTrace();
        }
    }
}




