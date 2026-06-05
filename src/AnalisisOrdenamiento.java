import java.util.Arrays;
import ordenamiento.*;

public class AnalisisOrdenamiento {

    public static void main(String[] args) {

        // Matriz estática con los 5 sets de 100 datos cada uno
        int[][] matrizDatos = {
                // Set 1
                {969,41,614,782,950,949,840,139,974,141,561,106,828,248,580,416,637,625,188,747,857,723,2,21,343,29,732,
                        100,491,804,718,867,416,758,765,100,609,889,452,550,768,752,636,519,523,57,999,619,862,402,574,
                        491,47,696,347,626,842,830,576,169,302,558,776,9,732,571,36,914,816,2,989,556,531,414,912,507,
                        12,448,847,825,256,741,679,301,74,133,999,570,295,329,830,403,620,714,55,446,273,526,798,348
                },

                // Set 2
                {635,385,602,723,334,224,196,802,818,705,467,756,924,262,874,820,869,633,977,108,706,830,296,786,557,432,
                        570,898,64,478,675,657,55,948,406,540,240,67,527,622,224,193,914,591,870,446,31,947,176,864,313,
                        281,881,22,1,838,130,641,67,391,135,947,652,233,466,524,107,562,737,508,810,48,224,245,811,181,
                        218,246,302,105,729,754,205,566,498,558,419,999,719,417,201,244,152,831,237,609,641,480,582,97
                },

                // Set 3
                {910,903,446,252,572,418,795,397,405,129,812,268,329,84,571,287,831,84,102,620,74,543,115,459,570,361,534,
                        138,85,919,666,540,996,116,584,89,25,810,651,292,815,337,110,683,630,999,452,16,898,341,480,462,
                        686,805,460,378,798,114,660,521,465,344,544,422,863,902,632,294,163,463,186,388,641,841,916,151,
                        847,707,203,120,328,764,715,462,217,282,952,302,696,561,418,196,983,246,984,894,864,456,593,51
                },

                // Set 4
                {9,13,13,32,45,50,54,54,59,79,92,95,113,121,130,146,146,164,171,180,185,194,206,218,236,246,259,277,282,
                        289,304,326,331,332,348,356,368,395,396,436,449,450,467,479,480,491,521,523,537,549,557,562,601,
                        623,623,631,633,649,660,663,669,677,681,688,688,693,695,701,704,708,708,710,717,728,740,742,747,
                        770,771,777,779,793,799,821,828,835,836,843,845,847,868,892,919,919,920,935,956,966,969,972
                },

                // Set 5
                {996,995,969,951,932,924,905,903,858,831,817,813,812,804,799,798,796,789,779,775,762,748,745,738,727,689,
                        679,646,644,639,634,616,612,559,537,525,519,516,511,509,505,493,460,441,438,412,391,341,338,334,
                        324,318,315,314,309,301,301,297,295,292,288,286,275,274,274,261,261,230,226,223,216,203,194,181,
                        178,175,171,167,165,158,155,144,135,131,116,97,74,69,68,60,59,55,39,33,29,23,12,12,11,9}
                };

        // Procesar cada uno de los 5 sets de datos
        for (int i = 0; i < matrizDatos.length; i++) {
            int numeroSet = i + 1;
            System.out.println("=========================================================");
            System.out.println("               ANALIZANDO SET DE DATOS " + numeroSet);
            System.out.println("=========================================================");

            // 1. Mostrar Arreglo Original de este set
            System.out.println("Arreglo Original (Set " + numeroSet + "):");
            imprimirArreglo(matrizDatos[i]);
            System.out.println();

            // 2. Ejecutar los algoritmos y reportar las métricas en la tabla
            imprimirEncabezadoTabla();

            ResultadoOrdenamiento resultadoFinal = ejecutarYReportar(matrizDatos[i]);

            imprimirCierreTabla();
            System.out.println();

            // 3. Mostrar Arreglo Ordenado final
            System.out.println("Arreglo Ordenado (Set " + numeroSet + "):");
            imprimirArreglo(resultadoFinal.arregloOrdenado);
            System.out.println("\n");
        }
    }

    private static ResultadoOrdenamiento ejecutarYReportar(int[] datosOriginales) {
        // Clonamos el arreglo original para que ningún método afecte al otro
        int[] datosParaBubble = Arrays.copyOf(datosOriginales, datosOriginales.length);
        int[] datosParaMerge  = Arrays.copyOf(datosOriginales, datosOriginales.length);
        int[] datosParaQuick  = Arrays.copyOf(datosOriginales, datosOriginales.length);

        // Ejecutar algoritmos y obtener sus objetos de métricas
        ResultadoOrdenamiento resBubble = BubbleSort.ordenar(datosParaBubble);
        ResultadoOrdenamiento resMerge  = MergeSort.ordenar(datosParaMerge);
        ResultadoOrdenamiento resQuick  = QuickSort.ordenar(datosParaQuick);

        // Imprimir las filas con los datos recolectados
        imprimirFila("BubbleSort", resBubble);
        imprimirFila("MergeSort", resMerge);
        imprimirFila("QuickSort", resQuick);

        return resQuick;
    }

    // --- Formato Visual e Impresión de Tablas ---

    private static void imprimirEncabezadoTabla() {
        System.out.println("---------------------------------------------------------");
        System.out.printf("| %-13s | %-15s | %-15s |\n", "Metodo", "Comparaciones", "Intercambios*");
        System.out.println("---------------------------------------------------------");
    }

    private static void imprimirFila(String metodo, ResultadoOrdenamiento resultado) {
        System.out.printf("| %-13s | %-15d | %-15d |\n", metodo, resultado.comparaciones, resultado.intercambios);
    }

    private static void imprimirCierreTabla() {
        System.out.println("---------------------------------------------------------");
        System.out.println("*Nota: MergeSort reporta asignaciones en lugar de intercambios puros.");
    }

    private static void imprimirArreglo(int[] arreglo) {
        for (int i = 0; i < arreglo.length; i++) {
            System.out.printf("%3d", arreglo[i]);
            if (i < arreglo.length - 1) {
                System.out.print(", ");
            }
            if ((i + 1) % 25 == 0) {
                System.out.println();
            }
        }
    }
}