package com.course.payment.parser;

import com.course.payment.domain.Settlement;
import com.course.payment.exception.InvalidSettlementException;
import org.junit.jupiter.api.Test;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.List;
import java.util.stream.Stream;

import static org.junit.jupiter.api.Assertions.*;

class ABCSettlementParserTest {

    private final ABCSettlementParser parser = new ABCSettlementParser();

    @Test
    void willReturnSettlementList() {
        // Given
        Stream<String> settlementsData = Stream.of(
                "2025022387,23//259863214863",
                "202607291458//987456632158",
                "20260120563,6//1125976648854",
                "20260422984265856,31//1566595559658"
        );
        // Then
        List<Settlement> settlements = parser.parse(settlementsData).toList();
        assertEquals(4, settlements.size());
        assertTrue(expected().containsAll(settlements));

    }

    @Test
    void willParerSettlementData() {
        // Given
        Stream<String> settlementsData = Stream.of("20260422984265856,37//1566595559658");
        // Then
        Settlement settlement = parser.parse(settlementsData).toList().getFirst();

        assertEquals("2026-04-22", settlement.date().toString());
        assertEquals(BigDecimal.valueOf(984265856.37), settlement.amount());
        assertEquals("1566595559658", settlement.reference());

    }

    @Test
    void willThrowInvalidSettlementDataWithWrongDate() {
        // Given
        Stream<String> settlementsData = Stream.of("2060422984265856,3695125541//1566595559658");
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
        Stream<String> settlementsData = Stream.of("20260422984265dd,3695125541//1566595559658");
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
        Stream<String> settlementsData = Stream.of("2060422984265dd,3695125541//1566595559658//efwefwef");
        // Then
        InvalidSettlementException exception = assertThrows(
                InvalidSettlementException.class,
                () -> parser.parse(settlementsData).toList()
        );
        assertEquals("Invalid settlement data, required settlement pattern is dateamount//reference", exception.getMessage());
    }

    @Test
    void willThrowInvalidSettlementDataWithNoReference() {
        // Given
        Stream<String> settlementsData = Stream.of("2060422984265,3695125541");
        // Then
        InvalidSettlementException exception = assertThrows(
                InvalidSettlementException.class,
                () -> parser.parse(settlementsData).toList()
        );
        assertEquals("Invalid settlement data, required settlement pattern is dateamount//reference", exception.getMessage());
    }

    private List<Settlement> expected() {
        return List.of(
                new Settlement("259863214863", LocalDate.parse("2025-02-23"), BigDecimal.valueOf(87.23)),
                new Settlement("987456632158", LocalDate.parse("2026-07-29"), BigDecimal.valueOf(1458.00)),
                new Settlement("1125976648854", LocalDate.parse("2026-01-20"), BigDecimal.valueOf(563.60)),
                new Settlement("1566595559658", LocalDate.parse("2026-04-22"), BigDecimal.valueOf(984265856.31))
        );
    }
}