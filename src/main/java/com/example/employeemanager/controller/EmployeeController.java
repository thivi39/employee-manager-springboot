package com.example.employeemanager.controller;

import com.example.employeemanager.model.Employee;
import com.example.employeemanager.service.EmployeeService;
import jakarta.validation.Valid;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.WebDataBinder;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.InitBinder;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

@Controller
public class EmployeeController {

    private static final String DUPLICATE_EMAIL = "This email is already registered";
    private static final String REDIRECT_TO_EMPLOYEES = "redirect:/employees";

    private final EmployeeService employees;

    public EmployeeController(EmployeeService employees) {
        this.employees = employees;
    }

    @InitBinder("employee")
    public void bindEmployeeFields(WebDataBinder binder) {
        binder.setAllowedFields("fullName", "email", "phone", "department", "salary");
    }

    @GetMapping("/")
    public String home() {
        return REDIRECT_TO_EMPLOYEES;
    }

    @GetMapping("/employees")
    public String list(Model model) {
        model.addAttribute("employee", new Employee());
        return showEmployeeList(model);
    }

    @PostMapping("/employees")
    public String create(@Valid @ModelAttribute("employee") Employee employee, BindingResult errors,
                         Model model, RedirectAttributes redirect) {
        if (!errors.hasFieldErrors("email") && employees.emailInUse(employee.getEmail())) {
            errors.rejectValue("email", "duplicate", DUPLICATE_EMAIL);
        }
        if (errors.hasErrors()) {
            return showEmployeeList(model);
        }

        employees.createEmployee(employee);
        redirect.addFlashAttribute("successMessage", "Employee added.");
        return REDIRECT_TO_EMPLOYEES;
    }

    @GetMapping("/employees/{id}/edit")
    public String edit(@PathVariable long id, Model model) {
        model.addAttribute("employee", employees.findEmployee(id));
        return showEditForm(id, model);
    }

    @PostMapping("/employees/{id}/update")
    public String update(@PathVariable long id, @Valid @ModelAttribute("employee") Employee employee,
                         BindingResult errors, Model model, RedirectAttributes redirect) {
        if (!errors.hasFieldErrors("email") && employees.emailInUseByAnotherEmployee(employee.getEmail(), id)) {
            errors.rejectValue("email", "duplicate", DUPLICATE_EMAIL);
        }
        if (errors.hasErrors()) {
            return showEditForm(id, model);
        }

        employees.updateEmployee(id, employee);
        redirect.addFlashAttribute("successMessage", "Employee updated.");
        return REDIRECT_TO_EMPLOYEES;
    }

    @PostMapping("/employees/{id}/delete")
    public String delete(@PathVariable long id, RedirectAttributes redirect) {
        employees.deleteEmployee(id);
        redirect.addFlashAttribute("successMessage", "Employee deleted.");
        return REDIRECT_TO_EMPLOYEES;
    }

    private String showEmployeeList(Model model) {
        model.addAttribute("employees", employees.listEmployees());
        return "employees";
    }

    private String showEditForm(long id, Model model) {
        model.addAttribute("employeeId", id);
        return "edit-employee";
    }
}
