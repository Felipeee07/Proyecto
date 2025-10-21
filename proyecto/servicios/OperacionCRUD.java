package co.edu.poli.proyecto.servicios;

import co.edu.poli.proyecto.model.Producto;

public interface OperacionCRUD {
    String create(Producto p);
    Producto[] read();
    Producto read(String serial);
    String update(String serial, Producto p);
    String delete(String serial);
}