package com.miguel_monroy.ejercicios_ciclos.controllers;

import com.miguel_monroy.ejercicios_ciclos.model.Employee;
import com.miguel_monroy.ejercicios_ciclos.model.Record;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.UUID;

@Controller
public class CicloController {
    // Cambiar a ArrayList para permitir agregar nuevos elementos
    private List<Employee> employees = new ArrayList<>(Arrays.asList(
            new Employee("Jim Halpert", 32, "Salesman"),
            new Employee("Andy Bernard", 38, "Salesman"),
            new Employee("Pam Beesly", 32, "Receptionist"),
            new Employee("Michael Scott", 49, "Regional Manager"),
            new Employee("Ryan Howard", 28, "Temp"),
            new Employee("Angela Martin", 35, "Accountant"),
            new Employee("Dwight Schrute", 37, "Assistant to the Regional Manager")
    ));

    @GetMapping("/")
    public String index() {
        return "index";
    }

    @GetMapping("/staff")
    public String staff(Model model) {
        model.addAttribute("employees", employees);
        return "staff";
    }

    @GetMapping("/records")
    public String records(Model model) {
        List<Record> records = Arrays.asList(
                new Record("Chair", new BigDecimal("20.99"), new BigDecimal("5.99")),
                new Record("Table", new BigDecimal("40.99"), new BigDecimal("8.99")),
                new Record("Couch", new BigDecimal("100.99"), new BigDecimal("105.99")),
                new Record("Fridge", new BigDecimal("200.99"), new BigDecimal("59.99")),
                new Record("Bed", new BigDecimal("150.99"), new BigDecimal("205.99"))
        );
        model.addAttribute("records", records);
        return "records";
    }

    // Mostrar formulario para agregar/editar empleado
    @GetMapping("/employee-form")
    public String employeeForm(Model model, @RequestParam(required = false) String id) {
        Employee employee;
        if (id != null) {
            // Modo edición: buscar empleado por ID
            employee = findEmployeeById(id);
            if (employee == null) {
                employee = new Employee();
            }
        } else {
            // Modo nuevo empleado
            employee = new Employee();
        }
        model.addAttribute("employee", employee);
        return "employee_form";
    }

    // Procesar formulario de empleado
    @PostMapping("/save-employee")
    public String saveEmployee(Employee employee) {
        if (employee.getId() != null && !employee.getId().isEmpty()) {
            // Modo edición
            int index = findEmployeeIndexById(employee.getId());
            if (index != -1) {
                employees.set(index, employee);
            }
        } else {
            // Modo nuevo - asegurarse de generar un ID
            employee.setId(UUID.randomUUID().toString());
            employees.add(employee);
        }
        return "redirect:/staff";
    }

    // Métodos auxiliares
    private Employee findEmployeeById(String id) {
        for (Employee emp : employees) {
            if (emp.getId() != null && emp.getId().equals(id)) {
                return emp;
            }
        }
        return null;
    }

    private int findEmployeeIndexById(String id) {
        for (int i = 0; i < employees.size(); i++) {
            if (employees.get(i).getId() != null && employees.get(i).getId().equals(id)) {
                return i;
            }
        }
        return -1;
    }
}