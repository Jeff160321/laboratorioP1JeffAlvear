import java.util.LinkedList;
import java.util.Queue;
public class Laboratorio {
    private int id;
    private String nombre;
    private int capacidad;
    private int ocupados;
    private Queue<Estudiante> colaEspera;
    public Laboratorio(int id, String nombre, int capacidad) {
        this.id = id;
        this.nombre = nombre;
        this.capacidad = capacidad;
        this.ocupados = 0;
        this.colaEspera = new LinkedList<>();
    }
    public boolean reservar(Estudiante estudiante) {
        if (ocupados < capacidad) {
            ocupados++;
            System.out.println("Confirmacion de reserva para: " + estudiante.getNombre());
            return true;
        } else {
            colaEspera.add(estudiante);
            System.out.println("Laboratorio lleno. Agregado a cola de espera.");
            return false;
        }
    }
    public void cancelarReserva() {
        if (ocupados > 0) {
            ocupados--;
            System.out.println("Reserva cancelada.");
            if (!colaEspera.isEmpty()) {
                Estudiante siguiente = colaEspera.poll();
                ocupados++;
                System.out.println("Se asigno el turno a: " + siguiente.getNombre());
            }
        }
    }
    public void verEstado() {
        System.out.println("\n--- ESTADO DEL LABORATORIO ---");
        System.out.println("Nombre: " + nombre);
        System.out.println("Capacidad: " + capacidad);
        System.out.println("Ocupados: " + ocupados);
        System.out.println("En espera: " + colaEspera.size());
    }
}