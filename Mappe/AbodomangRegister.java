/**
 * Import av nudvendige pakker
 */
import java.util.Arrays;
import java.util.Comparator;

public class AbodomangRegister {

    /**
     * Setter basevariabler for Abodomangregister
     */
    private String registerNavn;
    private Abodomang[] abodomangregister;
    private int antallReg;
    private static final int UTVID_FAKTOR = 10;
    private String[] alleAbodomanger;

    /**
     * Metode for oppretting av abodomangregister
     */
    public AbodomangRegister(String navn, int maksAntall) {
        registerNavn = navn;
        abodomangregister = new Abodomang[maksAntall];
        antallReg = 0;
    }

    /**
     * GET metoder
     */
    public String getRegisterNavn(){
        return registerNavn;
    }
    public int getAntallReg(){
        return antallReg;
    }
    
    /**
     * Retunerer string med alle abodomang sortert etter kategori
     */
    public Abodomang[] getAlleAbodomang() {

        Abodomang[] resultat = new Abodomang[antallReg];

        for (int i = 0; i < antallReg; i++) {
            resultat[i] = abodomangregister[i];
        }
        Arrays.sort(resultat, Comparator.comparing(Abodomang::getKategori));

        return resultat;
    }

    /**
     * Kjører søk funksjon på alle abodomang
     */
    public Abodomang[] getAlleISok(String sok, int sokType) {

        Abodomang[] temp = new Abodomang[antallReg];
        int treff = 0;

        for (int i = 0; i < antallReg; i++) {
            if (abodomangregister[i] != null && abodomangregister[i].sok(sok, sokType)) {
                temp[treff++] = abodomangregister[i];
            }
        }

        Abodomang[] resultat = new Abodomang[treff];

        for (int i = 0; i < treff; i++) {
            resultat[i] = temp[i];
        }

        return resultat;
    }

    /**
     * Kjører søk på alle abodomang for duplikatsjekk
     */
    public boolean getAlleIDuplikatSjekkSok(String navn, String kategori) {

        for (int i = 0; i < antallReg; i++) {
            if (abodomangregister[i] != null && abodomangregister[i].sokDuplikatSjekk(navn, kategori)) {

                return true;
            }
        }

        return false;
    }

    /**
     * Søker etter abodomang med høgaste og logast kostnad 
     */
    public Abodomang getHogstEllerLogstAbodomang(String type){
        if (antallReg == 0) {
            return null;
        }

        Abodomang resultat = abodomangregister[0];

        if(type == "hogst") {
            for (int i = 1; i < antallReg; i++) {
                if (abodomangregister[i].getKostnad() > resultat.getKostnad()) {
                    resultat = abodomangregister[i];
                }
            }
        }
        else if(type == "logst"){
            for (int i = 1; i < antallReg; i++) {
                if (abodomangregister[i].getKostnad() < resultat.getKostnad()) {
                    resultat = abodomangregister[i];
                }
            }
        }
        return resultat;
    }

    /**
     * Rekner ut total månads kostnad for alle abodomang 
     */
    public int getTotalMaanadsKostand() {

        int totalMaanadsKostand = 0;

        for (int i = 0; i < antallReg; i++) {
            totalMaanadsKostand += abodomangregister[i].getKostnad();
        }

        return totalMaanadsKostand;
    }

    /**
     * Rekner ut årskostnad utifrå total månadspris
     */
    public int getTotalAarKostand() {

        return getTotalMaanadsKostand() * 12;
    }
    
        /**
         * Metode for oppretting av ny abodomangregistrering, sjekker om array må utvides
         */
        public boolean regNyAbodomang(Abodomang nyAbodomang) {
            if (antallReg == abodomangregister.length) {
                utvidTabell();
            }
    
            abodomangregister[antallReg] = nyAbodomang;
            antallReg++;
    
            return true;
        }

    /**
     * Metode for å utvide tabellen når den overskrider dåverande lengd på registere
     */
    private void utvidTabell() {
        Abodomang[] nyTabell = new Abodomang[abodomangregister.length + UTVID_FAKTOR];

        for (int i = 0; i < abodomangregister.length; i++) {
            nyTabell[i] = abodomangregister[i];
        }

        abodomangregister = nyTabell;
    }

}