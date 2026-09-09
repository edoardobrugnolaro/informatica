
public class CalendarTester {
    public static void main(String [] args){
        Calendar calendario = new Calendar(21,10,2021);

        calendario.nextDay();
        System.out.printf("%d/%d/%d \n",calendario.getDay(),calendario.getMonth(),calendario.getYear());
    }
}
