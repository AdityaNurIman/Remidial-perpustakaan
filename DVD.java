public class DVD extends Item {
    
    private String sutradara;
    private int durasi;
    private String genre;
    
    
    public DVD(String judul, String id, String sutradara, int durasi, String genre) {
        super(judul, id); 
        this.sutradara = sutradara;
        this.durasi = durasi;
        this.genre = genre;
    }
    
    
    public String getSutradara() {
        return sutradara;
    }
    
    public void setSutradara(String sutradara) {
        this.sutradara = sutradara;
    }
    
    public int getDurasi() {
        return durasi;
    }
    
    public void setDurasi(int durasi) {
        this.durasi = durasi;
    }
    
    public String getGenre() {
        return genre;
    }
    
    public void setGenre(String genre) {
        this.genre = genre;
    }
    
    /
    @Override
    public void tampilInfo() {
        System.out.println("\n=== INFORMASI DVD ===");
        super.tampilInfo(); 
        System.out.println("Sutradara: " + sutradara);
        System.out.println("Durasi: " + durasi + " menit");
        System.out.println("Genre: " + genre);
    }
}