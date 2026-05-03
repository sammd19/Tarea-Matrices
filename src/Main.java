import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner lector = new Scanner(System.in);
        int[][] matriz = new int[3][3];
        int[][] transpuesta = new int[3][3];
        int[][] multiplicacion = new int[3][3];
        double[][] notas = new double[3][3];
        int suma = 0, mayor = 0, menor = 1000000000, nb = 0, e = 0;
        double promedio = 0;

        //Llenar matriz
        System.out.println("Escribe los 9 números:");
        for (int i = 0; i < 3; i++) {
            for (int j = 0; j < 3; j++) {
                System.out.println("Escribe el numero: ");
                matriz[i][j] = lector.nextInt();

            }
        }

        //Mostrar matriz, sumar toda la mtriz y mostrar mayor y menor
        System.out.println("Tu matriz quedó así:");
        for (int i = 0; i < 3; i++) {
            for (int j = 0; j < 3; j++) {
                System.out.print(matriz[i][j] + " ");
                suma += matriz[i][j];

                if (matriz[i][j] > mayor) {
                    mayor = matriz[i][j];
                }

                if (matriz[i][j] < menor) {
                    menor = matriz[i][j];
                }

            }
            System.out.println();

        }
        System.out.println("La suma de todos los elementos de la matriz es: " + suma);
        System.out.println("El numero mayor de la matriz es " + mayor);
        System.out.println("El numero menor de la matriz es " + menor);

        //Suma de filas y columnas
        for (int i = 0; i < 3; i++) {
            int sumafila = 0;
            for (int j = 0; j < 3; j++) {

                sumafila += matriz[i][j];
            }
            System.out.println("Fila " + (i + 1) + ": " + sumafila);
        }
        for (int j = 0; j < 3; j++) {
            int sumacolumna = 0;
            for (int i = 0; i < 3; i++) {
                sumacolumna += matriz[i][j];
            }
            System.out.println("Columna " + (j + 1) + ": " + sumacolumna);
        }

        //Numero almacenado?
        System.out.print("Ingrese el numero que quiera verificar ");
        nb = lector.nextInt();

        for (int i = 0; i < 3; i++) {
            for (int j = 0; j < 3; j++) {
                if (nb == matriz[i][j]) {
                    e = 1;
                    System.out.println("El numero " + nb + " esta en la Fila " + (i + 1) + " y la Columna " + (j + 1));
                    break;
                }
            }
        }
        if (e == 0) {
            System.out.println("El numero " + nb + " no esta almacenado");
        }

        //Diagonales
        System.out.print("Diagonal Principal: ");
        for (int i = 0; i < 3; i++) {
            System.out.print(matriz[i][i] + " ");
        }
        System.out.println();
        System.out.print("Diagonal Secundaria: ");
        for (int i = 0; i < 3; i++) {
            System.out.print(matriz[i][2 - i] + " ");
        }
        System.out.println();

        //Transponer la matriz
        for (int i = 0; i < 3; i++) {
            for (int j = 0; j < 3; j++) {
                transpuesta[i][j] = matriz[j][i];

            }
        }
        System.out.println("Matriz Transpuesta:");
        for (int i = 0; i < 3; i++) {
            for (int j = 0; j < 3; j++) {
                System.out.print(transpuesta[i][j] + " ");
            }
            System.out.println();
        }
        //multiplicar dos matrices 3x3
        System.out.println("""
                Multiplicar dos matrices en este caso
                la normal x la transpuesta""");
        for (int i = 0; i < 3; i++) {
            for (int j = 0; j < 3; j++) {
                multiplicacion[i][j] = 0;
                for (int k = 0; k < 3; k++) {
                    multiplicacion[i][j] += matriz[i][k] * transpuesta[k][j];
                }
            }
        }
        System.out.println("Resultado de la Multiplicación de matrices: ");
        for (int i = 0; i < 3; i++) {
            for (int j = 0; j < 3; j++) {
                System.out.print(multiplicacion[i][j] + " ");
            }
            System.out.println();
        }

        //Calcular y mostrar promedios
        for (int i = 0; i < 3; i++) {
            System.out.println(" Notas del Estudiante " + (i + 1) + " ");
            for (int j = 0; j < 3; j++) {
                System.out.print("Ingrese Nota " + (j + 1) + ": ");
                notas[i][j] = lector.nextDouble();
            }
        }
        System.out.println("Resultados finales de notas de estudiantes");
        for (int i = 0; i < 3; i++) {
            double sumaEstudiante = 0;
            for (int j = 0; j < 3; j++) {
                sumaEstudiante += notas[i][j];
            }
            promedio = sumaEstudiante / 3;
            System.out.println("Estudiante " + (i + 1) + " con Promedio: " + promedio);
        }

    }
}

