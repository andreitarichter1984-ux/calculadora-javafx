# Calculadora JavaFX

Calculadora de escritorio desarrollada en **JavaFX** como actividad del módulo de **Desarrollo de Interfaces** del ciclo de Desarrollo de Aplicaciones Multiplataforma (DAM).

## Funcionalidades

- Operaciones básicas: suma, resta, multiplicación y división.
- Admite números decimales escritos con punto o con coma.
- Validación de errores: campos vacíos, valores no numéricos y división por cero.
- Botón para borrar los datos y empezar una operación nueva.

## Tecnologías

- **Java** y **JavaFX**
- **SceneBuilder** (FXML) y **CSS** para el diseño de la interfaz
- **JUnit 5** para las pruebas unitarias
- **Maven** para la gestión del proyecto
- **Launch4j** para generar el ejecutable `.exe` para Windows

## Estructura

El proyecto separa la **interfaz** de la **lógica**:

- `Calculadora.java`: modelo con las operaciones.
- `CalculadoraController.java`: controlador que gestiona los eventos de la interfaz.
- `calculadora-view.fxml` y `styles.css`: diseño de la ventana.

Las pruebas unitarias se realizan sobre el modelo con JUnit 5.

## Manual de usuario

📖 [Ver el manual de usuario en GitBook](https://andrea-amador-dam.gitbook.io/calculadora-javafx-manual-de-usuario)

## Autora

Andrea Amador Richter, estudiante de DAM en Planeta FP (Málaga).
