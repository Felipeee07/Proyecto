package co.edu.poli.proyecto.model;

public class Proveedor {
    private String id;
    private String nombre;
    private String lugarOrigen;

    public Proveedor() {}

    public Proveedor(String id, String nombre, String lugarOrigen) {
        this.id = id;
        this.nombre = nombre;
        this.lugarOrigen = lugarOrigen;
    }

    // Getters y Setters
    public String getId() { return id; }
    public void setId(String id) { this.id = id; }
    
    public String getNombre() { return nombre; }
    public void setNombre(String nombre) { this.nombre = nombre; }
    
    public String getLugarOrigen() { return lugarOrigen; }
    public void setLugarOrigen(String lugarOrigen) { this.lugarOrigen = lugarOrigen; }

    @Override
    public String toString() {
        return "Proveedor{id='" + id + "', nombre='" + nombre + 
               "', lugarOrigen='" + lugarOrigen + "'}";
    }
}