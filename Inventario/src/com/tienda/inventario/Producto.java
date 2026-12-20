package com.tienda.inventario;

public class Producto {
    //Atributos
    private String identificador;
    private String categoria;
    private String nombre;
    private double precio;
    private int cantidad;

    //Constructor
    public Producto(String identificador,String categoria, String nombre, double precio, int cantidad){
        if (identificador.isBlank()||identificador == null){
            throw new IllegalArgumentException("El idenntificador no puede estar vacío");
        }
        if (categoria.isBlank()||categoria==null){
            throw new IllegalArgumentException("La categoría no puede estar vacía");
        }
        if (nombre.isBlank()||nombre==null){
            throw new IllegalArgumentException("El nombre no puede estar vacío");
        }
        if (precio<0){
            throw new IllegalArgumentException("El precio no puede ser menor a cero");
        }
        if (cantidad<0){
            throw new IllegalArgumentException("La cantidad no puede ser menor a cero");
        }
        this.identificador = identificador;
        this.categoria = categoria;
        this.nombre = nombre;
        this.precio = precio;
        this.cantidad = cantidad;
    }
    //Getters
    public String getIdentificador(){
        return this.identificador;
    }
    public String getNombre(){
        return this.nombre;
    }
    public double getPrecio(){
        return this.precio;
    }
    public int getCantidad(){
        return this.cantidad;
    }
    public String getCategoria(){
        return this.categoria;
    }
    //Setters
    public void setIdentificador(String identificador){
        this.identificador = identificador;
    }
    public void setNombre(String nombre){
        this.nombre = nombre;
    }
    public void setPrecio(double precio){
        this.precio = precio;
    }

    public void setCantidad(int cantidad) {
        this.cantidad = cantidad;
    }

    public void setCategoria(String categoria) {
        this.categoria = categoria;
    }
}


