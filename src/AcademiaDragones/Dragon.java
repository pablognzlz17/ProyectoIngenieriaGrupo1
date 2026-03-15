package AcademiaDragones;

public class Dragon {
	private int ID;
	private String nombre;
	private String tipo;
	private int nivel;
	
	public Dragon(int ID,String nombre, String tipo, int nivel) {
		this.ID=ID;
		this.nombre=nombre;
		this.tipo=tipo;
		this.nivel=nivel;
	}
	
	public int getID() {
		return this.ID;
	}
	public void setID(int iD) {
		this.ID = iD;
	}
	public String getNombre() {
		return this.nombre;
	}
	public void setNombre(String nombre) {
		this.nombre = nombre;
	}
	public String getTipo() {
		return this.tipo;
	}
	public void setTipo(String tipo) {
		this.tipo = tipo;
	}
	public int getNivel() {
		return this.nivel;
	}
	public void setNivel(int nivel) {
		this.nivel = nivel;
	}
	
	@Override
	public String toString() {
		return "-ID "+this.ID+" ,nombre: "+ this.nombre+ " (" +this.tipo+ "), nivel: "+this.nivel;
	}
}
