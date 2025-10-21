package co.edu.poli.proyecto.model;

public class Mision {
    private String id;
    private String descripcion;
    private String fechaInicio;
    private String fechaFin;

    public Mision() {}

    public Mision(String id, String descripcion, String fechaInicio, String fechaFin) {
        this.id = id;
        this.descripcion = descripcion;
        this.fechaInicio = fechaInicio;
        this.fechaFin = fechaFin;
    }

    // Getters y Setters
    public String getId() { return id; }
    public void setId(String id) { this.id = id; }
    
    public String getDescripcion() { return descripcion; }
    public void setDescripcion(String descripcion) { this.descripcion = descripcion; }
    
    public String getFechaInicio() { return fechaInicio; }
    public void setFechaInicio(String fechaInicio) { this.fechaInicio = fechaInicio; }
    
    public String getFechaFin() { return fechaFin; }
    public void setFechaFin(String fechaFin) { this.fechaFin = fechaFin; }

    @Override
    public String toString() {
        return "Mision{id='" + id + "', descripcion='" + descripcion + 
               "', fechaInicio='" + fechaInicio + "', fechaFin='" + fechaFin + "'}";
    }
}