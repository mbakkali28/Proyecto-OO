public class Tarea {
    private String descripcion;
    private Usuario programadorAsignado;
    private String estado;

    public Tarea(String descripcion, Usuario programadorAsignado) {
        this.descripcion = descripcion;
        this.programadorAsignado = programadorAsignado;
        this.estado = "PENDIENTE";
    }

    public String getDescripcion() {
        return descripcion;
    }

    public Usuario getProgramadorAsignado() {
        return programadorAsignado;
    }

    public String getEstado() {
        return estado;
    }

    public void setEstado(String estado) {
        this.estado = estado;
    }
}