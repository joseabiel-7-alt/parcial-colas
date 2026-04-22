
import java.util.Queue;
import java.util.Scanner;


public class metodos {

    validacion v = new validacion();

    public Queue<objban> lban(Queue<objban> q, Scanner sc) {
        boolean preg = true;
        while (preg) {
            objban o = new objban();
            System.out.println("Ingrese un id:");
            int num1 = v.validarEntero(sc);
            o.setId(num1);
            System.out.println("Ingrese el nombre del usuario:");
            String nombre = sc.next();
            o.setNombre(nombre);
            System.out.println("Ingrese el tipo de servicio:");
            String servicio = sc.next();
            o.setTipoServicio(servicio);
            q.add(o);
            System.out.println("Fecha y hora de llegada: " + java.time.LocalDateTime.now());
            o.setHoradellegada(java.time.LocalDateTime.now());
            System.out.println("Atendido: " + o.getAtendido());
            o.setAtendido(false);

            System.out.println("¿Desea ingresar otro cliente? 1. Si 2. No");
            int num = v.validarEntero(sc);
             num = v.validarrango(1, 2, num, sc);
            sc.nextLine();
            if (num == 2) {
                preg = false;
            }
        }

        return q;


    }
    public Queue <objban> atender(Queue<objban> q, Queue<objban> atendidos){
        if (q.isEmpty()) {
            System.out.println("No hay usuarios");
                } else {
                    objban o = q.poll();
                    o.setAtendido(true);
                    atendidos.add(o);
                }
        return q;    
        }

    public Queue <objban> siguiente(Queue<objban> q){
        if (q.isEmpty()){
            System.out.println("no hay usuarios");
        } else {
            objban o = q.peek();
            System.out.println("Siguiente usuario:" + o.getNombre());
          
    }
    return q;
}    
    
    public void mostrar(Queue<objban> q){
        if (q.isEmpty()) {
            System.out.println("No hay usuarios en la cola.");
            }
            else{    
        for (objban o : q) {
            System.out.println("ID: " + o.getId());
            System.out.println("Nombre: " + o.getNombre());
            System.out.println("Tipo de servicio: " + o.getTipoServicio());
            System.out.println("Hora de llegada: " + o.getHoradellegada());
            System.out.println("Atendido: " + o.getAtendido());
            System.out.println("-----------------------------");
        }
    }

}
public void historial(Queue<objban> q,Queue<objban>atendidos){
     System.out.println("Usuarios pendientes:");
      if (q.isEmpty()) {
            System.out.println("No hay usuarios en la cola.");
            }
            else{    
        for (objban o : q) {
            System.out.println("ID: " + o.getId());
            System.out.println("Nombre: " + o.getNombre());
            System.out.println("Tipo de servicio: " + o.getTipoServicio());
            System.out.println("Hora de llegada: " + o.getHoradellegada());
            System.out.println("Atendido: " + o.getAtendido());
            System.out.println("-----------------------------");
        }
    }
    System.out.println("Usuarios atendidos:");
     if (atendidos.isEmpty()) {
            System.out.println("No hay usuarios atendidos.");
            }
            else{    
        for (objban o : atendidos) {
            System.out.println("ID: " + o.getId());
            System.out.println("Nombre: " + o.getNombre());
            System.out.println("Tipo de servicio: " + o.getTipoServicio());
            System.out.println("Hora de llegada: " + o.getHoradellegada());
            System.out.println("Atendido: " + o.getAtendido());
            System.out.println("-----------------------------");
        }
    }


}
}
