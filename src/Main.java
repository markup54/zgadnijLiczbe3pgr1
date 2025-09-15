import java.util.Random;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        System.out.println("dzień dobry");
        //typy proste
        //zmienne nie obiekty - pisane małymi literami
        //typy całkowite
        byte liczba1 = 120;
        short liczba2 = 300;
        int liczba3 = 1342353;
        long liczba4 = 215431654;
        System.out.println("liczba całkowita " + liczba4);
        //typy zmiennoprzecinkowe
        float liczba5 = 12.546f;
        double liczba6 = 12131.45745754678;
        //typ logiczny
        boolean czyToTo = true;
        //typ znakowy
        char znak = 'a';

        /*
        napisz program w którym zgadniesz liczbę wylosowaną z zakresu od 1 do 100
         */
        //losowanie liczby

        int wylosowanaLiczba = (int) (Math.random() * 100 + 1); //rzutowanie typów
        System.out.println("Wylosowano liczbę " + wylosowanaLiczba);

        //wpisywanie liczby z klawiatury
        Scanner scanner = new Scanner(System.in);
        System.out.println("Podaj liczbę ");
        int wpisanaLiczba = scanner.nextInt();
        System.out.println("wpisano " + wpisanaLiczba);

        //instrukcja warunkowa
        if (wpisanaLiczba == wylosowanaLiczba) {
            System.out.println("Brawo, trafione");
        } else {
            System.out.println("Pudło");
        }
        int roznica;
        if (wylosowanaLiczba > wpisanaLiczba) {
            roznica = wylosowanaLiczba - wpisanaLiczba;
        } else {
            roznica = wpisanaLiczba - wylosowanaLiczba;
        }
        //wyrażenie warunkowe ->zwraca wartość
        roznica = wpisanaLiczba > wylosowanaLiczba ? wpisanaLiczba - wylosowanaLiczba : wylosowanaLiczba - wpisanaLiczba;
        System.out.println(roznica);

        //dzielenie całkowite
        roznica = roznica / 10;// bo dzielimy dwie liczby całkowite

        //instrukcja wyboru
        switch (roznica) {
            case 0:
                System.out.println("Prawie się udało lub trafione");
                break;
            case 1:
                System.out.println("Blisko");
                break;
            case 2:
                System.out.println("Nie najgorzej");
                break;
            default:
                System.out.println("Sprobuj innym razem");
        }

        //wyrażenie switch
        System.out.println(
                switch (roznica){
                    case 0->"Prawie się udało lub trafione";
                    case 1 -> "Blisko";
                    case 2 -> "Nie najgorzej";
                    default -> "Sprobuj innym razem";
                }
        );
        //Zgadujemy więcej razy
        //np. 10

        //losowanie liczby 2 sposob
        Random random = new Random();
        int wylosowanaWartosc = random.nextInt(1,101);
        //petla for
        for (int i = 0; i < 10; i++) {
            System.out.println("Podaj liczbę ");
            wpisanaLiczba = scanner.nextInt();
            if(wpisanaLiczba == wylosowanaWartosc){
                System.out.println("Brawo");
                break;
            }
            else if(wpisanaLiczba > wylosowanaWartosc){
                System.out.println("Wpisano za dużo");
            }
            else {
                System.out.println("Wpisano za mało");
            }
        }

    }
}