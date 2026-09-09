public class AlmenoDueTester
{
  public static void main(String[] args)
  {
    AlmenoDue myTest = new AlmenoDue();
    int[] myArray1 = {6, 1, 5, 4};
    int[] myArray2 = {6, 6, 5, 1, 1, 6, 4, 4, 5, 4};

    System.out.println(myTest.almenoDue(myArray1, myArray2));
    System.out.println("Expected: true");

    
  }
}
