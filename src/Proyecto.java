public class Proyecto {
    private String nombre;
    private Usuario gestor;
    private Usuario[] programadoresAsignados;
    private Tarea[] tareas;
    private int numProgramadores;
    private int numTareas;

    public Proyecto(String nombre, Usuario gestor) {
        this.nombre = nombre;
        this.gestor = gestor;
        this.programadoresAsignados = new Usuario[10];
        this.tareas = new Tarea[20];
        this.numProgramadores = 0;
        this.numTareas = 0;
    }

    public String getNombre() {
        return nombre;
    }

    public Usuario getGestor() {
        return gestor;
    }

    public Usuario[] getProgramadoresAsignados() {
        return programadoresAsignados;
    }

    public int getNumProgramadores() {
        return numProgramadores;
    }

    public Tarea[] getTareas() {
        return tareas;
    }

    public int getNumTareas() {
        return numTareas;
    }

    public void agregarProgramador(Usuario programador) {
        if (programador.getRol().equals("PROGRAMADOR")) {
            programadoresAsignados[numProgramadores++] = programador;
        }
    }

    public void agregarTarea(Tarea tarea) {
        tareas[numTareas++] = tarea;
    }
}