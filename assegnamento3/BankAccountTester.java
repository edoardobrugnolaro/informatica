import java.util.Scanner;

public class BankAccountTester
{
    public static void main( String[] args )
    {
        Scanner input = new Scanner( System.in );
        BankAccount current = new BankAccount(50000); //Magari :(
        int choice;
        double amount;

        System.out.println( "Menu: 1=deposit, 2=withdraw, 3=amount." );
        choice = input.nextInt();
        if ( choice == 1 )
        {
            System.out.println( "How much money do you want to deposit?" );
            amount = input.nextDouble();
            current.deposit( amount );
            System.out.println( "Amount after deposit: " + current.getBalance() );
        }
        else if ( choice == 2 )
        {
            System.out.println( "How much money do you want to withdraw?" );
            amount = input.nextDouble();
            if ( amount > current.getBalance() )
            {
                System.out.println( "Ti piacerebbe." );
            }
            else
            {
                current.withdraw( amount );
                System.out.println( "Amount after withdraw: " + current.getBalance() );
            }
        }
        else if ( choice == 3 )
        {
            System.out.println( "Current amount: " + current.getBalance() );
        }
        else
        {
            System.out.println( "Error!" );
        }
    }
}
