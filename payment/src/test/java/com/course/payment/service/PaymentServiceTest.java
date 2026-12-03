package com.course.payment.service;

import com.course.payment.db.SettlementEntity;
import com.course.payment.db.SettlementRepository;
import com.course.payment.db.SettlementRepositoryCollectionImp;
import com.course.payment.domain.Settlement;
import com.course.payment.exception.InvalidProviderException;
import com.course.payment.parser.Provider;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.Arguments;
import org.junit.jupiter.params.provider.MethodSource;
import org.mockito.junit.jupiter.MockitoExtension;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.List;
import java.util.stream.Stream;

import static org.junit.jupiter.api.Assertions.*;


@ExtendWith(MockitoExtension.class)
class PaymentServiceTest {


    private List<Settlement> settlements;

    private SettlementRepository repository;

    @BeforeEach
    void setUp() {

        repository = new SettlementRepositoryCollectionImp();

        settlements = List.of(
                new Settlement("259863214863", LocalDate.parse("2025-02-23"), BigDecimal.valueOf(87.23)),
                new Settlement("987456632158", LocalDate.parse("2026-07-29"), BigDecimal.valueOf(1458.00).setScale(2)),
                new Settlement("1125976648854", LocalDate.parse("2026-01-20"), BigDecimal.valueOf(563.6).setScale(2)),
                new Settlement("1566595559658", LocalDate.parse("2026-04-22"), BigDecimal.valueOf(984265856.31))
        );
    }

    @ParameterizedTest
    @MethodSource("createTestData")
    void saveInstructorSettlements(Provider provider, Stream<String> data) throws InvalidProviderException {
        // Given
        PaymentService service = new PaymentService(provider, repository);

        // Then
        service.saveInstructorSettlements(data, "Client-123");

        List<SettlementEntity> entities = repository.findAll();

        assertNotNull(entities);
        assertEquals(4, entities.size());

        entities.forEach(settlement -> {
           var expected = settlements.stream().filter(s ->s.reference().equals(settlement.getReference())).findFirst().get();
            assertEquals(expected.date(), settlement.getDate());
            assertEquals(expected.amount(), settlement.getAmount());
            assertEquals(expected.reference(), settlement.getReference());
            assertEquals(provider, settlement.getProviderId());
            assertEquals("Client-123", settlement.getInstructorId());
        });

    }


    @Test
    void throwInvalidProviderException() {
        assertThrows(
                InvalidProviderException.class,
                () -> new PaymentService(null, repository)
        );
    }

    private static Stream<Arguments> createTestData() {
        return Stream.of(
                Arguments.of(Provider.ACM, Stream.of(
                        "20250223#87,23#259863214863",
                        "20260729#1458#987456632158",
                        "20260120#563,6#1125976648854",
                        "20260422#984265856,31#1566595559658")),
                Arguments.of(Provider.ABC, Stream.of(
                        "2025022387,23//259863214863",
                        "202607291458//987456632158",
                        "20260120563,6//1125976648854",
                        "20260422984265856,31//1566595559658"))
        );
    }


}