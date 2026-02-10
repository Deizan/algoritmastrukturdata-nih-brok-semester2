import java.util.Scanner;

public class PraktikumPemilihan {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        
        System.out.println("=== PROGRAM PENGHITUNG NILAI AKHIR MAHASISWA ===");
        System.out.print("Masukkan nilai tugas (0-100): ");
        double nilaiTugas = input.nextDouble();
        
        System.out.print("Masukkan nilai kuis (0-100): ");
        double nilaiKuis = input.nextDouble();
        
        System.out.print("Masukkan nilai UTS (0-100): ");
        double nilaiUTS = input.nextDouble();
        
        System.out.print("Masukkan nilai UAS (0-100): ");
        double nilaiUAS = input.nextDouble();
        
        if (!isValidGrade(nilaiTugas) || !isValidGrade(nilaiKuis) || 
            !isValidGrade(nilaiUTS) || !isValidGrade(nilaiUAS)) {
            System.out.println("\nnilai tidak valid");
            input.close();
            return;
        }
        
        double nilaiAkhir = (nilaiTugas * 0.2) + (nilaiKuis * 0.2) + 
                            (nilaiUTS * 0.3) + (nilaiUAS * 0.4);
        
        String nilaiHuruf = konversiNilaiHuruf(nilaiAkhir);
        
        String status = tentukanStatus(nilaiHuruf);
        
        System.out.println("\n=== HASIL AKHIR ===");
        System.out.println("Nilai Akhir: " + String.format("%.2f", nilaiAkhir));
        System.out.println("Nilai Huruf: " + nilaiHuruf);
        System.out.println("Status: " + status);
        
        input.close();
    }
    
    public static boolean isValidGrade(double grade) {
        return grade >= 0 && grade <= 100;
    }
    
    public static String konversiNilaiHuruf(double nilaiAkhir) {
        if (nilaiAkhir >= 85) {
            return "A";
        } else if (nilaiAkhir >= 80) {
            return "B+";
        } else if (nilaiAkhir >= 75) {
            return "B";
        } else if (nilaiAkhir >= 70) {
            return "C+";
        } else if (nilaiAkhir >= 65) {
            return "C";
        } else if (nilaiAkhir >= 55) {
            return "D";
        } else {
            return "E";
        }
    }
    
    public static String tentukanStatus(String nilaiHuruf) {
        if (nilaiHuruf.equals("A") || nilaiHuruf.equals("B+") || 
            nilaiHuruf.equals("B") || nilaiHuruf.equals("C+") || 
            nilaiHuruf.equals("C")) {
            return "LULUS";
        } else {
            return "TIDAK LULUS";
        }
    }
}
