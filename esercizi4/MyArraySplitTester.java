import java.util.Arrays;

public class MyArraySplitTester{
	public static void main(String[] args){

		int[] a1 = {2, 3, 4, 5, 6};
		int[] ris1 = MyArraySplit.split(a1);
		System.out.println(Arrays.toString(ris1) + " expected: [2, 4, 6, 3, 5]");

		int[] a2 = {-5, 3, 17, 6, 2, 8};
		int[] ris2 = MyArraySplit.split(a2);
		System.out.println(Arrays.toString(ris2) + " expected: [6, 2, 8, -5, 3, 17]");

		int[] a3 = {6, 2, 4, 6, 3, 1, 7};
		int[] ris3 = MyArraySplit.split(a3);
		System.out.println(Arrays.toString(ris3) + " expected: [6, 2, 4, 6, 3, 1, 7]");
	}
}
