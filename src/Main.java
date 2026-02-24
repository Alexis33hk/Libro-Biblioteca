import java.util.Scanner;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {

        Scanner teclado = new Scanner(System.in);

        Libro e1 = new Libro("Las mil perlas","Jose Rivera",5,"Activo");
        e1.mostrarInformacion();

        System.out.println("Ingrese la cantidad de libros que desea");
        double cantidadUsuario = teclado.nextDouble();
        System.out.println("El libro esta: " + e1.estaActivo(cantidadUsuario));


    }
}