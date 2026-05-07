public class Abodomang {
    /**
     * Setter base variabler for primærdata til abodomang
     */
    private String navn;
    private int kostnad;
    private String kategori;
    private String dato;

    /**
     * Oppretter nytt abodomang objekt
     */
    public Abodomang(String navn, int kostnad, String kategori, String dato) {
        this.navn = navn;
        this.kostnad = kostnad;
        this.kategori = kategori;
        this.dato = dato;
    }

    /**
     * Alle GET metoder
     */
    public String getNavn() {
        return navn;
    }
    public int getKostnad() {
        return kostnad;
    }
    public String getKategori() {
        return kategori;
    }
    public String getDato() {
        return dato;
    }

    /**
     * Søk metoden
     */
    public boolean sok(String sokestreng, int sokType) {
        int terksel = 0;
        /**
         * Utfører switch basert på kva brukar gjorde i søkemenyen
         * 
         * 0: kategorisøk
         * 1: Abodomang med kostnad mindre en X
         * 2: Abodomang med kostnad meir en X
         * 3: Abodomang navn søk
         */
        switch (sokType) {
            case 0:
                return kategori.toLowerCase().contains(sokestreng.toLowerCase());
            
            case 1:
                terksel = Integer.parseInt(sokestreng);
                return kostnad <= terksel;

            case 2:
                 terksel = Integer.parseInt(sokestreng);
                return kostnad >= terksel;
            case 3:
                return navn.toLowerCase().contains(sokestreng.toLowerCase());
        }
        return false;
    }

    /**
     * Søker om motatt navn og kategori allerede finst som objekt for duplikatsjekk under oppreting av nytt abodomang
     */
    public boolean sokDuplikatSjekk(String navn, String kategori) {
        return this.navn.toLowerCase().equals(navn.toLowerCase()) && this.kategori.toLowerCase().equals(kategori.toLowerCase()) ;
    }

    /**
     * Rekne ut årleg kostnad
     */
    public int aarlegKostanad() {
        return kostnad * 12;
    }
}
