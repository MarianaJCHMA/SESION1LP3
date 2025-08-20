package src;

import java.util.Scanner;

public class Ejericicio2 {
	public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int[] arr = new int[10];
        for (int i = 0; i < 10; i++) {
            System.out.print("Ingrese número : ");
            int num = sc.nextInt();
            if (i > 0 && num <= arr[i-1]) {
                System.out.println("Debe ser mayor que el anterior.");
                return;
            }
            arr[i] = num;
        }
        System.out.print("Arreglo: ");
        for (int n : arr) System.out.print(n + " ");
    }

	

}
