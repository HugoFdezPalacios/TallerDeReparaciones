package dwes.maven.main;

import dwes.maven.controlador.VistaTaller;
import dwes.maven.dbinit.DbInit;

public class TallerReparaciones {

	public static void main(String[] args) {
		
		 //Insertamos datos de prueba
		 DbInit.init();
		 
		//Creamos la vista y la iniciamos
		VistaTaller vista = new VistaTaller();
        vista.inicio();   // Inicia la aplicación
	}
}
