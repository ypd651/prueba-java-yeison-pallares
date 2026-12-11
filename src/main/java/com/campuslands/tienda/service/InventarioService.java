/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.campuslands.tienda.service;
import com.campuslands.tienda.exception.ProductoDuplicadoException;
import com.campuslands.tienda.exception.ProductoNoEncontradoException;
import com.campuslands.tienda.exception.StockInsuficienteException;
import com.campuslands.tienda.model.Categoria;
import com.campuslands.tienda.model.Producto;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

/**
 *
 * Services, mente
 */

public class InventarioService {
    // Crea el libro
    private final Map<String, Producto> productos = new LinkedHashMap<>();
    
    // Aniadir un producto
    public void agregarProducto(Producto p) throws ProductoDuplicadoException {
        if (p == null) {
            throw new IllegalArgumentException("el producto no puede ser nulo");
        }
        String clave = p.getCodigo().toUpperCase();
        if (productos.containsKey(clave)) {
            throw new ProductoDuplicadoException(
                    "Ya existe este producto, codigo: " + p.getCodigo());
        }
        productos.put(clave, p);
    }
    
    // Filtrar por codigo
    public Producto buscarPorCodigo(String codigo) throws ProductoNoEncontradoException {
        if (codigo == null || codigo.isBlank()) {
            throw new ProductoNoEncontradoException("Debe indicar un código válido.");
        }
        Producto encontrado = productos.get(codigo.trim().toUpperCase());
        if (encontrado == null) {
            throw new ProductoNoEncontradoException(
                    "No se encontro ningun producto con ese codigo: " + codigo);
        }
        return encontrado;
    }
    
    // Mostrar todos los productos
    public List<Producto> listarProductos() {
        return new ArrayList<>(productos.values());
    }
    
    // Filtrar productos por categoria
    public List<Producto> listarPorCategoria(Categoria c) {
        if (c == null) {
            throw new IllegalArgumentException("La categoría no puede ser nula.");
        }
        List<Producto> resultado = new ArrayList<>();
        for (Producto p : productos.values()) {
            if (p.getCategoria() == c) {
                resultado.add(p);
            }
        }
        return resultado;
    }
    
    // Actualizar la cantidad de stock
    public void actualizarStock(String codigo, int cantidad)
            throws ProductoNoEncontradoException, StockInsuficienteException {
        Producto p = buscarPorCodigo(codigo);
        // Calcula el residuo
        int nuevoStock = p.getStock() + cantidad;
        if (nuevoStock < 0) {
            throw new StockInsuficienteException(
                    "No hay stock suficiente de " + p.getNombre()
                    + ". Stock actual: " + p.getStock());
        }
        p.setStock(nuevoStock);
    }
    
    // Eliminar un producto
    public void eliminarProducto(String codigo) throws ProductoNoEncontradoException {
        // Valida si existe primero
        Producto existente = buscarPorCodigo(codigo);
        
        productos.remove(existente.getCodigo().toUpperCase());
    }
    public List<Producto> productosConStockBajo(int minimo) {
        List<Producto> resultado = new ArrayList<>();
        
        // Si el stock es menor al minimo
        for (Producto p : productos.values()) {
            if (p.getStock() < minimo) {
                resultado.add(p);
            }
        }
        return resultado;
    }
    
    // Calcular total
    public double valorTotalInventario() {
        double total = 0;
        
        // Calculo
        for (Producto p : productos.values()) {
            total += p.getPrecio() * p.getStock();
        }
        return total;
    }
}