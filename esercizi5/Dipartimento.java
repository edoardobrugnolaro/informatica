/*
	Esercizio 2 - Tema d'esame 27/01/2022

Un dipartimento universitario desidera creare un software per la gestione
dei propri docenti e degli assegnisti di cui loro sono supervisori.

Si assuma una classe Docente, avente due variabili d’istanza nome (stringa) e cognome (stringa)
ed una classe Assegnista, avente come variabili d’istanza codice (intero), mesi (intero)
dell’assegno e un riferimento al proprio docente supervisore.

Si assumano per le precedenti classi i relativi metodi d’accesso, metodi di modifica e un
costruttore, senza svilupparne il codice.

Implementare i metodi della seguente classe.
Notare che il costruttore e alcuni metodi non vanno implementati
come chiaramente specificato sotto.

public class Dipartimento{
 private ArrayList<Docente> docenti;
 private ArrayList<Assegnista> assegnisti;
 public Dipartimento(){…} //DA NON SVILUPPARE
 private int indiceDocente(String unNome, String unCognome){…}
 private int indiceAssegnista(int unCodice){…} // DA NON SVILUPPARE
 public void inserisciDocente(String unNome, String unCognome){…} //DA NON SVILUPPARE
 public void inserisciAssegnista(int unCodice, int mesi, String unNome, String unCognome){…}
 public int mesiTotali(String unNome, String unCognome);
 public ArrayList<Assegnista> lista(int n){…}

Il metodo indiceDocente restituisce l'indice nell'ArrayList docenti del docente
con il nome e cognome specificati o -1 se esso non è presente. 

Il metodo indiceAssegnista (da non scrivere) restituisce l’indice nell’ArrayList assegnisti
dell’assegnista con il codice specificato o -1 se non è presente. 

Il metodo inserisciDocente (da non scrivere) inserisce un nuovo docente nell’ArrayList 
docenti, evitando di inserire duplicati.

Il metodo inserisciAssegnista inserisce un nuovo assegnista nell’ArrayList assegnisti,
con un riferimento al docente supervisore con il nome e cognome specificati,
evitando di inserire duplicati.

Il metodo mesiTotali restituisce il numero totale dei mesi degli assegni
di tutti gli assegnisti che hanno come supervisore il docente con nome e cognome
specificati e -1 se tale docente non è presente.

Il metodo lista restituisce un ArrayList contenente tutti gli assegnisti che hanno
un assegno con almeno il numero di mesi specificato.

Sviluppare i metodi richiesti nell’ordine in cui sono indicati.

*/

import java.util.ArrayList;

public class Dipartimento
{
    private ArrayList<Docente> docenti;
    private ArrayList<Assegnista> assegnisti;

    public Dipartimento()
    {
    	docenti = new ArrayList<Docente>();
    	assegnisti = new ArrayList<Assegnista>();
    }


    private int indiceDocente(String unNome, String unCognome)
    {
    	for(int i = 0; i < docenti.size(); i++)
    	{
    		if( docenti.get(i).getNome().equals(unNome) &&
    			docenti.get(i).getCognome().equals(unCognome) )
    			return i;
    	}
    	return -1;
    }


    private int indiceAssegnista(int unCodice)
    {
    	for(int i = 0; i < assegnisti.size(); i++)
    	{
    		if( assegnisti.get(i).getCodice() == unCodice)
    			return i;
    	}
    	return -1;
    }


    public void inserisciDocente(String unNome, String unCognome)
    {
    	if( this.indiceDocente(unNome, unCognome) == -1 )
    	{
    		Docente nuovoDocente = new Docente(unNome, unCognome);
    		docenti.add( nuovoDocente );
    	}
    }


    public void inserisciAssegnista(int unCodice, int mesi, String unNome, String unCognome)
    {
		if( this.indiceAssegnista(unCodice) == -1 )
		{
		   if(this.indiceDocente(unNome, unCognome) == -1)
				this.inserisciDocente(unNome, unCognome);

			Assegnista nuovoAssegnista = new Assegnista( unCodice, mesi, docenti.get(this.indiceDocente(unNome, unCognome)) );
			assegnisti.add(nuovoAssegnista);
		}
    }


    public int mesiTotali(String unNome, String unCognome)
    {
    		if(indiceDocente(unNome, unCognome) == -1)
    			return -1;

    		int mesiTot = 0;
    		for( int i = 0; i < assegnisti.size(); i++)
    		{
    			if( assegnisti.get(i).getDocente().getNome().equals(unNome) &&
    			    assegnisti.get(i).getDocente().getCognome().equals(unCognome))
    			{
    			   mesiTot = mesiTot + assegnisti.get(i).getMesi();
    		     }
    		}
    		return mesiTot;
    }


    public ArrayList<Assegnista> lista(int n)
    {
  		ArrayList<Assegnista> listaA = new  ArrayList<Assegnista>();

  		for( int i = 0; i < assegnisti.size(); i++)
    		{
    			if( assegnisti.get(i).getMesi() >= n )
    			{
    			   listaA.add( assegnisti.get(i));
    		     }
    		}
    	return listaA;
    }
}
