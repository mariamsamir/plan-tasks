package payroll.repository;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.math.BigDecimal;

import org.junit.jupiter.api.Test;

class EmployeePaymentRepositoryFileImplTest {

    @Test
    void loadsPaymentsFromJsonResourceAsReusableEntityStreams() {
        EmployeePaymentRepositoryFileImpl repository = new EmployeePaymentRepositoryFileImpl();

        EmployeePaymentEntity firstPayment = repository.findAllPayments().findFirst().orElseThrow();

        assertEquals(100_000, repository.findAllPayments().count());
        assertEquals(100_000, repository.findAllPayments().count());
        assertEquals(new BigDecimal("5000.00"), firstPayment.getAmount());
        assertEquals("REF123456", firstPayment.getReference());
    }
}
