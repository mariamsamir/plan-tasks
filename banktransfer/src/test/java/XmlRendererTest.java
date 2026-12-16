import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.time.OffsetDateTime;
import java.time.ZoneOffset;
import java.util.ArrayList;
import java.util.List;

import org.junit.jupiter.api.Test;

import payroll.domain.PaymentInstruction;
import payroll.exception.InvalidTransferDataException;
import payroll.exception.XMLRenderException;

public class XmlRendererTest {

    @Test
    void testRender() {
        // Given
        var instruction = PaymentInstruction.builder()
                .chargeDetails("Bank Transfer")
                .notes(List.of("Payment for February", "Bonus for January"))
                .paymentType("Salary")
                .transferInfo("REF123457",
                        OffsetDateTime.of(LocalDateTime.parse("2026-12-01T22:33:27"), ZoneOffset.of("+02")),
                        new BigDecimal("500.00"), "USD")
                .build();
        // When
        var renderedXml = payroll.renderer.XmlRenderer.render(instruction);
        // Then
        var expectedXml = readFile("/full-data.xml");
        assertTrue(renderedXml.isPresent());
        assertEquals(renderedXml.get().trim(), expectedXml.trim());
    }

    @Test
    void testRenderWith99PaymentType() {
        // Given
        var instruction = PaymentInstruction.builder()
                .chargeDetails("Bank Transfer")
                .notes(List.of("Payment for February", "Bonus for January"))
                .paymentType("99")
                .transferInfo("REF123457",
                        OffsetDateTime.of(LocalDateTime.parse("2026-12-01T22:33:27"), ZoneOffset.of("+02")),
                        new BigDecimal("500.00"), "USD")
                .build();
        // When
        var renderedXml = payroll.renderer.XmlRenderer.render(instruction);
        // Then
        var expectedXml = readFile("/no-payment.xml");
        assertTrue(renderedXml.isPresent());
        assertEquals(renderedXml.get().trim(), expectedXml.trim());
    }

    @Test
    void testRenderWithSHAChargeDetails() {
        // Given
        var instruction = PaymentInstruction.builder()
                .chargeDetails("SHA")
                .notes(List.of("Payment for February", "Bonus for January"))
                .paymentType("Salary")
                .transferInfo("REF123457",
                        OffsetDateTime.of(LocalDateTime.parse("2026-12-01T22:33:27"), ZoneOffset.of("+02")),
                        new BigDecimal("500.00"), "USD")
                .build();
        // When
        var renderedXml = payroll.renderer.XmlRenderer.render(instruction);
        // Then
        var expectedXml = readFile("/no-charge-details.xml");
        assertTrue(renderedXml.isPresent());
        assertEquals(renderedXml.get().trim(), expectedXml.trim());
    }

    @Test
    void testRenderWithEmptyNotes() {
        // Given
        var instruction = PaymentInstruction.builder()
                .chargeDetails("Bank Transfer")
                .notes(new ArrayList<>())
                .paymentType("Salary")
                .transferInfo("REF123457",
                        OffsetDateTime.of(LocalDateTime.parse("2026-12-01T22:33:27"), ZoneOffset.of("+02")),
                        new BigDecimal("500.00"), "USD")
                .build();
        // When
        var renderedXml = payroll.renderer.XmlRenderer.render(instruction);
        // Then
        var expectedXml = readFile("/no-notes.xml");
        assertTrue(renderedXml.isPresent());
        assertEquals(renderedXml.get().trim(), expectedXml.trim());
    }

    @Test
    void testRenderWithNullNotes() {
        // Given
        var instruction = PaymentInstruction.builder()
                .chargeDetails("Bank Transfer")
                .notes(null)
                .paymentType("Salary")
                .transferInfo("REF123457",
                        OffsetDateTime.of(LocalDateTime.parse("2026-12-01T22:33:27"), ZoneOffset.of("+02")),
                        new BigDecimal("500.00"), "USD")
                .build();
        // When
        var renderedXml = payroll.renderer.XmlRenderer.render(instruction);
        // Then
        var expectedXml = readFile("/no-notes.xml");
        assertTrue(renderedXml.isPresent());
        assertEquals(renderedXml.get().trim(), expectedXml.trim());
    }
    @Test
    void testRenderWithNullObject() {        
        // When
        XMLRenderException thrown = assertThrows(XMLRenderException.class, () -> {
            payroll.renderer.XmlRenderer.render(null);
        });
        // Then
        assertEquals("Error rendering XML", thrown.getMessage());
    }

    private String readFile(String filePath) {
        try (var inputStream = getClass().getResourceAsStream(filePath)) {
            if (inputStream == null) {
                throw new IllegalArgumentException("File not found: " + filePath);
            }
            return new String(inputStream.readAllBytes());
        } catch (Exception e) {
            throw new RuntimeException("Failed to read file: " + filePath, e);
        }
    }
}
