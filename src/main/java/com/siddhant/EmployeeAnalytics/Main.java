package com.siddhant.EmployeeAnalytics;

import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

import com.siddhant.EmployeeAnalytics.model.Employee;
import com.siddhant.EmployeeAnalytics.Util.EmployeeHierarchyBuilder;
import com.siddhant.EmployeeAnalytics.model.EmployeeHierarchyNode;
import com.siddhant.EmployeeAnalytics.service.AnalyticsService;

public class Main {

    public static void main(String[] args) {
        String filePath = "file-name.csv";
        String separator = ",";
        List<Employee> employeeList = new ArrayList<>();
        try (BufferedReader br = new BufferedReader(new FileReader(filePath))) {
            String line;
            while ((line = br.readLine()) != null) {
                String tokens[] = line.split(separator);
                int id = Integer.parseInt(tokens[0]);
                String firstName = tokens[1].trim();
                String lastName = tokens[2].trim();
                int salary = Integer.parseInt(tokens[3]);
                int managerId = tokens[4].trim().isEmpty() ? null : Integer.parseInt(tokens[4]);

                Employee emp = new Employee(id, firstName, lastName, salary, managerId);
                employeeList.add(emp);
            }
            EmployeeHierarchyBuilder employeeHierarchyBuilder = new EmployeeHierarchyBuilder();
            List<EmployeeHierarchyNode> employeeNode = employeeHierarchyBuilder.buildHierarchy(employeeList);
            AnalyticsService analytics = new AnalyticsService(employeeNode);
            List<Employee> managersLess = analytics.findManagersEarningLessThanFactor(1.2);
            System.out.println("Managers earning < 1.2x avg of direct reports:");
            managersLess.forEach(m -> System.out.println(m.getId() + " - " + m.getFirstName() + " " + m.getLastName()));

            List<Employee> managersMore = analytics.findManagersEarningMoreThanFactor(1.5);
            System.out.println("Managers earning > 1.5x avg of direct reports:");
            managersMore.forEach(m -> System.out.println(m.getId() + " - " + m.getFirstName() + " " + m.getLastName()));

            List<Employee> deepEmployees = analytics.findEmployeesWithReportingLineGreaterThan(4);
            System.out.println("Employees with reporting line > 4:");
            deepEmployees
                    .forEach(e -> System.out.println(e.getId() + " - " + e.getFirstName() + " " + e.getLastName()));
        } catch (IOException e) {

        }
    }
}
