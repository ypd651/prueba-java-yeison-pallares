/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.campuslands.tienda.exception;

/**
 *
 * Producto duplicado exception
 */

public class ProductoDuplicadoException extends Exception {
    public ProductoDuplicadoException(String mensaje) {
        super(mensaje);
    }
}