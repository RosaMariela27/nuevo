package juego;

import java.awt.Color;

import entorno.Entorno;

public class Zombie {
	double x, y;
    double velocidad;
    boolean activo;
    int vida;

    double yDestino; // fila a la que debe alinearse verticalmente
    boolean alineado; // indica si ya está alineado en Y

    //avatar
    double tiempoCongelado = 0; // segundos restantes de congelamiento

    
    public Zombie(double x, double y, double yDestino) {
        this.x = x;
        this.y = y;
        this.yDestino = yDestino;
        this.alineado = false;
        this.velocidad = 0.5 + Math.random() * 0.3;
        this.activo = true;
        this.vida = 2;
    }

    public void congelar(double segundos) {
        tiempoCongelado = segundos;
    }

    //// este el medoto es el principal
   /* public void mover() {
        // Si no está alineado verticalmente, ajustamos Y
        if (!alineado) {
            if (Math.abs(y - yDestino) <= velocidad) {
                y = yDestino;
                alineado = true;
            } else if (y < yDestino) {
                y += velocidad;
            } else if (y > yDestino) {
                y -= velocidad;
            }
        } else {
            // Ya alineado, mover solo horizontal hacia la izquierda
            x -= velocidad;
        }
    }*/
////////////////////////////////////
    
    public void mover() {
        if (tiempoCongelado > 0) {
            tiempoCongelado -= 1.0/60.0; // suponiendo tick cada 1/60 s aprox
            if (tiempoCongelado < 0) tiempoCongelado = 0;
            return;
        }

        if (!alineado) {
            if (Math.abs(y - yDestino) <= velocidad) {
                y = yDestino;
                alineado = true;
            } else if (y < yDestino) {
                y += velocidad;
            } else if (y > yDestino) {
                y -= velocidad;
            }
        } else {
            x -= velocidad;
        }
    }

    
    
    
    
    
    public void recibirImpacto() {
        vida--;
        if (vida <= 0) {
            activo = false;
        }
    }

    public void dibujar(Entorno e) {
        Color color = (vida == 2) ? Color.BLUE : Color.PINK;
        e.dibujarRectangulo(x, y, 40, 40, 0, color);
    }
	
	
	
	
	
		/*double x, y;
		double velocidad;
		boolean activo;
		int vida; 
		
		public Zombie(double x, double y) {
			this.x = x;
			this.y = y;
			this.velocidad = 0.5 + Math.random() * 0.3; // aleatoria
			this.activo = true;
			this.vida = 2; // necesita dos disparos para que muera 
		}
		public void mover() {
			x -= velocidad;
		}
		
		// hace la cuenta para restar la vida si hay impacto de alguna rosa
		public void recibirImpacto() {
			vida--;
			if (vida <= 0) {
				activo = false;
			}
		}
		
		public void dibujar(Entorno e) {
			// El color cambia si impacta una bala una vez 
					Color color = (vida == 2) ? Color.blue : Color.PINK; // hacemos que cambie de color si una bala mparta en el 
					e.dibujarRectangulo(x, y, 40, 40, 0, color);
				
		}*/
}

