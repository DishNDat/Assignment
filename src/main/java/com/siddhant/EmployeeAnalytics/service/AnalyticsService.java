package com.siddhant.EmployeeAnalytics.service;

import com.siddhant.EmployeeAnalytics.model.Employee;
import com.siddhant.EmployeeAnalytics.model.EmployeeHierarchyNode;
import com.siddhant.EmployeeAnalytics.model.EmployeeNodeWithDepth;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Deque;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class AnalyticsService {

    private static final Logger log = LoggerFactory.getLogger(AnalyticsService.class);

    private final List<EmployeeHierarchyNode> roots;
    private final Map<Integer, EmployeeHierarchyNode> idToNode = new HashMap<>();

    public AnalyticsService(List<EmployeeHierarchyNode> roots) {
        this.roots = roots != null ? roots : new ArrayList<>();
        buildLookup(roots);
    }

    private void buildLookup(List<EmployeeHierarchyNode> roots) {
        idToNode.clear();
        Deque<EmployeeHierarchyNode> dq = new ArrayDeque<>(roots);
        while (!dq.isEmpty()) {
            EmployeeHierarchyNode node = dq.poll();
            if (node == null || node.getReportingEmployee() == null) continue;
            idToNode.put(node.getEmployee().getId(), node);
            for (EmployeeHierarchyNode child : node.getReportingEmployee()) {
                dq.offer(child);
            }
        }
    }

    public List<Employee> findManagersEarningLessThanFactor(double factor) {
        List<Employee> result = new ArrayList<>();

        for (EmployeeHierarchyNode node : idToNode.values()) {
            List<EmployeeHierarchyNode> reports = node.getReportingEmployee();
            if (reports == null || reports.isEmpty()) continue; // skip non-managers

            double sum = 0.0;
            int cnt = 0;
            for (EmployeeHierarchyNode r : reports) {
                if (r != null && r.getEmployee() != null) {
                    sum += r.getEmployee().getSalary();
                    cnt++;
                }
            }
            if (cnt == 0) continue;

            double avg = sum / cnt;
            Employee manager = node.getEmployee();
            if (manager.getSalary() < factor * avg) {
                result.add(manager);
            }
        }
        log.info("Managers earning less than {} times their reporting employee - {}", factor, result.size());
        return result;
    }

    public List<Employee> findManagersEarningMoreThanFactor(double factor) {
        List<Employee> result = new ArrayList<>();

        for (EmployeeHierarchyNode node : idToNode.values()) {
            List<EmployeeHierarchyNode> reports = node.getReportingEmployee();
            if (reports == null || reports.isEmpty()) continue;

            double sum = 0.0;
            int cnt = 0;
            for (EmployeeHierarchyNode r : reports) {
                if (r != null && r.getEmployee() != null) {
                    sum += r.getEmployee().getSalary();
                    cnt++;
                }
            }
            if (cnt == 0) continue;

            double avg = sum / cnt;
            Employee manager = node.getEmployee();
            if (manager.getSalary() > factor * avg) {
                result.add(manager);
            }
        }
        log.info("Managers earning more than {} times their reporting employee - {}", factor, result.size());
        return result;
    }

    public List<Employee> findEmployeesWithReportingLineGreaterThan(int depthThreshold) {
        List<Employee> result = new ArrayList<>();
        if (roots.isEmpty()) return result;

        Deque<EmployeeNodeWithDepth> queue = new ArrayDeque<>();
        for (EmployeeHierarchyNode root : roots) {
            queue.offer(new EmployeeNodeWithDepth(root, 0));
        }

        while (!queue.isEmpty()) {
            EmployeeNodeWithDepth nd = queue.poll();
            EmployeeHierarchyNode node = nd.node();
            int depth = nd.depth();

            if (node != null && node.getEmployee() != null) {
                if (depth > depthThreshold) {
                    result.add(node.getEmployee());
                }
                for (EmployeeHierarchyNode child : node.getReportingEmployee()) {
                    queue.offer(new EmployeeNodeWithDepth(child, depth + 1));
                }
            }
        }
        log.info("Employees with depth greater than factor {} - {}", depthThreshold, result.size());
        return result;
    }

}