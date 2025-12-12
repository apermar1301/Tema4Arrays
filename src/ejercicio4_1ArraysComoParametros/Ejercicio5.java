package ejercicio4_1ArraysComoParametros;

import java.util.Arrays;
import java.util.Scanner;

public class Ejercicio5 {

	public static void main(String[] args) {

		int[] number = pedirArray();
		histograma(number);

	}

	// Aqui se genera el histograma
	public static void histograma(int[] number) {

		int[] times = new int[10];

		for (int i = 0; i < 10; i++) {

			for (int j = 0; j < number.length; j++) {

				if (number[j] == i) {
					times[i]++;
				}

			}

		}

		System.out.println(); // Salto de línea
		

		System.out.println("0 1 2 3 4 5 6 7 8 9");
		for (int lines = 0; lines < max(times); lines++) {

			for (int block = 0; block < 10; block++) {
				
				if (lines < times[block]) {
					System.out.print("  ");
				}else {
					System.out.print("* ");
				}
				
			}
			
			System.out.println(); // Salto de línea
			
		}
		
		System.out.println("0 1 2 3 4 5 6 7 8 9");

	}

	public static int max(int[] array) {

		int max = array[0];

		for (int i = 0; i < array.length; i++) {
			if (array[i] > max) {
				max = array[i];
			}
		}

		return max;
	}

	// Aqui se pide el Array tanto el largo como los valores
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

}
