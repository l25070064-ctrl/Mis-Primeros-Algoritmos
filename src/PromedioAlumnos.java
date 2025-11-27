import java.util.Scanner;

public class PromedioAlumnos {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int numAlumnos;
        double suma, promedio;
        String continuar;

        do {
            System.out.print("Ingrese el número de alumnos: ");
            numAlumnos = sc.nextInt();

            suma=0;
            for (int i = 1; i <= numAlumnos; i++) {
                System.out.print("Ingrese la calificación del alumno " + i + ": ");
                double calif = sc.nextDouble();
                suma += calif;
            }

            promedio = suma / numAlumnos;
            System.out.println("\nPromedio general: " + promedio);

           
            if (promedio >= 9) {
                System.out.println("Desempeño: Excelente");
            } else if (promedio >= 7) {
                System.out.println("Desempeño: Aceptable");
            } else {
                System.out.println("Desempeño: Reprobatorio");
            }

            char letra;
            if (promedio >= 9){ letra = 'A';
            }
            else if (promedio >= 8){ letra = 'B';
            }
            else if (promedio >= 7){ letra = 'C';
            }
            else letra = 'D';{
            }
                
            switch (letra) {
                case 'A':
                    System.out.println("Calificación en letra: A (Excelente)");
                    break;
                case 'B':
                    System.out.println("Calificación en letra: B (Buena)");
                    break;
                case 'C':
                    System.out.println("Calificación en letra: C (Regular)");
                    break;
                case 'D':
                    System.out.println("Calificación en letra: D (Deficiente)");
                    break;
            }

          System.out.print("\n¿Desea calcular otro grupo? (s/n): ");
            continuar = sc.next();

        } while (continuar.equalsIgnoreCase("s"));

        System.out.println("Programa finalizado. ¡Gracias!");
        sc.close();
    }
}