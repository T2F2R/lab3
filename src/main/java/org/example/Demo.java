package org.example;

public class Demo {
    public static void main(String[] args) {
        Calculator calculator = LoggingProxy.createProxy(
                new CalculatorImpl(), Calculator.class);

        System.out.println("one parameter result: " + calculator.getSum(6));
        System.out.println("two parameter result: " + calculator.getSum(6, 7));
        System.out.println("three parameter result: " + calculator.getSum(6, 7, 8));
        System.out.println("multiplication result: " + calculator.getMultiplication(6, 7));
        
        System.out.println("difference result: " + calculator.getDifference(7, 6));

        try {
            calculator.divide(10, 0);
        } catch (ArithmeticException exception) {
            System.out.println("target exception propagated: " + exception);
        }
    }
}
