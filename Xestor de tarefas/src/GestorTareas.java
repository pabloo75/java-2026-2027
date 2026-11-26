import java.util.Scanner;

public class GestorTareas {
    static Scanner sc = new Scanner(System.in);
    static final int MAX_TAREAS = 10;

    static void main() {
        String[] tareas = new String[MAX_TAREAS];
        int opcion, numTareas = 0;

        do {
            opcion = mostrarMenu();

            switch (opcion) {
                case 1:
                    if (añadirTarea(tareas, numTareas)) {
                        numTareas++;
                    }
                    break;

                case 2:
                    break;
                case 3:
                    break;
                case 4:
                    listarTareas(tareas, numTareas);
                    break;
            }
        } while (opcion != 0);
    }

    static int mostrarMenu() {
        int opcion;


        System.out.println("Xestor de Tarefas de Mantemento Informático");
        System.out.println("-".repeat(45));
        System.out.println("\t1. Engadir nova tarefa");
        System.out.println("\t2. Revisar tarefa");
        System.out.println("\t3. Completar tarefa");
        System.out.println("\t4. Listar tarefas");
        System.out.println("\t5. Buscar tarefa por descrición");
        System.out.println("\t6. Filtrar tarefas por usuario");
        System.out.println("\t7. Resumo");
        System.out.println("\t0. SAÍR\n");

        do {
            System.out.print("Selecciona unha opción: ");
            opcion = sc.nextInt();
            sc.nextLine();
        } while (opcion < 0 || opcion > 7);

        return opcion;
    }

    static boolean añadirTarea(String[] tareas, int numTareas) {
        String usuario, descripcion, tarea;

        System.out.println("\nAñadir Tarea");
        System.out.println("-".repeat(45));

        if (numTareas >= MAX_TAREAS) {
            System.out.println("Error: no se pueden añadir más tareas, memoria llena...\n");
            return false;
        }

        System.out.print("\tDescripción: ");
        descripcion = sc.nextLine();
        System.out.print("\tUsuario: ");
        usuario = sc.nextLine();

        descripcion = convertirPrimeraMayuscula(descripcion);
        usuario = convertirCamelCase(usuario);

        tarea = descripcion.concat(" | Solicitado por: ")
                .concat(usuario)
                .concat(" | Estado: PENDIENTE | Responable: Ninguno");

        tareas[numTareas] = tarea;
        System.out.println();

        return true;
    }

    static String convertirPrimeraMayuscula(String texto) {
        texto = texto.substring(0, 1).toUpperCase()
                .concat(texto.substring(1).toLowerCase());
        return texto;
    }

    static String convertirCamelCase(String texto) {
        String[] partes = texto.split("\\s+");

        String formateado = "";
        for (String p : partes) {
            formateado = p.substring(0, 1).toUpperCase()
                    .concat(p.substring(1).toLowerCase())
                    .concat(" ");
        }
        return formateado.trim();
    }

    static void listarTareas(String[] tareas, int numTareas){
        System.out.println("\nListar Tareas");
        System.out.println("-".repeat(45));

        for (int i = 0; i < numTareas; i++) {
            System.out.println(tareas[i]);
        }

        System.out.println();
    }

}
