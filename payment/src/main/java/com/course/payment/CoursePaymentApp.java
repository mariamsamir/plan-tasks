package com.course.payment;

import com.course.payment.db.SettlementRepository;
import com.course.payment.db.SettlementRepositoryCollectionImp;
import com.course.payment.parser.Provider;
import com.course.payment.parser.SettlementParser;
import com.course.payment.parser.SettlementParserFactory;
import com.course.payment.service.PaymentService;

import java.io.*;

public class CoursePaymentApp {
    public static void main(String[] args) {

        saveAbcSettlements();
        saveAcmSettlements();
    }

    private static void saveAbcSettlements() {
        try (InputStream data = CoursePaymentApp.class.getClassLoader().getResourceAsStream("abc-settlements.txt")) {
            if (data != null) {
                SettlementParser abcParser = SettlementParserFactory.createParser(Provider.ABC.name());

                SettlementRepository repository = new SettlementRepositoryCollectionImp();

                PaymentService service = new PaymentService(abcParser, repository);
                BufferedReader reader = new BufferedReader(new InputStreamReader(data));
                service.saveInstructorSettlements(reader.lines(), "6353235332", Provider.ABC);
            }
        } catch (Exception ex) {
            ex.printStackTrace();
        }
    }

    private static void saveAcmSettlements() {
        try (InputStream data = CoursePaymentApp.class.getClassLoader().getResourceAsStream("acm-settlements.txt")) {
            if (data != null) {
                SettlementParser acmParser = SettlementParserFactory.createParser(Provider.ACM.name());

                SettlementRepository repository = new SettlementRepositoryCollectionImp();

                PaymentService service = new PaymentService(acmParser, repository);
                BufferedReader reader = new BufferedReader(new InputStreamReader(data));
                service.saveInstructorSettlements(reader.lines(), "6353235332", Provider.ACM);
            }
        } catch (Exception ex) {
            ex.printStackTrace();
        }
    }
}
