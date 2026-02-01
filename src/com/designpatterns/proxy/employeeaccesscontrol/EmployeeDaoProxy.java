package com.designpatterns.proxy.employeeaccesscontrol;

import netscape.javascript.JSObject;

public class EmployeeDaoProxy implements EmployeeDao{

    private EmployeeDao employeeDao;

    public EmployeeDaoProxy(EmployeeDao employeeDao){
        this.employeeDao = new EmployeeDaoImpl();
    }

    @Override
    public void createEmployee(String name, String role) {
        if (role.equals("ADMIN")) {
            employeeDao.createEmployee(name, role);
        } else {
            System.out.println("Access Denied: Only ADMIN can create employees.");
        }
    }

    @Override
    public void deleteEmployee(String name) {
        System.out.println("Access Denied: Only ADMIN can delete employees.");
    }

    @Override
    public JSObject getEmployee(String name) {
        System.out.println("Access Denied: Only ADMIN can view employee details.");
    }
}
