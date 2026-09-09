
public class AlmenoDue {
  public static boolean almenoDue(int[] array1, int[] array2){
    if (array1.length %2 != 0 || array2.length %2 != 0) { //se array1 non ha lunghezza pari oppure a2 non ha lunghezza pari
      return false; // la condizione non è rispettata e restituisco false
    }

    for (int i = 0; i< array1.length; i++) {
      //array1[i] è l'int che voglio contare nel secondo array
      int conta = 0;
      for (int j= 0; j<array2.length; j++) { //scorriamo tutti gli el di a2
        if (array1[i]==array2[j]) {
          conta = conta +1;
        }
      } // alla fine del for conta contiene quante volte array1[i] appare in array2
      if (conta < 2) { // vuol dire che esiste un elemento di a1 che non appare almeno due volte in a2
        return false;
      }
    }
    // non ci sarei arrivato se avessi fatto return false perché un elemento appariva meno di due volte
    // QUINDI tutti gli elementi appaiono almeno due volte.
    return true;
  }
}




/* Implementare un metodo public static boolean almenoDue(int[] array1, int[] array2)
che restituisce true se entrambi gli array hanno un numero pari di elementi e
ogni elemento del primo array array1 compare almeno due volte nel secondo array array2.
Ad esempio, se il primo array e' [6, 1, 5, 4] e
il secondo array e' 			 [6, 6, 5, 1, 1, 6, 4, 4, 5, 4],
il metodo restituisce true,
mentre se il primo array e' [6, 1, 5, 4] e il secondo array e'
[6, 5, 1, 6, 6, 1] il metodo restituisce false,
perche' due elementi del primo array,
che sono 5 e 4, non compaiono almeno due volte nel secondo array.

Per risolvere l’esercizio usare cicli for annidati. */
