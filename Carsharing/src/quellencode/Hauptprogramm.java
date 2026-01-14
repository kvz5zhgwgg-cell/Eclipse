package quellencode;

import java.util.Scanner;


public class Hauptprogramm {

	public static void main(String[] args) 
	
	{
		
		//Variablendeklaration
		byte fzgkl;
		short km;
		float stdpreis;
		float kmpreis;
		float betrag;
		short std;
		byte opt;
		
		
		
		
		//initialisierung
		fzgkl=0;
		
		//Instanzbildung
		Scanner scan=new Scanner(System.in);
		
			
		//Endlosschleife
		for(;;)
		{	
				
			
			//Eingabe
			while(fzgkl!=1 && fzgkl!=2)
			{
				System.out.print("Fahrzeugklasse:"); 
				fzgkl=scan.nextByte();
			}
			
			System.out.print(" Gefahrene Kilometer:");
			km=scan.nextShort();
			
			System.out.print(" Stunden:");
			std=scan.nextShort();
			
			//Preisfindung
			if(fzgkl==1)
			{
				stdpreis=3.0f;
				
				
				if(km>1000)
					kmpreis=0.25f;
				else if (km>500)
				 kmpreis=0.27f;
				 else if (km>250)
					 kmpreis=0.29f;
				 else if (km>100)
					 kmpreis=0.031f;
				 else
					kmpreis=0.33f;
				
			}
			else
			{
				stdpreis=4.0f;
				
				
				if(km<101)
					kmpreis=0.38f;
				else if (km<251)
					kmpreis=0.36f;
				else if(km<501)
					kmpreis=0.34f;
				else if (km<1001)
					kmpreis=0.32f;
				else
					kmpreis=0.30f;
				
				
					
			}
			//Berechnung
			betrag=kmpreis*km+stdpreis+std;
			
			
			
			//Ausgabe
			System.out.printf(" Rechnungsbetrag: %.2f Euro ", betrag);
			
			//Menü
			System.out.println();
			System.out.println(" 1- Noch ein Fahrzeug");
			System.out.println(" 0- Ende");
			opt=scan.nextByte();
			
			if(opt==0)
				break;
			
			
		}
	}

}
