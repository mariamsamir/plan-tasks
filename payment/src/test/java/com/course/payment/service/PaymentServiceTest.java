package com.course.payment.service;

import com.course.payment.db.SettlementEntity;
import com.course.payment.db.SettlementRepository;
import com.course.payment.db.SettlementRepositoryCollectionImp;
import com.course.payment.domain.Settlement;
import com.course.payment.exception.SettlementNotFoundException;
import com.course.payment.parser.SettlementParser;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

import static org.mockito.Mockito.when;


@ExtendWith(MockitoExtension.class)
class PaymentServiceTest {


    @Mock
    private SettlementParser settlementParser;

    private PaymentService service;

    private List<Settlement> settlements;

    private SettlementRepository repository;
    @BeforeEach
    void setUp() {

        repository = new SettlementRepositoryCollectionImp();
        service = new PaymentService(settlementParser, repository);
        settlements = new ArrayList<>(List.of(
                new Settlement("259863214863", LocalDate.parse("2025-02-23"), BigDecimal.valueOf(87.23)),
                new Settlement("987456632158", LocalDate.parse("2026-07-29"), BigDecimal.valueOf(1458.00))
                ));
    }

    @Test
    void saveInstructorSettlements() {
        // Given
        String settlementsData = """
                                    2025022387.23//259863214863
                                    202607291458//987456632158
                                 """;

        // When
        when(settlementParser.parse(settlementsData)).thenReturn(settlements.stream());

        // Then
        service.saveInstructorSettlements(settlementsData, "Client-123", "ABC");

        List<SettlementEntity> entities = repository.findAll();

        assertNotNull(entities);
        assertEquals(2, entities.size());
        assertEquals(settlements.getFirst().reference(), entities.getFirst().getReference());
        assertEquals(settlements.getFirst().date(), entities.getFirst().getDate());
        assertEquals(settlements.getFirst().amount(), entities.getFirst().getAmount());

    }

    @Test
    void findAll() {
        // Given
        createTestData().forEach(repository::save);
        // When
        List<Settlement>  result = service.findAll();
        // Then
        assertNotNull(result);
        assertEquals(2, result.size());
        settlements.forEach(settlement -> {
            assertTrue(result.contains(settlement));
        });
    }

    @Test
    void findByReference() {
        // Given
        createTestData().forEach(repository::save);
        // When
        Settlement result = service.findByReference("259863214863");
        // Then
        assertNotNull(result);
        assertEquals(settlements.getFirst().reference(), result.reference());
        assertEquals(settlements.getFirst().date(), result.date());
        assertEquals(settlements.getFirst().amount(), result.amount());
    }

    @Test
    void ThrowExceptionWhenFindByWrongReference() {
        // Given
        createTestData().forEach(repository::save);
        // Then
       assertThrows(SettlementNotFoundException.class, () -> service.findByReference("259863863"));
    }

    private List<SettlementEntity> createTestData() {
        return new ArrayList<>(List.of(
                new SettlementEntity("Client-123","ABC","259863214863", LocalDate.parse("2025-02-23"), BigDecimal.valueOf(87.23)),
                new SettlementEntity("Client-456", "ACM","987456632158", LocalDate.parse("2026-07-29"), BigDecimal.valueOf(1458.00))
        ));
    }
}