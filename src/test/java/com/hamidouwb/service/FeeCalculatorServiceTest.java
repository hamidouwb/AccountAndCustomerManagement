package com.hamidouwb.service;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.ValueSource;

import static org.junit.jupiter.api.Assertions.*;

class FeeCalculatorServiceTest {
    private FeeCalculatorService calculator;

    @BeforeEach
    void setUP() {
        calculator = new FeeCalculatorServiceImpl();
    }

    //A $20.00 fee for a balance less than or equal to $100
    @ParameterizedTest(name = "balance={0}")
    @DisplayName("balance <= 100 -> fee is $20")
    @ValueSource(doubles = {100.0, 0.0, 50.0, -1.0, 99.99})
    void calculateFee_balanceAtOrBelowLimit_returns20(double balance) {
        double actual = calculator.calculateFee(balance);
        double expected = 20.0;
        assertEquals(expected, actual, 0.001);
    }


    // A $15.00 fee for a balance greater than $100 but less than or equal to 500
    @ParameterizedTest(name = "balance={0}")
    @DisplayName("100 < balance <= 500 -> fee is $15")
    @ValueSource(doubles = {500.0, 300.0, 499.99, 100.01})
    void calculateFee_balanceBetween100And500_returns15(double balance) {
        double actual = calculator.calculateFee(balance);
        double expected = 15.0;
        assertEquals(expected, actual, 0.001);
    }

    // A $10.00 fee for a balance greater than $500 but less than or equal to 1000
    @ParameterizedTest(name = "balance={0}")
    @DisplayName("500 < balance <= 1000 -> fee is $10")
    @ValueSource(doubles = {750.0, 500.01, 999.99})
    void calculateFee_balanceBetween500And1000_returns10(double balance) {
        double actual = calculator.calculateFee(balance);
        double expected = 10.0;
        assertEquals(expected, actual, 0.001);
    }

    // A $5.0 fee for a balance greater than $1000 but less than or equal to 2000
    @ParameterizedTest(name = "balance={0}")
    @DisplayName("1000 < balance <= 2000 -> fee is $5")
    @ValueSource(doubles = {1500.0, 1000.01, 1999.99})
    void calculateFee_balanceBetween1000And2000_returns5(double balance) {
        double actual = calculator.calculateFee(balance);
        double expected = 5.0;
        assertEquals(expected, actual, 0.001);
    }

    // A $0.0 fee for a balance greater than $2000
    @ParameterizedTest(name = "balance={0}")
    @DisplayName("balance > 2000 -> fee is $0")
    @ValueSource(doubles = {2000.01, 2500.0, 3000.0})
    void calculateFee_balanceAbove2000_returns0(double balance) {
        double actual = calculator.calculateFee(balance);
        double expected = 0.0;
        assertEquals(expected, actual, 0.001);
    }


}