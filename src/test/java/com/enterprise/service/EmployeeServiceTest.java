
package com.enterprise.service;

import static org.junit.Assert.*;
import org.junit.Test;
import com.enterprise.model.Employee;

public class EmployeeServiceTest {

	@Test
	public void testEmployeeObjectCreation() {
		Employee e = new Employee();
		e.setName("John");
		assertEquals("John", e.getName());
	}

	@Test
	public void testEmployeeSalaryValidation() {
		Employee e = new Employee();
		e.setName("Alice");
		e.setSalary(5000);

		// trainees expected to implement salary validation logic
		assertTrue(e.getSalary() > 0);

	}

}
