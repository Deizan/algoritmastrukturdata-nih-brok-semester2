

import java.util.Scanner;

public class PlatNomor {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        
        char[] KODE = {'A', 'B', 'D', 'E', 'F', 'G', 'H', 'L', 'N', 'T'};
        
        String[] KOTA = {
            "Banten",
            "Jakarta",
            "Bandung",
            "Cirebon",
            "Bogor",
            "Pekalongan",
            "Semarang",
            "Surabaya",
            "Malang",
            "Tegal"
        };
        
        System.out.println("=== PROGRAM PENCARI KOTA BERDASARKAN KODE PLAT ===\n");
        
        System.out.println("Daftar Kode Plat dan Kota:");
        System.out.println("No | Kode | Kota");
        System.out.println("---+------+----------");
        for (int i = 0; i < KODE.length; i++) {
            System.out.printf("%2d | %4c | %s\n", i + 1, KODE[i], KOTA[i]);
        }
        
        System.out.println("\n---+------+----------");
        System.out.print("Masukkan kode plat: ");
        char kodePlat = input.nextLine().toUpperCase().charAt(0);
        
        boolean ditemukan = false;
        for (int i = 0; i < KODE.length; i++) {
            if (KODE[i] == kodePlat) {
                System.out.println("\nKode plat: " + kodePlat);
                System.out.println("Kota: " + KOTA[i]);
                ditemukan = true;
                break;
            }
        }
        
        if (!ditemukan) {
            System.out.println("\nKode plat '" + kodePlat + "' tidak ditemukan!");
        }
        
        input.close();
    }
}
