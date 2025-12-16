public class Item {
    
    private String judul;
    private String id;
    private boolean tersedia;
    
    
    public Item(String judul, String id) {
        this.judul = judul;
        this.id = id;
        this.tersedia = true; 
    }
    
    
    public String getJudul() {
        return judul;
    }
    
    public void setJudul(String judul) {
        this.judul = judul;
    }
    
    public String getId() {
        return id;
    }
    
    public void setId(String id) {
        this.id = id;
    }
    
    public boolean isTersedia() {
        return tersedia;
    }
    
    public void setTersedia(boolean tersedia) {
        this.tersedia = tersedia;
    }
    
    
    public void tampilInfo() {
        System.out.println("Judul: " + judul);
        System.out.println("ID: " + id);
        System.out.println("Status: " + (tersedia ? "Tersedia" : "Dipinjam"));
    }
    
    
    public void pinjam() {
        if (tersedia) {
            tersedia = false;
            System.out.println(judul + " berhasil dipinjam");
        } else {
            System.out.println(judul + " sedang tidak tersedia");
        }
    }
    
    public void kembalikan() {
        tersedia = true;
        System.out.println(judul + " berhasil dikembalikan");
    }
}