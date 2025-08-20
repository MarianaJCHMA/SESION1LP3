package src;
import java.util.Scanner;


public class Ejercicio6 {
	
    public static int aSegundos(int h, int m, int s) {
        return h * 3600 + m * 60 + s;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Ingrese horas: ");
        int h = sc.nextInt();

        System.out.print("Ingrese minutos: ");
        int m = sc.nextInt();

        System.out.print("Ingrese segundos: ");
        int s = sc.nextInt();

        System.out.println("Equivalente en segundos: " + aSegundos(h, m, s));

        sc.close();
    }
	

}
