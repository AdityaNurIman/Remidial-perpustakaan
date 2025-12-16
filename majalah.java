public class Majalah extends Item {
    
    private int edisi;
    private String bulanTerbit;
    private String penerbit;
    
    
    public Majalah(String judul, String id, int edisi, String bulanTerbit, String penerbit) {
        super(judul, id);
        this.edisi = edisi;
        this.bulanTerbit = bulanTerbit;
        this.penerbit = penerbit;
    }
    
    
    public int getEdisi() {
        return edisi;
    }
    
    public void setEdisi(int edisi) {
        this.edisi = edisi;
    }
    
    public String getBulanTerbit() {
        return bulanTerbit;
    }
    
    public void setBulanTerbit(String bulanTerbit) {
        this.bulanTerbit = bulanTerbit;
    }
    
    public String getPenerbit() {
        return penerbit;
    }
    
    public void setPenerbit(String penerbit) {
        this.penerbit = penerbit;
    }
    
    
    @Override
    public void tampilInfo() {
        System.out.println("\n=== INFORMASI MAJALAH ===");
        super.tampilInfo(); 
        System.out.println("Edisi: " + edisi);
        System.out.println("Bulan Terbit: " + bulanTerbit);
        System.out.println("Penerbit: " + penerbit);
    }
}