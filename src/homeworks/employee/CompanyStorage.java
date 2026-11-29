package homeworks.employee;

import homeworks.employee.exception.CompanyNotFoundException;

public class CompanyStorage {

    private Company[] companies;
    private int size;

    public CompanyStorage() {
        companies = new Company[100];
        size = 0;
    }

    public void addCompany(Company company) {
        companies[size++] = company;
    }

    public void printAllCompanies() {

        if (size == 0) {
            System.out.println("No companies found.");
            return;
        }

        for (int i = 0; i < size; i++) {
            System.out.println(companies[i]);
        }
    }

    public Company findCompanyById(String id)
            throws CompanyNotFoundException {

        for (int i = 0; i < size; i++) {

            if (companies[i].getCompanyId() != null &&
                    companies[i].getCompanyId().equals(id)) {

                return companies[i];
            }
        }

        throw new CompanyNotFoundException(
                "Company with ID " + id + " not found."
        );
    }

    public Company findCompanyByName(String name)
            throws CompanyNotFoundException {

        for (int i = 0; i < size; i++) {

            if (companies[i].getName() != null &&
                    companies[i].getName().equalsIgnoreCase(name)) {

                return companies[i];
            }
        }

        throw new CompanyNotFoundException(
                "Company with name " + name + " not found."
        );
    }

    public void deleteCompany(String id)
            throws CompanyNotFoundException {

        for (int i = 0; i < size; i++) {

            if (companies[i].getCompanyId() != null &&
                    companies[i].getCompanyId().equals(id)) {

                for (int j = i; j < size - 1; j++) {
                    companies[j] = companies[j + 1];
                }

                companies[--size] = null;
                return;
            }
        }

        throw new CompanyNotFoundException(
                "Company with ID " + id + " not found."
        );
    }
}