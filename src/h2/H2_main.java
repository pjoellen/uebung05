package h2;

public class H2_main {

    public static void main(String[] args) {
        
        int n =100;         
        int digits = 0;         
        int[] a = new int[9];   

        int temporaer= n;
        if (temporaer==0) {
        	digits=digits+1;}
        else while(temporaer>0) {
        	digits=digits+1;
        	temporaer=temporaer/10;}

        
        temporaer = n;              
        for (int i = 8; i >= 0; i--) {  
            if (temporaer > 0) {
                a[i] = temporaer % 10;       
                temporaer /= 10;             
            } else {
                a[i] = 0;              
            }
        }

        System.out.println("Zahl n: " + n);
        System.out.println("Anzahl der Ziffern: " + digits);
        System.out.print("Array a: ");
        for (int val : a) {
            System.out.print(val + "|");
        }
    }
}
