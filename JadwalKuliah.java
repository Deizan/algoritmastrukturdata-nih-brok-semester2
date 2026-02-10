

import java.util.Scanner;

public class JadwalKuliah {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        
        System.out.println("=== PROGRAM PENGELOLA JADWAL KULIAH MAHASISWA ===\n");
        System.out.print("Masukkan jumlah jadwal kuliah: ");
        int n = input.nextInt();
        input.nextLine(); 
        
        String[][] jadwal = new String[n][4];
        
        inputJadwal(jadwal, input);
        
        boolean selesai = false;
        while (!selesai) {
            System.out.println("\n=== MENU JADWAL KULIAH ===");
            System.out.println("1. Tampilkan seluruh jadwal kuliah");
            System.out.println("2. Cari jadwal berdasarkan hari");
            System.out.println("3. Cari jadwal berdasarkan nama mata kuliah");
            System.out.println("4. Keluar");
            System.out.print("Pilih menu (1-4): ");
            int pilihan = input.nextInt();
            input.nextLine();
            
            switch (pilihan) {
                case 1:
                    tampilkanSelurahJadwal(jadwal);
                    break;
                case 2:
                    System.out.print("\nMasukkan hari (contoh: Senin, Selasa, dst): ");
                    String hari = input.nextLine();
                    tampilkanJadwalBerdasarkanHari(jadwal, hari);
                    break;
                case 3:
                    System.out.print("\nMasukkan nama mata kuliah: ");
                    String namaMK = input.nextLine();
                    tampilkanJadwalBerdasarkanMataKuliah(jadwal, namaMK);
                    break;
                case 4:
                    selesai = true;
                    System.out.println("\nTerima kasih telah menggunakan program ini!");
                    break;
                default:
                    System.out.println("Pilihan tidak valid!");
            }
        }
        
        input.close();
    }
    
    public static void inputJadwal(String[][] jadwal, Scanner input) {
        System.out.println("\n=== INPUT DATA JADWAL KULIAH ===");
        for (int i = 0; i < jadwal.length; i++) {
            System.out.println("\nJadwal ke-" + (i + 1));
            System.out.print("Nama Mata Kuliah: ");
            jadwal[i][0] = input.nextLine();
            
            System.out.print("Ruang: ");
            jadwal[i][1] = input.nextLine();
            
            System.out.print("Hari Kuliah: ");
            jadwal[i][2] = input.nextLine();
            
            System.out.print("Jam Kuliah (contoh: 08.00-10.00): ");
            jadwal[i][3] = input.nextLine();
        }
    }
    
    public static void tampilkanSelurahJadwal(String[][] jadwal) {
        System.out.println("\n=== DAFTAR SELURUH JADWAL KULIAH ===");
        System.out.println("No | Nama Mata Kuliah             | Ruang          | Hari      | Jam Kuliah");
        System.out.println("---+------------------------------+----------------+-----------+----------");
        
        for (int i = 0; i < jadwal.length; i++) {
            System.out.printf("%2d | %-28s | %-14s | %-9s | %s\n",
                i + 1, jadwal[i][0], jadwal[i][1], jadwal[i][2], jadwal[i][3]);
        }
    }
    
    public static void tampilkanJadwalBerdasarkanHari(String[][] jadwal, String hari) {
        System.out.println("\n=== JADWAL KULIAH HARI " + hari.toUpperCase() + " ===");
        System.out.println("No | Nama Mata Kuliah             | Ruang          | Jam Kuliah");
        System.out.println("---+------------------------------+----------------+----------");
        
        boolean ditemukan = false;
        int nomor = 1;
        
        for (int i = 0; i < jadwal.length; i++) {
            if (jadwal[i][2].equalsIgnoreCase(hari)) {
                System.out.printf("%2d | %-28s | %-14s | %s\n",
                    nomor, jadwal[i][0], jadwal[i][1], jadwal[i][3]);
                ditemukan = true;
                nomor++;
            }
        }
        
        if (!ditemukan) {
            System.out.println("Tidak ada jadwal kuliah pada hari " + hari);
        }
    }
    
    public static void tampilkanJadwalBerdasarkanMataKuliah(String[][] jadwal, String namaMK) {
        System.out.println("\n=== JADWAL KULIAH: " + namaMK.toUpperCase() + " ===");
        System.out.println("Ruang          | Hari      | Jam Kuliah");
        System.out.println("---------------+-----------+----------");
        
        boolean ditemukan = false;
        
        for (int i = 0; i < jadwal.length; i++) {
            if (jadwal[i][0].equalsIgnoreCase(namaMK)) {
                System.out.printf("%-14s | %-9s | %s\n",
                    jadwal[i][1], jadwal[i][2], jadwal[i][3]);
                ditemukan = true;
            }
        }
        
        if (!ditemukan) {
            System.out.println("Mata kuliah \"" + namaMK + "\" tidak ditemukan!");
        }
    }
}
