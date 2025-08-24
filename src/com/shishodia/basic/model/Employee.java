//package com.shishodia.basic.model;
//
//public class Employee 
//{
//	private Integer empNo;
//	private String empName;
//	private Double empSal;
//	public Integer getEmpNo() {
//		return empNo;
//	}
//	public void setEmpNo(Integer empNo) {
//		this.empNo = empNo;
//	}
//	public String getEmpName() {
//		return empName;
//	}
//	public void setEmpName(String empName) {
//		this.empName = empName;
//	}
//	public Double getEmpSal() {
//		return empSal;
//	}
//	public void setEmpSal(Double empSal) {
//		this.empSal = empSal;
//	}
//	
//	
//}
package com.shishodia.basic.model;

public class Employee {
    private int empNo;
    private String empName;
    private double empSal;

    public Employee() {}
    public Employee(int empNo, String empName, double empSal) {
        this.empNo = empNo;
        this.empName = empName;
        this.empSal = empSal;
    }

    public int getEmpNo() { return empNo; }
    public void setEmpNo(int empNo) { this.empNo = empNo; }

    public String getEmpName() { return empName; }
    public void setEmpName(String empName) { this.empName = empName; }

    public double getEmpSal() { return empSal; }
    public void setEmpSal(double empSal) { this.empSal = empSal; }

    @Override
    public String toString() {
        return "Employee [EmpNo=" + empNo + ", Name=" + empName + ", Salary=" + empSal + "]";
    }
}
