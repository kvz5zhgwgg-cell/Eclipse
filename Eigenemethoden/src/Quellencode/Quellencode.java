package Quellcode;

import java.util.Scanner;

public class Hauptprogramm
{

	public static void main(String[] args)
	{
		/* Variablendeklaration (lokal) */
		byte opt;
		int i;
		int n;
		
		int sum;
		int max;
		int min;
		double avg;
		
		int x[] = new int[100];
		
		/* Initialisierung */
		n=0;

		/* Instanzbildung */
		Scanner scan = new Scanner(System.in);
		
		/* Men�steuerung */
		for(;;)
		{
			/* Men�aufbau */
			System.out.println();
			System.out.println(" ZahlenanalysePlus");
			System.out.println(" =================");
			System.out.println(" 0 - Neue Zahl");
			System.out.println(" 1 - Alle Zahlen anzeigen");
			System.out.println(" 2 - Summe bilden");
			System.out.println(" 3 - Maximum suchen");
			System.out.println(" 4 - Minimum suchen");
			System.out.println(" 5 - Durchschnitt berechnen");
			System.out.println(" 6 - Sortieren (aufsteigend)");
			System.out.println(" 7 - Sortieren (absteigend)");
			System.out.println(" 8 - Alle Zahlen entfernen");
			System.out.println(" 9 - ENDE");
			System.out.print(" Ihre Wahl? ");			
			
			/* Option abfragen */
			opt=scan.nextByte();
			
			/* Option auswerten */
			if(opt==0)
			{
				/* Eingabe einer neuen Zahl */
				System.out.println();
				System.out.println(" Neue Zahl");
				System.out.println(" =========");
				System.out.printf(" %d. Zahl: ",n+1);
				x[n]=scan.nextInt();
				
				/* Anzahl der Zahlen erh�hen */
				n++;				
			}
			else if(opt==1)
			{
				/* Ausgabe aller Zahlen */
				System.out.printf("\n");
				System.out.printf("\n Alle Zahlen");
				System.out.printf("\n ===========");
				System.out.printf("\n");
				
				/* Absicherung */
				if(n==0)
				{
					/* Fehlermeldung */
					System.out.printf("\n Keine Zahlen vorhanden!");
					System.out.printf("\n");
				}
				else
				{
					System.out.println();
					
					for(i=0;i<n-1;i++)
					{
						System.out.printf(" %d,", x[i]);
					}
					System.out.printf(" %d\n", x[i]);
				}
			}
			else if(opt==2)
			{
				/* Summe bilden */
				sum=EigeneMethode.summe(x, n);
				
				System.out.println();
				System.out.printf(" Summe:  %d\n", sum);
			}
			else if(opt==3)
			{
				/* Maximum suchen */
				max=EigeneMethode.maximum(x, n);				
			
				System.out.println();
				System.out.printf(" Maximum: %d\n", max);
			}
			else if(opt==4)
			{
				/* Minimum suchen */
				min=EigeneMethode.minimum(x, n);				
				
				System.out.println();
				System.out.printf(" Minimum: %d\n", min);							
			}
			else if(opt==5)
			{
				/* Durchschnitt berechnen */
				avg=EigeneMethode.durchschnitt(x, n);
				
				System.out.println();
				System.out.printf(" Durchschnitt: %f\n", avg);											
			}
			else if(opt==6)
			{
				
			}
			else if(opt==7)
			{
				
			}
			else if(opt==8)
			{
				/* Alle Zahlen entfernen */
				System.out.printf("\n");
				System.out.printf("\n Alle Zahlen entfernen");
				System.out.printf("\n =====================");
				System.out.printf("\n");
				System.out.printf("\n Wirklich?");
				System.out.printf("\n 0 - Nein");
				System.out.printf("\n 1 - Ja");
				System.out.printf("\n Ihre Wahl? ");
				
				/* Option abfragen */
				opt=scan.nextByte();
				
				/* Option auswerten */
				if(opt==1)
				{
					n=0;
					System.out.printf("\n Jetzt ist alles weg!");
					System.out.printf("\n");
				}
			}
			
			/* Programm (Endlosschleife) beenden */
			if(opt==9) break;
		}
		
		/* Verabschiedung */
		System.out.println();
		System.out.println(" Auf Wiedersehen!");
	}
}