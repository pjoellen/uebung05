package h3;

public class H3_main {

    public static void main(String[] args) {
    	
        int[] werte = {50000, 20000, 10000, 5000, 2000, 1000, 500, 200, 100, 50, 20, 10, 5, 2, 1};
        
        int[] anzahl = new int[15];
        
        int input = 208;

        int rest = input;
        for (int i = 0; i < werte.length; i=i+1) {
            anzahl[i] = rest / werte[i];
            rest = rest % werte[i];      
        }

       
        System.out.println("Geldbetrag in Cent: " + input );
        System.out.println("Zerlegung des Betrags in so wenige Münzen/Scheine wie möglich (Betrag der Münze/Schein : Anzahl)");
        for (int i = 0; i < werte.length; i++) {
           if (anzahl[i]>0) // damit nur die relevanten zeilen gezeigt werden.(ohne das geht auch, aber dann sich alle array zeilen zu sehenn)
                System.out.println(werte[i] + "ct : " + anzahl[i]);
            }
          
        }

    }

