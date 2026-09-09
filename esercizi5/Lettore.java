/* Si desidera sviluppare il software per la gestione di un lettore di musica digitale. Assumere la
classe Cantante, avente la variabile d’istanza nome (String) e cognome (String) e la classe Canzone, avente
le variabili d’istanza titolo (String), durata (int) e cantante (riferimento a Cantante). Si assuma che ogni
cantante sia individuato in modo univoco dal suo cognome e che ogni canzone sia identificata in modo univoco
dal suo titolo. Si assuma siano gi`a disponibili i metodi d’accesso ed un costruttore per le classi Cantante e
Canzone (non sviluppare tale codice). Se dovesse servire un altro metodo in una delle classi Cantante o
Canzone deve essere sviluppato il suo codice e indicato in quale classe va inserito.
Sviluppare la seguente classe:
public class Lettore{
private ArrayList<Cantante> cantanti;
private ArrayList<Canzone> canzoni;
public Lettore(){...}
private int indiceCantante(String unCognome){...}
private int indiceCanzone(String unTitolo){...}
public void aggCantante(String unNome, String unCognome){...}
public void aggCanzone(String unTitolo, int unaDurata, String unNome, String unCognome){...}
public void rimuoviCantante(String unCognome);
public ArrayList<Canzone> lista(String unCognome, int d){...}
public ArrayList<Canzone> listaMax(){...}
}
Il metodo indiceCantante restituisce l’indice, nell’arraylist cantanti, del cantante con il cognome specificato o -1 se
esso non `e presente. Non sviluppare il codice del metodo indiceCantante.
Il metodo indiceCanzone restituisce l’indice, nell’arraylist canzoni, della canzone con il titolo specificato o -1 se essa non `e presente.
Il metodo aggCantanteinserisce un nuovo cantante (se non esiste gi`a) nell’arraylist cantanti. Il metodo aggCanzone inserisce una nuova
canzone (se non esiste gi`a) nell’arraylist canzoni. Se il cantante non `e presente bisogna aggiungerlo ma non vanno mai
creati doppioni.
Il metodo rimuoviCantante rimuove il cantante con il cognome specificato dall’arraylist cantanti(se esiste) e tutte le sue canzoni dall’arraylist canzoni.
Il metodo lista restituisce la lista delle canzoni che hanno come cantante quello con il cognome specificato e che hanno una durata minore al valore d fornito come parametro.
Il metodo listaMax restituisce la lista delle canzoni che hanno la durata massima. L’arraylist cantanti e l’arraylist
canzoni potrebbero anche essere vuoti.
Sviluppare il costruttore e i metodi richiesti della classe Lettore nell’ordine in cui sono indicati. */

import java.util.ArrayList;

public class Lettore
{
  private ArrayList<Cantante> cantanti;
  private ArrayList<Canzone> canzoni;

  public Lettore()
  {
	cantanti = new ArrayList<Cantante>();
	canzoni  = new ArrayList<Canzone>();
  }


  /** Metodo ausiliario:
	  restituisce **la posizione** dell'Cantante
	  che ha come cognome quello fornito
	  come parametro esplicito
	  o -1 se l'Cantante non è presente
	  nella lista cantanti
	*/
  private int indiceCantante(String unCognome){
	for(int pos = 0; pos < cantanti.size(); pos++)
	{
	 if( cantanti.get(pos).getCognome().
	         equalsIgnoreCase(unCognome) )
	   return pos;
	}
	return -1;
   }


   /** Metodo ausiliario:
	   restituisce la posizione del Canzone
	   che ha come titolo quello fornito
	   come parametro esplicito,
	   o -1 se il Canzone non è presente
	   nella lista canzoni
	*/
	private int indiceCanzone(String unTitolo){
	 for(int pos = 0; pos < canzoni.size(); pos ++)
	 {
		if(canzoni.get(pos).getTitolo().equalsIgnoreCase(unTitolo))
		  return pos;
	  }
	  return -1;
	}


	/** Metodo:
	    verifica se un Cantante è già presente
	    nella lista cantanti.
	    Se non è ancora presente,
	    aggiunge il cantante alla lista cantanti
	*/
	public void aggCantante(String unNome, String unCognome){
	  if(indiceCantante(unCognome) == -1)
	  {
		Cantante nuovo = new Cantante(unNome, unCognome);
		cantanti.add(nuovo);
	   }
	}


	/** Metodo:
	    verifica se un Canzone è già presente
	    nella lista canzoni.
	    Se non è ancora presente, aggiunge la canzone
		all'ArrayList
	*/
	public void aggCanzone(String unTitolo,int unaDurata, String unNome, String unCognome)
	{
	  if(indiceCanzone(unTitolo) == -1)
		{
		   if(indiceCantante(unCognome) == -1)
			  	cantanti.add(nuovo); 

		   int indiceCantante = indiceCantante(unCognome);
		   Cantante author = cantanti.get(indiceCantante);

		   Canzone nuovo = new Canzone(unTitolo, unaDurata, author);
		   canzoni.add(nuovo);
		}
	}


	/** Metodo:
	    indice un Cantante e
	    lo rimuove dalla lista cantanti.
	    Se è presente, rimuove il cantante
	    e le sue canzoni
    */
	public void rimuoviCantante(String unCognome)
	{
	  if(indiceCantante(unCognome) != -1)
	  {
	    for (int i = canzoni.size() -1 ; i >=0 ; i--)
	    {
		  if(canzoni.get(i).getCantante().getCognome().equalsIgnoreCase(unCognome))
		    canzoni.remove(i);
	     }
	   cantanti.remove( indiceCantante(unCognome));
	 }
	}


	/** Metodo:
	    ritorna la lista delle canzoni che hanno come cantante
	    quello con il cognome specificato e che hanno una durata minore al
	    valore intero specificato
	*/
	public ArrayList<Canzone> lista(String unCognome, int d)
	{
		ArrayList<Canzone> lista = new ArrayList<Canzone>();

		for(int i = 0; i < canzoni.size(); i++)
		{
			if(canzoni.get(i).getCantante().getCognome().equalsIgnoreCase(unCognome) &&
			   canzoni.get(i).getDurata() < d)
			 lista.add( canzoni.get(i) );
		}
		return lista;
	}


	/** Metodo:
	    ritorna la lista delle canzoni che hanno la durata massima.
	*/
	public ArrayList<Canzone> listaMax()
	{
		ArrayList<Canzone> lista = new ArrayList<Canzone>();

		if (canzoni.size() == 0)
		   return lista;

		int durata_max = canzoni.get(0).getDurata();

		//1. Trovo la durata massima

		for(int i = 1 ; i <canzoni.size() ; i++)
		{
			if(	canzoni.get(i).getDurata() > durata_max)
			    durata_max = canzoni.get(i).getDurata();
		}

		//2. Inserisco nell'arraylist lista tutte le canzoni con durata massima

		for(int i = 0 ; i <canzoni.size() ; i++)
		  {
			if(canzoni.get(i).getDurata() == durata_max)
			     lista.add( canzoni.get(i) );
			}

		return lista;
	}

	/** Metodo: restituisce una stringa contenente
	            tutti gli cantanti e tutte le canzoni
				presenti nel lettore
    */
	public String toString()
	{
	 String lista = "\nLista utenti:\n\n";

	 for(int i = 0; i < cantanti.size(); i++)
		lista = lista + cantanti.get(i).toString() + "\n";

	 lista = lista + "\nLista canzoni:\n\n";

	 for (int i = 0; i < canzoni.size(); i++)
	   lista = lista + canzoni.get(i).toString() + "\n";

	 return lista;
	}
}




