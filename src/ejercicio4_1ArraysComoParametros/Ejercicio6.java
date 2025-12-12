package ejercicio4_1ArraysComoParametros;

import java.util.Arrays;
import java.util.Scanner;

public class Ejercicio6 {

	public static void main(String[] args) {

		int[] array = pedirArray();

		capicua(array);

	}

	public static void capicua(int[] array) {

		int cont = 0;

		if (array.length % 2 == 0) {

			for (int i = 0; i < array.length / 2; i++) {

				if (array[i] == array[array.length - 1 - i]) {
					cont++;
				}

			}

		} else {

			for (int i = 0; i < (array.length - 1) / 2; i++) {

				if (array[i] == array[array.length - 1 - i]) {
					cont++;
				}

			}

		}

		if (cont == array.length / 2) {
			System.out.printf("\n%sEl array que has introducido es CAPICUA", GREEN);
		} else {
			System.out.printf("\n%sEl array que has introducido NO es CAPICUA", RED);
		}

	}

	@SuppressWarnings("resource")
	public static int[] pedirArray() {
		int lenght;

		Scanner scanner = new Scanner(System.in);

		System.out.print("Introduce el largo del Array:\n-> ");
		lenght = scanner.nextInt();

		System.out.println("\nIntroduce los valores del Array:");

		int[] number = new int[lenght];
		for (int i = 0; i < lenght; i++) {
			System.out.print("-> ");
			number[i] = scanner.nextInt();
		}

		System.out.println(Arrays.toString(number));

		return number;
	}

	public static final String RED = "\u001B[31m";
	public static final String GREEN = "\u001B[32m";

}
