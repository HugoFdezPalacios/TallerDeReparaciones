package dwes.maven.dbinit;

import java.time.LocalDate;
import java.util.List;

import dwes.maven.dao.DAOFactory;
import dwes.maven.dao.interfaces.ClienteDAOInterfaz;
import dwes.maven.dao.interfaces.ReparacionDAOInterfaz;
import dwes.maven.dao.interfaces.UsuarioDAOInterfaz;
import dwes.maven.dao.interfaces.VehiculoDAOInterfaz;
import dwes.maven.entidades.Cliente;
import dwes.maven.entidades.Reparacion;
import dwes.maven.entidades.Usuario;
import dwes.maven.entidades.Vehiculo;
import dwes.maven.utilities.PasswordUtils;

public class DbInit {
	private static int mecId;
    public static void init() {
        DAOFactory f = DAOFactory.getDAOFactory();
        UsuarioDAOInterfaz usuarioDAO = f.getUsuarioDAOInterfaz();
        ClienteDAOInterfaz clienteDAO = f.getCLienteDAOInterfaz();
        VehiculoDAOInterfaz vehiculoDAO = f.getVehiculoDAOInterfaz();
        ReparacionDAOInterfaz reparacionDAO = f.getReparacionDAOInterfaz();

        // ---------- USUARIOS ----------
        List<Usuario> users = usuarioDAO.findall();
        if (users.isEmpty()) {
            System.out.println("Insertando usuarios de prueba...");

            Usuario admin = new Usuario();
            admin.setDNI("00000000A");
            admin.setNombreUsuario("Administrador");
            admin.setPassword(PasswordUtils.hashPassword("admin123"));
            admin.setRol("ADMIN");
            usuarioDAO.insert(admin);

            Usuario mec = new Usuario();
            mec.setDNI("11111111B");
            mec.setNombreUsuario("Mecanico");
            mec.setPassword(PasswordUtils.hashPassword("mecanico123"));
            mec.setRol("MECANICO");
            usuarioDAO.insert(mec);
            
           
             mecId = mec.getIdUsuario();

            
        }

        // ---------- CLIENTES ----------
        List<Cliente> clientes = clienteDAO.findAll();
        if (clientes.isEmpty()) {
            System.out.println("Insertando clientes de prueba...");

            Cliente c1 = new Cliente();
            c1.setDni("12345678A");
            c1.setNombre("Juan Perez");
            c1.setTelefono(600123123);
            c1.setEmail("juan@example.com");
            clienteDAO.insert(c1);

            Cliente c2 = new Cliente();
            c2.setDni("87654321B");
            c2.setNombre("Maria Lopez");
            c2.setTelefono(699999999);
            c2.setEmail("maria@example.com");
            clienteDAO.insert(c2);
        }

        clientes = clienteDAO.findAll();

        // ---------- VEHÍCULOS ----------
        List<Vehiculo> vehs = vehiculoDAO.findall();
        if (vehs.isEmpty()) {
            System.out.println("Insertando vehículos de prueba...");

            Vehiculo v1 = new Vehiculo();
            v1.setMatricula("1234ABC");
            v1.setMarca("Toyota");
            v1.setModelo("Corolla");
            v1.setId_cliente(clientes.get(0).getId_cliente());
            vehiculoDAO.insert(v1);

            Vehiculo v2 = new Vehiculo();
            v2.setMatricula("5678DEF");
            v2.setMarca("Ford");
            v2.setModelo("Focus");
            v2.setId_cliente(clientes.get(1).getId_cliente());
            vehiculoDAO.insert(v2);
        }

        vehs = vehiculoDAO.findall();

        // ---------- REPARACIONES ----------
        List<Reparacion> reps = reparacionDAO.findAll();
        if (reps.isEmpty()) {
            System.out.println("Insertando reparaciones de prueba...");

            Reparacion r1 = new Reparacion();
            r1.setVehiculoId(vehs.get(0).getId_vehiculo());
            r1.setDescripcion("Cambio de aceite");
            r1.setFechaEntrada(LocalDate.now().minusDays(7));
            r1.setCosteEstimado(60);
            r1.setEstado("finalizada");
            r1.setMecanicoId(mecId);
            reparacionDAO.insert(r1);

            Reparacion r2 = new Reparacion();
            r2.setVehiculoId(vehs.get(1).getId_vehiculo());
            r2.setDescripcion("Revisión general");
            r2.setFechaEntrada(LocalDate.now().minusDays(3));
            r2.setCosteEstimado(120);
            r2.setEstado("en curso");
            r2.setMecanicoId(mecId);
            reparacionDAO.insert(r2);

            Reparacion r3 = new Reparacion();
            r3.setVehiculoId(vehs.get(1).getId_vehiculo());
            r3.setDescripcion("Sustitución de pastillas de freno");
            r3.setFechaEntrada(LocalDate.now().minusDays(1));
            r3.setCosteEstimado(90);
            r3.setEstado("pendiente");
            r3.setMecanicoId(mecId);
            reparacionDAO.insert(r3);
        }

        System.out.println("Datos iniciales listos.");
    }
}
