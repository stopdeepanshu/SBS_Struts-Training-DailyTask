package com.enterprise.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.enterprise.dao.EmployeeDAO;
import com.enterprise.model.Employee;

@Service
public class EmployeeServiceImpl implements EmployeeService {

	@Autowired
	private EmployeeDAO employeeDAO;

	@Override
	public List<Employee> getEmployees() {
		return employeeDAO.findAll();
	}

	@Override
	@Transactional
	public void addEmployee(Employee employee) {

		if (employee == null) {
			throw new RuntimeException("Employee cannot be null");
		}

		if (employee.getName() == null || employee.getName().trim().isEmpty()) {
			throw new RuntimeException("Employee name is required");
		}
		
		if (employee.getSalary() <= 0) {
			throw new RuntimeException("Salary must be greater than 0");
		}

		employeeDAO.save(employee);
	}
}