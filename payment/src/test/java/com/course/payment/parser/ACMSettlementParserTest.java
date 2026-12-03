package com.course.payment.parser;

import com.course.payment.domain.Settlement;
import com.course.payment.exception.InvalidSettlementException;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.Arguments;
import org.junit.jupiter.params.provider.MethodSource;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.List;
import java.util.stream.Stream;

import static org.junit.jupiter.api.Assertions.*;

class ACMSettlementParserTest {

    private final ACMSettlementParser parser = new ACMSettlementParser();

    @Test
    void willReturnSettlementList() {
        // Given
        Stream<String> settlementsData = Stream.of(
                "20250223#87,23#259863214863",
                "20260729#1458#987456632158",
                "20260120#563,6#1125976648854",
                "20260422#984265856,31#1566595559658"
        );
        // Then
        List<Settlement> settlements = parser.parse(settlementsData).toList();
        assertEquals(4, settlements.size());
        assertTrue(expected().containsAll(settlements));


    }

    @Test
    void willParerSettlementData() {
        // Given
        Stream<String> settlementsData = Stream.of("20260422#984265856,36#1566595559658");
        // Then
        Settlement settlement = parser.parse(settlementsData).toList().getFirst();
        assertEquals("2026-04-22", settlement.date().toString());
        assertEquals(new BigDecimal("984265856.36"), settlement.amount());
        assertEquals("1566595559658", settlement.reference());

    }

    @Test
    void willThrowInvalidSettlementDataWithWrongDate() {
        // Given
        Stream<String> settlementsData = Stream.of("2060422#984265856,36#1566595559658");
        // Then
        InvalidSettlementException exception = assertThrows(
                InvalidSettlementException.class,
                () -> parser.parse(settlementsData).toList()
        );
        assertEquals("Invalid settlement date, format should be yyyyMMdd", exception.getMessage());
    }

    @Test
    void willThrowInvalidSettlementDataWithWrongAmount() {
        // Given
        Stream<String> settlementsData = Stream.of("20260422#984265856,3695125541#1566595559658");
        // Then
        InvalidSettlementException exception = assertThrows(
                InvalidSettlementException.class,
                () -> parser.parse(settlementsData).toList()
        );
        assertEquals("Invalid settlement amount", exception.getMessage());
    }

    @Test
    void willThrowInvalidSettlementDataWithWrongDataLength() {
        // Given
        Stream<String> settlementsData = Stream.of("20260422#984265856,36#1566595559658#fsd");
        // Then
        InvalidSettlementException exception = assertThrows(
                InvalidSettlementException.class,
                () -> parser.parse(settlementsData).toList()
        );
        assertEquals("Invalid settlement data, required settlement pattern is date#amount#referenece", exception.getMessage());
    }

    @Test
    void willThrowInvalidSettlementDataWithNoReference() {
        // Given
        Stream<String> settlementsData = Stream.of("20260422#984265856,36");
        // Then
        InvalidSettlementException exception = assertThrows(
                InvalidSettlementException.class,
                () -> parser.parse(settlementsData).toList()
        );
        assertEquals("Invalid settlement data, required settlement pattern is date#amount#referenece", exception.getMessage());
    }

    private List<Settlement> expected() {
        return List.of(
                new Settlement("259863214863", LocalDate.parse("2025-02-23"), new BigDecimal("87.23")),
                new Settlement("987456632158", LocalDate.parse("2026-07-29"), new BigDecimal("1458.00")),
                new Settlement("1125976648854", LocalDate.parse("2026-01-20"), new BigDecimal("563.60")),
                new Settlement("1566595559658", LocalDate.parse("2026-04-22"), new BigDecimal("984265856.31"))
        );
    }
}