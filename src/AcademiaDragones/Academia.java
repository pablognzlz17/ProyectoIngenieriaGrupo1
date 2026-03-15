package AcademiaDragones;

import AcademiaDragones.Dragon;
import java.util.ArrayList;

public class Academia {
	private ArrayList<Dragon> academia = new ArrayList<Dragon>();

	public Academia() {
		this.academia.add(new Dragon(1, "pikachu", "electricidad", 4));
		this.academia.add(new Dragon(2, "charmander", "fuego", 2));
		this.academia.add(new Dragon(3, "charizar", "fuego", 3));
		this.academia.add(new Dragon(4, "bulbasaur", "planta", 8));
	}

	public void crear(int ID, String nombre, String tipo, int nivel) {
		Dragon miDragon = new Dragon(ID, nombre, tipo, nivel);
		this.academia.add(miDragon);
	}

	public void mostrar() {
		for (Dragon dragon : this.academia) {
			System.out.println(dragon.toString());
		}
	}

	public void buscar(int ID) {
		for (Dragon dragon : this.academia) {
			if (dragon.getID() == ID) {
				System.out.println(dragon.toString());
				break;
			}
		}
	}

	public void borrar(int ID) {
		int posicionDragonAEliminar = -1;
		for (Dragon dragon : this.academia) {
			if (dragon.getID() == ID) {
				posicionDragonAEliminar = this.academia.indexOf(dragon);
			}
		}
		if (posicionDragonAEliminar > -1) {
			this.academia.remove(posicionDragonAEliminar);
			System.out.println("El dragón ha sido eliminado");
		} else {
			System.out.println("No existe dragón a eliminar");
		}
	}

	public void actualizar(int ID, String nombre, String tipo, int nivel) {
		int posicionDragonAActualizar = -1;
		for (Dragon dragon : this.academia) {
			if (dragon.getID() == ID) {
				posicionDragonAActualizar = this.academia.indexOf(dragon);
			}
		}
		if (posicionDragonAActualizar >= 0) {
			Dragon nuevoDragon = this.academia.get(posicionDragonAActualizar);
			nuevoDragon.setNombre(nombre);
			nuevoDragon.setTipo(tipo);
			nuevoDragon.setNivel(nivel);
			this.academia.set(posicionDragonAActualizar, nuevoDragon);
			System.out.println("El dragón ha sido actualizado");
		} else {
			System.out.println("el dragón no existe");
		}
	}

}
