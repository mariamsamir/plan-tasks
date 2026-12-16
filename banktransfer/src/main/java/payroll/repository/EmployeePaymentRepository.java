package payroll.repository;

import java.util.stream.Stream;

public interface EmployeePaymentRepository {
    Stream<EmployeePaymentEntity> findAllPayments();
}
