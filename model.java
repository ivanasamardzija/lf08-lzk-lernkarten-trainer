public class model {
    private int kartenID;
    private int kategorieID;
    private String kategorieName;
    private String frage;
    private String antwort;
    private String schwierigkeit;
    private boolean beherrscht;

    public model() {
    }

    public model(int kartenID, int kategorieID, String kategorieName,
                 String frage, String antwort, String schwierigkeit, boolean beherrscht) {
        this.kartenID = kartenID;
        this.kategorieID = kategorieID;
        this.kategorieName = kategorieName;
        this.frage = frage;
        this.antwort = antwort;
        this.schwierigkeit = schwierigkeit;
        this.beherrscht = beherrscht;
    }

    public int getKartenID() {
        return kartenID;
    }

    public void setKartenID(int kartenID) {
        this.kartenID = kartenID;
    }

    public int getKategorieID() {
        return kategorieID;
    }

    public void setKategorieID(int kategorieID) {
        this.kategorieID = kategorieID;
    }

    public String getKategorieName() {
        return kategorieName;
    }

    public void setKategorieName(String kategorieName) {
        this.kategorieName = kategorieName;
    }

    public String getFrage() {
        return frage;
    }

    public void setFrage(String frage) {
        this.frage = frage;
    }

    public String getAntwort() {
        return antwort;
    }

    public void setAntwort(String antwort) {
        this.antwort = antwort;
    }

    public String getSchwierigkeit() {
        return schwierigkeit;
    }

    public void setSchwierigkeit(String schwierigkeit) {
        this.schwierigkeit = schwierigkeit;
    }

    public boolean isBeherrscht() {
        return beherrscht;
    }

    public void setBeherrscht(boolean beherrscht) {
        this.beherrscht = beherrscht;
    }
}
