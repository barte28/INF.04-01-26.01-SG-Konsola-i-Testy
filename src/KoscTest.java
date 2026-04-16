import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class KoscTest {


    @Test
    void rzucKoscJezeliNieDostepna() {
        Kosc kosc = new Kosc(4);
        int liczbaOczek = kosc.liczbaWyrzuconychOczekl;
        kosc.blokujKosc();
        kosc.rzucKoscJezeliDostepna();
        Assertions.assertEquals(liczbaOczek, kosc.liczbaWyrzuconychOczekl);
    }

    @Test
    void rzucKoscJezeliDostepnaZakres() {
        Kosc kosc = new Kosc(4);
        kosc.rzucKoscJezeliDostepna();
        Assertions.assertTrue(kosc.liczbaWyrzuconychOczekl > 0 && kosc.liczbaWyrzuconychOczekl < 7);
    }
}