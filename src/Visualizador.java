public class Visualizador {
    
    public void mostrar(Devolucion dev) {
        if(!dev.esExacta()) {
            System.out.println("❌ No hay cambio suficiente");
            return;
        }
        
        System.out.println("\n🎯 La devuelta se compone de:");
        boolean primera = true;
        
        for(int i=0; i<dev.getCant().length; i++) {
            int cant = dev.getCant()[i];
            if(cant > 0) {
                if(!primera) System.out.print(", ");
                System.out.print(cant + " " + Existencias.TIPOS[i] + " de " + Existencias.DENOMS[i]);
                primera = false;
            }
        }
        System.out.println("\n");
    }
}
