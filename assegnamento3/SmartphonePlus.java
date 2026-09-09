public class SmartphonePlus {
    private double credito;
    private int numeroChiamate;
    private double bonusMinuti;

    public SmartphonePlus(double credito, double unBonusMinuti){

        this.credito = credito;
        bonusMinuti = unBonusMinuti;
        //numeroChiamate= ?
    }

    public void ricarica(double unCredito){

        credito = credito + unCredito;
    }

    public void chiama(double minuti){
		if(bonusMinuti >= minuti){
			bonusMinuti = bonusMinuti - minuti;
		} else{
			credito -= (0.40 * (minuti-bonusMinuti));
			bonusMinuti = 0;
		}
		numeroChiamate++;
	}

    public double getCredito(){
         return credito;
    }

    public int getNumeroChiamate(){
        return numeroChiamate;
    }

    public double getBonusMinuti(){
        return bonusMinuti;
    }

}
