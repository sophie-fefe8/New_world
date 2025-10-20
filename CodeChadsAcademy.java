
import java.util.Scanner;

public class CodeChadsAcademy {
    public static void main(String[] args) {
        try (var sc = new Scanner(System.in)) {
            double[] notas = new double[5];
            
            System.out.println("=== Simulador de Evaluación - CodeChads Academy ===\n");
            
            // Ingreso de las tres primeras notas
            for (int i = 0; i < 3; i++) {
                System.out.print("Ingrese nota " + (i + 1) + ": ");
                notas[i] = sc.nextDouble();
            }
            
            // Cálculo de nota 4
            if (notas[1] < 60) {
                notas[3] = 100;
            } else {
                notas[3] = notas[1];
            }
            
            // Cálculo de nota 5
            if (notas[0] + notas[2] > 150) {
                notas[4] = 95;
            } else {
                notas[4] = 70;
            }
            
            // Mostrar notas finales
            System.out.println("\nNotas finales del estudiante:");
            for (int i = 0; i < 5; i++) {
                System.out.println("Prueba " + (i + 1) + ": " + notas[i]);
            }
            
            // === 1) Verificar si aprobó todas ===
            int aprobadas = 0;
            for (int i = 0; i < 5; i++) {
                if (notas[i] >= 60) {
                    aprobadas++;
                }
            }
            
            switch (aprobadas) {
                case 5 -> System.out.println("\nResultado: Aprobaste todas. ¡Backend Sensei!");
                case 0 -> System.out.println("\nResultado: No aprobaste ninguna. ¡Sos un clon de frontend!");
                default -> System.out.println("\nResultado: Algunas aprobadas. Sos un refactor en progreso.");
            }
            
            // === 2) Prueba más inconsistente ===
            double mayorSalto = 0;
            int posSalto = 0;
            
            for (int i = 0; i < 4; i++) {
                double salto = Math.abs(notas[i + 1] - notas[i]);
                if (salto > mayorSalto) {
                    mayorSalto = salto;
                    posSalto = i + 1; // posición del primer examen del salto
                }
            }
            
            System.out.println("\nMayor salto fue de " + mayorSalto + " puntos entre la prueba " +
                    posSalto + " y la prueba " + (posSalto + 1) + ".");
            
            // === 3) Bonus por progreso ===
            boolean progresivo = true;
            for (int i = 0; i < 4; i++) {
                if (notas[i + 1] <= notas[i]) {
                    progresivo = false;
                    break;
                }
            }
            
            if (progresivo) {
                System.out.println("¡Nivel PROGRESIVO! Sos un Stone Chad en crecimiento");
            }
            
            // === 4) Mostrar notas ordenadas sin sort ===
            System.out.println("\nNotas ordenadas de mayor a menor (sin usar sort):");
            
            double[] ordenadas = new double[5];
            System.arraycopy(notas, 0, ordenadas, 0, 5);
            
            for (int i = 0; i < 5 - 1; i++) {
                for (int j = i + 1; j < 5; j++) {
                    if (ordenadas[j] > ordenadas[i]) {
                        double aux = ordenadas[i];
                        ordenadas[i] = ordenadas[j];
                        ordenadas[j] = aux;
                    }
                }
            }
            
            for (int i = 0; i < 5; i++) {
                System.out.print(ordenadas[i] + " ");
            }
            
            // === 5) Evaluación final ===
            double total = 0;
            for (int i = 0; i < 5; i++) {
                total += notas[i];
            }
            
            System.out.println("\n\nTotal acumulado: " + total);
            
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
}
}
