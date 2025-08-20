package src;

public class suma {
	public static int sumaArreglo(int[] arr) {
        int suma = 0;
        for (int num : arr) {
            suma += num;
        }
        return suma;
    }

    public static void main(String[] args) {
        int[] arr = {51, 21, 38, 4};
        System.out.println(sumaArreglo(arr));
    }

}
