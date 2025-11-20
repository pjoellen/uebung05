package h1;

public class H1_main {
	public static void main(String[] args) {
		int[] myArray = {5, 6, 7, 10};

        for (int i = 0; i < myArray.length / 2; i++) {
            int temporaer = myArray[i];
            myArray[i] = myArray[myArray.length - 1 - i];
            myArray[myArray.length - 1 - i] = temporaer;
        }

        for (int value : myArray) {
            System.out.print(value + " ");
        }
    }
}
	


