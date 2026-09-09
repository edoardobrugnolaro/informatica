/*
	Esercizio 1 - Tema d'esame 15/02/2022

	Implementare un metodo public static int[] concatenaArray(int[] a, int[] b)
	che, dati due array a e b di interi,
	restituisce l’array in cui b viene attaccato alla fine di a.

	Ad esempio, dati a = {3,2,4} e b = {1,2,5,6},
	il metodo restituisce l’array {3,2,4,1,2,5,6}.

*/

public class MyArrayConcatena
{
  public static int[] concatenaArray(int[] a, int[] b)
  {
    int[] result = new int[a.length + b.length];

    for (int i=0; i< a.length; i++)
    {
      result[i] = a[i];
    }

    for (int i=0; i< b.length; i++)
    {
      result[i + a.length] = b[i];
    }

    return result;
  }

}
