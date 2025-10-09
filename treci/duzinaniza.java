import java.util.Arrays;
import java.util.Scanner;

public class NizOperacije {

    public static void main(String[] args) {
        Scanner unos = new Scanner(System.in);

        // 1. Unos dužine niza
        System.out.print("Unesite dužinu niza: ");
        int duzina = unos.nextInt();

        int[] niz = new int[duzina];

        // 2. Unos elemenata niza
        System.out.println("Unesite elemente niza:");
        for (int i = 0; i < duzina; i++) {
            System.out.print("Element " + (i + 1) + ": ");
            niz[i] = unos.nextInt();
        }

        // 3. Sortiranje niza
        Arrays.sort(niz);

        // 4. Ispis sortiranog niza
        System.out.println("\nSortirani niz:");
        for (int broj : niz) {
            System.out.print(broj + " ");
        }

        // 5. Unos broja za pretragu
        System.out.print("\n\nUnesite broj koji želite pronaći: ");
        int trazeni = unos.nextInt();

        // 6. Provjera da li broj postoji u nizu
        boolean postoji = false;
        for (int broj : niz) {
            if (broj == trazeni) {
                postoji = true;
                break;
            }
        }

        // 7. Ispis rezultata
        if (postoji) {
            System.out.println("Broj " + trazeni + " postoji u nizu.");
        } else {
            System.out.println("Broj " + trazeni + " ne postoji u nizu.");
        }

        unos.close();
    }
}
