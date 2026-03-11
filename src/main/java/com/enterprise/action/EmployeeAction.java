package com.enterprise.action;

import java.util.List;

import org.apache.struts2.interceptor.validation.SkipValidation;
import org.springframework.beans.factory.annotation.Autowired;

import com.enterprise.model.Employee;
import com.enterprise.service.EmployeeService;
import com.opensymphony.xwork2.ActionSupport;
import com.opensymphony.xwork2.ModelDriven;

public class EmployeeAction extends ActionSupport  implements ModelDriven<Employee>{

	@Autowired
	private EmployeeService employeeService;
	
	private List<Employee> employees;

	private Employee employee = new Employee();

	@SkipValidation
	public String execute() {

		employees = employeeService.getEmployees();

		return SUCCESS;
	}
	  public EmployeeAction() {
	    }

	public String saveEmployee() {

		System.out.println("In");
		employeeService.addEmployee(employee);
		System.out.println("out");
		return SUCCESS;
	}

	@SkipValidation
	public List<Employee> getEmployees() {
		return employees;
	}

	public Employee getEmployee() {
		return employee;
	}

	public void setEmployee(Employee employee) {
		this.employee = employee;
	}

	public void setEmployeeService(EmployeeService employeeService) {
		this.employeeService = employeeService;
	}
	@Override
	public Employee getModel() {
		
		return employee;
	}
	//validate() for all methods validation
	//validateSaveEmployee()- for method specific validation 
 
}