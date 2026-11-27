package com.example.calculadora;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Pruebas unitarias de la clase Calculadora
 * EJERCICIO: completa cada método de prueba.
 */

class CalculadoraTest {

    // Objeto que vamos a probar
    private Calculadora calculadora;

    /**
     * Se ejecuta antes de cada prueba: crea una calculadora nueva.
     */
    @BeforeEach
    void setUp() {
        calculadora = new Calculadora();
    }
// ---------- SUMAR ----------

    /**
     * Comprueba la suma de dos números positivos.
     */
    @Test
    void sumarDosPositivos() {
        double resultado = calculadora.sumar(5, 3);
        assertEquals(8, resultado, 0.001, "5 + 3 debe dar 8");
    }

    /**
     * Comprueba la suma con números negativos.
     */
    @Test
    void sumarConNegativos() {
        double resultado = calculadora.sumar(-5, -3);
        assertEquals(-8, resultado, 0.001, "-5 + -3 debe dar -8");
    }

    /**
     * Comprueba la suma con números decimales.
     */
    @Test
    void sumarDecimales() {
        double resultado = calculadora.sumar(0.1, 0.2);
        assertEquals(0.3, resultado, 0.001, "0.1 + 0.2 debe dar 0.3");
    }

    // ---------- RESTAR ----------

    /**
     * Comprueba la resta de dos números positivos.
     */
    @Test
    void restarDosPositivos() {
        double resultado = calculadora.restar(8, 5);
        assertEquals(3, resultado, 0.001, "8 - 5 debe dar 3");
    }

    /**
     * Comprueba una resta cuyo resultado es negativo.
     */
    @Test
    void restarResultadoNegativo() {
        double resultado = calculadora.restar(5, 8);
        assertEquals(-3, resultado, 0.001, "5 - 8 debe dar -3");
    }

    // ---------- MULTIPLICAR ----------

    /**
     * Comprueba la multiplicación de dos números positivos.
     */
    @Test
    void multiplicarDosPositivos() {
        double resultado = calculadora.multiplicar(8, 5);
        assertEquals(40, resultado, 0.001, "8 * 5 debe dar 40");
    }

    /**
     * Comprueba que cualquier número multiplicado por 0 da 0.
     */
    @Test
    void multiplicarPorCero() {
        double resultado = calculadora.multiplicar(8, 0);
        assertEquals(0, resultado, 0.001, "8 * 0 debe dar 0");
    }

    /**
     * Comprueba la multiplicación de un número positivo por uno negativo.
     */
    @Test
    void multiplicarPositivoPorNegativo() {
        double resultado = calculadora.multiplicar(8, -5);
        assertEquals(-40, resultado, 0.001, "8 * -5 debe dar -40");
    }

    // ---------- DIVIDIR ----------

    /**
     * Comprueba una división exacta.
     */
    @Test
    void dividirExacta() {
        double resultado = calculadora.dividir(10, 5);
        assertEquals(2, resultado, 0.001, "10 / 5 debe dar 2");
    }

    /**
     * Comprueba una división con resultado decimal.
     */
    @Test
    void dividirConDecimales() {
        double resultado = calculadora.dividir(8, 5);
        assertEquals(1.6, resultado, 0.001, "8 / 5 debe dar 1.6");
    }

    /**
     * Comprueba que dividir entre 0 lanza ArithmeticException.
     */
    @Test
    void dividirEntreCero() {
        ArithmeticException ex = assertThrows(ArithmeticException.class, () -> {
            calculadora.dividir(10, 0);
        }, "Dividir entre 0 debe arrojar una ArithmeticException");
        assertEquals("No es posible dividir por cero", ex.getMessage());
    }

}