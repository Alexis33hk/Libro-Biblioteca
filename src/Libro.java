import java.sql.SQLOutput;

public class Libro {
    private String nombre;
    private String autor;
    private double cantidad;
    private String estado;

    public Libro() {
    }

    public Libro(String nombre, String autor, double cantidad, String estado) {

        this.nombre = nombre;
        this.autor = autor;
        this.cantidad = cantidad;
        this.estado = estado;

    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public String getAutor() {
        return autor;
    }

    public void setAutor(String autor) {
        this.autor = autor;
    }

    public double getCantidad() {
        return cantidad;
    }

    public void setCantidad(double cantidad) {
        this.cantidad = cantidad;
    }

    public String getEstado() {
        return estado;
    }

    public void setEstado(String estado) {
        this.estado = estado;
    }

    @Override
    public String toString() {
        return "Libro{" +
                "nombre='" + nombre + '\'' +
                ", autor='" + autor + '\'' +
                ", cantidad=" + cantidad +
                ", estado='" + estado + '\'' +
                '}';
    }
    public void mostrarInformacion(){
        System.out.println("Nombre : "+this.getNombre());
        System.out.println("Autor  : "+this.getAutor());
        System.out.println("Activo o Prestado : "+this.getEstado());
        System.out.println("Cantidad :"+this.getCantidad());
    }
    public double cantlibros(){
        return (this.cantidad);

    }

    public void asignarcantidad(double c1){
        this.cantidad = c1;

    }
    public String estaActivo(double cantidadSolicitada){
        if(this.cantidad >= cantidadSolicitada){
            return "Activo";
        } else {
            return "Prestado o no existen suficientes ejemplares en la biblioteca ";
        }
    }



}




