package juego;


import java.awt.Color;
import java.awt.Image;
import java.util.Random;

import entorno.Entorno;
import entorno.Herramientas;
import entorno.InterfaceJuego;

public class Juego extends InterfaceJuego
{
	// El objeto Entorno que controla el tiempo y otros
		private Entorno entorno;
		private Tablero tablero;
		private Regalos []regalos;
		private Zombie[]zombie;
		//private Planta_Rosa[]planta_rosa;
		private Disparos[]disparo;
		private Avatares []avatares;
		private Avatares avatar_Seleccionado= null;
		
		// Variables y métodos propios de cada grupo
		// ...
		
		/////////////// Valores para el Tablero 10 columnas y 5 filas 
		private  int FILAS = 5;
		private  int COLUMNAS = 10;
		private  double ANCHO_CELDA = 70; // separación horizontal
		private  double ALTO_CELDA = 100; // separación vertical
		private  double X_INICIAL = 60;  // primera columna (izquierda)
		private  double Y_INICIAL = 60;  // primera fila (arriba)

		
		//////Imagenes
		private Image pasto;
		
		///// cantidad de zombies y cuantos van aparecer en la pantalla osea activos
		private int Max_Zombie =20;
		private int Zombie_Activos = 6;
		private int tiempo_Disparo =0; //para la planta rosa
		
	/////////////////////////////////////////////////////////////////////
		
		
		Juego()
		{
			// Inicializa el objeto entorno
			this.entorno = new Entorno(this, "LA NAVIDAD EN PELIGRO", 800, 600);
			//this.pasto = Herramientas.cargarImagen("imagenes/tablero.jpg");

			
			this.tablero = new Tablero (5,10,70,100,60,60);
			
			// Inicializar lo que haga falta para el juego
			// inicializamos los arrays que usamos
			regalos= new Regalos[5];			
			zombie = new Zombie[Max_Zombie];
			//planta_rosa= new Planta_Rosa[FILAS];
			disparo =new Disparos[500];
			/////avatares
			avatares = new Avatares[3];
			avatares[0] = new Avatares(150, 40, 1); // Rojo
			avatares[1] = new Avatares(250, 40, 2); // Cyan
			avatares[2] = new Avatares(350, 40, 3); // Naranja


			////Creacion de los regalos en el tablero ( ubicados en el centro, va eso espero)
			///////////////////////////////
			for (int i = 0; i < FILAS; i++) {
			    double x = tablero.getXCentroCelda(i, 0);
			    double y = tablero.getYCentroCelda(i, 0);
			    regalos[i] = new Regalos(x, y, 40, 40);
			}
			
			
		/////planta_rosa ( en la segunda columna, osea en la 1)
			/*for (int i = 0; i < FILAS; i++) {
				double x = tablero.getXCentroCelda(i, 1);
				double y = tablero.getYCentroCelda(i, 1);
				planta_rosa[i] = new Planta_Rosa(x, y);
				planta_rosa[i].activa = true;
			}*/
			
			
			
			
			
			
			
			
			
			// Inicia el juego!
			this.entorno.iniciar();
		}

		/**
		 * Durante el juego, el método tick() será ejecutado en cada instante y 
		 * por lo tanto es el método más importante de esta clase. Aquí se debe 
		 * actualizar el estado interno del juego para simular el paso del tiempo 
		 * (ver el enunciado del TP para mayor detalle).
		 */
		public void tick()
		{
			// Procesamiento de un instante de tiempo
			// ...
			// Se dibuja el fondo de 800x600 
			//entorno.dibujarImagen(pasto, 400, 300, 0, 4.0); // hay que cambiar imagen solo es prueba
			tablero.dibujar(entorno);
			// Texto
			entorno.cambiarFont("Arial", 20, Color.WHITE);
			entorno.escribirTexto("La navidad está en peligro", 200, 30);

			
			// Dibujar regalos
					for (Regalos r : regalos)
						if (r != null && r.activo)
							r.dibujar(entorno);

					// Crear zombies nuevos si faltan
					int activos = contarZombiesActivos();
					if (activos < Zombie_Activos) {
						crearZombiesAleatorios(Zombie_Activos - activos);
					}

					// Mover y dibujar zombies
					for (Zombie z : zombie) {
						if (z != null && z.activo) {
							z.mover();
							z.dibujar(entorno);

							// Si un zombie toca un regalo → se detiene
							for (Regalos r : regalos) {
								if (r != null && r.activo && Math.abs(z.x - r.x) < 30 && Math.abs(z.y - r.y) < 30) {
									r.activo = false;
									z.velocidad = 0;
									z.x = r.x;
									z.y = r.y;
								}
							}
						}
					}
					
					
					
					////////avatraes 
					
					
					// se Dibuja avatares 
					for (Avatares a : avatares)
					    if (a != null)
					        a.dibujar(entorno);

					// Selecciona  y arrastra
					if (entorno.sePresionoBoton(entorno.BOTON_IZQUIERDO)) {
					    for (Avatares a : avatares) {
					        if (!a.colocado && a.cursorDentro(entorno.mouseX(), entorno.mouseY())) {
					            avatar_Seleccionado = a;
					            a.seleccionado = true;
					        } else {
					            a.seleccionado = false;
					        }
					    }
					}

					if (entorno.estaPresionado(entorno.BOTON_IZQUIERDO) && avatar_Seleccionado != null) {
					    avatar_Seleccionado.situarse(entorno.mouseX(), entorno.mouseY());
					}

					if (!entorno.estaPresionado(entorno.BOTON_IZQUIERDO) && avatar_Seleccionado != null) {
					    double x = entorno.mouseX();
					    double y = entorno.mouseY();

					    // Intentar colocar en celda del tablero
					    for (int fila = 0; fila < FILAS; fila++) {
					        for (int col = 0; col < COLUMNAS; col++) {
					            double cx = tablero.getXCentroCelda(fila, col);
					            double cy = tablero.getYCentroCelda(fila, col);
					            if (Math.abs(x - cx) < ANCHO_CELDA / 2 && Math.abs(y - cy) < ALTO_CELDA / 2) {
					                avatar_Seleccionado.situarse(cx, cy);
					                avatar_Seleccionado.colocado = true;
					            }
					        }
					    }

					    avatar_Seleccionado.seleccionado = false;
					    avatar_Seleccionado = null;
					}

					//  Acciones de avatares colocados 
					tiempo_Disparo++;

					for (Avatares a : avatares) {
						 if (a != null && a.colocado && a.activo && a.tipo == 1) {
						        if (tiempo_Disparo % 50 == 0) { // dispara cada 50 tick
						            for (int j = 0; j < disparo.length; j++) {
						                if (disparo[j] == null || !disparo[j].activo) {
						                    disparo[j] = new Disparos(a.x + 20, a.y);
						                    break;
						                }
						            }
						        }
						    
						
					   // if (a != null && a.colocado && a.activo) { // esto no va 2 opcional
					        //if (a.tipo == 1 && tiempo_Disparo % 50 == 0) {
					            // Dispara en su fila: crea un disparo
					          //  for (Zombie z : zombie) {
					            //    if (z != null && z.activo && Math.abs(z.y - a.y) < ALTO_CELDA / 2 && z.x > a.x) {
					              //      z.recibirImpacto();
					                //    break; // dispara solo a un zombie a la vez
					               // }
					            //}
					        //}
					    	
					    	 // Crear disparo
					        for (int j = 0; j < disparo.length; j++) {
					            if (disparo[j] == null || !disparo[j].activo) {
					                disparo[j] = new Disparos(a.x + 20, a.y); // +20 para que salga del borde
					                break;
					            }
					        }
					    }
					    	else if (a.tipo == 2) {
					            // Congela zombies que toquen su celda
					            for (Zombie z : zombie) {
					                if (z != null && z.activo && Math.abs(z.x - a.x) < ANCHO_CELDA/2 && Math.abs(z.y - a.y) < ALTO_CELDA/2) {
					                    z.congelar(3); // 3 segundos
					                    a.activo = false; // el avatar desaparece
					                }
					            }
					        } else if (a.tipo == 3) {
					            // Explosión al tocar zombies
					            for (Zombie z : zombie) {
					                if (z != null && z.activo && Math.abs(z.x - a.x) < ANCHO_CELDA/2 && Math.abs(z.y - a.y) < ALTO_CELDA/2) {
					                    // eliminar zombies adyacentes
					                    for (Zombie z2 : zombie) {
					                        if (z2 != null && z2.activo &&
					                            Math.abs(z2.x - a.x) <= ANCHO_CELDA && Math.abs(z2.y - a.y) <= ALTO_CELDA) {
					                            z2.activo = false;
					                        }
					                    }
					                    a.activo = false;
					                }
					            }
					        }
					    ///////////////////
					    for (Disparos d : disparo) {
					        if (d != null && d.activo) {
					            d.mover();
					            d.dibujar(entorno);

					            // Colisión con zombies
					            for (Zombie z : zombie) {
					                if (z != null && z.activo && Math.abs(d.x - z.x) < 20 && Math.abs(d.y - z.y) < 20) {
					                    z.recibirImpacto();
					                    d.activo = false; // desaparece la bala al impactar
					                }
					            }
					            if (d.x >755)
					            	d.activo=false;
					        }
					    }
					    
					    
					    
					    
					    
					    //////////
					    
					    }
					}

					
					
					
					
					
					
					
					
					
					
					
					
					
					
					
					
					
					
					
					
					
					
					
					
					

					// Dibujar plantas
					/*for (Planta_Rosa p : planta_rosa)
						if (p != null && p.activa)
							p.dibujar(entorno);

					// Disparos automáticos
					tiempo_Disparo++;
					if (tiempo_Disparo % 50 == 0) {
						for (Planta_Rosa p : planta_rosa) {
							if (p != null && p.activa) {
								for (int j = 0; j < disparo.length; j++) {
									if (disparo[j] == null || !disparo[j].activo) {
										disparo[j] = p.disparar();
										break;
									}
								}
							}
						}
					}

					// Mover y dibujar disparos
					for (Disparos d : disparo) {
						if (d != null && d.activo) {
							d.mover();
							d.dibujar(entorno);

							for (Zombie z : zombie) {
								if (z != null && z.activo && Math.abs(d.x - z.x) < 20 && Math.abs(d.y - z.y) < 20) {
									z.recibirImpacto();
									d.activo = false;
								}
							}
							if (d.x > 800)
								d.activo = false;
						}
					}
				}*/
			
			
			
			
			
			
			
			
			
			
			
		
				
			
			
			
			
			
			
			
			
		
		///////////////////////////////////////////////7
		
		
		private int contarZombiesActivos() {
			int count = 0;
			for (Zombie z : zombie) {
				if (z != null && z.activo)
					count++;
			}
			return count;
		}
		
		
		
		

		
		

		private void crearZombiesAleatorios(int cantidad) {
		    int creados = 0;
		    int intentos = 0;
		    Random random = new Random();

		    while (creados < cantidad && intentos < 100) {
		        intentos++;

		        int direccion = random.nextInt(3); // como van a salir : 0=derecha, 1=arriba, 2=abajo
		        int fila = random.nextInt(FILAS);
		        int columna = 4+random.nextInt(COLUMNAS-4);// aca le estoy diciendo que aparezcan desde la columna 4

		        double yDestino = tablero.getYCentroCelda(fila, 0);
		        double x = 0;
		        double y = 0;

		        if (direccion == 0) { // derecha
		            x = 800 + random.nextDouble() * 400;
		            y = yDestino;
		        } else if (direccion == 1) { // arriba
		            x = tablero.getXCentroCelda(fila, columna);
		            y = -40 - random.nextDouble() * 60; // arriba del tablero
		        } else { // abajo del tablero
		            x = tablero.getXCentroCelda(fila, columna);
		            y = 600 + random.nextDouble() * 60; // debajo del tablerp
		        }

		        // Verificar superposición
		        boolean ocupado = false;
		        for (Zombie zExistente : zombie) {
		            if (zExistente != null && zExistente.activo) {
		                if (Math.abs(zExistente.x - x) < 50 && Math.abs(zExistente.y - y) < 50) {
		                    ocupado = true;
		                    break;
		                }
		            }
		        }

		        if (ocupado) continue;

		        // Buscar espacio libre en el arreglo
		        boolean creado = false; // es cuando se crea un zombie
		        for (int i = 0; i < zombie.length; i++) {
		            if (zombie[i] == null || !zombie[i].activo) {
		                zombie[i] = new Zombie(x, y, yDestino);
		                creados++;
		                creado = true;
		            }
		            if(creado) {
		            	i= zombie.length;
		            }
		        }
		    }
		}





	@SuppressWarnings("unused")
	public static void main(String[] args)
	{
		Juego juego = new Juego();
	}
}
