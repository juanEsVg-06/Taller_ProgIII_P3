package ordenamiento;

public class ResultadoOrdenamiento {
    public int[] arregloOrdenado;
    public long comparaciones;
    public long intercambios; // Opcional, pero genial para el análisis del informe

    public ResultadoOrdenamiento(int[] arregloOrdenado, long comparaciones, long intercambios) {
        this.arregloOrdenado = arregloOrdenado;
        this.comparaciones = comparaciones;
        this.intercambios = intercambios;
    }
}