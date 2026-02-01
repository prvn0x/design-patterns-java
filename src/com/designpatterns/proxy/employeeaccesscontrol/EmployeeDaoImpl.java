package com.designpatterns.proxy.employeeaccesscontrol;

import netscape.javascript.JSObject;

public class EmployeeDaoImpl implements EmployeeDao {

    @Override
    public void createEmployee(String name, String role) {
        System.out.println("Employee created: " + name + ", Role: " + role);
    }

    @Override
    public void deleteEmployee(String name) {
        System.out.println("Employee deleted: " + name);
    }

    @Override
    public JSObject getEmployee(String name) {
        System.out.println("Fetching employee details for: " + name);
        return null;
    }
}
