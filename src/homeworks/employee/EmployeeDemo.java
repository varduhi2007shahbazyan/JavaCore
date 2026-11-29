package homeworks.employee;

import homeworks.employee.exception.CompanyNotFoundException;
import homeworks.employee.exception.DuplicateEmployeeException;
import homeworks.employee.exception.EmployeeAlreadyFiredException;
import homeworks.employee.exception.EmployeeNotFoundException;
import homeworks.employee.exception.InvalidSalaryException;

import java.util.Scanner;

public class EmployeeDemo {

    private static final Scanner scanner = new Scanner(System.in);

    private static final CompanyStorage companyStorage = new CompanyStorage();
    private static final EmployeeStorage employeeStorage = new EmployeeStorage();

    public static void main(String[] args) {

        boolean running = true;

        while (running) {

            printMenu();

            int choice = readInt();

            try {

                switch (choice) {

                    case 0:
                        running = false;
                        System.out.println("Program terminated.");
                        break;

                    case 1:
                        addEmployee();
                        break;

                    case 2:
                        employeeStorage.printAllEmployees();
                        break;

                    case 3:
                        searchEmployee();
                        break;

                    case 4:
                        searchEmployeesByCompanyName();
                        break;

                    case 5:
                        addCompany();
                        break;

                    case 6:
                        companyStorage.printAllCompanies();
                        break;

                    case 7:
                        searchCompany();
                        break;

                    case 8:
                        printEmployeesByCompanyId();
                        break;

                    case 9:
                        changeEmployeeCompany();
                        break;

                    case 10:
                        printEmployeeCompany();
                        break;

                    case 11:
                        changeEmployeeStatus();
                        break;

                    case 12:
                        searchEmployeesByStatus();
                        break;

                    case 13:
                        searchEmployeesByDepartment();
                        break;

                    case 14:
                        changeEmployeeSalary();
                        break;

                    case 15:
                        printAvailableStatuses();
                        break;

                    case 16:
                        printAvailableDepartments();
                        break;

                    case 17:
                        countEmployeesByCompany();
                        break;

                    case 18:
                        calculateTotalSalaryByCompany();
                        break;

                    case 19:
                        findHighestSalaryEmployee();
                        break;

                    case 20:
                        deleteEmployee();
                        break;

                    case 21:
                        deleteCompany();
                        break;

                    default:
                        System.out.println("Invalid choice. Please try again.");
                }

            } catch (EmployeeNotFoundException |
                     CompanyNotFoundException |
                     DuplicateEmployeeException |
                     InvalidSalaryException |
                     EmployeeAlreadyFiredException e) {

                System.out.println("Error: " + e.getMessage());
            }
        }

        scanner.close();
    }

    private static void printMenu() {

        System.out.println("\n========== EMPLOYEE MANAGEMENT ==========");

        System.out.println("0  - EXIT");
        System.out.println("1  - ADD EMPLOYEE");
        System.out.println("2  - PRINT ALL EMPLOYEES");
        System.out.println("3  - SEARCH EMPLOYEE BY ID");
        System.out.println("4  - SEARCH EMPLOYEES BY COMPANY NAME");

        System.out.println("5  - ADD COMPANY");
        System.out.println("6  - PRINT ALL COMPANIES");
        System.out.println("7  - SEARCH COMPANY BY ID");
        System.out.println("8  - PRINT EMPLOYEES BY COMPANY ID");
        System.out.println("9  - CHANGE EMPLOYEE COMPANY");
        System.out.println("10 - PRINT EMPLOYEE COMPANY");

        System.out.println("11 - CHANGE EMPLOYEE STATUS");
        System.out.println("12 - SEARCH EMPLOYEES BY STATUS");
        System.out.println("13 - SEARCH EMPLOYEES BY DEPARTMENT");
        System.out.println("14 - CHANGE EMPLOYEE SALARY");
        System.out.println("15 - PRINT AVAILABLE STATUSES");
        System.out.println("16 - PRINT AVAILABLE DEPARTMENTS");

        System.out.println("17 - COUNT EMPLOYEES BY COMPANY");
        System.out.println("18 - CALCULATE TOTAL SALARY BY COMPANY");
        System.out.println("19 - FIND HIGHEST SALARY EMPLOYEE");
        System.out.println("20 - DELETE EMPLOYEE");
        System.out.println("21 - DELETE COMPANY");

        System.out.println("=========================================");
    }

    private static void addCompany() {

        System.out.print("Enter company ID: ");
        String id = scanner.nextLine();

        System.out.print("Enter company name: ");
        String name = scanner.nextLine();

        System.out.print("Enter industry: ");
        String industry = scanner.nextLine();

        System.out.print("Enter country: ");
        String country = scanner.nextLine();

        Company company = new Company(id, name, industry, country);

        companyStorage.addCompany(company);

        System.out.println("Company added successfully!");
    }

    private static void addEmployee()
            throws CompanyNotFoundException, DuplicateEmployeeException {

        System.out.print("Enter employee ID: ");
        String id = scanner.nextLine();

        System.out.print("Enter name: ");
        String name = scanner.nextLine();

        System.out.print("Enter surname: ");
        String surname = scanner.nextLine();

        double salary = readDouble("Enter salary: ");

        System.out.print("Enter position: ");
        String position = scanner.nextLine();

        System.out.print("Enter company ID (leave empty if none): ");
        String companyId = scanner.nextLine();

        Company company = null;

        if (!companyId.isEmpty()) {
            company = companyStorage.findCompanyById(companyId);
        }

        Department department = readDepartment();

        Employee employee = new Employee(
                name,
                surname,
                id,
                salary,
                company,
                position,
                department
        );

        employeeStorage.addEmployee(employee);

        System.out.println("Employee added successfully!");
    }

    private static void searchEmployee()
            throws EmployeeNotFoundException {

        System.out.print("Enter employee ID: ");
        String id = scanner.nextLine();

        Employee employee = employeeStorage.findEmployeeById(id);

        System.out.println(employee);
    }

    private static void searchEmployeesByCompanyName() {

        System.out.print("Enter company name: ");
        String name = scanner.nextLine();

        employeeStorage.printEmployeesByCompanyName(name);
    }

    private static void searchCompany()
            throws CompanyNotFoundException {

        System.out.print("Enter company ID: ");
        String id = scanner.nextLine();

        Company company = companyStorage.findCompanyById(id);

        System.out.println(company);
    }

    private static void printEmployeesByCompanyId()
            throws CompanyNotFoundException {

        System.out.print("Enter company ID: ");
        String id = scanner.nextLine();

        companyStorage.findCompanyById(id);

        employeeStorage.printEmployeesByCompanyId(id);
    }

    private static void changeEmployeeCompany()
            throws EmployeeNotFoundException, CompanyNotFoundException {

        System.out.print("Enter employee ID: ");
        String employeeId = scanner.nextLine();

        employeeStorage.findEmployeeById(employeeId);

        System.out.print("Enter new company ID: ");
        String companyId = scanner.nextLine();

        Company newCompany = companyStorage.findCompanyById(companyId);

        employeeStorage.changeEmployeeCompany(employeeId, newCompany);

        System.out.println("Employee company changed successfully!");
    }

    private static void printEmployeeCompany()
            throws EmployeeNotFoundException {

        System.out.print("Enter employee ID: ");
        String id = scanner.nextLine();

        employeeStorage.printEmployeeCompany(id);
    }

    private static void changeEmployeeStatus()
            throws EmployeeNotFoundException {

        try {

            System.out.print("Enter employee ID: ");
            String id = scanner.nextLine();

            Employee employee = employeeStorage.findEmployeeById(id);

            System.out.println("Current status: " + employee.getStatus());

            EmployeeStatus newStatus = readStatus();

            employeeStorage.changeEmployeeStatus(id, newStatus);

            System.out.println("Employee status successfully updated.");

        } finally {

            System.out.println("Operation finished.");
        }
    }

    private static void searchEmployeesByStatus() {

        EmployeeStatus status = readStatus();

        System.out.println("Employees with status " + status + ":");

        employeeStorage.printEmployeesByStatus(status);
    }

    private static void searchEmployeesByDepartment() {

        Department department = readDepartment();

        System.out.println("Employees in " + department + ":");

        employeeStorage.printEmployeesByDepartment(department);
    }

    private static void changeEmployeeSalary()
            throws EmployeeNotFoundException {

        System.out.print("Enter employee ID: ");
        String id = scanner.nextLine();

        Employee employee = employeeStorage.findEmployeeById(id);

        System.out.println("Current salary: " + employee.getSalary());

        double newSalary = readDouble("Enter new salary: ");

        employee.setSalary(newSalary);

        System.out.println("Salary successfully updated.");
    }

    private static void printAvailableStatuses() {

        System.out.println("Available statuses:");

        for (EmployeeStatus status : EmployeeStatus.values()) {
            System.out.println(status);
        }
    }

    private static void printAvailableDepartments() {

        System.out.println("Available departments:");

        for (Department department : Department.values()) {

            System.out.println(
                    department + " - " + department.getDescription()
            );
        }
    }

    private static void countEmployeesByCompany()
            throws CompanyNotFoundException {

        System.out.print("Enter company ID: ");
        String id = scanner.nextLine();

        companyStorage.findCompanyById(id);

        int count = employeeStorage.countEmployeesByCompany(id);

        System.out.println("Number of employees: " + count);
    }

    private static void calculateTotalSalaryByCompany()
            throws CompanyNotFoundException {

        System.out.print("Enter company ID: ");
        String id = scanner.nextLine();

        companyStorage.findCompanyById(id);

        double total = employeeStorage.calculateTotalSalaryByCompany(id);

        System.out.println("Total salary: " + total);
    }

    private static void findHighestSalaryEmployee() {

        Employee employee = employeeStorage.findHighestSalaryEmployee();

        if (employee == null) {

            System.out.println("No employees found.");

        } else {

            System.out.println("Employee with highest salary:");
            System.out.println(employee);
        }
    }

    private static void deleteEmployee()
            throws EmployeeNotFoundException {

        System.out.print("Enter employee ID: ");
        String id = scanner.nextLine();

        employeeStorage.deleteEmployee(id);

        System.out.println("Employee deleted successfully!");
    }

    private static void deleteCompany()
            throws CompanyNotFoundException {

        System.out.print("Enter company ID: ");
        String id = scanner.nextLine();

        companyStorage.findCompanyById(id);

        if (employeeStorage.hasEmployeesInCompany(id)) {

            System.out.println("Cannot delete company. It has employees.");
            return;
        }

        companyStorage.deleteCompany(id);

        System.out.println("Company deleted successfully!");
    }

    private static EmployeeStatus readStatus() {

        while (true) {

            System.out.print("Enter status: ");

            String value = scanner.nextLine().toUpperCase();

            try {

                return EmployeeStatus.valueOf(value);

            } catch (IllegalArgumentException e) {

                System.out.println("Invalid status. Please try again.");

                printAvailableStatuses();
            }
        }
    }

    private static Department readDepartment() {

        while (true) {

            System.out.print("Enter department: ");

            String value = scanner.nextLine().toUpperCase();

            try {

                return Department.valueOf(value);

            } catch (IllegalArgumentException e) {

                System.out.println("Invalid department. Please try again.");

                printAvailableDepartments();
            }
        }
    }

    private static int readInt() {

        while (true) {

            System.out.print("Enter your choice: ");

            try {

                return Integer.parseInt(scanner.nextLine());

            } catch (NumberFormatException e) {

                System.out.println("Invalid input! Please enter a number.");
            }
        }
    }

    private static double readDouble(String message) {

        while (true) {

            System.out.print(message);

            try {

                return Double.parseDouble(scanner.nextLine());

            } catch (NumberFormatException e) {

                System.out.println("Invalid number! Please try again.");
            }
        }
    }
}