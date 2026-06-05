package ordenamiento;

public class QuickSort {

    // Contadores estáticos para la recursividad
    private static long comparaciones;
    private static long intercambios;

    // 1. Método principal
    public static ResultadoOrdenamiento ordenar(int[] array) {
        comparaciones = 0;
        intercambios = 0;

        quickSortRecursivo(array, 0, array.length - 1);

        return new ResultadoOrdenamiento(array, comparaciones, intercambios);
    }

    // 2. Recursividad
    private static void quickSortRecursivo(int[] array, int inicio, int fin) {
        if (inicio < fin) {
            // "indicePivote" es la posición final donde quedó el lider de esta ronda
            int indicePivote = particion(array, inicio, fin);

            // Ordenamos recursivamente los que quedaron a la izquierda del pivote
            quickSortRecursivo(array, inicio, indicePivote - 1);

            // Ordenamos recursivamente los que quedaron a la derecha del pivote
            quickSortRecursivo(array, indicePivote + 1, fin);
        }
    }

    // 3. Particion
    private static int particion(int[] array, int inicio, int fin) {
        // Elegimos el último elemento como pivote
        int pivote = array[fin];

        // Índice del elemento más pequeño
        int i = (inicio - 1);

        for (int j = inicio; j < fin; j++) {
            comparaciones++; // Quien es menor que el pivote

            // Si el elemento actual es menor o igual al pivote
            if (array[j] <= pivote) {
                i++; // Hacia la lista de menores

                // Intercambiamos array[i] y array[j]
                intercambiar(array, i, j);
            }
        }

        // Pivote en su lugar definitivo
        intercambiar(array, i + 1, fin);

        // Devolvemos la posición donde quedo el pivote
        return i + 1;
    }

    // Método auxiliar para mantener el código limpio y contar los swaps
    private static void intercambiar(int[] array, int i, int j) {
        int temporal = array[i];
        array[i] = array[j];
        array[j] = temporal;

        if (i != j) {
            intercambios++;
        }
    }
}