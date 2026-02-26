import java.util.Scanner;

public class CajaRegistradora {
    public static void main(String[] args) {
        CajaRegistradora app = new CajaRegistradora();
        app.iniciar();
    }
    
    public void iniciar() {
        Scanner sc = new Scanner(System.in);
        System.out.println("=== CAJA REGISTRADORA - EXAMEN ===\n");
        
        // Cargar existencias
        Existencias caja = new Existencias();
        caja.cargar(sc);
        
        // Bucle devoluciones
        Calculadora calc = new Calculadora();
        Visualizador visu = new Visualizador();
        
        int valor;
        do {
            System.out.print("\nValor a devolver (0=salir): ");
            valor = sc.nextInt();
            if (valor > 0) {
                Devolucion dev = calc.calcular(valor, caja);
                visu.mostrar(dev);
            }
        } while(valor > 0);
        
        sc.close();
        System.out.println("Fin del programa");
    }
}

