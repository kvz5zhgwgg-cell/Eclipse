package Quellcode;

public class EigeneMethode
{
	/* Methode: "Summe bilden" */
	public static int summe(int[]x, int n)
	{
		/* Variablendeklaration (lokal) */
		int sum;
		int i;
		
		/* Summe bilden */
		sum=0;
		
		for(i=0;i<n;i++)
			sum=sum+x[i];
		
		/* R�ckgabewert zur�ckliefern */
		return sum;		
	}
	
	public static int maximum(int[]x, int n)
	{
		/* Variablendeklaration */
		int max;
		int i;
		
		/* Maximum suchen */
		max=x[0];
		
		for(i=1;i<n;i++)
			if(x[i]>max)
				max=x[i];
		
		/* R�ckgabewert zur�ckliefern */
		return max;
		
	}

	public static int minimum(int[]x, int n)
	{
		/* Variablendeklaration */
		int min;
		int i;
		
		/* Minimum suchen */
		min=x[0];
		
		for(i=1;i<n;i++)
			if(x[i]<min)
				min=x[i];
		
		/* R�ckgabewert zur�ckliefern */
		return min;		
	}
	
	public static double durchschnitt(int[]x, int n)
	{
		/* Variablendeklaration */
		double ds;
		
		ds=(double)summe(x,n)/n;
		
		return ds;
	}
	
	public static void BubbleUp(int []x, int n)
	{
		Boolean sortiert;
		int i;
		int h;
		
		/* bubbleSort-Algorithmus*/
		do
		{
			sortiert=true;
			
			for(i=0;i<n-1;i++)
			{
				if(x[i+1]<x[i])
				{
					// Dreieckstausch
					h=x[i];
					x[i]=x[i+1];
					x[i+1]=h;
					
					sortiert=false;
					
						
				}
			}
		}while(sortiert!=true);
		/* Variablendeklaration */
		double ds;
		
		ds=(double)summe(x,n)/n;
		
		return ds;
	}
	/* Variablendeklaration */
	double ds;
	
	ds=(double)summe(x,n)/n;
	
	return ds;
}

public static void BubbleUp(int []x, int n)
{
	Boolean sortiert;
	int i;
	int h;
	
	/* bubbleSort-Algorithmus*/
	do
	{
		sortiert=true;
		
		for(i=0;i<n-1;i++)
		{
			if(x[i+1]<x[i])
			{
				// Dreieckstausch
				h=x[i];
				x[i]=x[i+1];
				x[i+1]=h;
				
				sortiert=false;
				
					
			}
		}
	}while(sortiert!=true);
	}
	
	public static void BubbleDown(int []x, int n)
	{
		/* Variablendeklaration */
		double ds;
		
		ds=(double)summe(x,n)/n;
		
		return ds;
	}
	
	public static void BubbleUp(int []x, int n)
	{

	}
	
}