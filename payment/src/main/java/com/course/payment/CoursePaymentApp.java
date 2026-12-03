package com.course.payment;

import com.course.payment.db.SettlementRepository;
import com.course.payment.db.SettlementRepositoryCollectionImp;
import com.course.payment.parser.Provider;
import com.course.payment.service.PaymentService;

import java.io.*;

public class CoursePaymentApp {

    private static SettlementRepository repository;

    public static void main(String[] args) {
        repository = new SettlementRepositoryCollectionImp();
        saveSettlements(Provider.ABC, "abc-settlements.txt");
        saveSettlements(Provider.ACM, "acm-settlements.txt");
    }

    private static void saveSettlements(Provider provider, String fileName) {
        try (InputStream data = CoursePaymentApp.class.getClassLoader().getResourceAsStream(fileName)) {
            if (data != null) {


                PaymentService service = new PaymentService(provider, repository);
                BufferedReader reader = new BufferedReader(new InputStreamReader(data));
                service.saveInstructorSettlements(reader.lines(), "6353235332");
            }
        } catch (Exception ex) {
            ex.printStackTrace();
        }
    }


}
