package payroll.repository;

import java.util.stream.Stream;
import java.math.BigDecimal;
import java.util.UUID;
import java.util.List;

public class EmployeePaymentRepositoryCollectionImpl implements EmployeePaymentRepository {

    private Stream<EmployeePaymentEntity> employeePayments;

    public EmployeePaymentRepositoryCollectionImpl() {
        this.employeePayments = Stream.of(
                new EmployeePaymentEntity() {
                    {
                        setId(UUID.randomUUID());
                        setNotes(List.of("Payment for January", "Bonus included"));
                        setPaymentType("Salary");
                        setChargeDetails("Bank Transfer");
                        setAmount(new BigDecimal("5000.00"));
                        setReference("REF123456");
                        setEmployeeId(UUID.randomUUID());
                    }
                },
                new EmployeePaymentEntity() {
                    {
                        setId(UUID.randomUUID());
                        setNotes(List.of("Payment for February"));
                        setPaymentType("Salary");
                        setChargeDetails("Bank Transfer");
                        setAmount(new BigDecimal("5200.00"));
                        setReference("REF123457");
                        setEmployeeId(UUID.randomUUID());
                    }
                },
                new EmployeePaymentEntity() {
                    {
                        setId(UUID.randomUUID());
                        setNotes(List.of("Payment for March"));
                        setPaymentType("Salary");
                        setChargeDetails("SHA");
                        setAmount(new BigDecimal("5000.00"));
                        setReference("REF123459");
                        setEmployeeId(UUID.randomUUID());
                    }
                },
                new EmployeePaymentEntity() {
                    {
                        setId(UUID.randomUUID());
                        setPaymentType("Salary");
                        setChargeDetails("Bank Transfer");
                        setAmount(new BigDecimal("5000.00"));
                        setReference("REF123458");
                        setEmployeeId(UUID.randomUUID());
                    }
                },
                new EmployeePaymentEntity() {
                    {
                        setId(UUID.randomUUID());
                        setNotes(List.of("Payment for April"));
                        setPaymentType("99");
                        setChargeDetails("Bank Transfer");
                        setAmount(new BigDecimal("5000.00"));
                        setReference("REF123467");
                        setEmployeeId(UUID.randomUUID());
                    }
                });
    }

    @Override
    public Stream<EmployeePaymentEntity> findAllPayments() {
        return this.employeePayments;
    }
}
