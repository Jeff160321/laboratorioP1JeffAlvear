import java.util.Scanner;
public class ProgramacionLaboratorio {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        Generica<Estudiante> estudiantes = new Generica<>();
        Laboratorio laboratorio = new Laboratorio(1, "SISTEMA DE LABORATORIO", 2);
        int opcion;
        do {
            System.out.println("\n------MENÚ------");
            System.out.println("1. Registrar estudiante");
            System.out.println("2. Reservar laboratorio");
            System.out.println("3. Cancelar reserva");
            System.out.println("4. Ver estado del laboratorio");
            System.out.println("0. Salir");
            System.out.print("Seleccione una opción: ");
            opcion = sc.nextInt();
            switch (opcion) {
                case 1:
                    System.out.print("Ingresar CI: ");
                    int ci = sc.nextInt();
                    sc.nextLine();
                    System.out.print("Ingresar nombre: ");
                    String nombre = sc.nextLine();
                    System.out.print("Ingresar carrera: ");
                    String carrera = sc.nextLine();
                    System.out.print("Ingresar nivel: ");
                    int nivel = sc.nextInt();
                    Estudiante estudiante = new Estudiante(ci, nombre, carrera, nivel);
                    if (!estudiantes.existe(estudiante)) {
                        estudiantes.agregar(estudiante);
                        System.out.println("El estudiante ha registrado correctamente");
                    } else {
                        System.out.println("El estudiante ya se encuentra registrado");
                    }
                    break;
                case 2:
                    if (estudiantes.tamaño() == 0) {
                        System.out.println("No hay estudiantes registrados.");
                        break;
                    }
                    System.out.println("\nLista de estudiantes:");
                    for (Estudiante e : estudiantes.obtenerLista()) {
                        System.out.println(e);
                    }

                    System.out.print("Ingrese CI del estudiante: ");
                    int buscar = sc.nextInt();
                    boolean encontrado = false;
                    for (Estudiante e : estudiantes.obtenerLista()) {
                        if (e.getCi() == buscar) {
                            laboratorio.reservar(e);
                            encontrado = true;
                        }
                    }
                    if (!encontrado) {
                        System.out.println("Estudiante no encontrado.");
                    }
                    break;
                case 3:
                    laboratorio.cancelarReserva();
                    break;
                case 4:
                    laboratorio.verEstado();
                    break;
                case 0:
                    System.out.println("Salida exitosa");
                    break;
                default:
                    System.out.println("Opción invalida.");
            }
        } while (opcion != 0);
        sc.close();
    }
}