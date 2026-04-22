
import java.util.Scanner;

public class validacion {
public int validarEntero(Scanner sc){
    while (!sc.hasNextInt()) {
        System.out.println("Ingrese numero valido");
        sc.nextLine(); 
        }
        return sc.nextInt();
}

public int validarrango(int n1, int n2, int numero, Scanner sc){
    validacion m = new validacion();
    while (numero < n1 || numero > n2) {
        System.out.println("Por favor ingrese un rango de :" + n1 + " hasta " + n2);
        numero = m.validarEntero(sc);
    }
    return numero;
}
}
