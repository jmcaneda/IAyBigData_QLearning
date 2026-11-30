package jmcaneda.aprendizaje_por_refuerzo.ia;

import jmcaneda.aprendizaje_por_refuerzo.modelo.Laberinto;
import java.util.Random;

public class QLearning {

    private Laberinto laberinto;
    private Random random = new Random();
    
    /*
    private final int filaInicio = 0;
    private final int columnaInicio = 0;
    */
    
    private int filaInicio;
    private int columnaInicio;

    private double[][][] q;

    private final double alpha = 0.1;
    private final double gamma = 0.9;
    private final double epsilon = 0.2;

    // Arriba, Abajo, Izquierda, Derecha
    private final int[] dr = {-1, 1, 0, 0};
    private final int[] dc = {0, 0, -1, 1};

    public QLearning(Laberinto laberinto) {

        this.laberinto = laberinto;

        localizarInicio();

        q = new double
                [laberinto.getRows()]
                [laberinto.getCols()]
                [4];
    }

    /*
    public void mostrarInfo() {

        System.out.println("Filas : " + laberinto.getRows());
        System.out.println("Columnas : " + laberinto.getCols());
        System.out.println("Acciones : 4");
    }
    */
    
    private void localizarInicio() {

        char[][] maze = laberinto.getMaze();

        for (int fila = 0; fila < laberinto.getRows(); fila++) {

            for (int columna = 0; columna < laberinto.getCols(); columna++) {

                if (maze[fila][columna] == 'S') {

                    filaInicio = fila;
                    columnaInicio = columna;

                    return;
                }
            }
        }

        throw new IllegalStateException(
                "No existe la casilla S");
    }
    
    private double obtenerMaxQ(int fila, int columna) {

        double max = q[fila][columna][0];

        for (int accion = 1; accion < 4; accion++) {

            if (q[fila][columna][accion] > max) {

                max = q[fila][columna][accion];
            }
        }

        return max;
    }
    
    /*
    public void pruebaMaxQ() {

        q[0][0][0] = 10;
        q[0][0][1] = 50;
        q[0][0][2] = 20;
        q[0][0][3] = 30;

        System.out.println(
                "MaxQ = "
                + obtenerMaxQ(0, 0));
    }
    */
    
    private int elegirAccion(int fila, int columna) {

        // Explorar
        if (random.nextDouble() < epsilon) {

            return random.nextInt(4);
        }

        // Explotar
        int mejorAccion = 0;

        for (int accion = 1; accion < 4; accion++) {

            if (q[fila][columna][accion]
                    > q[fila][columna][mejorAccion]) {

                mejorAccion = accion;
            }
        }

        return mejorAccion;
    }
    
    /*
    public void pruebaElegirAccion() {

        q[0][0][0] = 10;
        q[0][0][1] = 50;
        q[0][0][2] = 20;
        q[0][0][3] = 30;

        for(int i = 0; i < 10; i++) {

            System.out.println(
                    elegirAccion(0,0));
        }
    }
    */
    
    private boolean esValido(int fila, int columna) {

        return laberinto.esValido(fila, columna);
    }
    
    /*
    public void pruebaEsValido() {

        System.out.println(esValido(0, 0));

        System.out.println(esValido(0, 3));

        System.out.println(esValido(-1, 0));

        System.out.println(esValido(20, 20));
    }
    */
    
    private int recompensa(int fila, int columna) {

        if (!esValido(fila, columna)) {
            return -5;
        }

        if (laberinto.esMeta(fila, columna)) {
            return 100;
        }

        return -1;
    }
    
    /*
    public void pruebaRecompensa() {

        System.out.println(
                "Normal = "
                + recompensa(0, 1));

        System.out.println(
                "Muro = "
                + recompensa(0, 3));

        System.out.println(
                "Meta = "
                + recompensa(5, 5));
    }
    */
    
    public void entrenar(int episodios) {

        for (int episodio = 0; episodio < episodios; episodio++) {

            int fila = filaInicio;
            int columna = columnaInicio;

            int pasos = 0;

            while (!laberinto.esMeta(fila, columna)
                    && pasos < 200) {

                int accion = elegirAccion(fila, columna);

                int nuevaFila = fila + dr[accion];
                int nuevaColumna = columna + dc[accion];

                int recompensa;

                if (!esValido(nuevaFila, nuevaColumna)) {

                    recompensa = -5;

                    nuevaFila = fila;
                    nuevaColumna = columna;

                } else {

                    recompensa =
                            recompensa(nuevaFila,
                                       nuevaColumna);
                }

                double maxQ =
                        obtenerMaxQ(nuevaFila,
                                    nuevaColumna);

                q[fila][columna][accion] =
                        q[fila][columna][accion]
                        + alpha *
                        (recompensa
                        + gamma * maxQ
                        - q[fila][columna][accion]);

                fila = nuevaFila;
                columna = nuevaColumna;

                pasos++;
            }
        }
    }
    
    /*
    public void pruebaEntrenamiento() {

        entrenar(1000);

        System.out.println(
                "Entrenamiento finalizado");
    }
    */
    
    private int mejorAccion(int fila, int columna) {

        int mejor = 0;

        for (int accion = 1; accion < 4; accion++) {

            if (q[fila][columna][accion]
                    > q[fila][columna][mejor]) {

                mejor = accion;
            }
        }

        return mejor;
    }
    
    public void mostrarPolitica() {

        System.out.println("\nPOLITICA APRENDIDA\n");

        char[][] maze = laberinto.getMaze();

        for (int fila = 0; fila < laberinto.getRows(); fila++) {

            for (int columna = 0; columna < laberinto.getCols(); columna++) {

                if (maze[fila][columna] == '#') {

                    System.out.print(" # ");

                }
                else if (maze[fila][columna] == 'S') {

                    System.out.print(" S ");

                }
                else if (maze[fila][columna] == 'G') {

                    System.out.print(" G ");

                }
                else {

                    int accion =
                            mejorAccion(fila, columna);

                    char simbolo = '?';

                    switch (accion) {

                        case 0:
                            simbolo = '^';
                            break;

                        case 1:
                            simbolo = 'v';
                            break;

                        case 2:
                            simbolo = '<';
                            break;

                        case 3:
                            simbolo = '>';
                            break;
                    }

                    System.out.print(" " + simbolo + " ");
                }
            }

            System.out.println();
        }
    }
    
    public void mostrarRutaAprendida() {

        int fila = filaInicio;
        int columna = columnaInicio;

        System.out.println("\nRUTA APRENDIDA\n");

        int pasos = 0;

        while (!laberinto.esMeta(fila, columna)
                && pasos < 50) {

            System.out.println("(" + fila + "," + columna + ")");

            int accion = mejorAccion(fila, columna);

            fila += dr[accion];
            columna += dc[accion];

            pasos++;
        }

        System.out.println("(" + fila + "," + columna + ")");
        System.out.println("\nMETA ALCANZADA");
    }
    
    public void mostrarMatrizQ() {

        System.out.println("\n===== MATRIZ Q =====\n");

        for (int fila = 0; fila < laberinto.getRows(); fila++) {

            for (int columna = 0; columna < laberinto.getCols(); columna++) {

                System.out.println(
                        "Estado (" + fila +
                        "," + columna + ")");

                System.out.printf(
                        "  Arriba    : %8.2f%n",
                        q[fila][columna][0]);

                System.out.printf(
                        "  Abajo     : %8.2f%n",
                        q[fila][columna][1]);

                System.out.printf(
                        "  Izquierda : %8.2f%n",
                        q[fila][columna][2]);

                System.out.printf(
                        "  Derecha   : %8.2f%n",
                        q[fila][columna][3]);

                System.out.println();
            }
        }
    }
    
    public void mostrarMaxQ() {

        System.out.println("\n=== MAPA MAX Q ===\n");

        char[][] maze = laberinto.getMaze();

        for (int fila = 0; fila < laberinto.getRows(); fila++) {

            for (int columna = 0; columna < laberinto.getCols(); columna++) {

                if (maze[fila][columna] == '#') {

                    System.out.printf("%8s ", "#####");

                } else if (maze[fila][columna] == 'G') {

                    System.out.printf("%8s ", "GOAL");

                } else if (maze[fila][columna] == 'S') {

                    System.out.printf("%8s ", "START");

                } else {

                    System.out.printf("%8.2f ",
                            obtenerMaxQ(fila, columna));
                }
            }

            System.out.println();
        }
    }

}