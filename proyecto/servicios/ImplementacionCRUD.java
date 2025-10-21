package co.edu.poli.proyecto.servicios;

import co.edu.poli.proyecto.model.Producto;

public class ImplementacionCRUD implements OperacionCRUD {
    private Producto[] productos;
    private int contador;

    public ImplementacionCRUD() {
        this.productos = new Producto[100]; // Capacidad inicial
        this.contador = 0;
    }

    @Override
    public String create(Producto p) {
        if (contador >= productos.length) {
            return "Error: Inventario lleno";
        }
        productos[contador++] = p;
        return "Producto creado exitosamente";
    }

    @Override
    public Producto[] read() {
        Producto[] resultado = new Producto[contador];
        System.arraycopy(productos, 0, resultado, 0, contador);
        return resultado;
    }

    @Override
    public Producto read(String serial) {
        for (int i = 0; i < contador; i++) {
            if (productos[i].getCodigo().equals(serial)) {
                return productos[i];
            }
        }
        return null;
    }

    @Override
    public String update(String serial, Producto p) {
        for (int i = 0; i < contador; i++) {
            if (productos[i].getCodigo().equals(serial)) {
                productos[i] = p;
                return "Producto actualizado exitosamente";
            }
        }
        return "Error: Producto no encontrado";
    }

    @Override
    public String delete(String serial) {
        for (int i = 0; i < contador; i++) {
            if (productos[i].getCodigo().equals(serial)) {
                // Desplazar elementos
                for (int j = i; j < contador - 1; j++) {
                    productos[j] = productos[j + 1];
                }
                productos[--contador] = null;
                return "Producto eliminado exitosamente";
            }
        }
        return "Error: Producto no encontrado";
    }

    public Producto[] getProductos() {
        return productos;
    }
}