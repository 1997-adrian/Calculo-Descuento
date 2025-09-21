/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package calculodescuento;

/**
 *
 * @author Luis Caicedo
 */
public class CalculoDescuento {

    /**
     * @param args the command line arguments
     */
    public static double calcularDescuento(double montoTotal, double porcentajeDescuento) {
        return montoTotal * (porcentajeDescuento / 100.0);
    }
    
    public static double calcularDescuento(double montoTotal) {
        return calcularDescuento(montoTotal, 10.0); // Llama al método sobrecargado con 10% por defecto
    }
    
     public static void main(String[] args) {
        // Definir montos de ejemplo
        double montoCompra1 = 500.0;
        double montoCompra2 = 800.0;

        // Llamada 1: Usando solo el monto total (aplica 10% por defecto)
        System.out.println("=== Compra 1 ===");
        double descuento1 = calcularDescuento(montoCompra1);
        double montoFinal1 = montoCompra1 - descuento1;
        
        System.out.println("Monto total: $" + montoCompra1);
        System.out.println("Descuento aplicado (10%): $" + String.format("%.2f", descuento1));
        System.out.println("Monto final a pagar: $" + String.format("%.2f", montoFinal1));
        System.out.println();

        // Llamada 2: Proporcionando explícitamente el porcentaje de descuento (15%)
        System.out.println("=== Compra 2 ===");
        double descuento2 = calcularDescuento(montoCompra2, 15.0);
        double montoFinal2 = montoCompra2 - descuento2;
        
        System.out.println("Monto total: $" + montoCompra2);
        System.out.println("Descuento aplicado (15%): $" + String.format("%.2f", descuento2));
        System.out.println("Monto final a pagar: $" + String.format("%.2f", montoFinal2));
    }
}

