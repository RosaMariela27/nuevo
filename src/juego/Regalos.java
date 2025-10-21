package juego;

import java.awt.Color;

import entorno.Entorno;

public class Regalos {
	double x;
	double y;
	double ancho;
	double alto;
	boolean activo;
	
	public Regalos(double x, double y , double ancho, double alto) {
		this.x = x;
		this.y = y;
		this.ancho= ancho;
		this.alto = alto;
		this.activo = true;
	}
	
	public void dibujar(Entorno e) {
		if (activo) e.dibujarRectangulo(x, y, 40, 40, 0, Color.red);
	}
}
