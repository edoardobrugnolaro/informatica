
public class BalancedArrayTester{
    
	public static void main(String[] args){
		int[] array1 = {3, 4, 5};
		int[] array2 = {7, 6, 5};

		System.out.println(BalancedArray.isBalanced(array1,array2));
		System.out.println("expected: true");

		int[] array3 = {3, 4, 5, 6};
		int[] array4 = {7, 6, 4, 4};

		System.out.println(BalancedArray.isBalanced(array3,array4));
		System.out.println("expected: false");

	}
}
