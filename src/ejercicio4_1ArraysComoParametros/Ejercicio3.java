package ejercicio4_1ArraysComoParametros;

import java.util.Scanner;

public class Ejercicio3 {

	@SuppressWarnings("resource")
	public static void main(String[] args) {

		Scanner scanner = new Scanner(System.in);
		int input = 0;
		int sum = 0;
		int[] a = {};

		try {
			System.out.print("¿Cuantos números quieres añadir?\n-> ");
			input = scanner.nextInt();
		} catch (Exception e) {
			System.err.println("NÚMEROS NO CARACTERES!!!");
		}

		System.out.printf("\nHas seleccionado %d caracteres\n", input);
		a = new int[input];

		System.out.println("\nIntroduce los números y los sumare:");

		for (int i = 0; i < a.length; i++) {

			try {
				System.out.print("-> ");
				input = scanner.nextInt();
			} catch (Exception e) {
				System.err.println("NÚMEROS NO CARACTERES!!!");
			}

			a[i] = input;

		}

		// Sumar los números del array
		for (int i = 0; i < a.length; i++)
			sum += a[i];

		System.out.println("La suma de todos los números es " + sum);

	}

}
