# Focus Timer FX

Aplicación de escritorio tipo **Pomodoro** desarrollada en **Java 23** y **JavaFX**, estructurada bajo el patrón **MVC** (Modelo-Vista-Controlador), con validación defensiva en la lógica de negocio, pruebas unitarias con **JUnit 5** y tema oscuro estilizado con **JavaFX CSS**.

## Características principales

* **Arquitectura MVC desacoplada:** la lógica del temporizador (`PomodoroEngine`) es independiente de la interfaz gráfica, lo que permite probarla sin depender de JavaFX.
* **Lógica defensiva:** validación estricta de rangos de tiempo (1 a 180 minutos) y control seguro de transiciones de estado (`IDLE`, `FOCUS`, `BREAK`, `PAUSED`).
* **Interfaz con paleta dinámica:** los colores de estado, botón principal y barra de progreso cambian automáticamente según la fase activa mediante clases CSS (`dark-theme.css`).
* **Ciclo de reloj seguro en JavaFX:** actualización segundo a segundo con `Timeline` sobre el *JavaFX Application Thread* y liberación de recursos al cerrar la ventana.
* **Pruebas unitarias:** suite de 5 pruebas con JUnit 5 que validan el comportamiento del motor.

## Stack tecnológico

| Tecnología | Versión | Uso |
| :--- | :--- | :--- |
| Java (JDK) | 23 | Lenguaje principal |
| JavaFX | 23.0.1 | Interfaz gráfica de escritorio |
| Apache Maven | 3.9.9 | Gestión de dependencias y ciclo de vida |
| JUnit 5 | 5.x | Pruebas unitarias del modelo |
| JavaFX CSS | — | Tema oscuro y estilos dinámicos por estado |

## Estructura del proyecto

```text
focus-timer-fx/
├── pom.xml
├── .gitignore
├── README.md
└── src/
    ├── main/
    │   ├── java/com/nairiza/focustimer/
    │   │   ├── App.java                     # Punto de entrada JavaFX
    │   │   ├── controller/
    │   │   │   └── TimerController.java     # Coordina eventos, vista y Timeline
    │   │   ├── model/
    │   │   │   ├── PomodoroEngine.java      # Reglas de negocio y validaciones
    │   │   │   └── TimerState.java          # Estados del temporizador
    │   │   └── view/
    │   │       └── TimerView.java           # Construcción visual y animaciones
    │   └── resources/styles/
    │       └── dark-theme.css               # Hoja de estilos JavaFX
    └── test/
        └── java/com/nairiza/focustimer/model/
            └── PomodoroEngineTest.java      # Pruebas unitarias con JUnit 5