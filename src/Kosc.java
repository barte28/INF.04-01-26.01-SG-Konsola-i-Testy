import java.util.Random;

public class Kosc {
    public static int liczbaKosci;
    public String[] obrazyKosci = new String[]{"kosc0.png","kosc1.png","kosc2.png","kosc3.png","kosc4.png","kosc5.png","kosc6.png"};
    public int liczbaWyrzuconychOczekl;
    public int identyfikatorPlikuGraficznego;
    public boolean czyDostepna;



    public Kosc(int liczbaWyrzuconychOczekl) {
        if(liczbaWyrzuconychOczekl<1 || liczbaWyrzuconychOczekl>6){
            this.liczbaWyrzuconychOczekl = 0;
        }
        else {
            this.liczbaWyrzuconychOczekl = liczbaWyrzuconychOczekl;
        }
        identyfikatorPlikuGraficznego = this.liczbaWyrzuconychOczekl;
        czyDostepna = true;
        liczbaKosci++;
    }

    public Kosc() {
        Random random = new Random();
        int liczba = random.nextInt(6) + 1;
        liczbaWyrzuconychOczekl = liczba;
        identyfikatorPlikuGraficznego = liczba;
        czyDostepna = true;
        liczbaKosci++;
    }

    public void rzucKoscJezeliDostepna(){
        if(czyDostepna){
            Random random = new Random();
            int liczba = random.nextInt(6) + 1;
            liczbaWyrzuconychOczekl = liczba;
            identyfikatorPlikuGraficznego = liczba;
        }
    }

    public void blokujKosc(){
        czyDostepna = false;
    }

    public String zwrocWartoscNaKosciTekstowo(){
        String[] wartosciTekstowo = new String[]{
                "zero","jeden","dwa","trzy","cztery","pięć","sześć"
        };
        return wartosciTekstowo[liczbaWyrzuconychOczekl];
    }
}
