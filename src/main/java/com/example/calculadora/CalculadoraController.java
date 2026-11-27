package com.example.calculadora;

import javafx.fxml.FXML;
import javafx.scene.control.Label;
import javafx.scene.control.TextField;

import java.text.DecimalFormat;

/**
 * Controlador de la vista de la calculadora (calculadora-view.fxml).
 */
public class CalculadoraController {

    // Campo de texto donde el usuario escribe el primer número
    @FXML
    private TextField txtOperando1;

    // Campo de texto donde el usuario escribe el segundo número
    @FXML
    private TextField txtOperando2;

    // Etiqueta donde se muestra el resultado
    @FXML
    private Label lblResultado;

    // Etiqueta donde se muestra un mensaje de error
    @FXML
    private Label lblError;

    // Objeto con la lógica de las operaciones
    private final Calculadora calculadora = new Calculadora();

    private final DecimalFormat formato = new DecimalFormat("0.##########");

    /** Se ejecuta al pulsar el botón "+". */
    @FXML
    private void onSumar() {
        calcular('+');
    }

    /** Se ejecuta al pulsar el botón "-". */
    @FXML
    private void onRestar() {
        calcular('-');
    }

    /** Se ejecuta al pulsar el botón "*". */
    @FXML
    private void onMultiplicar() {
        calcular('*');
    }

    /** Se ejecuta al pulsar el botón "/". */
    @FXML
    private void onDividir() {
        calcular('/');
    }

    /**
     * Realiza la operación indicada con los valores introducidos por el usuario.
     * Valida que los dos campos estén rellenos y que contengan números válidos.
     * (acepta como o punto como separador decimal). Muestra el resultado en
     * lblResultado o, si hay algún problema, un mensaje en lblError.
     *
     * @param operacion operación a realizar: '+', '-', '*', '/'
     */
    private void calcular(char operacion) {
        // Borrar mensajes anteriores
        lblResultado.setText("");
        lblError.setText("");

        // Leer los valores introducidos
        String texto1 = txtOperando1.getText().trim();
        String texto2 = txtOperando2.getText().trim();

        // Validación: campos vacíos
        if (texto1.isEmpty() || texto2.isEmpty()) {
            lblError.setText("Rellena los dos campos");
            return;
        }

        try {
            // Convertir texto a número (se admite coma decimal)
            double a = Double.parseDouble(texto1.replace(',', '.'));
            double b = Double.parseDouble(texto2.replace(',', '.'));

            // Elegir la operación según el botón pulsado
            double resultado = switch (operacion) {
                case '+' -> calculadora.sumar(a, b);
                case '-' -> calculadora.restar(a, b);
                case '*' -> calculadora.multiplicar(a, b);
                case '/' -> calculadora.dividir(a, b);
                default -> throw new IllegalArgumentException("Operación no válida");
            };

            lblResultado.setText("Resultado: " + formato.format(resultado) );

        } catch (NumberFormatException e) {
            // El texto introducido no es un número
            lblError.setText("Introduce solo números válidos");
        } catch (ArithmeticException e) {
            // División entre cero lanzada por Calculadora
            lblError.setText(e.getMessage());
        }
    }

    /**
     * Borra los dos campos de texto y los mensajes de resultado y error
     * y vuelve a poner el cursor en el primer campo.
     */
    @FXML
    private void onLimpiar() {
        txtOperando1.clear();
        txtOperando2.clear();
        lblResultado.setText("");
        lblError.setText("");
        txtOperando1.requestFocus();
    }



    }

