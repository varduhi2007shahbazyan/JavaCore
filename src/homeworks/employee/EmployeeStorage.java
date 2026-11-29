package homeworks.employee;

import homeworks.employee.exception.DuplicateEmployeeException;
import homeworks.employee.exception.EmployeeNotFoundException;

public class EmployeeStorage {

    private Employee[] employees;
    private int size;

    public EmployeeStorage() {
        employees = new Employee[100];
        size = 0;
    }

    public void addEmployee(Employee employee)
            throws DuplicateEmployeeException {

        for (int i = 0; i < size; i++) {

            if (employees[i].getEmployeeID() != null &&
                    employees[i].getEmployeeID().equals(employee.getEmployeeID())) {

                throw new DuplicateEmployeeException(
                        "Employee with ID " +
                                employee.getEmployeeID() +
                                " already exists."
                );
            }
        }

        employees[size++] = employee;
    }

    public void printAllEmployees() {

        if (size == 0) {
            System.out.println("No employees found.");
            return;
        }

        for (int i = 0; i < size; i++) {
            System.out.println(employees[i]);
        }
    }

    public Employee findEmployeeById(String id)
            throws EmployeeNotFoundException {

        for (int i = 0; i < size; i++) {

            if (employees[i].getEmployeeID() != null &&
                    employees[i].getEmployeeID().equals(id)) {

                return employees[i];
            }
        }

        throw new EmployeeNotFoundException(
                "Employee with ID " + id + " not found."
        );
    }

    public void printEmployeesByCompanyName(String companyName) {

        boolean found = false;

        for (int i = 0; i < size; i++) {

            Company company = employees[i].getCompany();

            if (company != null &&
                    company.getName() != null &&
                    company.getName().equalsIgnoreCase(companyName)) {

                System.out.println(employees[i]);
                found = true;
            }
        }

        if (!found) {
            System.out.println(
                    "No employees found for company " + companyName + "."
            );
        }
    }

    public void printEmployeesByCompanyId(String companyId) {

        boolean found = false;

        for (int i = 0; i < size; i++) {

            Company company = employees[i].getCompany();

            if (company != null &&
                    company.getCompanyId() != null &&
                    company.getCompanyId().equals(companyId)) {

                System.out.println(employees[i]);
                found = true;
            }
        }

        if (!found) {
            System.out.println(
                    "No employees found for company ID " + companyId + "."
            );
        }
    }

    public void changeEmployeeCompany(String employeeId, Company newCompany)
            throws EmployeeNotFoundException {

        Employee employee = findEmployeeById(employeeId);

        employee.setCompany(newCompany);
    }

    public void printEmployeeCompany(String employeeId)
            throws EmployeeNotFoundException {

        Employee employee = findEmployeeById(employeeId);

        if (employee.getCompany() == null) {

            System.out.println(
                    "Employee does not belong to any company."
            );

        } else {

            System.out.println(employee.getCompany());
        }
    }

    public int countEmployeesByCompany(String companyId) {

        int count = 0;

        for (int i = 0; i < size; i++) {

            Company company = employees[i].getCompany();

            if (company != null &&
                    company.getCompanyId() != null &&
                    company.getCompanyId().equals(companyId)) {

                count++;
            }
        }

        return count;
    }

    public double calculateTotalSalaryByCompany(String companyId) {

        double total = 0;

        for (int i = 0; i < size; i++) {

            Company company = employees[i].getCompany();

            if (company != null &&
                    company.getCompanyId() != null &&
                    company.getCompanyId().equals(companyId)) {

                total += employees[i].getSalary();
            }
        }

        return total;
    }

    public Employee findHighestSalaryEmployee() {

        if (size == 0) {
            return null;
        }

        Employee highest = employees[0];

        for (int i = 1; i < size; i++) {

            if (employees[i].getSalary() > highest.getSalary()) {
                highest = employees[i];
            }
        }

        return highest;
    }

    public void deleteEmployee(String id)
            throws EmployeeNotFoundException {

        for (int i = 0; i < size; i++) {

            if (employees[i].getEmployeeID() != null &&
                    employees[i].getEmployeeID().equals(id)) {

                for (int j = i; j < size - 1; j++) {
                    employees[j] = employees[j + 1];
                }

                employees[--size] = null;
                return;
            }
        }

        throw new EmployeeNotFoundException(
                "Employee with ID " + id + " not found."
        );
    }

    public boolean hasEmployeesInCompany(String companyId) {

        return countEmployeesByCompany(companyId) > 0;
    }

    public void changeEmployeeStatus(String employeeId,
                                     EmployeeStatus newStatus)
            throws EmployeeNotFoundException {

        Employee employee = findEmployeeById(employeeId);

        employee.setStatus(newStatus);
    }

    public void printEmployeesByStatus(EmployeeStatus status) {

        boolean found = false;

        for (int i = 0; i < size; i++) {

            if (employees[i].getStatus() == status) {

                System.out.println(
                        employees[i].getEmployeeID() + " - " +
                                employees[i].getName() + " " +
                                employees[i].getSurname()
                );

                found = true;
            }
        }

        if (!found) {
            System.out.println(
                    "No employees found with status " + status + "."
            );
        }
    }

    public void printEmployeesByDepartment(Department department) {

        boolean found = false;

        for (int i = 0; i < size; i++) {

            if (employees[i].getDepartment() == department) {

                System.out.println(
                        employees[i].getEmployeeID() + " - " +
                                employees[i].getName() + " " +
                                employees[i].getSurname()
                );

                found = true;
            }
        }

        if (!found) {
            System.out.println(
                    "No employees found in department " + department + "."
            );
        }
    }
}