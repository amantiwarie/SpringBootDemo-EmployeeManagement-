package org.app.springbootdemo.controllers;

import org.app.springbootdemo.dto.EmployeeDto;
import org.app.springbootdemo.service.EmployeeService;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@Controller
@RequestMapping("/employees")
public class EmployeeController {

    private final EmployeeService employeeService;

    public EmployeeController(EmployeeService employeeService) {
        this.employeeService = employeeService;
    }

    // Show all employees
    @GetMapping
    public String getAllEmployees(Model model) {

        List<EmployeeDto> employees = employeeService.getAllEmployees();

        model.addAttribute("employees", employees);

        return "employees";
    }

    // Show add employee form
    @GetMapping("/add")
    public String showAddEmployeeForm(Model model) {

        EmployeeDto employeeDto = new EmployeeDto();

        model.addAttribute("employee", employeeDto);

        return "add-employee";
    }

    // Save employee
    @PostMapping
    public String saveEmployee(@ModelAttribute("employee") EmployeeDto employeeDto) {

        employeeService.createEmployee(employeeDto);

        return "redirect:/employees";
    }

    // Delete employee
    @GetMapping("/delete/{id}")
    public String deleteEmployee(@PathVariable Long id) {

        employeeService.deleteEmployee(id);

        return "redirect:/employees";
    }
}