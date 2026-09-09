/*
Si desidera sviluppare un programma per la gestione di un archivio di una scuola di musica dove
ci sono vari strumenti musicali. Si consideri la classe Strumento avente variabile d’istanza nome (stringa) ed
una classe Studente con variabili d’istanza matricola (intero) e strumento un riferimento ad un oggetto
di classe Strumento. Si assuma siano gia disponibili i metodi d’accesso ed un costruttore per ciascuna delle
due classi (non sviluppare tale codice). Se dovesse servire un altro metodo in una delle classi Strumento
o Studente deve essere sviluppato il suo codice e indicato in quale classe va inserito.
Sviluppare la seguente classe:

Il metodo indiceStrumento restituisce l’indice, nell’arraylist strumenti, dello strumento con il nome specificato o -1 se
tale strumento non `e presente. Non sviluppare il codice del metodo indiceStrumento.
Il metodo indiceStudente restituisce l’indice, nell’arraylist studenti, dello studente con il numero di matricola specificato o -1 se tale studente
non `e presente.
Il metodo aggStrumento inserisce un nuovo strumento (se non esiste gi`a) nell’arraylist strumenti.
Non sviluppare il codice del metodo aggStrumento.
Il metodo aggStudente inserisce un nuovo studente (se non esiste gi`a) nell’arraylist studenti. Se lo strumento non `e presente bisogna aggiungerlo ma non vanno mai creati
doppioni.
Il metodo contaStudenti restituisce il numero di studenti che suonano lo strumento con nome specificato.
Il metodo listaStrumenti restituisce la lista degli strumenti che hanno il secondo carattere del nome che coincide con
il carattere fornito come parametro. Il metodo cambiaStrumento cambia lo strumento dello studente con matricola
specificata con lo strumento con nome nomeNuovo. Tale metodo eﬀettua questa operazione se lo studente specificato
`e gi`a presente. Inoltre se il nuovo strumento non `e presente nell’arraylist strumenti, esso va aggiunto all’arraylist
strumenti. Il metodo strumentoMax restituisce un riferimento al primo strumento nell’arraylist strumenti, che `e
suonato dal maggior numero di studenti, e il cui nome inizia con il carattere specificato. L’arraylist strumenti potrebbe
anche essere vuoto. Sviluppare il costruttore e i metodi richiesti della classe ScuolaMusica nell’ordine in cui
sono indicati.

*/


import java.util.ArrayList;

public class ScuolaMusica
{
private ArrayList<Strumento> strumenti;
private ArrayList<Studente> studenti;

 public ScuolaMusica()
 {
  strumenti = new ArrayList<Strumento>();
  studenti = new ArrayList<Studente>();
 }


 private int indiceStrumento(String unNome)
 {
  int result=-1;
  for(int i = 0;i<strumenti.size();i++)
  {
   if(strumenti.get(i).getNome().equalsIgnoreCase(unNome))
     result=i;
  }
  return result;
 }





 private int indiceStudente(int unaMatricola)
 {
  int result=-1;
  for(int i=0;i<studenti.size();i++)
  {
   if (studenti.get(i).getMatricola() == unaMatricola)
     result=i;
  }
  return result;
 }


 public void aggStrumento(String unNome)
 {
  if(indiceStrumento(unNome)!= -1)
    return;
  strumenti.add(new Strumento(unNome));
 }


 public void aggStudente(int unaMatricola, String unNomeStrumento)
 {
  if(indiceStudente(unaMatricola)!= -1)
    return;
  aggStrumento(unNomeStrumento);
  studenti.add(new Studente(unaMatricola, strumenti.get(indiceStrumento(unNomeStrumento))));
 }


 public int contaStudenti(String unNomeStrumento)
 {
  int cont = 0;
  for(int i=0;i<studenti.size();i++)
  {
    if(studenti.get(i).getStrumento().getNome().equalsIgnoreCase(unNomeStrumento))
     cont ++;
  }
  return cont;
 }

 /*
 Il metodo listaStrumenti restituisce la lista degli strumenti
 che hanno il secondo carattere del nome che coincide con
 il carattere fornito come parametro.
 */

 public ArrayList<Strumento> listaStrumenti(char c)
 {
  ArrayList<Strumento> lista = new ArrayList<Strumento>();

  for(int i=0;i<strumenti.size();i++)
  {
        String nome = strumenti.get(i).getNome();

         if(nome.charAt(1) == c)
           lista.add(strumenti.get(i));

   }
  return lista;
 }

  public void cambiaStrumento(int unaMatricola, String nomeNuovo)
 {
  if (indiceStudente(unaMatricola) != -1)
  {
    aggStrumento(nomeNuovo);

    studenti.get(indiceStudente(unaMatricola)).setStrumento(strumenti.get(indiceStrumento(nomeNuovo)));
  }
  }


  public Strumento strumentoMax(char c)
 {
  if(strumenti.size()==0)
       return null;

  int indice = 0;
  int max = 0;

  for(int i=0;i<strumenti.size();i++)
  {
    int numStrumenti = contaStudenti(strumenti.get(i).getNome());
    if( numStrumenti > max  &&  strumenti.get(i).getNome().charAt(0) == c)
    {
      max = numStrumenti;
      indice = i;
     }
  }
   return strumenti.get(indice);
 }


public String toString()
	{
	 String  scuola = "\nLista strumenti:\n\n";

	 for(int i = 0; i < strumenti.size(); i++)
		scuola = scuola +strumenti.get(i).toString() + "\n";

	scuola = scuola + "\nLista studenti-strumenti:\n\n";

	 for (int i = 0; i < studenti.size(); i++)
	    scuola = scuola +
			             studenti.get(i).toString() + "\n";

	 return scuola;
	}

}










