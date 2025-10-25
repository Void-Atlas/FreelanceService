package ru.netology.services;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class FreelanceServiceTest {

    @Test
    public void testCase1() {
        FreelanceService service = new FreelanceService();
        int income = 10_000;
        int expenses = 3_000;
        int threshold = 20_000;
        int expected = 3;
        int actual = service.calculate(income, expenses, threshold);
        assertEquals(expected, actual, "Should return 3 rest months for income=10000, expenses=3000, threshold=20000");
    }

    @Test
    public void testCase2() {
        FreelanceService service = new FreelanceService();
        int income = 100_000;
        int expenses = 60_000;
        int threshold = 150_000;
        int expected = 2;
        int actual = service.calculate(income, expenses, threshold);
        assertEquals(expected, actual, "Should return 2 rest months for income=100000, expenses=60000, threshold=150000");
    }
}