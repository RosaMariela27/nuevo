package juego;

import java.awt.Color;

import entorno.Entorno;

public class Disparos {
	double x, y;
	double velocidad;
	boolean activo;
	double radio =5;
	
	public Disparos(double x, double y) {
		this.x = x;
		this.y = y;
		this.velocidad = 20;
		this.activo = true;
	}
	
	 public void mover() {
	        x += velocidad;
	        if (x > 755) 
	        	activo = false;
	    }

	    public void dibujar(Entorno e) {
	        if (activo)
	            e.dibujarCirculo(x, y, radio, Color.YELLOW);
	    }
	
	
}
