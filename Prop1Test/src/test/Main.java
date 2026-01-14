package test;

import java.util.Scanner;

public class Hauptprogramm
{

	public static void main(String[] args)
	{
		// Variablendeklaration
		short b;
		short h;
		short g;
		short r;
		
		
		double A;
		double PI = 3.1415;
		
		
		
		byte opt;
		
		// Instanz bilden (Objekt erzeugen)
		Scanner scan = new Scanner(System.in);
		
		// Men�aufbau
		System.out.println();
		System.out.println(" 1 - Rechteck");
		System.out.println(" 2 - Dreieck");
		System.out.print(" Ihre Wahl? ");
		opt=scan.nextByte();
		
		// Option auswerten
		if(opt==1)
		{		
			// Eingabe
			System.out.println();
			System.out.println("Rechteck");
			System.out.println("========");
			
			System.out.printf("\n");
			System.out.printf("Breite in [cm]: b = ");
			b = scan.nextShort();
			System.out.printf("Hoehe in [cm]: h = ");
			h = scan.nextShort();
			
			// Verarbeitung
			A = b * h;
			
			// Ausgabe
			System.out.printf("Ergebnis:");			
			System.out.println();
			System.out.printf(" A = %d [cm^2]" , A);
		}		
		else
		{
			// Eingabe
			System.out.println();
			System.out.println("Dreieck");
			System.out.println("=======");
			
			System.out.printf("\n");
			System.out.printf("Grundlinie in [cm]: g = ");
			g = scan.nextShort();
			System.out.printf("Hoehe in [cm]: h = ");
			h = scan.nextShort();
			
			// Verarbeitung
			A = g * h / 2;
			
			// Ausgabe
			System.out.printf("Ergebnis:");			
			System.out.println();
			System.out.printf(" A = %d [cm^2]" , A);			
		}
		
		else if (opt==3)
			
		{
			
			// Eingabe
			System.out.println();
			System.out.println("Kreis");
			System.out.println("========");
			
			System.out.printf("\n");
			System.out.printf("Radius in [cm]: r = ");
			r = scan.nextShort();
			
			
			// Verarbeitung
			A = r*r * PI;
			
			// Ausgabe
			System.out.printf("Ergebnis:");			
			System.out.println();
			System.out.printf(" A = %.2f [cm^2]" , A);
			System.out.println();
			
			
		}
		else if (opt==0)
		{
			
		{
		break;
		}
			
		}
		
		// Verabschiebung
		System.out.println();
		System.out.println("Auf Wiedersehen!");
		scan.close();
		

	}
}