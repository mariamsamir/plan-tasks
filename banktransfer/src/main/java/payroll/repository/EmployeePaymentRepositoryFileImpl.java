package payroll.repository;

import java.util.List;
import java.util.stream.Stream;

public class EmployeePaymentRepositoryFileImpl implements EmployeePaymentRepository {

    private final List<EmployeePaymentEntity> employeePayments;

    public EmployeePaymentRepositoryFileImpl() {
        this.employeePayments = EmployeePaymentJsonReader.readPayments();
    }

    @Override
    public Stream<EmployeePaymentEntity> findAllPayments() {
        return employeePayments.stream();
    }

   
    
}
