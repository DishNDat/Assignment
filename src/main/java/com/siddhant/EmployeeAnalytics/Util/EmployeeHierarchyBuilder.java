package com.siddhant.EmployeeAnalytics.Util;

import com.siddhant.EmployeeAnalytics.model.Employee;
import com.siddhant.EmployeeAnalytics.model.EmployeeHierarchyNode;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class EmployeeHierarchyBuilder {

    public List<EmployeeHierarchyNode> buildHierarchy(List<Employee> employeeList){
        Map<Integer, EmployeeHierarchyNode> employeeMap = new HashMap<>();
        for(Employee emp : employeeList){
            employeeMap.put(emp.getId(), new EmployeeHierarchyNode(emp));
        }

        List<EmployeeHierarchyNode> roots = new ArrayList<>();
        for(Employee emp : employeeList) {
            EmployeeHierarchyNode currentNode = employeeMap.get(emp.getId());
            Integer managerId = emp.getManagerId();

            if(managerId != null){
                roots.add(currentNode);
            } else {
                EmployeeHierarchyNode manager = employeeMap.get(emp.getManagerId());
                if (manager != null){
                    manager.addReportingEmployee(currentNode);
                }
            }
        }
        return roots;
    }
}
