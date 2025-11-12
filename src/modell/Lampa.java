package modell;

public class Lampa {

    public Lampa(boolean allapot, String szinkod) {
        this.allapot = allapot;
        this.szinkod = szinkod;
    }

    private boolean allapot;
    private String szinkod;

    public boolean isAllapot() {
        return allapot;
    }

    public void setAllapot(boolean allapot) {
        this.allapot = allapot;
    }

    public String getSzinkod() {
        return szinkod;
    }

    public void setSzinkod(String szinkod) {
        this.szinkod = szinkod;
    }

}
