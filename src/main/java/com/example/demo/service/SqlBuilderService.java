package com.example.demo.service;

import org.springframework.stereotype.Service;

@Service
public class SqlBuilderService {

    public String buildFinalQuery() {

        return "SELECT d.department_name,\n" +
               "       ROUND(AVG(ages.emp_age)::numeric,2) AS average_age,\n" +
               "       (SELECT string_agg(name, ', ' ORDER BY name) FROM (\n" +
               "            SELECT (e2.first_name || ' ' || e2.last_name) AS name\n" +
               "            FROM employee e2\n" +
               "            JOIN payments p2 ON p2.emp_id = e2.emp_id\n" +
               "            WHERE p2.amount > 70000 AND e2.department = d.department_id\n" +
               "            GROUP BY e2.emp_id, e2.first_name, e2.last_name\n" +
               "            ORDER BY name\n" +
               "            LIMIT 10\n" +
               "       ) t) AS employee_list\n" +
               "FROM department d\n" +
               "LEFT JOIN (\n" +
               "   SELECT e3.department,\n" +
               "          (EXTRACT(year FROM age(CURRENT_DATE, e3.dob)))::numeric AS emp_age,\n" +
               "          e3.emp_id\n" +
               "   FROM employee e3\n" +
               "   JOIN payments p3 ON p3.emp_id = e3.emp_id\n" +
               "   WHERE p3.amount > 70000\n" +
               "   GROUP BY e3.emp_id, e3.department, e3.dob\n" +
               ") ages ON ages.department = d.department_id\n" +
               "GROUP BY d.department_id, d.department_name\n" +
               "ORDER BY d.department_id DESC;";
    }
}
