package ru.netology.services;

import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvFileSource;

import static org.junit.jupiter.api.Assertions.*;

public class FreelanceServiceTest {

    @ParameterizedTest
    @CsvFileSource(resources="/test.csv")

    void testCalculate(int income, int expenses, int threshold, int expected) {
        FreelanceService service = new FreelanceService();
        int actual = service.calculate(income, expenses, threshold);
        Assertions.assertEquals(expected, actual,
                String.format("Should return %d rest months for income=%d, expenses=%d, threshold=%d",
                        expected, income, expenses, threshold));
    }
}