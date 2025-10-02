import java.util.Scanner;

public class PrstenTrkaci {
    
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Unesite X koordinatu centra (cx):");
        double cx = sc.nextDouble();
        System.out.println("Unesite Y koordinatu centra (cy):");
        double cy = sc.nextDouble();
        System.out.println("Unesite manji poluprecnik (R1):");
        double R1 = sc.nextDouble();
        System.out.println("Unesite veci poluprecnik (R2):");
        double R2 = sc.nextDouble();
        System.out.println("Unesite broj trkaca (N):");
        int N = sc.nextInt();
        
        int brTrkacaUPrstenuGore = 0;
        double maxRastojanje = -1.0; 
        double najudaljenijiX = 0;
        double najudaljenijiY = 0;
        
        System.out.println("Unesite koordinate (xi, yi) za " + N + " trkaca:");
        for (int i = 0; i < N; i++) {
            System.out.print("Trkac " + (i + 1) + " X: ");
            double xi = sc.nextDouble();
            
            System.out.print("Trkac " + (i + 1) + " Y: ");
            double yi = sc.nextDouble();
            
            double dx = xi - cx;
            double dy = yi - cy;
            double rastojanje = Math.sqrt(dx * dx + dy * dy);

            if (rastojanje >= R1 && rastojanje <= R2 && yi >= cy) {
                brTrkacaUPrstenuGore++;
            }
      
            if (rastojanje > maxRastojanje) {
                maxRastojanje = rastojanje;
                najudaljenijiX = xi;
                najudaljenijiY = yi;
            }
 