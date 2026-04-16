import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        Kosc kosc1 = new Kosc();
        System.out.println("liczba utworzonych obiektów klasy Kosc " + Kosc.liczbaKosci);
        System.out.println("liczba oczek na kości " + kosc1.liczbaWyrzuconychOczekl);
        System.out.println("liczba oczzek na kości tekstowo " + kosc1.zwrocWartoscNaKosciTekstowo());
        System.out.println("nazwa pliku " + kosc1.obrazyKosci[kosc1.identyfikatorPlikuGraficznego]);

        System.out.println("Jaka liczba wyrzucona na kości?");
        int liczbaWyrzucona = scanner.nextInt();
        Kosc kosc2 = new Kosc(liczbaWyrzucona);
        System.out.println("liczba utworzonych obiektów klasy Kosc" + Kosc.liczbaKosci);
        System.out.println("liczba oczek na kości " + kosc2.liczbaWyrzuconychOczekl);
        System.out.println("liczba oczzek na kości tekstowo " + kosc2.zwrocWartoscNaKosciTekstowo());
        System.out.println("nazwa pliku " + kosc2.obrazyKosci[kosc2.identyfikatorPlikuGraficznego]);
    }
}