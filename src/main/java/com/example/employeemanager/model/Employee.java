package com.example.employeemanager.model;

import java.math.BigDecimal;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import jakarta.validation.constraints.Digits;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Pattern;
import jakarta.validation.constraints.Positive;
import jakarta.validation.constraints.Size;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Entity
@Table(name = "employees")
@Getter
@Setter
@NoArgsConstructor
public class Employee {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @NotBlank(message = "Enter a full name.")
    @Size(max = 255, message = "Use 255 characters or fewer.")
    @Column(nullable = false)
    private String fullName;

    @NotBlank(message = "Enter an email address.")
    @Email(message = "Enter a valid email address.")
    @Size(max = 254, message = "Use 254 characters or fewer.")
    @Column(nullable = false, unique = true, length = 254)
    private String email;

    @NotBlank(message = "Enter a phone number.")
    @Pattern(regexp = "[0-9]{10}", message = "Enter a 10-digit phone number.")
    @Column(nullable = false, length = 10)
    private String phone;

    @NotBlank(message = "Enter a department.")
    @Size(max = 255, message = "Use 255 characters or fewer.")
    @Column(nullable = false)
    private String department;

    @NotNull(message = "Enter a salary.")
    @Positive(message = "Salary must be greater than zero.")
    @Digits(integer = 12, fraction = 2, message = "Use up to 12 digits and two decimal places.")
    @Column(nullable = false, precision = 14, scale = 2)
    private BigDecimal salary;
}
