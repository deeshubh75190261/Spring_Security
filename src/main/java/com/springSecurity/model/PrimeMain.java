package com.springSecurity.model;

public class PrimeMain {

	private static boolean isPrime(int number) {

		for (int i = 2; i * i <= number; i++) {

			if (number % i == 0) {
				
				return false;
			}

		}
		return true;
	}

	public static void main(String[] args) {

		for (int i = 2; i <= 100; i++) {

			if (isPrime(i)) {
				System.out.println(i);
			}
		}

	}

}
