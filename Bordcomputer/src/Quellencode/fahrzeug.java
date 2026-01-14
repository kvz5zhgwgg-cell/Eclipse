package Quellencode;

public class fahrzeug {

	public static void main(String[] args) 
	{
		/* Instanzbilden*/
		pkw herbie = new pkw();
		
		/* Kilometerstand abfragen und ausgeben*/
		System.out.printf("\n Kilometerstand: %d km",herbie.get_kmStand());
		
		/* Tankinhalt abfrag und ausgeben*/
		 System.out.printf("\n Tankinhalt: %.2f Liter", herbie.get_tankInhalt());
		 
		 
		 /* Herbie fährt 50 km*/
		 herbie.fahren(50);
		 
	
		/* Kilometerstand abfragen und ausgeben*/
		 System.out.printf("\n Kilometerstand: %d km",herbie.get_kmStand());
			
		/* Tankinhalt abfrag und ausgeben*/
		System.out.printf("\n Tankinhalt: %.2f Liter", herbie.get_tankInhalt());
			 
		 /* Herbie tankt 20 Liter*/
		herbie.tanken(20);
		
		/* Kilometerstand abfragen und ausgeben*/
		System.out.printf("\n Kilometerstand: %d km",herbie.get_kmStand());
				
		/* Tankinhalt abfrag und ausgeben*/
		System.out.printf("\n Tankinhalt: %.2f Liter", herbie.get_tankInhalt());
				 
	}

}
