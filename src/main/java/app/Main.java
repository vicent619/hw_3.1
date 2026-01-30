package app;

public class Main {
    private static final double OFFSET = 32.0;
    private static final double FACTOR = 1.8;

    public static void main(String[] args) {
        System.out.println("Project: Temperature converter");
        System.out.println("Converts Fahrenheit to Celsius");

        double fahrenheit = 77;
        System.out.println(fahrenheit + " F = " + convFahrenheitToCelsius(fahrenheit) + " C");

        double celsius = 25;
        System.out.println(celsius + " C = " + convCelsiusToFahrenheit(celsius) + " F");
    }

    private static double convFahrenheitToCelsius(double fahrenheit) {
        return (fahrenheit - OFFSET) / FACTOR;
    }

    private static double convCelsiusToFahrenheit(double celsius) {
        return celsius * FACTOR + OFFSET;
    }
}
