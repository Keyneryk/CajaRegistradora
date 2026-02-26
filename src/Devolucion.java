public class Devolucion {
    private int[] cantidades;
    private boolean exacta;
    private int valor;
    
    public Devolucion(int[] c, boolean e, int v) {
        cantidades = c.clone();
        exacta = e;
        valor = v;
    }
    
    public int[] getCant() { return cantidades; }
    public boolean esExacta() { return exacta; }
    public int getValor() { return valor; }
}
