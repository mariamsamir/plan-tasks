package com.course.payment;

import com.course.payment.db.SettlementRepository;
import com.course.payment.db.SettlementRepositoryCollectionImp;
import com.course.payment.parser.ABCFactory;
//import com.course.payment.parser.ACMFactory;
import com.course.payment.parser.SettlementParser;
import com.course.payment.service.PaymentService;

public class CoursePaymentApp {
    public static void main(String[] args) {
//        String acmSettlementData = "20260423#65.82#1162685631187";
//        SettlementParser acmParser = new ACMFactory().createParser();

        String abcSettlementData = "2026042365,82//1162685631187";
        SettlementParser abcParser = new ABCFactory().createParser();

        SettlementRepository repository = new SettlementRepositoryCollectionImp();

        PaymentService service = new PaymentService(abcParser, repository);

        service.saveInstructorSettlements(abcSettlementData, "6353235332", "ABC-PROVIDER");
    }
}
