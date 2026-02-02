package RER;

public class Asignatura {
	private String nombre;
	private int nota;
	private String curso;
	public Asignatura(String nombre, int nota, String curso) {
		this.nombre = nombre;
		this.nota = nota;
		this.curso = curso;
	}
	public int getNota() {
		return nota;
	}
	public void setNota(int nota) {
		this.nota = nota;
	}
	public String getNombre() {
		return nombre;
	}
	public void setNombre(String nombre) {
		this.nombre = nombre;
	}
	public String getCurso() {
		return curso;
	}
	public void setCurso(String curso) {
		this.curso = curso;
	}	
}
