package Quellencode;

public class pkw 
{
   /* Instanzvariablen */
	private int kmStand;
	private float tankInhalt;
	private float tankVolumen;
	private float verbrauch;

	/* Konstruktor */
	public pkw()
	{
		kmStand=10;
		tankInhalt=5.0f;
		tankVolumen=60.0f;
		verbrauch=6.4f;
	}
	
	/* Getter-Methoden*/
	public int get_kmStand()
	{
		return kmStand;
	}
	
	public float get_tankInhalt()
	{
		return tankInhalt;
	}
	
	/* Allgemiene Methode*/
	public void fahren(int km)
	{
		kmStand=kmStand + km;
		tankInhalt = tankInhalt - verbrauch*km/100;
	}
	
	public void tanken(float liter)
	{
		tankInhalt=tankInhalt + liter;
		
	}
	
}
