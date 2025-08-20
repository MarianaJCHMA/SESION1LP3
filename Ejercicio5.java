package src;

import java.util.Scanner;

public class Ejercicio5 {
	
	 public static double cobro(int horas) {
	        if (horas <= 1) return 3.0;
	        double costo = 3.0 + (horas - 1) * 0.5;
	        return (costo > 12.0) ? 12.0 : costo;
	    }

	    public static void main(String[] args) {
	        Scanner sc = new Scanner(System.in);

	        System.out.print("Ingrese el número de horas: ");
	        int horas = sc.nextInt();

	        System.out.println("El cobro es: S/" + cobro(horas));

	        sc.close();
	    }
	
}
