package utils.classes;

import utils.enums.Department;

public record EmployeeData(String name, String email, Department department, int salary) {
}
