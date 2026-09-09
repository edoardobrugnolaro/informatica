public class Piano{
    private double orePerGiorno;
    private int giorniPerSettimana;
    private int settimaneDiVacanza;

    public double anni(int oreAttivita){
        return oreAttivita / (orePerGiorno * giorniPerSettimana * (52 - settimaneDiVacanza));
    }

    public Piano(double ore, int giorni, int settimane){

        orePerGiorno = ore;
        giorniPerSettimana = giorni;
        settimaneDiVacanza = settimane;

    }
}
