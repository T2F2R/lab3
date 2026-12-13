package org.example;

public interface Calculator {
    int getSum(int value);

    int getSum(int left, int right);

    int getSum(int first, int second, int third);

    int getMultiplication(int left, int right);

    int getDifference(int left, int right);

    int divide(int dividend, int divisor);
}
