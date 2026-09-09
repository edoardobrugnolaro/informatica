/* es. 5 del 7/2/2015
Una agenzia turistica desidera gestire elettronicamente i propri viaggi organizzati.
Assumere la classe Viaggio avente la variabile d’istanza citt`a (String), e la classe Pullman,
avente le tre variabili d’istanza numPersone (int), maxPersone (int) e unViaggio (riferimento a Viaggio).
Assumere per tali classi gli usuali metodi di costruzione, accesso e modifica senza sviluppare il codice relativo.
La classe AgenziaTuristica `e cos`ı definita:
    public class AgenziaTuristica {
      private final int MAX_PERSONE = 45;
      private ArrayList<Viaggio> viaggi;
      private ArrayList<Pullman> mezzi;
      public AgenziaTuristica(){...};
      public void aggiungiViaggio(String unaCitta){...};
      public ArrayList<Pullman> CercaPullmanViaggio(String unaCitta){...};
      public Pullman CercaPullmanNonPieno(String unaCitta){...};
      public void prenotaViaggio(String unaCitta, int unNumPersone){...};
      public void partenza(String unaCitta){...};
      public Viaggio statistica(){...};
};
Non possono esistere nel sistema piu` viaggi aventi la stessa citt`a.
Ciascun oggetto Pullman deve sempre avere un riferimento al viaggio per cui `e stato prenotato, e deve trasportare un numero di persone non superiore a MAX PERSONE.
L’idea della classe AgenziaTuristica `e di iscrivere persone ad un viaggio occupando tutti
i posti liberi disponibili prima di prenotare un nuovo pullman.
Il metodo aggiungiViaggio inserisce un nuovo viaggio nel sistema, e crea un nuovo pullman con zero persone e numero massimo di persone MAX PERSONE.
Il metodo CercaPullmanViaggio restituisce una lista con tutti i pullman associati al viaggio specificato dal parametro.
Il metodo CercaPullmanNonPieno considera tutti i pullman associati al viaggio specificato, e restituisce quello che non ha ancora raggiunto il numero massimo di persone MAX PERSONE (restituire null se tutti i pullman sono pieni).
I
l metodo prenotaViaggio iscrive un numero di persone al viaggio specificato dal parametro; rifiutare iscrizioni per un numero di persone superiore a MAX PERSONE.
Le persone iscritte devono essere inserite nel pullman associato al viaggio che ha ancora posti liberi; se tale pullman non ha un numero sufficiente di posti liberi,
aggiungere un nuovo pullman al sistema, avente il numero massimo di persone MAX PERSONE, e contenente le persone in eccedenza.

Il metodo partenza rimuove dal sistema il viaggio specificato dal parametro, assieme a tutti i pullman ad esso associati.
Infine,il metodo statistica restituisce il viaggio con maggior numero di persone iscritte; risolvere arbitrariamente i casi di parit`a.
*/

import java.util.ArrayList;

public class AgenziaTuristica {
	private final int MAX_PERSONE = 45;
	private ArrayList<Viaggio> viaggi;
    private ArrayList<Pullman> mezzi;

    public AgenziaTuristica(){
    	viaggi = new ArrayList<Viaggio>();
    	mezzi = new ArrayList<Pullman>();
    }

    private int cercaViaggio(String unaCitta){ //metodo ausiliario non richiesto dal testo
    											//ma aggiunto per facilitare la scrittura del codice
    	for (int i = 0; i < viaggi.size(); i++) {
    		if (viaggi.get(i).getCitta().equals(unaCitta))
    			return i;
    	}
    	return -1;
    }

    public void aggiungiViaggio(String unaCitta){

    	if (cercaViaggio(unaCitta)==-1) {	//se non c'è nessun viaggio diretto a unaCitta...
    		Viaggio nuovoViaggio = new Viaggio(unaCitta); //...creo un nuovo viaggio
			Viaggio nuovoPullamn = new Pullman(MAX PERSONE, nuovo viaggio);
    		viaggi.add(nuovoViaggio);	//e lo aggiungo all'ArrayList viaggi
    		mezzi.add(new Pullman(nuovoPullman, nuovoViaggio)); //poi creo un pullman diretto a unaCitta
    															//e lo aggiungo all'ArrayList mezzi
    	}
    }

    public ArrayList<Pullman> cercaPullmanViaggio(String unaCitta){
    	ArrayList<Pullman> out = new ArrayList<Pullman>(); //creo un ArrayList inizialmente vuoto
    	for (int i = 0; i < mezzi.size(); i++) { //per ogni pullman nell'ArrayList mezzi...
    		if( mezzi.get(i).getViaggio().getCitta().equals(unaCitta) ) //se il pullman i-esimo è diretto a unaCittà
    			out.add(mezzi.get(i));	//lo aggiungo all'ArrayList che restituirò come risultato finale
    	}
    	return out;
    }

    public Pullman cercaPullmanNonPieno(String unaCitta){
    	ArrayList<Pullman> listaPullman = cercaPullmanViaggio(unaCitta); //creo una nuova lista
    																	//che contiene tutti i pullman diretti a unaCitta
    	for (int i = 0; i < listaPullman.size(); i++){
    		if (listaPullman.get(i).getNumPersone() < listaPullman.get(i).getMaxPersone() )
    			return listaPullman.get(i);
    	}
    	return null;
    }

    public void prenotaViaggio(String unaCitta, int personeDaSistemare){
      if(personeDaSistemare <= MAX_PERSONE){

    	Pullman pullmanDaRiempire = cercaPullmanNonPieno(unaCitta); //recupero pullman disponibile per unaCitta
    	if (pullmanDaRiempire != null){	//se esiste un pullman libero e...
    		int postiDisponibili = pullmanDaRiempire.getMaxPersone() - pullmanDaRiempire.getNumPersone();
    		if (postiDisponibili >= personeDaSistemare) { //...ha abbastanza posti liberi
    			//aggiungo i nuovi iscritti su quel pulmann
    			pullmanDaRiempire.setNumPersone(pullmanDaRiempire.getNumPersone()+personeDaSistemare);
    			return;
    		}
    		else{ //altrimenti, se il pullman non ha abbastanza posti liberi
    			//aggiungo quante persone ci stanno al pullman da riempire
    			pullmanDaRiempire.setNumPersone(pullmanDaRiempire.getMaxPersone());
    			personeDaSistemare = personeDaSistemare-postiDisponibili;
    			//creo un nuovo pullman e aggiungo le persone rimanenti
    			Pullman nuovoPullman = new Pullman(MAX_PERSONE, pullmanDaRiempire.getViaggio());
    			nuovoPullman.setNumPersone(personeDaSistemare);
    			mezzi.add(nuovoPullman);
    		}
    	}
    	else{ //se non ci sono pullman disponibili, ne creo uno nuovo
    		Pullman nuovoPullman = new Pullman( MAX_PERSONE, viaggi.get(cercaViaggio(unaCitta)) );
    		nuovoPullman.setNumPersone(personeDaSistemare);
    		mezzi.add(nuovoPullman);
    	}
      }
      else return;
    }

    public void partenza(String unaCitta){
    	//prima rimuovo i pullman assegnati al viaggio
    	for (int i = mezzi.size()-1; i >= 0 ; i--) { //scorro tutti i pullman a partire dall'ultimo
    		if( mezzi.get(i).getViaggio().getCitta().equals(unaCitta) )
    			mezzi.remove(i);
    	}

    	//e solo alla fine rimuovo il viaggio
    	viaggi.remove(cercaViaggio(unaCitta));
    }

    public Viaggio statistica(){
    	int maxPersone = -1;	//massimo numero di persone fino a quel momento
    	Viaggio viaggioMaxPersone = null;	//viaggio per cui si è calcolato il numero massimo
    	for (int i = 0; i < viaggi.size(); i++) { //scorro tutti i viaggi

    		ArrayList<Pullman> listaPullman = cercaPullmanViaggio(viaggi.get(i).getCitta()); //ottengo i pullman associati al viaggio i-esimo
    		int contaPersone = 0; //variabile che mantiene la somma corrente

    		for (int j = 0; j < listaPullman.size(); j++) { //scorro tutti i pullman associati al viaggio i-esimo
    			contaPersone = contaPersone + mezzi.get(j).getNumPersone(); //aggiorna la conta sommando le persone sul pullman j-esimo
    		}
    		if (contaPersone > maxPersone){ //se il viaggio i-esimo ha più persone del massimo fino a quel momento
    			maxPersone = contaPersone; //aggiorno il massimo
    			viaggioMaxPersone = viaggi.get(i); //salvo un riferimento al viaggio i-esimo
    		}
    	}
    	return viaggioMaxPersone;
    }
}
