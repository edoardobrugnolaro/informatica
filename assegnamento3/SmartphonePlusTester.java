public class SmartphonePlusTester {
    public static void main(String [] args){
        SmartphonePlus telefono = new SmartphonePlus(10, 100);

        telefono.ricarica(12);
        telefono.chiama(14);

        System.out.print("Il credito iniziale  e': ");
        System.out.println(telefono.getCredito());

        System.out.print("Il numero di chiamate e': ");
        System.out.println(telefono.getNumeroChiamate());

        System.out.print("Il numero di bonusMinuti e': ");
        System.out.println(telefono.getBonusMinuti());



    }



}
