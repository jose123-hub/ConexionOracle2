import java.util.Scanner;

public class Main {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        AlumnoDAO alumnoDAO = new AlumnoDAO();

        while (true) {
            System.out.println("\n===== MENÚ ALUMNOS =====");
            System.out.println("1 Insertar alumno");
            System.out.println("2 Actualizar alumno");
            System.out.println("3 Eliminar alumno");
            System.out.println("4 Visualizar alumnos");
            System.out.println("5 Salir");
            System.out.print("Seleccione una opción: ");

            int opcion = sc.nextInt();
            sc.nextLine();

            if (opcion == 1) {
                System.out.print("ID: ");
                int id = sc.nextInt();
                sc.nextLine();
                System.out.print("Nombres: ");
                String nom = sc.nextLine();
                System.out.print("Apellidos: ");
                String ape = sc.nextLine();
                System.out.print("Grado: ");
                String grado = sc.nextLine();
                Alumno a = new Alumno(id, nom, ape, grado);
                alumnoDAO.insertar(a);
            } else if (opcion == 2) {
                System.out.print("ID del alumno a actualizar: ");
                int id = sc.nextInt();
                sc.nextLine();
                System.out.print("Nombres: ");
                String nom = sc.nextLine();
                System.out.print("Apellidos: ");
                String ape = sc.nextLine();
                System.out.print("Nuevo grado: ");
                String grado = sc.nextLine();
                Alumno a = new Alumno(id, nom, ape, grado);
                alumnoDAO.actualizar(a);
            } else if (opcion == 3) {
                System.out.print("ID del alumno a eliminar: ");
                int id = sc.nextInt();
                sc.nextLine();
                alumnoDAO.eliminar(id);
            } else if (opcion == 4) {
                alumnoDAO.listar();
            } else if (opcion == 5) {
                System.out.println("Saliendo del programa");
                break;
            } else {
                System.out.println("Opción inválida.");
            }
        }
    }
}