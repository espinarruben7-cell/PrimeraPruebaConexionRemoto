package RER;

import java.util.Scanner;

public class Principal {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		Scanner in = new Scanner (System.in);
				
		System.out.println("Nombre: ");
		String nombre = in.nextLine();
		System.out.println("apellidos: ");
		String apellidos = in.nextLine();
		System.out.println("Fecha de nacimiento: ");
		String fechaNac = in.nextLine();

		Estudiante e1=new Estudiante(nombre,apellidos,fechaNac);
		
		Asignatura a1 = new Asignatura("Programación",9,"Primero");
		Asignatura a2 = new Asignatura("Entornos de Desarrollo",8,"Primero");
		Asignatura a3 = new Asignatura("Bases de Datos",7,"Primero");
		Asignatura a4 = new Asignatura("Programación de servicios y procesos",5,"Segundo");
		Asignatura a5 = new Asignatura("Programación multimedia y dispositivos móviles",10,"curso=Segundo");
		
		e1.newAsignatura(a1);
		e1.newAsignatura(a2);
		e1.newAsignatura(a3);
		e1.newAsignatura(a4);
		e1.newAsignatura(a5);
		
		System.out.println("Estudiante: "+e1.getNombre());
		System.out.println("Apellidos: "+e1.getApellidos());
		System.out.println("fechaNacimiento: "+e1.getFecha());
		System.out.println("Asignaturas: ");
		for(Asignatura a : e1.getLista1()) {
			System.out.println("Asignatura[ "+a.getNombre()+", nota = "+a.getNota()+", curso = "+a.getCurso()+"]");
		}
		System.out.println("Nota Media = "+e1.notaMedia());
	}

}
