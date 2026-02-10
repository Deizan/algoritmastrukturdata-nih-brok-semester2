public class TamanBunga {
    public static void main(String[] args) {
        String[] namaCabang = {"RoyalGarden 1", "RoyalGarden 2", "RoyalGarden 3", "RoyalGarden 4"};
        String[] namabunga = {"Aglonema", "Keladi", "Alocasia", "Mawar"};
        
        int[][] stock = {
            {10, 5, 15, 7},  
            {6, 11, 9, 12},  
            {2, 10, 10, 5},   
            {5, 7, 12, 9}     
        };
        
        int[] hargaBunga = {75000, 50000, 60000, 10000};
        
        System.out.println("=== TAMAN BUNGA ROYAL GARDEN ===\n");
        System.out.println("Data Stock Bunga:");
        System.out.println("Cabang         | Aglonema | Keladi | Alocasia | Mawar");
        System.out.println("---------------+----------+--------+----------+-------");
        for (int i = 0; i < namaCabang.length; i++) {
            System.out.printf("%-14s | %8d | %6d | %8d | %5d\n", 
                namaCabang[i], stock[i][0], stock[i][1], stock[i][2], stock[i][3]);
        }
        
        System.out.println("\nData Harga Bunga:");
        System.out.println("Bunga     | Harga");
        System.out.println("-----------+----------");
        for (int j = 0; j < namabunga.length; j++) {
            System.out.printf("%-9s | Rp%,d\n", namabunga[j], hargaBunga[j]);
        }
        
        System.out.println("\n=== HASIL ANALISIS PENDAPATAN ===\n");
        System.out.println("Cabang         | Pendapatan       | Status");
        System.out.println("---------------+------------------+-----------------");
        
        long[] pendapatan = new long[namaCabang.length];
        
        for (int i = 0; i < namaCabang.length; i++) {
            pendapatan[i] = hitungPendapatan(stock[i], hargaBunga);
            String status = tentukanStatus(pendapatan[i]);
            System.out.printf("%-14s | Rp%,14d | %s\n", 
                namaCabang[i], pendapatan[i], status);
        }
        
        long totalPendapatan = 0;
        for (long p : pendapatan) {
            totalPendapatan += p;
        }
        
        System.out.println("---------------+------------------+-----------------");
        System.out.printf("TOTAL          | Rp%,14d |\n", totalPendapatan);
    }
    
    public static long hitungPendapatan(int[] stok, int[] harga) {
        long total = 0;
        for (int i = 0; i < stok.length; i++) {
            total += (long) stok[i] * harga[i];
        }
        return total;
    }
    
    public static String tentukanStatus(long pendapatan) {
        if (pendapatan > 1500000) {
            return "Sangat Baik";
        } else {
            return "Perlu Evaluasi";
        }
    }
}

