package juego;

import java.awt.Color;

import entorno.Entorno;

public class Tablero {
	 private int filas;
	    private int columnas;
	    private int anchoCelda;
	    private int altoCelda;
	    private int xInicial;
	    private int yInicial;

	    public Tablero(int filas, int columnas, int anchoCelda, int altoCelda, int xInicial, int yInicial) {
	        this.filas = filas;
	        this.columnas = columnas;
	        this.anchoCelda = anchoCelda;
	        this.altoCelda = altoCelda;
	        this.xInicial = xInicial;
	        this.yInicial = yInicial;
	    }

	    public void dibujar(Entorno entorno) {
	        Color color1 = new Color(115, 185, 95);   // verde claro
	        Color color2 = new Color(135, 205, 110);  // verde un poco más oscuro
	        Color borde = new Color(40, 80, 40);      // borde de las celdas

	        for (int i = 0; i < filas; i++) {
	            for (int j = 0; j < columnas; j++) {
	                double xCentro = xInicial + j * anchoCelda + anchoCelda / 2.0;
	                double yCentro = yInicial + i * altoCelda + altoCelda / 2.0;
	                Color colorCelda = (i + j) % 2 == 0 ? color1 : color2;

	                // Borde oscuro
	                entorno.dibujarRectangulo(xCentro, yCentro, anchoCelda, altoCelda, 0, borde);
	                // Celda interior un poco más pequeña
	                entorno.dibujarRectangulo(xCentro, yCentro, anchoCelda - 4, altoCelda - 4, 0, colorCelda);
	            }
	        }

	        // Dibujar divisiones finas simulando líneas con rectangulos
	        Color linea = Color.BLACK;
	        double grosor = 2; // grosor de la línea

	        // Líneas horizontales
	        for (int i = 0; i <= filas; i++) {
	            double y = yInicial + i * altoCelda;
	            double xCentro = xInicial + (columnas * anchoCelda) / 2.0;
	            entorno.dibujarRectangulo(xCentro, y, columnas * anchoCelda, grosor, 0, linea);
	        }

	        // Líneas verticales
	        for (int j = 0; j <= columnas; j++) {
	            double x = xInicial + j * anchoCelda;
	            double yCentro = yInicial + (filas * altoCelda) / 2.0;
	            entorno.dibujarRectangulo(x, yCentro, grosor, filas * altoCelda, 0, linea);
	        }
	    }
	        
	        public double getXCentroCelda(int fila, int columna) {
	            return xInicial + columna * anchoCelda + anchoCelda / 2.0;
	        }

	        public double getYCentroCelda(int fila, int columna) {
	            return yInicial + fila * altoCelda + altoCelda / 2.0;
	        }
	        
	        // con el mouse 
	        public int[] obtenerCeldaDesdePos(double mouseX, double mouseY) {
	            int columna = (int)((mouseX - xInicial) / anchoCelda);
	            int fila = (int)((mouseY - yInicial) / altoCelda);
	            
	            if(fila >= 0 && fila < filas && columna >= 0 && columna < columnas)
	                return new int[] {fila, columna};
	            else
	                return null;
	        }

}
