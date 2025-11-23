import java.util.Scanner;

public class Day77 {

    public static void main(String[] args) {
      Scanner n = new Scanner(System.in);
        System.out.print("masukkan kalimat: ");
        String k =  n.nextLine();
        
        System.out.println("\n== substring() ==");
        System.out.print("masukkan index awal: ");
        int awal = n.nextInt();
        System.out.print("masukkan index akhir: ");
        int akhir = n.nextInt();
         n.nextLine();
         System.out.println("Hasil substring: " + k.substring(awal, akhir));
        
         System.out.println("\n== replace() ==");
        System.out.print("Teks yang ingin diganti: ");
        String lama = n.nextLine();
        System.out.print("Penggantinya: ");
        String baru = n.nextLine();

        System.out.println("Hasil replace: " + k.replace(lama, baru));

        // trim()
        System.out.println("\n== trim() ==");
        System.out.println("sebelum trim: " + k );
        System.out.println("sesudah trim: " + k.trim());
    
    }
    
}
