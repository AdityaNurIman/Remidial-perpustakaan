public class buku extends Item {
   
    private String penulis;
    private int jumlahHalaman;
    private String ISBN;
    
    
    public buku(String judul, String id, String penulis, int jumlahHalaman, String ISBN) {
        super(judul, id); 
        this.penulis = penulis;
        this.jumlahHalaman = jumlahHalaman;
        this.ISBN = ISBN;
    }
    
    
    public String getPenulis() {
        return penulis;
    }
    
    public void setPenulis(String penulis) {
        this.penulis = penulis;
    }
    
    public int getJumlahHalaman() {
        return jumlahHalaman;
    }
    
    public void setJumlahHalaman(int jumlahHalaman) {
        this.jumlahHalaman = jumlahHalaman;
    }
    
    public String getISBN() {
        return ISBN;
    }
    
    public void setISBN(String ISBN) {
        this.ISBN = ISBN;
    }
    
   
    @Override
    public void tampilInfo() {
        System.out.println("\n=== INFORMASI BUKU ===");
        super.tampilInfo(); 
        System.out.println("Penulis: " + penulis);
        System.out.println("Jumlah Halaman: " + jumlahHalaman);
        System.out.println("ISBN: " + ISBN);
    }
}