package com.practice;

public class Employee {

	Integer empId;
	String empName;
	String departmentName;
	Double salary;
	
	public Employee() {
		
	}
	
	public Employee(Integer empId, String empName, String departmentName, Double salary) {
		this.empId = empId;
		this.empName = empName;
		this.departmentName = departmentName;
		this.salary = salary;
	}
	
	public Integer getEmpId() {
		return empId;
	}
	public void setEmpId(Integer empId) {
		this.empId = empId;
	}
	public String getEmpName() {
		return empName;
	}
	public void setEmpName(String empName) {
		this.empName = empName;
	}
	public String getDepartmentName() {
		return departmentName;
	}
	public void setDepartmentName(String departmentName) {
		this.departmentName = departmentName;
	}
	public Double getSalary() {
		return salary;
	}
	public void setSalary(Double salary) {
		this.salary = salary;
	}
	
	
}
