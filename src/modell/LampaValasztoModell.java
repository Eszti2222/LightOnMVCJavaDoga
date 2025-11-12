package modell;

public class LampaValasztoModell {
    
  public static final int LAMPA_DB = 9;
    private Lampa[] lampak;

    public LampaValasztoModell() {
       lampak = new Lampa[LAMPA_DB];
       for(int i =0; i<10 ;i++){
       lampak[i] = new Lampa(false, "kek");
       }

    }
    public Lampa[] getLampak() {
        
        return lampak;
        
    }
}