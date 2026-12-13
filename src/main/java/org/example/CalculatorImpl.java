package org.example;

public class CalculatorImpl implements Calculator {
    @Override
    @Log
    public int getSum(int value) {
        return value;
    }

    @Override
    public int getSum(int left, int right) {
        return left + right;
    }

    @Override
    @Log
    public int getSum(int first, int second, int third) {
        return first + second + third;
    }

    @Override
    @Log
    public int getMultiplication(int left, int right) {
        return left * right;
    }

    @Override
    public int getDifference(int left, int right) {
        return left - right;
    }

    @Override
    public int divide(int dividend, int divisor) {
        return dividend / divisor;
    }
}
