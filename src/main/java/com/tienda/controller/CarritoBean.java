package com.tienda.controller;

import com.tienda.model.Producto;
import javax.enterprise.context.SessionScoped;
import javax.inject.Named;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.List;

@Named("carritoBean")
@SessionScoped
public class CarritoBean implements Serializable {

    private List<Producto> productos = new ArrayList<>();
    private Producto nuevo = new Producto();
    private Producto productoEditando; // producto que se está editando

    // Agregar producto nuevo
    public void agregar() {
        if (nuevo.getCodigo() != null && !nuevo.getCodigo().isEmpty()) {
            productos.add(new Producto(
                nuevo.getCodigo(),
                nuevo.getNombre(),
                nuevo.getStock(),
                nuevo.getPrecio()
            ));
            nuevo = new Producto(); // limpiar formulario
        }
    }

    // Eliminar producto del carrito
    public void eliminar(Producto p) {
        productos.remove(p);
    }

    // Activar modo edición
    public void editar(Producto p) {
        productoEditando = p;
    }

    // Guardar cambios y salir de modo edición
    public void guardar() {
        productoEditando = null;
    }

    // Verificar si el producto está siendo editado
    public boolean estaEditando(Producto p) {
        return productoEditando != null && productoEditando.equals(p);
    }

    // Getter necesario para CDI
    public Producto getProductoEditando() {
        return productoEditando;
    }

    // Getters y setters
    public List<Producto> getProductos() { return productos; }
    public Producto getNuevo() { return nuevo; }
    public void setNuevo(Producto nuevo) { this.nuevo = nuevo; }
}
