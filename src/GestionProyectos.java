import java.util.Scanner;

public class GestionProyectos {

    private static Usuario[] listaUsuarios = new Usuario[10];
    private static int numUsuarios = 0;
    private static Proyecto[] listaProyectos = new Proyecto[10];
    private static int numProyectos = 0;
    private static Scanner scanner = new Scanner(System.in);

    public static void main(String[] args) {
        inicializarSistema();

        while (true) {
            System.out.print("\nIngrese su nombre de usuario: ");
            String nombreUsuario = scanner.nextLine();

            Usuario usuarioActual = buscarUsuarioPorNombre(nombreUsuario);

            if (usuarioActual != null) {
                System.out.println("Login exitoso");
                mostrarMenuSegunRol(usuarioActual);
            } else {
                System.out.println("Usuario no encontrado.");
            }
        }
    }

    private static void inicializarSistema() {
        listaUsuarios[numUsuarios++] = new Usuario("admin", "ADMINISTRADOR");
        listaUsuarios[numUsuarios++] = new Usuario("gestor1", "GESTOR");
        listaUsuarios[numUsuarios++] = new Usuario("dev1", "PROGRAMADOR");
        listaUsuarios[numUsuarios++] = new Usuario("dev2", "PROGRAMADOR");
    }

    private static Usuario buscarUsuarioPorNombre(String nombre) {
        for (int i = 0; i < numUsuarios; i++) {
            if (listaUsuarios[i].getNombre().equalsIgnoreCase(nombre)) {
                return listaUsuarios[i];
            }
        }
        return null;
    }

    private static Proyecto buscarProyectoPorNombre(String nombre) {
        for (int i = 0; i < numProyectos; i++) {
            if (listaProyectos[i].getNombre().equalsIgnoreCase(nombre)) {
                return listaProyectos[i];
            }
        }
        return null;
    }

    private static void mostrarMenuSegunRol(Usuario usuario) {
        String rol = usuario.getRol();
        if (rol.equals("ADMINISTRADOR")) {
            menuAdministrador();
        } else if (rol.equals("GESTOR")) {
            menuGestor(usuario);
        } else if (rol.equals("PROGRAMADOR")) {
            menuProgramador(usuario);
        }
    }

    private static void menuAdministrador() {
        int opcion = 0;
        while (opcion != 4) {
            System.out.println("1. Crear usuario");
            System.out.println("2. Eliminar usuario");
            System.out.println("3. Listar todos los usuarios");
            System.out.println("4. Cerrar sesión");
            System.out.print("Seleccione una opción: ");

            try {
                opcion = Integer.parseInt(scanner.nextLine());
            } catch (NumberFormatException e) {
                opcion = 0;
            }

            if (opcion == 1) crearUsuario();
            else if (opcion == 2) eliminarUsuario();
            else if (opcion == 3) listarTodosLosUsuarios();
            else if (opcion == 4) System.out.println("Cerrando sesión...");
            else System.out.println("Opción no válida.");
        }
    }

    private static void menuGestor(Usuario gestor) {
        int opcion = 0;
        while (opcion != 7) {
            System.out.println("1. Crear proyecto");
            System.out.println("2. Listar mis proyectos");
            System.out.println("3. Listar programadores del sistema");
            System.out.println("4. Asignar programador a un proyecto");
            System.out.println("5. Listar programadores de un proyecto");
            System.out.println("6. Crear tarea en un proyecto");
            System.out.println("7. Cerrar sesión");
            System.out.print("Seleccione una opción: ");

            try {
                opcion = Integer.parseInt(scanner.nextLine());
            } catch (NumberFormatException e) {
                opcion = 0;
            }

            if (opcion == 1) crearProyecto(gestor);
            else if (opcion == 2) listarProyectosDelGestor(gestor);
            else if (opcion == 3) listarProgramadores();
            else if (opcion == 4) asignarProgramadorAProyecto(gestor);
            else if (opcion == 5) listarProgramadoresDeProyecto(gestor);
            else if (opcion == 6) crearTareaEnProyecto(gestor);
            else if (opcion == 7) System.out.println("Cerrando sesión...");
            else System.out.println("Opción no válida.");
        }
    }

    private static void menuProgramador(Usuario programador) {
        int opcion = 0;
        while (opcion != 4) {
            System.out.println("1. Consultar mis proyectos asignados");
            System.out.println("2. Consultar mis tareas en un proyecto");
            System.out.println("3. Cambiar una tarea a finalizads");
            System.out.println("4. Cerrar sesión");
            System.out.print("Seleccione una opción: ");

            try {
                opcion = Integer.parseInt(scanner.nextLine());
            } catch (NumberFormatException e) {
                opcion = 0;
            }

            if (opcion == 1) consultarProyectosAsignados(programador);
            else if (opcion == 2) consultarTareasDeUnProyecto(programador);
            else if (opcion == 3) marcarTareaComoFinalizada(programador);
            else if (opcion == 4) System.out.println("Cerrando sesión...");
            else System.out.println("Opción no válida.");
        }
    }

    private static void crearUsuario() {

        System.out.print("Ingrese el nombre del nuevo usuario: ");
        String nombre = scanner.nextLine();
        if (buscarUsuarioPorNombre(nombre) != null) {
            System.out.println("Ya existe un usuario con ese nombre.");
            return;
        }

        System.out.print("Ingrese el rol (GESTOR o PROGRAMADOR): ");
        String rol = scanner.nextLine().toUpperCase();

        if (rol.equals("GESTOR") || rol.equals("PROGRAMADOR")) {
            listaUsuarios[numUsuarios++] = new Usuario(nombre, rol);
            System.out.println("Usuario creado exitosamente.");
        } else {
            System.out.println("Rol no válido.");
        }
    }

    private static void eliminarUsuario() {
        System.out.print("Ingrese el nombre del usuario a eliminar: ");
        String nombre = scanner.nextLine();
        if (nombre.equalsIgnoreCase("admin")) {
            System.out.println("No se puede eliminar al administrador.");
            return;
        }

        int numAEliminar = -1;
        for (int i = 0; i < numUsuarios; i++) {
            if (listaUsuarios[i].getNombre().equalsIgnoreCase(nombre)) {
                numAEliminar = i;
                break;
            }
        }

        if (numAEliminar != -1) {
            for (int i = numAEliminar; i < numUsuarios - 1; i++) {
                listaUsuarios[i] = listaUsuarios[i + 1];
            }
            numUsuarios--;
            listaUsuarios[numUsuarios] = null;
            System.out.println("Usuario eliminado.");
        } else {
            System.out.println("No se encontró un usuario con ese nombre.");
        }
    }

    private static void listarTodosLosUsuarios() {
        System.out.println("\n USUARIOS:");
        for (int i = 0; i < numUsuarios; i++) {
            System.out.println(listaUsuarios[i].getNombre());
        }
    }

    private static void crearProyecto(Usuario gestor) {
        if (numProyectos == listaProyectos.length) {
            System.out.println("Capacidad máxima de proyectos alcanzada.");
            return;
        }
        System.out.print("Ingrese el nombre del nuevo proyecto: ");
        String nombreProyecto = scanner.nextLine();
        listaProyectos[numProyectos++] = new Proyecto(nombreProyecto, gestor);
        System.out.println("Proyecto creado.");
    }

    private static void listarProyectosDelGestor(Usuario gestor) {
        System.out.println("\n MIS PROYECTOS:");
        boolean encontrados = false;
        for (int i = 0; i < numProyectos; i++) {
            if (listaProyectos[i].getGestor().getNombre().equals(gestor.getNombre())) {
                System.out.println(listaProyectos[i].getNombre());
                encontrados = true;
            }
        }
        if (!encontrados) {
            System.out.println("No tienes ningún proyecto asignado.");
        }
    }

    private static void listarProgramadores() {
        System.out.println("\nPROGRAMADORES:");
        for (int i = 0; i < numUsuarios; i++) {
            if (listaUsuarios[i].getRol().equals("PROGRAMADOR")) {
                System.out.println(listaUsuarios[i].getNombre());
            }
        }
    }

    private static void asignarProgramadorAProyecto(Usuario gestor) {
        System.out.print("Nombre del proyecto al que asignar: ");
        String nombreProyecto = scanner.nextLine();
        Proyecto proyecto = buscarProyectoPorNombre(nombreProyecto);

        if (proyecto != null && proyecto.getGestor().getNombre().equals(gestor.getNombre())) {
            System.out.print("Nombre del programador a asignar: ");
            String nombreProg = scanner.nextLine();
            Usuario programador = buscarUsuarioPorNombre(nombreProg);

            if (programador != null && programador.getRol().equals("PROGRAMADOR")) {
                proyecto.agregarProgramador(programador);
                System.out.println("Programador asignado correctamente.");
            } else {
                System.out.println("Programador no encontrado");
            }
        } else {
            System.out.println("Proyecto no encontrado o no es tuyo.");
        }
    }

    private static void listarProgramadoresDeProyecto(Usuario gestor) {
        System.out.print("Nombre del proyecto a consultar: ");
        String nombreProyecto = scanner.nextLine();
        Proyecto proyecto = buscarProyectoPorNombre(nombreProyecto);

        if (proyecto != null && proyecto.getGestor().getNombre().equals(gestor.getNombre())) {
            System.out.println("\nPROGRAMADORES:");
            Usuario[] programadores = proyecto.getProgramadoresAsignados();
            int total = proyecto.getNumProgramadores();
            if (total == 0) {
                System.out.println("No hay programadores en este proyecto.");
                return;
            }
            for(int i = 0; i < total; i++){
                System.out.println(programadores[i].getNombre());
            }
        } else {
            System.out.println("Proyecto no encontrado o no es tuyo.");
        }
    }

    private static void crearTareaEnProyecto(Usuario gestor) {
        System.out.print("Nombre del proyecto donde crear la tarea: ");
        String nombreProyecto = scanner.nextLine();
        Proyecto proyecto = buscarProyectoPorNombre(nombreProyecto);

        if (proyecto != null && proyecto.getGestor().getNombre().equals(gestor.getNombre())) {
            if (proyecto.getNumProgramadores() == 0) {
                System.out.println("No hay programadores en el proyecto para asignar tareas.");
                return;
            }

            System.out.print("Nombre del programador para la tarea: ");
            String nombreProg = scanner.nextLine();
            Usuario programadorAsignado = null;

            for(int i=0; i < proyecto.getNumProgramadores(); i++){
                if(proyecto.getProgramadoresAsignados()[i].getNombre().equalsIgnoreCase(nombreProg)){
                    programadorAsignado = proyecto.getProgramadoresAsignados()[i];
                    break;
                }
            }

            if (programadorAsignado != null) {
                System.out.print("Descripción de la nueva tarea: ");
                String descTarea = scanner.nextLine();
                Tarea nuevaTarea = new Tarea(descTarea, programadorAsignado);
                proyecto.agregarTarea(nuevaTarea);
                System.out.println("Tarea creada y asignada.");
            } else {
                System.out.println("El programador no está en este proyecto.");
            }
        } else {
            System.out.println("Proyecto no encontrado o es tuyo.");
        }
    }

    private static void consultarProyectosAsignados(Usuario programador) {
        System.out.println("\nTUS PROYECTOS ASIGNADOS:");
        boolean encontrados = false;
        for (int i = 0; i < numProyectos; i++) {
            Proyecto p = listaProyectos[i];
            for (int j = 0; j < p.getNumProgramadores(); j++) {
                if (p.getProgramadoresAsignados()[j].getNombre().equals(programador.getNombre())) {
                    System.out.println(p);
                    encontrados = true;
                    break;
                }
            }
        }
        if(!encontrados) System.out.println("No estás en ningún proyecto.");
    }

    private static void consultarTareasDeUnProyecto(Usuario programador) {
        System.out.print("Nombre del proyecto a consultar: ");
        String nombreProyecto = scanner.nextLine();
        Proyecto proyecto = buscarProyectoPorNombre(nombreProyecto);

        if (proyecto != null) {
            System.out.println("\nTUS TAREAS:");
            boolean encontrados = false;
            Tarea[] tareas = proyecto.getTareas();
            for(int i = 0; i < proyecto.getNumTareas(); i++){
                if(tareas[i].getProgramadorAsignado().getNombre().equals(programador.getNombre())){
                    System.out.println(tareas[i]);
                    encontrados = true;
                }
            }
            if(!encontrados) System.out.println("No tienes tareas en este proyecto.");
        } else {
            System.out.println("Proyecto no encontrado.");
        }
    }

    private static void marcarTareaComoFinalizada(Usuario programador) {
        System.out.print("Nombre del proyecto de la tarea: ");
        String nombreProyecto = scanner.nextLine();
        Proyecto proyecto = buscarProyectoPorNombre(nombreProyecto);

        if (proyecto != null) {
            System.out.print("Nombre de la tarea a finalizar: ");
            String descTarea = scanner.nextLine();

            boolean encontrada = false;
            Tarea[] tareas = proyecto.getTareas();
            for (int i = 0; i < proyecto.getNumTareas(); i++) {
                Tarea t = tareas[i];
                if (t.getProgramadorAsignado().getNombre().equals(programador.getNombre()) &&
                        t.getDescripcion().equalsIgnoreCase(descTarea) &&
                        t.getEstado().equals("PENDIENTE"))
                {
                    t.setEstado("FINALIZADA");
                    System.out.println("Tarea Finalizada.");
                    encontrada = true;
                    break;
                }
            }
            if (!encontrada) {
                System.out.println("No se encontró esa tarea pendiente a tu nombre.");
            }
        } else {
            System.out.println("Proyecto no encontrado.");
        }
    }
}