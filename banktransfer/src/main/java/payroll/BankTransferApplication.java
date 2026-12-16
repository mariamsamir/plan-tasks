package payroll;

import java.time.LocalDateTime;

import payroll.repository.EmployeePaymentRepositoryCollectionImpl;
import payroll.repository.EmployeePaymentRepositoryFileImpl;
import payroll.service.PaymentInstructionService;

public class BankTransferApplication {
    public static void main(String[] args)  {
        var startTime = LocalDateTime.now();
        System.out.println("Starting Bank Transfer Application..." + startTime);
        PaymentInstructionService paymentInstructionService = new PaymentInstructionService(
                new EmployeePaymentRepositoryCollectionImpl());
        paymentInstructionService.sendPaymentInstructions();
        var endTime = LocalDateTime.now();
        System.out.println("Finished Bank Transfer Application..." + endTime);
        System.out.println("Total time taken: " + java.time.Duration.between(startTime, endTime).toMillis() + " milliseconds");

    }
}
