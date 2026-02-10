import java.util.Scanner;

public class MenghitungIpSemester {
    
    static class Matakuliah {
        String nama;
        int sks;
        double nilai;
        double bobot;
        String huruf;
        
        Matakuliah(String nama, int sks) {
            this.nama = nama;
            this.sks = sks;
        }
        
        void hitungGrade() {
            if (nilai >= 80) {
                huruf = "A";
                bobot = 4.0;
            } else if (nilai >= 75) {
                huruf = "B+";
                bobot = 3.5;
            } else if (nilai >= 70) {
                huruf = "B";
                bobot = 3.0;
            } else if (nilai >= 65) {
                huruf = "C+";
                bobot = 2.5;
            } else if (nilai >= 60) {
                huruf = "C";
                bobot = 2.0;
            } else if (nilai >= 40) {
                huruf = "D";
                bobot = 1.0;
            } else {
                huruf = "E";
                bobot = 0.0;
            }
        }
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        Matakuliah[] daftarMK = {
            new Matakuliah("Pancasila", 2),
            new Matakuliah("Konsep Teknologi Informasi", 2),
            new Matakuliah("Critical Thinking dan Problem Solving", 2),
            new Matakuliah("Matematika Dasar", 3),
            new Matakuliah("Bahasa Inggris", 2),
            new Matakuliah("Dasar Pemrograman", 3),
            new Matakuliah("Praktikum Dasar Pemrograman", 1),
            new Matakuliah("Keselamatan dan Kesehatan Kerja", 2)
        };

        double totalBobot = 0;
        int totalSKS = 0;

        System.out.println("=== Program Menghitung IP Semester ===\n");

        for (Matakuliah mk : daftarMK) {
            System.out.print("Masukkan nilai untuk " + mk.nama + ": ");
            mk.nilai = sc.nextDouble();
            mk.hitungGrade();
            
            totalBobot += mk.bobot * mk.sks;
            totalSKS += mk.sks;
        }

        double ip = totalBobot / totalSKS;

        System.out.println("\n" + "=".repeat(70));
        System.out.println("Matakuliah\t\t\t\tNilai\tGrade\tBobot");
        System.out.println("=".repeat(70));
        for (Matakuliah mk : daftarMK) {
            System.out.printf("%-35s\t%.1f\t%s\t%.1f%n", 
                mk.nama, mk.nilai, mk.huruf, mk.bobot);
        }
        System.out.println("=".repeat(70));
        System.out.printf("IP Semester : %.3f%n", ip);
    }
}


