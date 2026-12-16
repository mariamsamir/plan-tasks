package payroll.service;

import java.time.LocalDateTime;
import java.time.OffsetDateTime;
import java.time.ZoneOffset;
import java.util.Optional;

import payroll.domain.PaymentInstruction;
import payroll.renderer.XmlRenderer;
import payroll.repository.EmployeePaymentRepository;

public class PaymentInstructionService {

    private final EmployeePaymentRepository employeePaymentRepository;
    private final BankTransferService bankTransferService;

    public PaymentInstructionService(EmployeePaymentRepository employeePaymentRepository) {
        this.employeePaymentRepository = employeePaymentRepository;
        this.bankTransferService = new BankTransferService();
    }

    public void sendPaymentInstructions() {

        employeePaymentRepository.findAllPayments().parallel().map(entity -> {
            PaymentInstruction paymentInstruction = PaymentInstruction.builder()
                    .chargeDetails(entity.getChargeDetails())
                    .notes(entity.getNotes())
                    .transferInfo(entity.getReference(), 
                            OffsetDateTime.of(LocalDateTime.parse("2026-12-01T22:33:27"), ZoneOffset.of("+02")),
                            entity.getAmount(), "USD")
                    .paymentType(entity.getPaymentType())
                    .build();
            return XmlRenderer.render(paymentInstruction);
        })
        .flatMap(Optional::stream)
        .forEach(instruction -> {
            System.out.println("Send instruction to bank: " + instruction);
            bankTransferService.sendPaymentInstructions(instruction);
        });
    }
}
