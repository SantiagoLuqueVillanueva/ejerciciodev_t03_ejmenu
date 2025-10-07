import java.util.InputMismatchException;
import java.util.Scanner;

public class App {
    public static void main(String[] args) throws Exception {
        Scanner sc = new Scanner(System.in);
        System.err.println("1. Añadir usuarios");

        try{
            int opcion = sc.nextInt();
            System.out.println("Introduce tu nombre");
            sc.nextLine();
            String nombre = sc.nextLine();
            System.err.println("Tu nombre es:"+ nombre);
        }

        catch(InputMismatchException e){
            System.out.println("Por favor, introduce una opción");
        }

        catch(NumberFormatException e){
            System.out.println("Por favor, introduce un número");
        }

        catch(Exception e){
            System.out.println("Ha ocurrido un error inesperado");
        }
    }
}
