
public class SommaQuadrati{
  public static int[] sommaQuadrati(int[] myArray){
    int[] risultato = new int[myArray.length];

    for (int i = 0; i<risultato.length; i++) {
      //vado a scrivere in risultato[i]
      //devo sommare tutti i quadrati fino alla posizione i
      int somma = 0;
      for (int j = 0; j<=i; j++) {
        //sommo il quadrato dell' elemento dell' array in posizione j
        somma = somma + ( myArray[j] * myArray[j] );
      }
      // somma contiene la somma dei quadrati fino alla pos i.
      // lo salvo nella casellina
      risultato[i] = somma;
    }

    return risultato;
  }
}



/*  Si implementi un metodo statico public static int[] sommaQuadrati(int[] myArray) che
restituisce un nuovo array della stessa lunghezza di myArray dove il valore in posizione i-esima `e dato dalla
somma dei quadrati dei numeri interi presenti in myArray dalla posizione 0 alla posizione i-esima */
