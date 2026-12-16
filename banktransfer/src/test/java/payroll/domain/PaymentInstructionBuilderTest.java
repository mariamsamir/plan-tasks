package payroll.domain;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.time.OffsetDateTime;
import java.time.ZoneOffset;
import java.util.List;

import org.junit.jupiter.api.Test;

import payroll.exception.InvalidTransferDataException;

public class PaymentInstructionBuilderTest {

    @Test
    void testBuilderExceptionWithInvalidReference() {
        // When
        InvalidTransferDataException thrown = assertThrows(InvalidTransferDataException.class, () -> {
            PaymentInstruction.builder()
                    .transferInfo("",
                            OffsetDateTime.of(LocalDateTime.parse("2026-12-01T22:33:27"), ZoneOffset.of("+02")),
                            new BigDecimal("500.00"), "USD");
        });
        // Then
        assertEquals("Reference cannot be null or empty", thrown.getMessage());
    }

    @Test
    void testBuilderExceptionWithNullReference() {
        // When
        InvalidTransferDataException thrown = assertThrows(InvalidTransferDataException.class, () -> {
            PaymentInstruction.builder()
                    .transferInfo(null,
                            OffsetDateTime.of(LocalDateTime.parse("2026-12-01T22:33:27"), ZoneOffset.of("+02")),
                            new BigDecimal("500.00"), "USD");
        });
        // Then
        assertEquals("Reference cannot be null or empty", thrown.getMessage());
    }

    @Test
    void testBuilderExceptionWithInvalidCurrency() {
        // When
        InvalidTransferDataException thrown = assertThrows(InvalidTransferDataException.class, () -> {
            PaymentInstruction.builder()
                    .transferInfo("ref123",
                            OffsetDateTime.of(LocalDateTime.parse("2026-12-01T22:33:27"), ZoneOffset.of("+02")),
                            new BigDecimal("500.00"), " ");
        });
        // Then
        assertEquals("Currency cannot be null or empty", thrown.getMessage());
    }

    @Test
    void testBuilderExceptionWithNullCurrency() {
        // When
        InvalidTransferDataException thrown = assertThrows(InvalidTransferDataException.class, () -> {
            PaymentInstruction.builder()
                    .transferInfo("ref123",
                            OffsetDateTime.of(LocalDateTime.parse("2026-12-01T22:33:27"), ZoneOffset.of("+02")),
                            new BigDecimal("500.00"), null);
        });
        // Then
        assertEquals("Currency cannot be null or empty", thrown.getMessage());
    }

    @Test
    void testBuilderExceptionWithInvalidDate() {
        // When
        InvalidTransferDataException thrown = assertThrows(InvalidTransferDataException.class, () -> {
            PaymentInstruction.builder()
                    .transferInfo("ref123",
                            null,
                            new BigDecimal("500.00"), "USD");
        });
        // Then
        assertEquals("Date cannot be null", thrown.getMessage());
    }

    @Test
    void testBuilderExceptionWithInvalidAmountScale() {
        // When
        InvalidTransferDataException thrown = assertThrows(InvalidTransferDataException.class, () -> {
            PaymentInstruction.builder()
                    .transferInfo("ref123",
                            OffsetDateTime.of(LocalDateTime.parse("2026-12-01T22:33:27"), ZoneOffset.of("+02")),
                            new BigDecimal("500.96163"), "USD");
        });
        // Then
        assertEquals("Amount cannot be null or zero or negative or have more than 2 decimal places",
                thrown.getMessage());
    }

    @Test
    void testBuilderExceptionWithNegativeAmount() {
        // When
        InvalidTransferDataException thrown = assertThrows(InvalidTransferDataException.class, () -> {
            PaymentInstruction.builder()
                    .transferInfo("ref123",
                            OffsetDateTime.of(LocalDateTime.parse("2026-12-01T22:33:27"), ZoneOffset.of("+02")),
                            new BigDecimal("-500.96"), "USD");
        });
        // Then
        assertEquals("Amount cannot be null or zero or negative or have more than 2 decimal places",
                thrown.getMessage());
    }

    @Test
    void testBuilderExceptionWithZeroAmount() {
        // When
        InvalidTransferDataException thrown = assertThrows(InvalidTransferDataException.class, () -> {
            PaymentInstruction.builder()
                    .transferInfo("ref123",
                            OffsetDateTime.of(LocalDateTime.parse("2026-12-01T22:33:27"), ZoneOffset.of("+02")),
                            new BigDecimal("0.00"), "USD");
        });
        // Then
        assertEquals("Amount cannot be null or zero or negative or have more than 2 decimal places",
                thrown.getMessage());
    }

    @Test
    void testBuilderExceptionWithNullAmount() {
        // When
        InvalidTransferDataException thrown = assertThrows(InvalidTransferDataException.class, () -> {
            PaymentInstruction.builder()
                    .transferInfo("ref123",
                            OffsetDateTime.of(LocalDateTime.parse("2026-12-01T22:33:27"), ZoneOffset.of("+02")),
                            null, "USD");
        });
        // Then
        assertEquals("Amount cannot be null or zero or negative or have more than 2 decimal places",
                thrown.getMessage());
    }



    @Test
    void testBuilderCreatesPaymentInstruction() {
        // Given
        var instruction = PaymentInstruction.builder()
                .chargeDetails("Bank Transfer")
                .notes(List.of("Note 1", "Note 2"))
                .paymentType("Salary")
                .transferInfo("REF123457",
                        OffsetDateTime.of(LocalDateTime.parse("2026-12-01T22:33:27"), ZoneOffset.of("+02")),
                        new BigDecimal("500.00"), "USD")
                .build();
        // Then
        assertEquals(instruction.getChargeDetails(), "Bank Transfer");
        assertEquals(instruction.getNotes(), List.of("Note 1", "Note 2"));
        assertEquals(instruction.getPaymentType(), "Salary");
        assertEquals(instruction.getTransferInfo().getReference(), "REF123457");
        assertEquals(instruction.getTransferInfo().getDate(), "2026-12-01 22:33:27+02");
        assertEquals(instruction.getTransferInfo().getAmount(), new BigDecimal("500.00"));
        assertEquals(instruction.getTransferInfo().getCurrency(), "USD");
    }


    @Test
    void testBuilderWithDefaultPaymentType() {
        // Given
        var instruction = PaymentInstruction.builder()
                .paymentType("99")
                .build();
        // Then
        assertEquals(instruction.getPaymentType(), null);
    }

     @Test
    void testBuilderWithDefaultChargeDetails() {
        // Given
        var instruction = PaymentInstruction.builder()
                .chargeDetails("SHA")
                .build();
        // Then
        assertEquals(instruction.getChargeDetails(), null);
    }
}
