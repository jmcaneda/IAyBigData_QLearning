package jmcaneda.aprendizaje_por_refuerzo.ia;

import jmcaneda.aprendizaje_por_refuerzo.modelo.Posicion;

public class Agente {

    private Posicion posicion;

    public Agente(int filaInicial, int columnaInicial) {

        posicion = new Posicion(filaInicial, columnaInicial);
    }

    public Posicion getPosicion() {

        return posicion;
    }

    public void mover(int nuevaFila, int nuevaColumna) {

        posicion = new Posicion(nuevaFila, nuevaColumna);
    }

}