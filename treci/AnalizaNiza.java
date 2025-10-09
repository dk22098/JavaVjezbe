package treci;

    	public class NajvisePosjeta {

    	    public static void main(String[] args) {

    	     int[] posjete = {1200, 1500, 800, 2000, 1700, 900, 3000, 2500, 1800, 1000};  
    	        int najveci = posjete[0];
   
    	        for (int i = 1; i < posjete.length; i++) {
    	          
    	            if (posjete[i] > najveci) {
    	                najveci = posjete[i];
    	            }
    	        }
    	        System.out.println("Najviše posjeta u jednom danu je bilo: " + najveci);
    	    }
 