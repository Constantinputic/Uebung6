package p2;

public class P2_main {

	public static void main(String[] args) {
		
		int[] a = {1, 2, 5, 6, 6};
		pairwiseDifferent(a);
	}
		
		public static boolean pairwiseDifferent(int[] someNumbers) {

		    for (int i = 0; i < someNumbers.length; i++) {
		        for (int j = i + 1; j < someNumbers.length; j++) {

		            if (someNumbers[i] == someNumbers[j]) {
		                System.out.println("false");
		                return false;
		            }
		        }
		    }
		    System.out.println("true");
		    return true;
		   
		}
}

