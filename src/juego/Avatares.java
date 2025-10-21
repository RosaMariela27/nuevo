package juego;

import java.awt.Color;

import entorno.Entorno;

public class Avatares {
	 public double x;
	    public double y;
	    public int tipo; // 1=disparo, 2=congela, 3=explosión
	    public boolean seleccionado;
	    public boolean colocado;
	    public boolean activo = true; // Para el tipo 2 que desaparece

	    public Avatares(double x, double y, int tipo) {
	        this.x = x;
	        this.y = y;
	        this.tipo = tipo;
	        this.seleccionado = false;
	        this.colocado = false;
	    }

	    public void dibujar(Entorno entorno) {
	        if (!activo) return;

	        Color c = tipo == 1 ? Color.RED : tipo == 2 ? Color.CYAN : Color.ORANGE;
	        entorno.dibujarRectangulo(x, y, 40, 40, 0, c);

	        if (seleccionado)
	            entorno.dibujarRectangulo(x, y, 44, 44, 0, Color.YELLOW); // borde de selección
	    }

	    public boolean cursorDentro(int mx, int my) {
	        return mx >= x - 20 && mx <= x + 20 && my >= y - 20 && my <= y + 20;
	    }

	    public void situarse(double x, double y) {
	        this.x = x;
	        this.y = y;
	    }
}
