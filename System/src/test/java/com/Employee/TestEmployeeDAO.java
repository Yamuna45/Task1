package com.Employee;


import org.junit.jupiter.api.AfterEach;

import org.junit.jupiter.api.BeforeAll;

import org.junit.jupiter.api.BeforeEach;

import org.junit.jupiter.api.AfterAll;

import org.junit.jupiter.api.Test;
 
import static org.junit.jupiter.api.Assertions.*;
 
import java.util.List;
 
public class TestEmployeeDAO {
 
    private EmployeeDAO dao;
 
    @BeforeAll

    public static void beforeAll() {

        System.out.println("Before all the test cases");

    }
 
    @AfterAll

    public static void afterAll() {

        System.out.println("After all the test cases");

    }
 
    @BeforeEach

    public void beforeEach() {

        System.out.println("Before each test method");

        dao = new EmployeeDAOImpl(); // fresh DAO for each test

    }
 
    @AfterEach

    public void afterEach() {

        System.out.println("After each test method");

        dao = null;

    }
 
    // ====== ADD EMPLOYEE TESTS ======

    @Test

    public void testAddEmployee_Positive() {

        System.out.println("Test add employee - positive");

        Employee emp = new Employee(1, "Alice", 50000);

        Employee added = dao.addEmployee(emp);

        assertEquals(emp, added);

        assertEquals(1, dao.getAllEmployees().size());

    }
 
    @Test

    public void testAddEmployee_Negative_DuplicateID() {

        System.out.println("Test add employee - negative (duplicate ID)");

        Employee emp1 = new Employee(1, "Alice", 50000);

        Employee emp2 = new Employee(1, "Bob", 60000);

        dao.addEmployee(emp1);

        dao.addEmployee(emp2); // duplicates allowed in current implementation

        List<Employee> list = dao.getAllEmployees();

        assertEquals(2, list.size()); // check if both were added

    }
 
    // ====== UPDATE EMPLOYEE TESTS ======

    @Test

    public void testUpdateEmployee_Positive() {

        System.out.println("Test update employee - positive");

        Employee emp = new Employee(1, "Alice", 50000);

        dao.addEmployee(emp);
 
        Employee updatedEmp = new Employee(1, "Alice Updated", 60000);

        Employee result = dao.updateEmployee(updatedEmp);

        assertNotNull(result);

        assertEquals("Alice Updated", result.getName());

        assertEquals(60000, result.getSalary());

    }
 
    @Test

    public void testUpdateEmployee_Negative_NotFound() {

        System.out.println("Test update employee - negative (not found)");

        Employee emp = new Employee(99, "NonExistent", 1000);

        Employee result = dao.updateEmployee(emp);

        assertNull(result);

    }
 
    // ====== DELETE EMPLOYEE TESTS ======

    @Test

    public void testDeleteEmployee_Positive() {

        System.out.println("Test delete employee - positive");

        Employee emp = new Employee(1, "Alice", 50000);

        dao.addEmployee(emp);

        dao.deleteEmployee(1);

        assertTrue(dao.getAllEmployees().isEmpty());

    }
 
    @Test

    public void testDeleteEmployee_Negative_NotFound() {

        System.out.println("Test delete employee - negative (not found)");

        dao.deleteEmployee(99); // deleting non-existent ID

        assertTrue(dao.getAllEmployees().isEmpty());

    }
 
    // ====== GET ALL EMPLOYEES TESTS ======

    @Test

    public void testGetAllEmployees_Positive() {

        System.out.println("Test getAllEmployees - positive");

        Employee emp1 = new Employee(1, "Alice", 50000);

        Employee emp2 = new Employee(2, "Bob", 60000);

        dao.addEmployee(emp1);

        dao.addEmployee(emp2);
 
        List<Employee> list = dao.getAllEmployees();

        assertEquals(2, list.size());

        assertTrue(list.contains(emp1));

        assertTrue(list.contains(emp2));

    }
 
    @Test

    public void testGetAllEmployees_Negative_EmptyList() {

        System.out.println("Test getAllEmployees - negative (empty list)");

        List<Employee> list = dao.getAllEmployees();

        assertTrue(list.isEmpty());

    }

}

 