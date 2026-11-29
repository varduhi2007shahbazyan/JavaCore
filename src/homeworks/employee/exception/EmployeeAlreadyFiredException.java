package homeworks.employee.exception;

public class EmployeeAlreadyFiredException extends RuntimeException {

    public EmployeeAlreadyFiredException(String message) {
        super(message);
    }
}