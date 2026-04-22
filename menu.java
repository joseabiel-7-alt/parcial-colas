
import java.util.LinkedList;
import java.util.Queue;
import java.util.Scanner;

public class menu {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        Queue<objban> q = new LinkedList<>();
        Queue<objban> atendidos = new LinkedList<>();
        metodos l = new metodos();
        validacion k = new validacion();
        boolean tx = true;
        while (tx) {
            System.out.println("INICIO");
            System.out.println("Que desea hacer:");
            System.out.println("1: Ingresar usuario:");
            System.out.println("2: Usuario antendido:");
            System.out.println("3: Siguiente usuario: ");
            System.out.println("4: Ver penientes:");
            System.out.println("5: Historial: ");
            System.out.println("6: Salir: ");
            int opt = k.validarEntero(scanner);
            int num = k.validarrango(1, 6, opt, scanner);
            scanner.nextLine();

            switch (opt) {
                case 1:
                        q = l.lban(q, scanner);
                    break;
                case 2:
                         l.atender(q, atendidos);
                    break;
                case 3:
                        l.siguiente(q);
                    break;
                case 4:
                        l.mostrar(q);
                       
                    break;
                case 5:
                      l.historial(q, atendidos);

                    break;
                case 6:         
                    System.out.println("Saliendo...");

                    tx = false;
                    break;
                default:
                    System.out.println("Opcion invalida.");
                    break;
            }

        }
    }

}
