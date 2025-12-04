package com.siddhant.EmployeeAnalytics.service;

import com.siddhant.EmployeeAnalytics.model.Employee;
import com.siddhant.EmployeeAnalytics.model.EmployeeHierarchyNode;
import org.junit.jupiter.api.Test;

import java.util.List;

import static org.junit.jupiter.api.Assertions.assertTrue;
import static org.junit.jupiter.api.Assertions.assertEquals;

public class AnalyticsServiceTest {

    private EmployeeHierarchyNode mockEmployeeHierarchyTree() {
        Employee ceo = new Employee(1,"Arjun","Mehta",1000, null);
        Employee m1 = new Employee(2,"Bhavna","Patel",130, 1);
        Employee e1 = new Employee(3,"Chetan","Mishra",100, 1);
        Employee e2 = new Employee(4,"David","Dixit",90, 3);

        EmployeeHierarchyNode n1 = new EmployeeHierarchyNode(ceo);
        EmployeeHierarchyNode n2 = new EmployeeHierarchyNode(m1);
        EmployeeHierarchyNode n3 = new EmployeeHierarchyNode(e1);
        EmployeeHierarchyNode n4 = new EmployeeHierarchyNode(e2);

        n1.addReportingEmployee(n2);
        n1.addReportingEmployee(n3);
        n2.addReportingEmployee(n4);
        return n1;
    }

    @Test
    void managersEarningLessThanRecommended() {
        EmployeeHierarchyNode root = mockEmployeeHierarchyTree();
        AnalyticsService s = new AnalyticsService(List.of(root));
        List<Employee> result = s.findManagersEarningLessThanFactor(1.2);
        assertTrue(result.isEmpty());
    }

    @Test
    void managersEarningMoreThanRecommended() {
        EmployeeHierarchyNode root = mockEmployeeHierarchyTree();
        AnalyticsService s = new AnalyticsService(List.of(root));
        List<Employee> result = s.findManagersEarningMoreThanFactor(1.5);
        assertEquals(1, result.size());
    }

    @Test
    void employeesWithDepthGreaterThanMaximum() {
        EmployeeHierarchyNode root = mockEmployeeHierarchyTree();
        AnalyticsService s = new AnalyticsService(List.of(root));
        List<Employee> result = s.findEmployeesWithReportingLineGreaterThan(1);
        assertEquals(1, result.size());
    }
}
