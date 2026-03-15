package AcademiaDragones;

import java.util.Scanner;
import AcademiaDragones.Academia;
import AcademiaDragones.Dragon;

public class Principal {

	public Scanner sc = new Scanner(System.in);
	public Academia academia = new Academia();

	public int menu() {
		System.out.println("----------MENU----------");
		System.out.println("1. Añadir dragón");
		System.out.println("2. Mostrar todos los dragones");
		System.out.println("3. Buascar dragón por ID");
		System.out.println("4. Modificar dragón");
		System.out.println("5. Eliminar dragón");
		System.out.println("6. Salir");
		System.out.println("Elige una opcion: ");
		int opcion = sc.nextInt();
		sc.nextLine();

		return opcion;
	}

	public void crear() {
		System.out.println("Escribe el ID: ");
		int ID = sc.nextInt();
		sc.nextLine();
		System.out.println("Introduce el nombre: ");
		String nombre = sc.nextLine();
		System.out.println("Introduce el tipo: ");
		String tipo = sc.nextLine();
		System.out.println("Introduce el nivel: ");
		int nivel = sc.nextInt();
		sc.nextLine();
		this.academia.crear(ID, nombre, tipo, nivel);
		System.out.println("has creado un dragón");
	}

	public void buscar() {
		System.out.println("Escribe el ID: ");
		int ID = sc.nextInt();
		sc.nextLine();
		this.academia.buscar(ID);
	}

	public void eliminar() {
		System.out.println("Escribe el ID: ");
		int ID = sc.nextInt();
		sc.nextLine();
		this.academia.borrar(ID);
	}

	public void actualizar() {
		System.out.println("Escribe el ID a actualizar: ");
		int ID = sc.nextInt();
		sc.nextLine();
		System.out.println("Introduce el  nuevo nombre: ");
		String nombre = sc.nextLine();
		System.out.println("Introduce el nuevo tipo: ");
		String tipo = sc.nextLine();
		System.out.println("Introduce el nuevo nivel: ");
		int nivel = sc.nextInt();
		sc.nextLine();
		this.academia.actualizar(ID, nombre, tipo, nivel);
		System.out.println("has actualizado el dragón");
	}

	public static void main(String[] args) {
		Principal app = new Principal();
		boolean appEnEjecucion = true;
		int opcionSeleccionada;

		while (appEnEjecucion) {
			opcionSeleccionada = app.menu();
			switch (opcionSeleccionada) {
			case 1:
				app.crear();
				break;
			case 2:
				app.academia.mostrar();
				break;
			case 3:
				app.buscar();
				break;
			case 4:
				app.actualizar();
				break;
			case 5:
				app.eliminar();
				break;
			}

			if (opcionSeleccionada == 6) {
				appEnEjecucion = false;
				System.out.println("Has salido de la app");
			}

		}

	}

}
