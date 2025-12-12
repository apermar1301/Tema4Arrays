package ejercicio4_1Recorrido;

public class Ejercicio2 {

	public static void main(String[] args) {

		int[] number = new int[] { 2, 23, 42, 4, 43, 3234, 23423, 43 };
		boolean b = false;

		for (int i = 0; i < number.length; i++) {

			if (b && i % 2 == 0) {
				System.out.printf("\nPosición %d: %s", i, number[i]);

			} else if (!b && i % 2 != 0) {
				System.out.printf("\nPosición %d: %s", i, number[i]);

			}

		}

	}

}
