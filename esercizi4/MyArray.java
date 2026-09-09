/*
	Esercizio 1 - Tema d'esame 27/01/2022

	Implementare un metodo
	public static boolean almenoKNegativi(int[] a, int k)
	che dati un array di interi a ed un intero k
	restituisce true se in a compaiono almeno k numeri strettamente negativi,
	false altrimenti.

*/

public class MyArray
{
  public static boolean almenoKNegativi(int[] a, int k)
  {
    int cont = 0;

    for (int i=0; i< a.length; i++)
    {
      if (a[i] < 0)
       cont++;
    }

   if(cont >= k)
     return true;
   else
     return false;

  }
}
