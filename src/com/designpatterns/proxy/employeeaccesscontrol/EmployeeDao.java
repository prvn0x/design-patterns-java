package com.designpatterns.proxy.employeeaccesscontrol;

import netscape.javascript.JSObject;

public interface EmployeeDao {

    void createEmployee(String name, String role);
    void deleteEmployee(String name);
    JSObject getEmployee(String name);
}
