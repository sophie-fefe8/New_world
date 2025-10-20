import java.util.Scanner;

class Estudiante{
    private final String nombre;
    private final double[] notas = new double[5];

    // Constructor
    public Estudiante(String nombre) {
        this.nombre = nombre;
    }

    // === Cargar notas ===
    public void cargarNotas(Scanner sc) {
        System.out.println("\nIngrese las 3 primeras notas de " + nombre + ":");
        for (int i = 0; i < 3; i++) {
            System.out.print("Nota " + (i + 1) + ": ");
            notas[i] = sc.nextDouble();
        }

        // Nota 4
        if (notas[1] < 60) {
            notas[3] = 100;
        } else {
            notas[3] = notas[1];
        }

        // Nota 5
        if (notas[0] + notas[2] > 150) {
            notas[4] = 95;
        } else {
            notas[4] = 70;
        }
    }

    // === Mostrar notas ===
    public void mostrarNotas() {
        System.out.println("\nNotas de " + nombre + ":");
        for (int i = 0; i < 5; i++) {
            System.out.println("Prueba " + (i + 1) + ": " + notas[i]);
        }
    }

    // === Verificar aprobación ===
    public void verificarAprobacion() {
        int aprobadas = 0;
        for (double n : notas) {
            if (n >= 60) aprobadas++;
        }

        switch (aprobadas) {
            case 5 -> System.out.println("Resultado: Aprobaste todas");
            case 0 -> System.out.println("Resultado: No aprobaste ninguna. ¡Sos un clon de frontend!");
            default -> System.out.println("Resultado: Algunas aprobadas. Sos un refactor en progreso.");
        }
    }

    // === Mayor salto entre pruebas ===
    public void mostrarMayorSalto() {
        double maxSalto = 0;
        int posicion = 0;

        for (int i = 0; i < notas.length - 1; i++) {
            double salto = Math.abs(notas[i + 1] - notas[i]);
            if (salto > maxSalto) {
                maxSalto = salto;
                posicion = i + 1;
            }
        }

        System.out.println("Mayor salto fue de " + maxSalto + " puntos entre la prueba " +
                posicion + " y la prueba " + (posicion + 1) + ".");
    }

    // === Bonus por progreso ===
    public void verificarProgreso() {
        boolean progresivo = true;
        for (int i = 0; i < notas.length - 1; i++) {
            if (notas[i + 1] <= notas[i]) {
                progresivo = false;
                break;
            }
        }
        if (progresivo) {
            System.out.println("¡Nivel PROGRESIVO! Sos un Stone Chad en crecimiento");
        }
    }

    // === Mostrar notas ordenadas (sin sort) ===
    public void mostrarNotasOrdenadas() {
        double[] ordenadas = notas.clone();

        for (int i = 0; i < ordenadas.length - 1; i++) {
            for (int j = i + 1; j < ordenadas.length; j++) {
                if (ordenadas[j] > ordenadas[i]) {
                    double aux = ordenadas[i];
                    ordenadas[i] = ordenadas[j];
                    ordenadas[j] = aux;
                }
            }
        }

        System.out.print("Notas ordenadas (mayor a menor): ");
        for (double n : ordenadas) {
            System.out.print(n + " ");
        }
        System.out.println();
    }

    // === Evaluación final ===
    public void mostrarEvaluacionFinal() {
        double total = 0;
        for (double n : notas) total += n;

        System.out.println("\nTotal acumulado: " + total);

        if (total < 250) {
            System.out.println("Evaluación final: Normie total");
        } else if (total < 350) {
            System.out.println("Evaluación final: Soft Chad");
        } else if (total < 450) {
            System.out.println("Evaluación final: Chad");
        } else {
            System.out.println("Evaluación final: Stone Chad definitivo");
        }
    }

    // === Getters para la parte del ranking ===
    public double getPromedio() {
        double suma = 0;
        for (double n : notas) suma += n;
        return suma / 5;
    }

    public double getDesviacion() {
        double promedio = getPromedio();
        double sumaDifs = 0;
        for (double n : notas) {
            sumaDifs += Math.abs(n - promedio);
        }
        return sumaDifs / 5;
    }

    public double getNota3() {
        return notas[2];
    }

    public String getNombre() {
        return nombre;
    }
}

public class CodeChadsAcademy {
    public static void main(String[] args) {

        // === PARTE INDIVIDUAL ===
        try (Scanner sc = new Scanner(System.in)) {
            // === PARTE INDIVIDUAL ===
            Estudiante alumno = new Estudiante("Alumno 1");
            alumno.cargarNotas(sc);
            alumno.mostrarNotas();
            alumno.verificarAprobacion();
            alumno.mostrarMayorSalto();
            alumno.verificarProgreso();
            alumno.mostrarNotasOrdenadas();
            alumno.mostrarEvaluacionFinal();
            
            // === PARTE 6: RANKING ENTRE VARIOS ALUMNOS ===
            System.out.println("\n\n=== RANKING ENTRE 4 ESTUDIANTES ===");
            Estudiante[] clase = new Estudiante[4];
            
            for (int i = 0; i < clase.length; i++) {
                sc.nextLine(); // limpiar buffer
                System.out.print("\nIngrese nombre del alumno " + (i + 1) + ": ");
                String nombre = sc.nextLine();
                clase[i] = new Estudiante(nombre);
                clase[i].cargarNotas(sc);
            }
            
            // Promedio más alto
            int mejorProm = 0;
            for (int i = 1; i < clase.length; i++) {
                if (clase[i].getPromedio() > clase[mejorProm].getPromedio()) {
                    mejorProm = i;
                }
            }
            
            // Más regular
            int masRegular = 0;
            for (int i = 1; i < clase.length; i++) {
                if (clase[i].getDesviacion() < clase[masRegular].getDesviacion()) {
                    masRegular = i;
                }
            }
            
            // Peor nota en la tercera prueba
            int peorTercera = 0;
            for (int i = 1; i < clase.length; i++) {
                if (clase[i].getNota3() < clase[peorTercera].getNota3()) {
                    peorTercera = i;
                }
            }
            
            System.out.println("\n--- RESULTADOS DEL RANKING ---");
            System.out.println("Promedio más alto: " + clase[mejorProm].getNombre() +
                    " (" + clase[mejorProm].getPromedio() + ")");
            System.out.println("Más regular: " + clase[masRegular].getNombre());
            System.out.println("Peor en la tercera prueba: " + clase[peorTercera].getNombre());
        }
    }
}
