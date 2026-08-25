import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        Scanner teclado = new Scanner(System.in);

        Colaprioridad sala = new Colaprioridad(5);

        int opcion = 0;

        do {

            try {

                System.out.println("\n===== HOSPITAL =====");
                System.out.println("1. Agregar paciente");
                System.out.println("2. Atender paciente");
                System.out.println("3. Mostrar pacientes en espera");
                System.out.println("4. Salir");
                System.out.print("Elige una opcion: ");

                // Validar que la opcion sea un numero
                if (teclado.hasNextInt()) {

                    opcion = teclado.nextInt();
                    teclado.nextLine();

                } else {

                    System.out.println("Error: debes escribir un numero.");
                    teclado.nextLine();
                    continue;
                }

                switch (opcion) {

                    case 1:

                        // Verificar si hay espacio
                        if (sala.estaLlena()) {
                            System.out.println(
                                "Error: sala llena. No se pueden agregar mas pacientes."
                            );
                            break;
                        }

                        System.out.println("\n--- Agregar paciente ---");

                        System.out.print("Nombre: ");
                        String nombre = teclado.nextLine();

                        // Evitar nombre vacio
                        while (nombre.trim().isEmpty()) {

                            System.out.println(
                                "Error: el nombre no puede estar vacio."
                            );

                            System.out.print("Nombre: ");
                            nombre = teclado.nextLine();
                        }

                        System.out.print("Sintoma: ");
                        String sintoma = teclado.nextLine();

                        // Evitar sintoma vacio
                        while (sintoma.trim().isEmpty()) {

                            System.out.println(
                                "Error: el sintoma no puede estar vacio."
                            );

                            System.out.print("Sintoma: ");
                            sintoma = teclado.nextLine();
                        }

                        int gravedad;

                        // Pedir gravedad hasta que sea correcta
                        while (true) {

                            System.out.print("Gravedad (1-5): ");

                            if (teclado.hasNextInt()) {

                                gravedad = teclado.nextInt();
                                teclado.nextLine();

                                if (gravedad >= 1 && gravedad <= 5) {

                                    break;

                                } else {

                                    System.out.println(
                                        "Error: la gravedad debe ser un numero entre 1 y 5."
                                    );
                                }

                            } else {

                                System.out.println(
                                    "Error: debes escribir un numero entre 1 y 5."
                                );

                                teclado.nextLine();
                            }
                        }

                        Paciente paciente =
                            new Paciente(nombre, sintoma, gravedad);

                        sala.registrar(paciente);

                        System.out.println(
                            "Paciente agregado correctamente."
                        );

                        break;

                    case 2:

                        System.out.println("\n--- Atender paciente ---");

                        if (sala.estaVacia()) {

                            System.out.println(
                                "No hay pacientes para atender."
                            );

                        } else {

                            Paciente atendido =
                                sala.atenderSiguiente();

                            System.out.println(
                                "Atendiendo a: " + atendido
                            );
                        }

                        break;

                    case 3:

                        System.out.println(
                            "\n--- Pacientes en espera ---"
                        );

                        sala.mostrarPacientes();

                        break;

                    case 4:

                        System.out.println(
                            "Saliendo del sistema..."
                        );

                        break;

                    default:

                        System.out.println(
                            "Error: opcion no valida. Debes elegir una opcion del 1 al 4."
                        );

                        break;
                }

            } catch (Exception e) {

                System.out.println(
                    "Ha ocurrido un error. Intenta nuevamente."
                );
            }

        } while (opcion != 4);

        teclado.close();
    }
}