# Resumen de clases del proyecto AprendizajePorRefuerzo

## Estructura del proyecto

```text
jmcaneda.aprendizaje_por_refuerzo
│
├── app
│   └── Principal.java
│
├── ia
│   ├── Agente.java
│   └── QLearning.java
│
└── modelo
    ├── Laberinto.java
    └── Posicion.java
```

---

## Tabla resumen

| Clase | Package | Responsabilidad | Métodos principales |
|---------|---------|---------|---------|
| Posicion | modelo | Representa una coordenada dentro del laberinto | getFila(), getColumna(), toString() |
| Laberinto | modelo | Define el mapa y las reglas del entorno | getMaze(), getRows(), getCols(), esValido(), esMeta() |
| Agente | ia | Representa al agente que puede moverse por el laberinto | getPosicion(), mover() |
| QLearning | ia | Implementa el algoritmo de aprendizaje por refuerzo | entrenar(), mostrarMaxQ(), mostrarPolitica(), mostrarRutaAprendida() |
| Principal | app | Punto de entrada de la aplicación | main() |

---

## Posicion.java

### Objetivo

Representar una posición dentro del laberinto.

### Atributos

```java
private int fila;
private int columna;
```

### Ejemplo

```java
Posicion inicio = new Posicion(0, 0);
Posicion meta = new Posicion(5, 5);
```

### Responsabilidades

- Guardar una fila.
- Guardar una columna.
- Permitir acceder a ambas coordenadas.

---

## Laberinto.java

### Objetivo

Representar el entorno donde se mueve el agente.

### Atributo principal

```java
private char[][] maze;
```

### Símbolos del mapa

```text
S = Inicio
G = Meta
# = Muro
. = Camino libre
```

### Responsabilidades

#### Obtener el tamaño del tablero

```java
getRows()
getCols()
```

#### Validar posiciones

```java
esValido(fila, columna)
```

Devuelve:

```java
true
```

si la posición está dentro del tablero y no es un muro.

#### Detectar la meta

```java
esMeta(fila, columna)
```

---

## Agente.java

### Objetivo

Representar al agente que recorre el laberinto.

### Atributo principal

```java
private Posicion posicion;
```

### Responsabilidades

#### Obtener la posición actual

```java
getPosicion()
```

#### Cambiar de posición

```java
mover()
```

### Observación

Actualmente la clase es muy sencilla y se utiliza principalmente para representar el concepto de agente dentro de la arquitectura orientada a objetos.

---

## QLearning.java

### Objetivo

Implementar el algoritmo de Aprendizaje por Refuerzo (Q-Learning).

### Atributos principales

#### Tabla Q

```java
private double[][][] q;
```

Representación:

```java
q[fila][columna][accion]
```

#### Parámetros del algoritmo

```java
private final double alpha;
private final double gamma;
private final double epsilon;
```

##### alpha

Velocidad de aprendizaje.

##### gamma

Importancia de las recompensas futuras.

##### epsilon

Probabilidad de exploración aleatoria.

#### Movimientos permitidos

```java
private final int[] dr;
private final int[] dc;
```

Representan:

```text
0 = Arriba
1 = Abajo
2 = Izquierda
3 = Derecha
```

---

### Métodos privados

#### localizarInicio()

Busca automáticamente la posición inicial marcada con:

```text
S
```

#### obtenerMaxQ()

Obtiene el valor Q máximo para una casilla.

```java
max(Q)
```

#### elegirAccion()

Implementa la estrategia:

```text
ε-greedy
```

- Explorar.
- Explotar conocimiento aprendido.

#### recompensa()

Devuelve:

```text
+100 -> Meta
 -5  -> Movimiento inválido
 -1  -> Movimiento normal
```

#### mejorAccion()

Devuelve la acción con mayor valor Q.

---

### Métodos públicos

#### entrenar()

Realiza el aprendizaje del agente.

Implementa la ecuación:

```text
Q = Q + α(R + γ·maxQ − Q)
```

#### mostrarMaxQ()

Muestra el valor máximo aprendido para cada casilla.

#### mostrarPolitica()

Muestra la mejor acción aprendida en cada estado.

Ejemplo:

```text
S > > # v
v # v # v
v # > > v
```

#### mostrarRutaAprendida()

Reconstruye la ruta desde:

```text
S
```

hasta:

```text
G
```

siguiendo siempre la mejor acción disponible.

---

## Principal.java

### Objetivo

Punto de entrada de la aplicación.

### Responsabilidades

#### Crear el laberinto

```java
Laberinto laberinto =
        new Laberinto();
```

#### Crear el algoritmo Q-Learning

```java
QLearning qLearning =
        new QLearning(laberinto);
```

#### Entrenar

```java
qLearning.entrenar(5000);
```

#### Mostrar resultados

```java
qLearning.mostrarMaxQ();

qLearning.mostrarPolitica();

qLearning.mostrarRutaAprendida();
```

---

## Flujo completo del programa

```text
Principal
    │
    ▼
Laberinto
    │
    ▼
QLearning
    │
    ├── entrenar()
    ├── mostrarMaxQ()
    ├── mostrarPolitica()
    └── mostrarRutaAprendida()
    │
    ▼
Agente
    │
    ▼
Posicion
```

---

## Fórmula utilizada

La clase QLearning implementa:

```text
Q(s,a) = Q(s,a) + α(R + γ·max(Q) − Q(s,a))
```

### Significado de cada parámetro

| Parámetro | Significado |
|------------|------------|
| Q(s,a) | Valor actual de una acción |
| α | Velocidad de aprendizaje |
| γ | Importancia de recompensas futuras |
| R | Recompensa obtenida |
| max(Q) | Mejor valor futuro posible |

---

## Resumen final

| Clase | Función |
|---------|---------|
| Posicion | Guarda una coordenada |
| Laberinto | Define el entorno del problema |
| Agente | Representa al actor que se mueve |
| QLearning | Implementa la inteligencia y el aprendizaje |
| Principal | Coordina y ejecuta el programa |
