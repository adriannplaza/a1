package examen;

public class Producto {
    // CAMBIAR ESTOS ATRIBUTOS SEGÚN LO QUE TE PIDAN
    private String codigo;
    private String nombre;
    private double precio;

    public Producto(String codigo, String nombre, double precio) {
        this.codigo = codigo;
        this.nombre = nombre;
        this.precio = precio;
    }

    // Getters necesarios para el XML
    public String getCodigo() { return codigo; }
    public String getNombre() { return nombre; }
    public double getPrecio() { return precio; }
}