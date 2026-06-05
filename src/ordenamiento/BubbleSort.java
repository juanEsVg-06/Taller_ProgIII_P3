package ordenamiento;

public class BubbleSort {

    // Cambiamos 'void' por 'ResultadoOrdenamiento' y renombramos el método a 'ordenar'
    public static ResultadoOrdenamiento ordenar(int[] array) {
        int n = array.length;
        boolean intercambio;

        // Inicializamos los contadores para tu informe
        long comparaciones = 0;
        long intercambios = 0;

        for (int i = 0; i < n - 1; i++){
            intercambio = false;

            for (int j = 0; j < n - i - 1; j++){

                // ¡AQUÍ ESTAMOS COMPARANDO! Sumamos 1
                comparaciones++;

                if (array[j] > array[j + 1]){
                    // Lógica clásica de swap
                    int temporal = array[j];
                    array[j] = array[j + 1];
                    array[j + 1] = temporal;

                    // ¡AQUÍ OCURRE UN INTERCAMBIO REAL! Sumamos 1
                    intercambios++;
                    intercambio = true;
                }
            }
            // Si recorrimos todo y no hubo intercambios, el arreglo ya está ordenado
            if (!intercambio){
                break;
            }
        }

        // Empaquetamos el arreglo ya ordenado junto con sus métricas y lo devolvemos
        return new ResultadoOrdenamiento(array, comparaciones, intercambios);
    }
}