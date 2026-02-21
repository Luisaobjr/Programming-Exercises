package src;

import java.util.Locale;
import java.util.Scanner;

import entities.Entities;

public class Main {

	public static void main(String[] args) {
		
		Locale.setDefault(Locale.US);
		Scanner sc = new Scanner(System.in);
		
		Entities graus = new Entities();
		
		double temperatura;
		
		System.out.println("Digite uma temperatura: ");
		temperatura = sc.nextDouble();
		
		
		
		System.out.println("Kelvin = " + graus.kelvin(temperatura));
		System.out.println("Réaumur = " + graus.reaumur(temperatura));
		System.out.println("Rankine = " + graus.RA(temperatura));
		System.out.println("Fahrenheit = " + graus.F(temperatura));
		sc.close();
	}

}
