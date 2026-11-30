package jmcaneda.aprendizaje_por_refuerzo.app;

import jmcaneda.aprendizaje_por_refuerzo.ia.QLearning;
import jmcaneda.aprendizaje_por_refuerzo.modelo.Laberinto;

public class Principal {

	public static void main(String[] args) {

	    Laberinto laberinto =
	            new Laberinto();

	    QLearning qLearning =
	            new QLearning(laberinto);

	    qLearning.entrenar(5000);

	    qLearning.mostrarMatrizQ();

	    qLearning.mostrarPolitica();

	    qLearning.mostrarRutaAprendida();
	    
	    qLearning.mostrarMaxQ();
	}
}