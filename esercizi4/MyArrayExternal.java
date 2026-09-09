
public class MyArrayExternal {

	public static int[] external(int[] unArray){
		int[] risultato = new int[unArray.length];

		for(int i=0 ; i<unArray.length ; i++){
			int prodotto = 1;
			for(int j=0; j<unArray.length ; j++){
				if (i != j){
					prodotto = prodotto * unArray[j];
				}
			}
			risultato[i]= prodotto;
		}
		return risultato;
	}
}

/*
Progettare una classe MyArrayExternal senza variabili di esemplare ed avente un metodo statico

 public static int[] external (int[] unArray)

che preso l'array fornito come parametro esplicito (unArray)  restituisce un nuovo array (result) che:

 - ha la stessa lunghezza dell'array di partenza e

 - in ogni casella (result[i]) ha  ** il prodotto di tutti i numeri ** dell'array unArray ** eccetto ** il valore che si trova nella casella i-esima dell'array unArray.

Esempio:

unArray =  [2, 3, 4]

result = [12, 8, 6] */
