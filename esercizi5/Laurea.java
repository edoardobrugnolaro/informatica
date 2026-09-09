/*Un’universit`a desidera creare un archivio elettronico per la gestione dei propri docenti e delle
liste dei relativi studenti in tesi. Si assuma una classe Docente, avente una variabile d’istanza nome (stringa),
ed una classe Studente, avente come variabili d’istanza matricola (int) e docente, rappresentante un riferi-
mento al proprio docente relatore della tesi. Si assumano per le precedenti classi i relativi metodi di accesso,
modifica e costruttore, senza svilupparne il codice. Implementare la seguente classe:
public class Laurea{
private ArrayList<Docente> docenti;
private ArrayList<Studente> studenti;
public Laurea(){...}
private int cercaDocente(String unNomeDocente){...}
private int cercaMatricola(int unaMatricola){...}
public void aggiungiDocente(String unNomeDocente){...}
public void aggiungiStudente(int unaMatricola, String unNomeDocente){...}
public void eliminaDocente(String nomeDocenteEliminato, String nomeNuovoDocente){...}
public int contaStudenti(String unNomeDocente){...}
public Docente docenteMin(){...}
}
Il metodo cercaDocente restituisce l’indice, nell’arraylist docenti, del docente con il nome specificato o
-1 se tale docente non `e presente. Il metodo cercaMatricola restituisce l’indice, nell’arraylist studenti,
dello studente con la matricola specificata o -1 se tale studente non `e presente. Non sviluppare il codice del
metodo cercaMatricola. Il metodo aggiungiDocente inserisce un nuovo docente nell’arraylist docenti.
Il metodo aggiungiStudente inserisce un oggetto studente nell’arraylist studenti, con un riferimento al
proprio docente nell’arraylist docenti. Se il docente non `e presente, esso deve essere creato ed aggiunto. Non
devono mai essere duplicati studenti o docenti. Il metodo eliminaDocente rimuove dall’arraylist docenti il
docente indicato e sposta tutti i suoi studenti ad un nuovo docente specificato. Queste due operazioni vengono
compiute solo se entrambi i docenti sono gi`a presenti nell’arraylist docenti. Il metodo contaStudenti
restituisce il numero di studenti aventi come relatore il docente indicato e restituisce -1 se tale docente non
`e presente. Il metodo docenteMin restituisce il docente che `e relatore del minimo numero di studenti. Si
assuma che ci sia almeno un docente nell’arraylist docenti. Risolvere in modo arbitrario i casi di parit`a.
Sviluppare i metodi richiesti della classe Laurea nell’ordine in cui sono indicati.
In ogni metodo pubblico si dovr`a invocare almeno un metodo ausiliario (cio`e cercaDocente o cercaStudente)
oppure uno dei metodi pubblici precedentemente definiti. */


import java.util.ArrayList;

public class Laurea{

    private ArrayList<Docente> docenti;
    private ArrayList<Studente> studenti;

    public Laurea(){
    	docenti = new ArrayList<Docente>();
    	studenti = new ArrayList<Studente>();
    }

    private int cercaDocente(String unNomeDocente){

    	for(int i=0; i<docenti.size(); i++){
    		if(docenti.get(i).getNome().equals(unNomeDocente)){
    			return i;
    		}
    	}
    	return -1;
    }

    private int cercaMatricola(int unaMatricola){

    	for(int i=0; i<studenti.size(); i++){
    		if(studenti.get(i).getMatricola()==unaMatricola){
    			return i;
    		}
    	}
    	return -1;
    }

    public void aggiungiDocente(String unNomeDocente){
    	if(this.cercaDocente(unNomeDocente)==-1){ //se il docente non è presente nell'ArrayList docenti
    		Docente nuovoDocente = new Docente(unNomeDocente); //creo un nuovo docente e...
    		docenti.add(nuovoDocente);	//...lo aggiungo all'ArrayList docenti
    	}
    }

    public void aggiungiStudente(int unaMatricola, String unNomeDocente){
		if(this.cercaMatricola(unaMatricola)==-1){	//se lo studente non è presente nell'ArrayList studenti vado avanti
			if(this.cercaDocente(unNomeDocente)==-1){ //se il docente relatore non c'è nell'ArrayList docenti...
				this.aggiungiDocente(unNomeDocente);	//...lo aggiungo
			}
			//creo un nuovo studente, assegnandogli il relatore unNomeDocente
			Studente nuovoStudente = new Studente(unaMatricola, docenti.get(this.cercaDocente(unNomeDocente)));
			studenti.add(nuovoStudente); //e lo aggiungo all'ArrayList studenti
		}
    }

    public void eliminaDocente(String nomeDocenteEliminato, String nomeNuovoDocente){
		//vado avanti solo se il docente da eliminare e quello a cui assegnare i suoi studenti sono entrambi presenti nell'ArrayList docenti
		if(cercaDocente(nomeDocenteEliminato)!=-1 && cercaDocente(nomeNuovoDocente)!=-1){

			//prima di eliminare il docente, cerco tutti i suoi studenti e li assegno al nuovo docente
			for(int i=0; i<studenti.size(); i++){
				if(studenti.get(i).getDocente().getNome().equals(nomeDocenteEliminato)){
					studenti.get(i).setDocente(docenti.get(cercaDocente(nomeNuovoDocente)));
				}
			}

			//infine elimino il docente dall'ArrayList docenti
			docenti.remove(cercaDocente(nomeDocenteEliminato));
		}
    }

    public int contaStudenti(String unNomeDocente){
    		//se il docente non esiste esco dal metodo
    		if(cercaDocente(unNomeDocente)==-1){
    			return -1;
    		}

    		int conta = 0; //inizializzo a zero la variabile che deve contare gli studenti
    		for(int i=0; i<studenti.size(); i++){ //per ogni studente nell'ArrayList studenti
    			if( studenti.get(i).getDocente().getNome().equals(unNomeDocente) ){ //se il suo relatore è uguale a unNomeDocente
    				conta++; //ho trovato un'altro studente assegnato a quel relatore
    						//e quindi incremento la variabile conta
    			}
    		}
    		return conta;
    }

    public Docente docenteMin(){

  		int minimoFinoAQuelMomento;
  		int indiceMinimo;

  		//all'inizio ipotizzo che il docente con il numero minore di studenti si trovi
  		//nella prima posizione (indice 0) dell'ArrayList docenti
  		indiceMinimo = 0;
  		minimoFinoAQuelMomento = this.contaStudenti(docenti.get(0).getNome()); //numero di studenti assegnati a quel docente

  		for(int i=1; i<docenti.size(); i++){ //scorro i restanti docenti
  			if( this.contaStudenti( docenti.get(i).getNome() ) < minimoFinoAQuelMomento){ //se il docente i-esimo ha un numero di studenti inferiore
  				minimoFinoAQuelMomento = this.contaStudenti(docenti.get(i).getNome()); //aggiorno il numero minimo di studenti trovati fino a quel momento
  				indiceMinimo = i;	//aggiorno la posizione del docente con il minor numero di studenti
  			}
  		}

    	return docenti.get(indiceMinimo);
    }
}


