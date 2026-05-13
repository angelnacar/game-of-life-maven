# Juego de la Vida — Conway's Game of Life

Implementación visual e interactiva del autómata celular de **John Horton Conway**, desarrollada en **Java 17** con **Swing** y gestionada con **Maven**.

## Requisitos

| Herramienta | Versión mínima |
|-------------|----------------|
| Java JDK    | 17             |
| Maven       | 3.6+           |

## Compilar y ejecutar

```bash
# Compilar y ejecutar tests
mvn test

# Generar el JAR ejecutable
mvn package -DskipTests

# Ejecutar la aplicación
java -jar target/game-of-life.jar
```

## Uso de la interfaz

| Control       | Acción                                           |
|---------------|--------------------------------------------------|
| Clic / Arrastre | Activa/desactiva células (solo en pausa)       |
| ▶ Iniciar     | Inicia la simulación automática                  |
| ⏸ Pausar     | Pausa la simulación                              |
| ⏭ Paso       | Avanza exactamente una generación                |
| ✕ Limpiar    | Limpia el tablero y reinicia los contadores      |
| Slider        | Ajusta la velocidad (lento ↔ rápido)             |
| Desplegable   | Carga un patrón clásico predefinido              |

## Patrones incluidos

- **Blinker** — oscilador de periodo 2
- **Block** — still life estable
- **Glider** — se desplaza diagonalmente
- **Toad** — oscilador de periodo 2
- **Beacon** — oscilador de periodo 2
- **Pulsar** — oscilador de periodo 3

## Reglas de Conway

1. **Nace**: célula muerta con exactamente 3 vecinos vivos.
2. **Sobrevive**: célula viva con 2 o 3 vecinos vivos.
3. **Muere por superpoblación**: célula viva con más de 3 vecinos.
4. **Muere por aislamiento**: célula viva con menos de 2 vecinos.

## Arquitectura (MVC)

```
com.conway/
├── Main.java                      # Punto de entrada (EDT)
├── model/
│   ├── Grid.java                  # Tablero: matriz de booleanos
│   └── GameEngine.java            # Reglas y evolución de generaciones
├── view/
│   ├── MainWindow.java            # JFrame principal (BorderLayout)
│   ├── GridPanel.java             # Renderizado + interacción de ratón
│   └── ControlPanel.java          # Botones, slider y estadísticas
└── controller/
    └── GameController.java        # Orquestación: Timer, eventos, patrones
```

## Tests

20 tests unitarios con JUnit Jupiter 5 validan:
- Estado de celdas, toggles, límites y clonación del `Grid`
- Conteo de vecinos y las 4 reglas de Conway en el `GameEngine`
- Patrones clásicos: Blinker (periodo 2), Block (still life)
