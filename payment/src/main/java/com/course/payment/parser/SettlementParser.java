package com.course.payment.parser;

import com.course.payment.domain.Settlement;
import com.course.payment.exception.InvalidSettlementException;

import java.time.format.DateTimeFormatter;
import java.time.format.ResolverStyle;
import java.util.stream.Stream;

public interface SettlementParser {

    DateTimeFormatter formatter = DateTimeFormatter
            .ofPattern("uuuuMMdd")
            .withResolverStyle(ResolverStyle.STRICT);;

    Stream<Settlement> parse(Stream<String> settlementsData)  throws InvalidSettlementException;
}
