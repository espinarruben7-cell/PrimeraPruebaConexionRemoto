package RER;

import java.util.ArrayList;

public class Estudiante {
	private ArrayList<Asignatura> lista1 = new ArrayList<>();
	private String nombre;
	private String apellidos;
	private String fecha;
	public Estudiante(String nombre, String apellidos, String fecha) {
		this.lista1 = lista1;
		this.nombre = nombre;
		this.apellidos = apellidos;
		this.fecha = fecha;
	}
	public void newAsignatura(Asignatura a) {
			lista1.add(a);
	}
	public double notaMedia() {
		int total=0;
		double i=0;
		//foreing para recorrer la lista
		for(Asignatura a : lista1) {
			//pedimos la nota de cada objeto de clase Asignatura y lo sumamos
			total=total+a.getNota();
			i++;
		}
		//lo dividimos entre el numero de asignaturas
		double media=total/i;
		return media;
	}
	public ArrayList<Asignatura> getLista1() {
		return lista1;
	}
	public String getNombre() {
		return nombre;
	}
	public String getApellidos() {
		return apellidos;
	}
	public String getFecha() {
		return fecha;
	}	
	
}
