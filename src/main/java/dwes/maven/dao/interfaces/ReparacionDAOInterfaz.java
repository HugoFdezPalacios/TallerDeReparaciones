package dwes.maven.dao.interfaces;

import java.util.ArrayList;
import java.util.List;
import java.util.OptionalDouble;

import dwes.maven.entidades.Reparacion;

public interface ReparacionDAOInterfaz {
	void insert(Reparacion r);
	void delete(Reparacion r);
	 ArrayList<Reparacion> listaReparaciones = new ArrayList<Reparacion>();
	List<Reparacion> findByEstado(String string);
	void update(Reparacion r);
	Reparacion findById(int id);
	ArrayList<Reparacion> findAll();
	 OptionalDouble costeMedio();

}
