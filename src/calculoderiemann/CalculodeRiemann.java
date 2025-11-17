/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package calculoderiemann;

import java.util.Scanner;

/**
 *
 * @author Jhon
 */
public class CalculodeRiemann {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        
        
Scanner sc = new Scanner(System.in);

        // Función: f(x) = x^2 (puedes cambiarla)
        System.out.println("Calculo de area bajo la curva f(x)=x^2 usando sumas de Riemann");
        System.out.print("Ingrese el limite inferior (a): ");
        double a = sc.nextDouble();
        System.out.print("Ingrese el límite superior (b): ");
        double b = sc.nextDouble();
        System.out.print("Ingrese el número de subintervalos (n): ");
        int n = sc.nextInt();

        double deltaX = (b - a) / n;
        double suma = 0.0;

        for (int i = 0; i < n; i++) {
            double x = a + (i + 0.5) * deltaX; // punto medio
            suma += funcion(x);
        }

        double area = suma * deltaX;
        System.out.println("Área aproximada: " + area);

        // Valor exacto para f(x)=x^2: (b^3 - a^3)/3
        double exacto = (Math.pow(b, 3) - Math.pow(a, 3)) / 3.0;
        System.out.println("Valor exacto: " + exacto);
        System.out.println("Error: " + Math.abs(exacto - area));
    }

    public static double funcion(double x) {
        return x * x; // f(x)=x^2
        
    }
    
}
