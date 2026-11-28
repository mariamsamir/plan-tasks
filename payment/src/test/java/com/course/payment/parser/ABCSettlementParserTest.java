package com.course.payment.parser;

import com.course.payment.domain.Settlement;
import com.course.payment.exception.InvalidSettlementException;
import org.junit.jupiter.api.Test;

import java.math.BigDecimal;
import java.util.List;
import static org.junit.jupiter.api.Assertions.*;

class ABCSettlementParserTest {

    private final ABCSettlementParser parser = new ABCSettlementParser();
    @Test
    void willReturnSettlementList() {
        // Given
        String settlementsData = """
                                    2025022387,23//259863214863
                                    202607291458//987456632158
                                    20260120563,63982//1125976648854
                                    20260422984265856,3695125541//1566595559658
                                 """;
        // Then
        List<Settlement> settlements = parser.parse(settlementsData).toList();

        assertEquals(4, settlements.size());
        assertTrue(settlements.stream().anyMatch(s -> s.reference().equals("259863214863")));

    }

    @Test
    void willParerSettlementData() {
        // Given
        String settlementsData = """
                                    20260422984265856,3695125541//1566595559658
                                 """;
        // Then
        Settlement settlement = parser.parse(settlementsData).toList().getFirst();
        assertEquals("2026-04-22",settlement.date().toString());
        assertEquals(BigDecimal.valueOf(984265856.37), settlement.amount());
        assertEquals("1566595559658",settlement.reference());

    }

    @Test
    void willThrowInvalidSettlementDataWithWrongData() {
        // Given
        String settlementsData = """
                                    2060422984265856,3695125541//1566595559658
                                 """;
        // Then
        InvalidSettlementException exception = assertThrows(
                InvalidSettlementException.class,
                () -> parser.parse(settlementsData).toList()
        );
        assertEquals("Invalid settlement data", exception.getMessage());
    }

    @Test
    void willThrowInvalidSettlementDataWithWrongAmount() {
        // Given
        String settlementsData = """
                                    2060422984265dd,3695125541//1566595559658
                                 """;
        // Then
        InvalidSettlementException exception = assertThrows(
                InvalidSettlementException.class,
                () -> parser.parse(settlementsData).toList()
        );
        assertEquals("Invalid settlement data", exception.getMessage());
    }

    @Test
    void willThrowInvalidSettlementDataWithWrongDataLength() {
        // Given
        String settlementsData = """
                                    2060422984265dd,3695125541//1566595559658//efwefwef
                                 """;
        // Then
        InvalidSettlementException exception = assertThrows(
                InvalidSettlementException.class,
                () -> parser.parse(settlementsData).toList()
        );
        assertEquals("Invalid settlement data", exception.getMessage());
    }

    @Test
    void willThrowInvalidSettlementDataWithNoReference() {
        // Given
        String settlementsData = """
                                    2060422984265,3695125541
                                 """;
        // Then
        InvalidSettlementException exception = assertThrows(
                InvalidSettlementException.class,
                () -> parser.parse(settlementsData).toList()
        );
        assertEquals("Invalid settlement data", exception.getMessage());
    }
}