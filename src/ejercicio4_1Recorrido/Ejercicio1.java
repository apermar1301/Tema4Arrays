package ejercicio4_1Recorrido;

public class Ejercicio1 {

	public static void main(String[] args) {

		int[] number = new int[] { 1, -4, 2, 6, 6, 2, 34, 3424, 11, 3, 3 };
		String par = "";

		for (int i = 0; i < number.length; i++) {
			if (number[i] % 2 == 0) {
				par = "par";
			} else {
				par = "impar";
			}

			System.out.printf("\nPosición %d [%s]: %s", i, number[i], par);
		}

	}

}
