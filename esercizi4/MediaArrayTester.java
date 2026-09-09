
public class MediaArrayTester
{
 public static void main(String[] args)
 {

  double[] array1 = {10, 20, 30, 40, 50};

  double[] newArray = MediaArray.media(array1);

  for (int i = 0; i < newArray.length; i++)
  {
   System.out.print("Il valore in posizione " + i  + " e': ");
   System.out.println(newArray[i]);
  }
  System.out.println("Expected: 10.0, 15.0, 20.0, 25.0, 30.0");

 }
}
