package ordenamiento;

public class MergeSort {

    // Variables estáticas para llevar el conteo durante la recursividad
    private static long comparaciones;
    private static long asignaciones; // En MergeSort no hay intercambios, hay asignaciones directas

    // 1. Método principal
    public static ResultadoOrdenamiento ordenar(int[] array) {
        // Reiniciamos los contadores si ordenamos varios arreglos seguidos
        comparaciones = 0;
        asignaciones = 0;

        // Arrancamos desde la posición 0 hasta la última
        mergeSortRecursivo(array, 0, array.length - 1);

        return new ResultadoOrdenamiento(array, comparaciones, asignaciones);
    }

    // 2. La fase de division
    private static void mergeSortRecursivo(int[] array, int inicio, int fin) {
        // Condición base: si inicio es menor que fin, el arreglo tiene al menos 2 elementos
        // Si son iguales, tiene 1 elemento y se considera "ordenado"
        if (inicio < fin) {
            // Encontrar el punto medio para cortar el arreglo
            int medio = (inicio + fin) / 2;

            // Ordenar recursivamente la mitad izquierda
            mergeSortRecursivo(array, inicio, medio);

            // Ordenar recursivamente la mitad derecha
            mergeSortRecursivo(array, medio + 1, fin);

            // Juntar las dos mitades ya ordenadas
            mezclar(array, inicio, medio, fin);
        }
    }

    // 3. La Fase de mezcla (composicion de arreglo final)
    private static void mezclar(int[] array, int inicio, int medio, int fin) {
        // Tamaños de los sub-arreglos a mezclar
        int n1 = medio - inicio + 1;
        int n2 = fin - medio;

        // Arreglos temporales
        int[] izquierda = new int[n1];
        int[] derecha = new int[n2];

        // Copiamos los datos a los arreglos temporales
        for (int i = 0; i < n1; i++) {
            izquierda[i] = array[inicio + i];
        }
        for (int j = 0; j < n2; j++) {
            derecha[j] = array[medio + 1 + j];
        }

        // Índices iniciales para recorrer los sub-arreglos
        int i = 0; // Índice para izquierda
        int j = 0; // Índice para derecha
        int k = inicio; // Índice para el arreglo original fusionado

        // Comparativa
        while (i < n1 && j < n2) {
            comparaciones++;

            if (izquierda[i] <= derecha[j]) {
                array[k] = izquierda[i];
                i++;
            } else {
                array[k] = derecha[j];
                j++;
            }
            asignaciones++;
            k++;
        }

        // Si sobraron elementos en la mitad izquierda, los copiamos
        while (i < n1) {
            array[k] = izquierda[i];
            i++;
            k++;
            asignaciones++;
        }

        // Si sobraron elementos en la mitad derecha, los copiamos
        while (j < n2) {
            array[k] = derecha[j];
            j++;
            k++;
            asignaciones++;
        }
    }
}