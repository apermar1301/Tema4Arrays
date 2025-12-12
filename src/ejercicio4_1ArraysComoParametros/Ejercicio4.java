package ejercicio4_1ArraysComoParametros;

import java.util.Arrays;
import java.util.Scanner;

public class Ejercicio4 {

	public static void main(String[] args) {

		int[] number = pedirArray();
		posiciones(number);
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

	@SuppressWarnings("resource")
	public static void posiciones(int[] array) {
		int number = 0;
		String position = "";
		int times = 0;
		Scanner scanner = new Scanner(System.in);

		System.out.println("\nDime que número quieres ver si esta repetido:");
		System.out.print("-> ");
		number = scanner.nextInt();

		for (int i = 0; i < array.length; i++) {
			if (number == array[i]) {
				position += i + 1 + ",";
				times++;
			}
		}

		position = position.substring(0, position.length() - 1);
		System.out.printf("\nLas posiciones que contienen el valor %d son: %s", number, position);
		System.out.printf("\nEl número %d se encuentra %d veces en el array.", number, times);

	}

}
