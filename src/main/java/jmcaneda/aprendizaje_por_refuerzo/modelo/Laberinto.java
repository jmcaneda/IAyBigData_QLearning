package jmcaneda.aprendizaje_por_refuerzo.modelo;

public class Laberinto {

    private char[][] maze = {

        {'S','.','.','#','.','.'},
        {'.','#','.','#','.','.'},
        {'.','#','.','.','.','.'},
        {'.','.','#','#','.','.'},
        {'.','.','.','.','#','.'},
        {'#','.','#','.','.','G'}

    };

    public char[][] getMaze() {
        return maze;
    }

    public int getRows() {
        return maze.length;
    }

    public int getCols() {
        return maze[0].length;
    }

    public boolean esValido(int fila, int columna) {

        if (fila < 0 || fila >= getRows())
            return false;

        if (columna < 0 || columna >= getCols())
            return false;

        return maze[fila][columna] != '#';
    }

    public boolean esMeta(int fila, int columna) {

        return maze[fila][columna] == 'G';
    }
}