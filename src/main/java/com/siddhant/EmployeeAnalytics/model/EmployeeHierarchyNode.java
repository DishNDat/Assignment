package com.siddhant.EmployeeAnalytics.model;

import java.util.ArrayList;
import java.util.List;

public class EmployeeHierarchyNode {

    private Employee employee;
    private List<EmployeeHierarchyNode> reportingEmployeeList;

    public EmployeeHierarchyNode(Employee employee){
        this.employee = employee;
        this.reportingEmployeeList = new ArrayList<>();
    }

    public Employee getEmployee(){
        return employee;
    }

    public List<EmployeeHierarchyNode> getReportingEmployee(){
        return reportingEmployeeList;
    }

    public void addReportingEmployee(EmployeeHierarchyNode employeeNode){
        reportingEmployeeList.add(employeeNode);
    }
}
