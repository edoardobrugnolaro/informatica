

public class MyArraySplit {

	public static int[] split(int[] unArray){

		int[] risultato = new int[unArray.length];
		int p = 0 ;

		for (int i =0 ; i<unArray.length ; i++){
			if (unArray[i]%2 == 0){
				risultato[p]=unArray[i];
				p++;
			}
		}
		for (int j =0 ; j<unArray.length ; j++){
			if (unArray[j]%2 != 0){
				risultato[p]=unArray[j];
				p++;
			}
		}
		return risultato;
	}
}

/*
Progettare una classe MyArraySplit priva di variabili di esemplare ed avente un metodo statico

                   public static int[] split( int[] unArray )

che restituisce un array ottenuto spostando:

- a SINISTRA tutti i numeri PARI presenti in unArray

- a DESTRA tutti i numeri DISPARI

*** mantenendo l'ordine relativo *** degli elementi

Esempio:

Se l'array assegnato e'  [4, 13, 18, 7, 5, 8]

il metodo dovra' restituire l'array  [4, 18, 8, 13, 7, 5] */
