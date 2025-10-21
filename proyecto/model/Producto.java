package co.edu.poli.proyecto.model;

public class Producto {
    private String codigo;
    private String nombre;
    private String fechaCaducidad;
    private int cantidad;

    public Producto() {}

    public Producto(String codigo, String nombre, String fechaCaducidad, int cantidad) {
        this.codigo = codigo;
        this.nombre = nombre;
        this.fechaCaducidad = fechaCaducidad;
        this.cantidad = cantidad;
    }

    public boolean esCaducado() {
        return false;
    }

    public String getCodigo() { return codigo; }
    public void setCodigo(String codigo) { this.codigo = codigo; }
    
    public String getNombre() { return nombre; }
    public void setNombre(String nombre) { this.nombre = nombre; }
    
    public String getFechaCaducidad() { return fechaCaducidad; }
    public void setFechaCaducidad(String fechaCaducidad) { this.fechaCaducidad = fechaCaducidad; }
    
    public int getCantidad() { return cantidad; }
    public void setCantidad(int cantidad) { this.cantidad = cantidad; }

    @Override
    public String toString() {
        return "Producto{codigo='" + codigo + "', nombre='" + nombre + 
               "', fechaCaducidad='" + fechaCaducidad + "', cantidad=" + cantidad + "}";
    }
}