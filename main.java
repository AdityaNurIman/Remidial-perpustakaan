import java.util.ArrayList;

public class Perpustakaan {
    private ArrayList<Item> koleksi;
    
    public Perpustakaan() {
        koleksi = new ArrayList<>();
    }
    
    
    public static void main(String[] args) {
        
        Perpustakaan perpustakaan = new Perpustakaan();
        
        System.out.println("===== SISTEM MANAJEMEN PERPUSTAKAAN =====");
        
        
        Buku buku1 = new Buku("Pemrograman Java", "BK001", "Budi Raharjo", 450, "978-602-6232-11-8");
        Buku buku2 = new Buku("Struktur Data", "BK002", "Rinaldi Munir", 320, "978-979-29-0384-1");
        
        Majalah majalah1 = new Majalah("National Geographic", "MJ001", 256, "Juli 2023", "National Geographic Society");
        Majalah majalah2 = new Majalah("Teknologi Informasi", "MJ002", 45, "September 2023", "IT Media");
        
        DVD dvd1 = new DVD("The Lord of The Rings", "DV001", "Peter Jackson", 178, "Fantasy");
        DVD dvd2 = new DVD("The Social Network", "DV002", "David Fincher", 120, "Drama");
        
        
        perpustakaan.tambahItem(buku1);
        perpustakaan.tambahItem(buku2);
        perpustakaan.tambahItem(majalah1);
        perpustakaan.tambahItem(majalah2);
        perpustakaan.tambahItem(dvd1);
        perpustakaan.tambahItem(dvd2);
        
        
        perpustakaan.tampilkanSemuaItem();
        
        
        System.out.println("\n===== DEMONSTRASI PEMINJAMAN =====");
        perpustakaan.pinjamItem("BK001"); 
        perpustakaan.pinjamItem("DV001"); 
        
        System.out.println("\n===== STATUS SETELAH PEMINJAMAN =====");
        perpustakaan.tampilkanSemuaItem();
        
        System.out.println("\n===== DEMONSTRASI PENGEMBALIAN =====");
        perpustakaan.kembalikanItem("BK001"); 
        
        System.out.println("\n===== STATUS SETELAH PENGEMBALIAN =====");
        perpustakaan.tampilkanSemuaItem();
        
        
        System.out.println("\n===== DEMONSTRASI ENCAPSULATION =====");
        System.out.println("Mengubah judul buku2 melalui setter...");
        buku2.setJudul("Struktur Data dan Algoritma (Edisi Revisi)");
        System.out.println("Judul baru: " + buku2.getJudul()); 
        
        System.out.println("\n===== TAMPILAN AKHIR =====");
        perpustakaan.tampilkanSemuaItem();
    }
}