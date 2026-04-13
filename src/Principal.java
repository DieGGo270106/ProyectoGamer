import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class Principal {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		Scanner lectura = null;
		
		int menuPrin, subMenu, indice;
		String nombre, genero, plataforma;
		double precio;
		
		Videojuegos videojuego;
		
		List<Videojuegos> lista = new ArrayList<Videojuegos>();
		
		do {
			System.out.println("MENU PRINCIPAL");
			System.out.println("1-----Alta");
			System.out.println("2-----Mostrar");
			System.out.println("3-----Buscar");
			System.out.println("4-----Editar");
			System.out.println("5-----Eliminar");
			System.out.println("6-----Salir");
			
			lectura = new Scanner(System.in);
			menuPrin = lectura.nextInt();
			
			switch (menuPrin) {
			case 1:
				try {
					System.out.println("Introduce el nombre del juego");
					lectura = new Scanner(System.in);
					nombre = lectura.nextLine();
					
					System.out.println("Introduce el genero del juego");
					lectura = new Scanner(System.in);
					genero = lectura.nextLine();
					
					System.out.println("Introduce la plataforma del videojuego");
					lectura = new Scanner(System.in);
					plataforma = lectura.nextLine();
					
					System.out.println("Introduce el precio");
					lectura = new Scanner(System.in);
					precio = lectura.nextDouble();
				
					videojuego = new Videojuegos(nombre, genero, plataforma, precio);
					
					lista.add(videojuego);
					System.out.println("Se guardo correctamente");
				} catch (Exception e) {
					// TODO: handle exception
				}
				break;

			case  2:
				
				System.out.println(lista);
				break;
			case  3:
				if(lista.size() > 0) {
				try {
					System.out.println("Ingresa el indice del registro a buscar");
					lectura = new Scanner(System.in);
					indice = lectura.nextInt();
					
					videojuego = lista.get(indice);
					System.out.println("Se encontro " + videojuego);
					
				} catch (Exception e) {
					// TODO: handle exception
					System.out.println("Ese indice no existe");
				}
				}else
					System.out.println("No hay registros para buscar");
				break;
			case  4:
				if(lista.size() > 0) {
				try {
					System.out.println("Ingresa el indice del registro a editar");
					lectura = new Scanner(System.in);
					indice = lectura.nextInt();
					
					//Buscar
					videojuego = lista.get(indice);
					System.out.println("Se encontro el registro " + videojuego.getNombre());
					
					do {
						System.out.println("SUBMENU PARA EDITAR");
						System.out.println("1---Nombre");
						System.out.println("2---Precio");
						System.out.println("3---Regresar");
						
						lectura = new Scanner(System.in);
						subMenu = lectura.nextInt();
						switch (subMenu) {
						case 1:
							System.out.println("Ingrese el nuevo nombre");
							lectura = new Scanner(System.in);
							nombre = lectura.nextLine();
							
							//Actualizar
							videojuego.setNombre(nombre);
							System.out.println("Se edito");
							break;

						case 2:
							System.out.println("Ingrese el nuevo precio");
							lectura = new Scanner(System.in);
							precio = lectura.nextDouble();
							
							//Actualizar
							videojuego.setPrecio(precio);
							System.out.println("Se edito");
							break;
						}
					} while (subMenu < 3);
					
					
					
				} catch (Exception e) {
					// TODO: handle exception
					System.out.println("Ese indice no existe");
				}
				}else
					System.out.println("No hay registros en la lista para editar");
				break;
			case  5:
				try {
					System.out.println("Ingrese el indice del registro a eliminar");
					lectura = new Scanner(System.in);
					indice = lectura.nextInt();
					
					lista.remove(indice);
					System.out.println("Se elimino el registro");
				} catch (Exception e) {
					// TODO: handle exception
					System.out.println("No existe ese indice");
				}
				break;
			case  6:
				break;
			}
		} while (menuPrin < 6);
		

	}

}
