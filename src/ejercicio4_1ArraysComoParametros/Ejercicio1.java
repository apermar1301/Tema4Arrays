package ejercicio4_1ArraysComoParametros;

public class Ejercicio1 {

	public static void main(String[] args) {

		System.out.println(multiply(1));
		System.out.println(multiply(1, 2));
		System.out.println(multiply(1, 2, 3));
		System.out.println(multiply(1, 2, 3, 4));
		System.out.println(multiply(1, 2, 3, 4, 5));
	}

	public static int multiply(int... m) {

		int total = 1;

		for (int i = 0; i < m.length; i++) {
			total *= m[i];
		}

		return total;

	}

}
