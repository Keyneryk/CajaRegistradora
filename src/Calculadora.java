public class Calculadora {
    
    public Devolucion calcular(int valor, Existencias caja) {
        int[] cantidades = new int[caja.size()];
        int resto = valor;
        
        // Algoritmo greedy EXAMEN
        for(int i=0; i<caja.size() && resto>0; i++) {
            int max = resto / caja.getDenom(i);
            cantidades[i] = Math.min(max, caja.getStock(i));
            resto -= cantidades[i] * caja.getDenom(i);
        }
        
        return new Devolucion(cantidades, resto==0, valor);
    }
}

