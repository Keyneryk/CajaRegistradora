import java.util.Scanner;

public class Existencias {
    // Arreglos fijos del examen
    public static final int[] DENOMS = {100000,50000,20000,10000,5000,2000,1000,500,200,100,50,25,10,5,1};
    public static final String[] TIPOS = {"billete","billete","billete","billete","billete","billete","billete",
                                         "moneda","moneda","moneda","moneda","moneda","moneda","moneda","moneda"};
    
    private int[] stock;
    
    public Existencias() {
        stock = new int[DENOMS.length];
    }
    
    public void cargar(Scanner sc) {
        for(int i=0; i<DENOMS.length; i++) {
            System.out.print("Denom " + DENOMS[i] + " (" + TIPOS[i] + "): ");
            stock[i] = sc.nextInt();
        }
        System.out.println("✅ Existencias OK\n");
    }
    
    public int getStock(int i) { return stock[i]; }
    public int getDenom(int i) { return DENOMS[i]; }
    public String getTipo(int i) { return TIPOS[i]; }
    public int size() { return DENOMS.length; }
}

