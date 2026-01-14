package Zahlen;

import java.util.Scanner;

public class Hauptprogramm 
{
	public static void main(String[] args)
	{
		// Variablendeklaration
		int n;
		int i;
		int j;
		int sum;
		int max;
		int min;
		int x[] = new int[100];
		
		// Instanz bilden
		Scanner scan = new Scanner(System.in);
		
		
		// Anzahl der Zahlen erfragen
		System.out.println(" \n Anzahl der Zahlen: ");
		n = scan.nextInt();
		
	
		
		// Eingaben der Zahlen in das Array
		System.out.println();
		
		for(i=0;i<n;i++)
		{
			System.out.printf("%2d. Zahl: ", i+1);
			x[i]=scan.nextInt();
			
		}
		
		// Ausgabe alle Zahlen aus dem Array
     	System.out.printf("\n");
     	
     	//Zahlenzähler initialisieren
     	j=0;
		
		for(i=0;i<n-1;i++)
			
		{
			// Zahlenzähler hochzählen
			j++;
			
			if(j==5)
			{
				System.out.printf("%4d\n", x[i]);
				j=0;
			}
			else
			{
				System.out.printf("%4d, ", x[i]);
			}
			
		}
			System.out.printf("%4d, ", x[i]);
		
		

		// Summe bilden
		sum=0;
		
		for(i=0;i<n;i++)
		{
			sum=sum+x[i];
		}
		
		System.out.printf("\n");
		System.out.printf("\n Summe: %d", sum);
		
		// Maximum suchen
		max=x[0];
		
		for(i=1;i<n;i++)
		{
			if(x[i]>max)
				max=x[i];
		}
		System.out.printf("\n");
		System.out.printf("\n Maximum: %d", max);
		
		//Minimum suchen
		min=x[0];
		
		for(i=1;i<n;i++)
		{
			if(x[i]<min)
				min=x[i];
		}
		System.out.printf("\n");
		System.out.printf("\n Minimum: %d", min);
			
		
		// Verabschiedung
		System.out.println();
		System.out.println();
		System.out.println(" Auf Wiedersehen");
		
	

	}
}
