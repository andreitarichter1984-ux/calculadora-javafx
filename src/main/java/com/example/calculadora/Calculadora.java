package com.example.calculadora;


/**
 * Modelo: contiene solo la lógica matemática.
 */
public class Calculadora {

    /**
     * Suma dos números.
     *
     * @param a
     * @param b
     * @return el resultado de a + b
     */
    public double sumar(double a, double b) {
        return a + b;
    }

    /**
     * Resta de dos números.
     *
     * @param a número al que se le resta (minuendo)
     * @param b número que se resta (sustraendo)
     * @return el resulatdo de a - b
     */
    public double restar(double a, double b) {
        return a - b;
    }

    /**
     * Multiplica dos números.
     *
     * @param a primer factor
     * @param b segundo factor
     * @return el resultado de a * b
     */
    public double multiplicar(double a, double b) {
        return a * b;
    }

    /**
     * Divide dos números.
     *
     * @param a dividendo
     * @param b divisor
     * @return el resultado de a / b
     * @throws ArithmeticException si el divisor es 0
     */
    public double dividir(double a, double b) {
       // Con double, dividir entre 0 no lanza error (da Infinity o NaN).
       // asi que lo comprobamos nosotros y lanzamos una excepción.
        if (b == 0) {
            throw new ArithmeticException("No es posible dividir por cero");
        }
        return a / b;
    }

}
