package payroll.repository;

import com.fasterxml.jackson.core.type.TypeReference;
import com.fasterxml.jackson.databind.ObjectMapper;

import java.io.IOException;
import java.io.InputStream;
import java.io.UncheckedIOException;
import java.util.List;

final class EmployeePaymentJsonReader {

    private EmployeePaymentJsonReader() {
    }

    static List<EmployeePaymentEntity> readPayments() {
        InputStream resource = EmployeePaymentJsonReader.class.getResourceAsStream("/large-data.json");
        if (resource == null) {
            throw new IllegalStateException("Missing classpath resource: /large-data.json");
        }

        try (resource) {
            return List.copyOf(new ObjectMapper().readValue(
                    resource, new TypeReference<List<EmployeePaymentEntity>>() {}));
        } catch (IOException e) {
            throw new UncheckedIOException("Failed to read /large-data.json", e);
        }
    }
}
