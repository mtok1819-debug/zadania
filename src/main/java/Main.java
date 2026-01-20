-Napisz program, który pozwala wprowadzić 5 liczb z klawiatury i znaleźć ich sumę i średnią.
import java.util.Scanner;
public class Main {
  public static void main(String[] args) {
    Scanner sc = new Scanner (System.in);
    System .out.println("Podaj 5 liczb");
    int a = sc.nextInt();
    int b = sc.nextInt();
    int c = sc.nextInt();
    int d = sc.nextInt();
    int e = sc.nextInt();
    int suma = a+b+c+d+e;
    int srednia = suma/5;
    System.out.println("Suma liczb to: " + suma);
    System.out.println("Srednia liczb to: " + srednia);
    sc.close();


  }
}


-Napisz program, który wyświetla liczy pierwsze z 500 liczb naturalnych.
import java.util.Scanner;
public class Main {
  public static void main(String[] args) {
    Scanner sc = new Scanner (System.in);
    int liczbaliczbpierwszych =0;
    int Liczba = 2;
    while (Liczba <= 500){
      if(czyPierwsza(Liczba)){
         System.out.println(Liczba);
         liczbaliczbpierwszych++;
      }
      Liczba++;
    }

  }
  public static boolean czyPierwsza(int Liczba){
    for (int i = 2; i < Liczba; i++){
      if (Liczba % i == 0){
        return false;
      }
    }
    return true;
  }
}
-Napisz program, który sprawdzi, czy liczba jest dodatnia czy ujemna.
import java.util.Scanner;
public class Main {
  public static void main(String[] args) {
 Scanner sc = new Scanner(System.in);
    System.out.println("Podaj liczbe");
    int a = sc.nextInt();
    if(a<0)
    {
      System.out.println("Liczba ujemna");

    }
    else{
      System.out.println("Liczba dodatnia");
    }
    sc.close();
  }
}
-Napisz program, który pobierze od użytkownika trzy liczby i wypisze największą z nich.
import java.util.Scanner;
public class Main {
  public static void main(String[] args) {
 Scanner sc = new Scanner(System.in);
    System.out.println("Podaj 1 liczbe: ");
    int a = sc.nextInt();
    System.out.println("Podaj 2 liczbe: ");
    int b = sc.nextInt();
    System.out.println("Podaj 3 liczbe: ");
    int c = sc.nextInt();
    if(a>b && a>c){
      System.out.println("Najwieksza liczba to: " + a);}
   else if (b>a && b>c){
      System.out.println("Najwieksza liczba to: " + b);}
   else if (c>a && c>b){
      System.out.println("Najwieksza liczba to: " + c);}
   else{
      System.out.println("Liczby sa rowne");}
    sc.close();
  }
}
-Napisz program, który składa się z dwóch funkcji obliczach silnię liczby podanej jako argument: w sposób iteracyjny i rekurencyjny.
import java.util.Scanner;
public class Main {
  public static void main(String[] args) {
 Scanner sc = new Scanner(System.in);
    System.out.println("Podaj liczbe do obliczenia silni: ");
    int n = sc.nextInt();
    System.out.println("Silnia iteracyjnie: " + silniaiteracyjna(n));
    System.out.println("Silnia rekurencyjnie: " + silniarekurencyjna(n));

  }
  public static int silniaiteracyjna(int n){
    int wynik = 1;
    for(int i = 1; i <= n; i++){
      wynik = wynik * i;
    }
    return wynik;


  }
  public static int silniarekurencyjna(int n)
  {
    if(n == 0)
      return 1;
    else{
      return n * silniarekurencyjna(n-1);

    }

  }

}
-Napisz program, który znajduje Największą Wspólną Wielokrotność dwóch liczb.
import java.util.Scanner;
public class Main {
  public static void main(String[] args) {
 Scanner sc = new Scanner(System.in);
    System.out.println("Podaj 1 liczbe");
    int a = sc.nextInt();
    System.out.println("Podaj 2 liczbe");
    int b = sc.nextInt();
    System.out.println("Najmniejsza wspólna wielokrotność to:  "+ (a*b)/NWD(a,b));


  }
  public static int NWD(int a, int b)
  {
    while (a != b)
    {
      if (a > b)
        a -= b;
      else
        b -= a;
    }
    return a;

  }
}
-Napisz program, który przelicza prędkość z m/s na km/h.
import java.util.Scanner;
public class Main {
  public static void main(String[] args) {
 Scanner sc = new Scanner(System.in);
    System.out.println("Podaj predkosc w m/s: ");
    double predkosc=sc.nextDouble();
    System.out.println("Predkosc w km/h: "+predkosc*3.6);
    sc.close();
  }
}
-Napisz program, który będzie kalkulatorem walut z PLN na EUR i odwrotnie.
import java.util.Scanner;
public class Main {
  public static void main(String[] args) {
 Scanner sc = new Scanner(System.in);
  System.out.println("1.PLN na EUR 2.EUR na PLN");
    int choice = sc.nextInt();
    switch (choice){
        case 1:
            System.out.println("Podaj kwotę w PLN");
            double pln = sc.nextDouble();
            double eur = pln / 4.3;
            System.out.println("Kwota w EUR: " + eur);
            break;
        case 2:
            System.out.println("Podaj kwotę w EUR");
            double eur2 = sc.nextDouble();
            double pln2 = eur2 * 4.3;
            System.out.println("Kwota w PLN: " + pln2);
            break;
        default:
            System.out.println("Nieprawidłowy wybór");
    }
  }
}
-Napisz program, który sprawdza czy dane słowo jest palindromem.
import java.util.Scanner;
public class Main {
  public static void main(String[] args) {
 Scanner sc = new Scanner(System.in);
    System.out.println("Podaj słowo do sprawdzenia czy jest palindromem");
    String word = sc.nextLine();
    String odwroc = new StringBuilder(word).reverse().toString();
    if (word.equals(odwroc))
    {
      System.out.println("Podane słowo jest palindromem");

    }
    else{
      System.out.println("Podane słowo nie jest palindromem");
    }
    sc.close();
  }
}
-Napisz program, który losuje liczbę oczek (od 1 do 6) dla dwóch kostek i porównuje wynik. Ta sama liczba czek oznacza wygraną.
import java.util.Scanner;
public class Main {
  public static void main(String[] args) {
 Scanner sc = new Scanner(System.in);
    System.out.println("Losowanie 1 liczby z zakresu 1-6");
    int kostka1 = (int)(Math.random()*6+1);
    System.out.println("Wylosowano liczbe: "+los);
    System.out.println("Losowanie 2 liczby z zakresu 1-6");
    int kostka2 = (int)(Math.random()*6+1);
    System.out.println("Wylosowano liczbe: "+los2);
    if(kostka1==kostka2){
      System.out.println("Wygrana");

    }
    else{
      System.out.println("Przegrana");
    }
    sc.close();
  }
}
-Napisz program, który na podstawie daty stwierdza czy jest to rok przestępny czy nie.
import java.time.LocalDate;
import java.util.Scanner;
public class Main {
  public static void main(String[] args) {
 Scanner sc = new Scanner(System.in);
    System.out.println("Podaj dzień: ");
    int dzien = sc.nextInt();
    System.out.println("Podaj miesiąc: ");
    int miesiac = sc.nextInt();
    System.out.println("Podaj rok: ");
    int rok = sc.nextInt();
    LocalDate data= LocalDate.of(rok, miesiac,dzien);
    if(data.isLeapYear()){
      System.out.println("Rok jest przestępny");
    }
    else{
      System.out.println("Rok nie jest przestępny");
    }

  }
  public static boolean isLeapYear(int year)
  {
    if(year%4==0 && year%100!=0 || year%400==0){
      return true;
    }
    else{
      return false;
    }

  }

}
-Napisz program, który liczy obecny wiek osoby na podstawie jej daty urodzenia.
import java.time.LocalDate;
import java.util.Scanner;
public class Main {
  public static void main(String[] args) {
 Scanner sc = new Scanner(System.in);
    System.out.println("Podaj dzień urodzenia: ");
    int dzien = sc.nextInt();
    System.out.println("Podaj miesiąc urodzenia: ");
    int miesiac = sc.nextInt();
    System.out.println("Podaj rok urodzenia: ");
    int rok = sc.nextInt();
    try{
      LocalDate dataUrodzenia = LocalDate.of(rok, miesiac, dzien);
      LocalDate dzisiaj = LocalDate.now();
      if(dataUrodzenia.isAfter(dzisiaj)){
        System.out.println("Data urodzenia nie może być w przyszłości");
      }
    else
      {
        int wiek = dzisiaj.getYear() - dataUrodzenia.getYear();

      System.out.println("Twój wiek to: " + wiek);
      }
    }
    catch(Exception e)
      {
        System.out.println("Podana data jest nieprawidłowa");
      }
  }
}
-Napisz program, który do określania płci osoby na podstawie jej peselu.
import java.util.Scanner;
public class Main {
  public static void main(String[] args) {
 Scanner sc = new Scanner(System.in);
    System.out.println("Podaj pesel: ");
    String pesel = sc.nextLine();
    if(pesel.length() == 11){
      char znak = pesel.charAt(9);
      if(znak == '0' || znak == '2' || znak == '4' || znak == '6' || znak == '8'){
        System.out.println("Kobieta");
      }
      else{
        System.out.println("Mężczyzna");
      }
    }
    else{
      System.out.println("Podano niepoprawny pesel");
    }
    sc.close();
  }
}
-Napisz program, który wylosuje dowolną liczbę całkowitą od 0 do 100, a następnie prosi użytkownika o jej zgadnięcie tak długo, aż ten poda poprawną wartość. 
import java.util.Scanner;
import java.util.Random;
public class Main {
  public static void main(String[] args) {
 Scanner sc = new Scanner(System.in);
Random random = new Random();
    int liczba = random.nextInt(101);
    System.out.println("Zgadnij liczbę od 0 do 100");
    while (true){
      int strzal = sc.nextInt();
      if (strzal == liczba)
      {
        System.out.println("Zgadłeś!");
        break;
      }
      else{
        System.out.println("Nie zgadłeś!");
        if (strzal > liczba)
        {
          System.out.println("Podana liczba jest większa");
        }
        else{
          System.out.println("Podana liczba jest mniejsza");
        }
        System.out.println("Spróbuj jeszcze raz");
      }

    }
  }
}
-Napisz program, który wypisze długość danego łańcucha.
import java.util.Scanner;
import java.util.Random;
public class Main {
  public static void main(String[] args) {
 Scanner sc = new Scanner(System.in);
    System.out.println("Podaj tekst");
    String text = sc.nextLine();
    int length = text.length();
    System.out.println("Długość tekstu: " + length);

  }

}
1. Zliczanie znaków interpunkcyjnych

Program sprawdza każdy znak i porównuje go z listą symboli interpunkcyjnych.
Java

public class Interpunkcja {
    public static void main(String[] args) {
        String tekst = "Cześć! Jak się masz? To jest test: kropka, przecinek.";
        int licznik = 0;
        String interpunkcja = "!.,;:?\"'-";

        for (int i = 0; i < tekst.length(); i++) {
            // Sprawdzamy, czy dany znak z tekstu znajduje się w stringu interpunkcja
            if (interpunkcja.indexOf(tekst.charAt(i)) != -1) {
                licznik++;
            }
        }
        System.out.println("Liczba znaków interpunkcyjnych: " + licznik);
    }
}

2. Sprawdzanie anagramów

Dwa ciągi są anagramami, jeśli po posortowaniu liter są identyczne.
Java

import java.util.Arrays;
import java.util.Scanner;

public class Anagram {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.println("Podaj pierwsze słowo:");
        String s1 = scanner.nextLine().replaceAll("\\s", "").toLowerCase();
        System.out.println("Podaj drugie słowo:");
        String s2 = scanner.nextLine().replaceAll("\\s", "").toLowerCase();

        char[] tab1 = s1.toCharArray();
        char[] tab2 = s2.toCharArray();

        Arrays.sort(tab1);
        Arrays.sort(tab2);

        if (Arrays.equals(tab1, tab2)) {
            System.out.println("To są anagramy.");
        } else {
            System.out.println("To NIE są anagramy.");
        }
    }
}

3. Sprawdzanie, czy równanie jest liniowe

Dla równania postaci ax2+bx+c=0, jest ono liniowe, gdy a=0.
Java

import java.util.Scanner;

public class CzyLiniowe {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Dla równania ax^2 + bx + c = 0, podaj a:");
        double a = sc.nextDouble();

        if (a == 0) {
            System.out.println("To jest równanie liniowe.");
        } else {
            System.out.println("To nie jest równanie liniowe (jest kwadratowe).");
        }
    }
}

4. Pierwiastki równania kwadratowego

Obliczanie delty i pierwiastków.
Java

import java.util.Scanner;

public class RownanieKwadratowe {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Podaj a, b, c:");
        double a = sc.nextDouble();
        double b = sc.nextDouble();
        double c = sc.nextDouble();

        double delta = b * b - 4 * a * c;

        if (delta > 0) {
            double x1 = (-b - Math.sqrt(delta)) / (2 * a);
            double x2 = (-b + Math.sqrt(delta)) / (2 * a);
            System.out.println("Dwa pierwiastki: " + x1 + " i " + x2);
        } else if (delta == 0) {
            double x0 = -b / (2 * a);
            System.out.println("Jeden pierwiastek: " + x0);
        } else {
            System.out.println("Brak rozwiązań rzeczywistych.");
        }
    }
}

5. Liczby Armstronga (1 do 600)

Liczba Armstronga to taka, która jest sumą swoich cyfr podniesionych do potęgi równej liczbie cyfr (np. 153=13+53+33).
Java

public class Armstrong {
    public static void main(String[] args) {
        System.out.println("Liczby Armstronga (1-600):");

        for (int number = 1; number <= 600; number++) {
            int original = number;
            int sum = 0;
            int digits = String.valueOf(number).length(); // ilość cyfr

            int temp = number;
            while (temp > 0) {
                int digit = temp % 10;
                sum += Math.pow(digit, digits);
                temp /= 10;
            }

            if (sum == original) {
                System.out.print(original + " ");
            }
        }
    }
}

6. Najmniejsza z trzech liczb
Java

import java.util.Scanner;

public class Najmniejsza {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Podaj trzy liczby:");
        int n1 = sc.nextInt();
        int n2 = sc.nextInt();
        int n3 = sc.nextInt();

        int min = Math.min(n1, Math.min(n2, n3));
        System.out.println("Najmniejsza liczba to: " + min);
    }
}

7. Zliczanie liczby słów

Używamy metody split po spacjach.
Java

import java.util.Scanner;

public class LiczbaSlow {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Wpisz zdanie:");
        String linia = sc.nextLine();

        if (linia == null || linia.trim().isEmpty()) {
            System.out.println("Liczba słów: 0");
        } else {
            // \\s+ oznacza jedną lub więcej spacji/białych znaków
            String[] slowa = linia.trim().split("\\s+");
            System.out.println("Liczba słów: " + slowa.length);
        }
    }
}

8. Suma cyfr w liczbie całkowitej
Java

import java.util.Scanner;

public class SumaCyfr {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Podaj liczbę: ");
        int n = sc.nextInt();
        int suma = 0;

        while (n != 0) {
            suma += n % 10; // Dodaj ostatnią cyfrę
            n /= 10;        // Usuń ostatnią cyfrę
        }
        System.out.println("Suma cyfr: " + Math.abs(suma));
    }
}

9. Samogłoski i spółgłoski

Program sprawdza pojedynczy znak.
Java

import java.util.Scanner;

public class Samogloski {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Podaj literę: ");
        char z = sc.next().toLowerCase().charAt(0);

        if (z >= 'a' && z <= 'z') {
            if (z == 'a' || z == 'e' || z == 'i' || z == 'o' || z == 'u' || z == 'y') {
                System.out.println("To samogłoska.");
            } else {
                System.out.println("To spółgłoska.");
            }
        } else {
            System.out.println("To nie jest litera.");
        }
    }
}

10. Odwrócona kolejność cyfr
Java

import java.util.Scanner;

public class OdwrocLiczbe {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Podaj liczbę: ");
        int num = sc.nextInt();
        int odwrocona = 0;

        while(num != 0) {
            int cyfra = num % 10;
            odwrocona = odwrocona * 10 + cyfra;
            num /= 10;
        }
        System.out.println("Odwrócona: " + odwrocona);
    }
}

11. Min i Max z pętli inputu

Program czyta liczby, dopóki użytkownik nie wpisze czegoś, co nie jest liczbą (np. "koniec").
Java

import java.util.Scanner;

public class MinMaxPetla {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int min = Integer.MAX_VALUE;
        int max = Integer.MIN_VALUE;
        boolean wprowadzonoLiczby = false;

        System.out.println("Wpisuj liczby (wpisz literę, aby zakończyć):");

        while (sc.hasNextInt()) {
            int n = sc.nextInt();
            if (n < min) min = n;
            if (n > max) max = n;
            wprowadzonoLiczby = true;
        }

        if (wprowadzonoLiczby) {
            System.out.println("Największa: " + max);
            System.out.println("Najmniejsza: " + min);
        } else {
            System.out.println("Nie wprowadzono żadnych liczb.");
        }
    }
}

12. Usuwanie spacji
Java

import java.util.Scanner;

public class UsunSpacje {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Wpisz tekst:");
        String tekst = sc.nextLine();

        String bezSpacji = tekst.replace(" ", "");

        System.out.println("Bez spacji: " + bezSpacji);
    }
}

13. Sprawdzanie czy podano liczbę całkowitą

Wykorzystujemy metodę hasNextInt() klasy Scanner.
Java

import java.util.Scanner;

public class CzyCalkowita {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Wpisz coś: ");

        if (sc.hasNextInt()) {
            int liczba = sc.nextInt();
            System.out.println("Tak, to liczba całkowita: " + liczba);
        } else {
            System.out.println("Nie, to nie jest liczba całkowita.");
        }
    }
}

14. Największa z trzech liczb
Java

import java.util.Scanner;

public class Najwieksza {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Podaj trzy liczby:");
        int n1 = sc.nextInt();
        int n2 = sc.nextInt();
        int n3 = sc.nextInt();

        int max = Math.max(n1, Math.max(n2, n3));

        System.out.println("Największa liczba to: " + max);
    }
}
1. Wypisywanie znaków do momentu wciśnięcia 'k'

W standardowej konsoli Javy zatwierdzamy znaki klawiszem Enter.
Java

public class DoKlawiszaK {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Wpisuj znaki (zatwierdź Enterem). 'k' kończy program.");

        char znak;
        do {
            znak = sc.next().charAt(0);
            if (znak != 'k') {
                System.out.print(znak + " ");
            }
        } while (znak != 'k');
    }
}

2 - 8. Zadania z pętlami liczbowymi (Sumowanie i Mnożenie)

Poniżej znajdują się rozwiązania dla różnych wariantów (sumowanie parzystych, mnożenie nieparzystych itd.). Każdy blok to osobny fragment kodu do umieszczenia w main.

A. Sumuje liczby parzyste. Liczba (-5) kończy.
Java

Scanner sc = new Scanner(System.in);
int suma = 0;
while (true) {
    System.out.print("Podaj liczbę: ");
    int n = sc.nextInt();
    if (n == -5) break; // Warunek kończący

    if (n % 2 == 0) {   // Warunek parzystości
        suma += n;
    }
}
System.out.println("Suma liczb parzystych: " + suma);

B. Sumuje liczby nieparzyste. Liczba (5) kończy.
Java

int suma = 0;
while (true) {
    int n = sc.nextInt();
    if (n == 5) break;

    if (n % 2 != 0) { // Warunek nieparzystości
        suma += n;
    }
}
System.out.println("Suma nieparzystych: " + suma);

C. Sumuje liczby podzielne przez 5. Liczba (-5) kończy.
Java

int suma = 0;
while (true) {
    int n = sc.nextInt();
    if (n == -5) break;

    if (n % 5 == 0) {
        suma += n;
    }
}
System.out.println("Suma podzielnych przez 5: " + suma);

D. Mnoży liczby parzyste. Liczba (-5) kończy. Uwaga: Przy mnożeniu wynik początkowy ustawiamy na 1.
Java

long iloczyn = 1;
boolean podanoLiczbe = false; // Aby nie wyświetlić 1, jeśli nie podano żadnej liczby
while (true) {
    int n = sc.nextInt();
    if (n == -5) break;

    if (n % 2 == 0) {
        iloczyn *= n;
        podanoLiczbe = true;
    }
}
if(podanoLiczbe) System.out.println("Iloczyn parzystych: " + iloczyn);
else System.out.println("Nie podano liczb parzystych.");

E. Mnoży liczby nieparzyste. Liczba (5) kończy.
Java

long iloczyn = 1;
while (true) {
    int n = sc.nextInt();
    if (n == 5) break;

    if (n % 2 != 0) {
        iloczyn *= n;
    }
}
System.out.println("Iloczyn nieparzystych: " + iloczyn);

F. Mnoży liczby podzielne przez 9. Liczba (-5) kończy.
Java

long iloczyn = 1;
while (true) {
    int n = sc.nextInt();
    if (n == -5) break;

    if (n % 9 == 0) {
        iloczyn *= n;
    }
}
System.out.println("Iloczyn podzielnych przez 9: " + iloczyn);

9 - 15. Operacje na ciągach znaków (String)

Program zamieniający małe litery na wielkie i odwrotnie:
Java

public class ZamianaWielkosci {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Podaj ciąg znaków:");
        String tekst = sc.nextLine();
        StringBuilder wynik = new StringBuilder();

        for (char c : tekst.toCharArray()) {
            if (Character.isLowerCase(c)) {
                wynik.append(Character.toUpperCase(c));
            } else if (Character.isUpperCase(c)) {
                wynik.append(Character.toLowerCase(c));
            } else {
                wynik.append(c);
            }
        }
        System.out.println("Po zamianie: " + wynik);
    }
}

Program łączący dwa ciągi znaków:
Java

System.out.println("Podaj ciąg 1:");
String s1 = sc.nextLine();
System.out.println("Podaj ciąg 2:");
String s2 = sc.nextLine();
String polaczone = s1 + s2; // lub s1.concat(s2)
System.out.println("Połączone: " + polaczone);

Program konwertujący na małe litery:
Java

System.out.println("Podaj tekst:");
String tekst = sc.nextLine();
System.out.println(tekst.toLowerCase());

Program zastępujący „d” znakami „f”:
Java

System.out.println("Podaj tekst:");
String tekst = sc.nextLine();
String zamieniony = tekst.replace('d', 'f');
System.out.println(zamieniony);

Program wypisujący znak o podanym indeksie:
Java

System.out.println("Podaj tekst:");
String tekst = sc.nextLine();
System.out.println("Podaj indeks (od 0 do " + (tekst.length()-1) + "):");
int idx = sc.nextInt();
if (idx >= 0 && idx < tekst.length()) {
    System.out.println("Znak: " + tekst.charAt(idx));
} else {
    System.out.println("Indeks poza zakresem.");
}

Program usuwający określony znak z łańcucha:
Java

sc.nextLine(); // czyszczenie bufora jeśli wcześniej używano nextInt()
System.out.println("Podaj tekst:");
String tekst = sc.nextLine();
System.out.println("Jaki znak usunąć?");
String doUsuniecia = sc.next(); 
// Używamy replace, zamieniając znak na pusty ciąg
String wynik = tekst.replace(doUsuniecia, "");
System.out.println("Wynik: " + wynik);

Program odwracający ciąg znaków:
Java

System.out.println("Podaj tekst:");
String tekst = sc.next();
String odwrocony = new StringBuilder(tekst).reverse().toString();
System.out.println("Odwrócony: " + odwrocony);

16 - 17. Liczby i warunki

Program sprawdzający czy liczba jest ujemna, zerowa czy dodatnia:
Java

public class ZnakLiczby {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Podaj liczbę całkowitą: ");
        int liczba = sc.nextInt();

        if (liczba > 0) {
            System.out.println("Liczba jest dodatnia.");
        } else if (liczba < 0) {
            System.out.println("Liczba jest ujemna.");
        } else {
            System.out.println("Liczba to zero.");
        }
    }
}

Program liczący cyfry w dodatniej liczbie całkowitej:
Java

public class LiczbaCyfr {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Podaj dodatnią liczbę całkowitą: ");
        int liczba = sc.nextInt();
        int licznik = 0;

        if (liczba == 0) {
            licznik = 1;
        } else {
            // Pętla dzieląca przez 10 aż liczba zniknie
            int temp = liczba;
            while (temp > 0) {
                temp /= 10;
                licznik++;
            }
        }
        // Alternatywa: String.valueOf(liczba).length();
        System.out.println("Liczba cyfr: " + licznik);
    }
}
Oto rozwiązania każdego zadania z osobna.

Ważna uwaga: Każdy z poniższych fragmentów kodu należy umieścić wewnątrz metody main w klasie Java. Aby programy działały, na samym początku pliku musisz dodać import: import java.util.Scanner; (oraz import java.util.Arrays; lub import java.util.Random; w zadaniach, które tego wymagają).
1. Sprawdzenie, czy trzy liczby są równe
Java

Scanner sc = new Scanner(System.in);
System.out.println("Podaj trzy liczby:");
int n1 = sc.nextInt();
int n2 = sc.nextInt();
int n3 = sc.nextInt();

if (n1 == n2 && n2 == n3) {
    System.out.println("Wszystkie liczby są równe.");
} else {
    System.out.println("Liczby nie są równe.");
}

2. Sprawdzenie kolejności (rosnąca/malejąca)
Java

Scanner sc = new Scanner(System.in);
System.out.println("Podaj trzy liczby:");
int a = sc.nextInt();
int b = sc.nextInt();
int c = sc.nextInt();

if (a < b && b < c) {
    System.out.println("Kolejność rosnąca.");
} else if (a > b && b > c) {
    System.out.println("Kolejność malejąca.");
} else {
    System.out.println("Brak uporządkowania.");
}

3. Konwersja na wielkie litery
Java

Scanner sc = new Scanner(System.in);
System.out.println("Wpisz tekst:");
String tekst = sc.nextLine();
System.out.println(tekst.toUpperCase());

4. Przycinanie łańcucha (usuwanie spacji)
Java

Scanner sc = new Scanner(System.in);
System.out.println("Wpisz tekst:");
String tekst = sc.nextLine();
// replace usuwa wszystkie spacje, trim() usunąłby tylko te na początku i końcu
String bezSpacji = tekst.replace(" ", ""); 
System.out.println("Wynik: " + bezSpacji);

5. Wyświetlanie podłańcucha
Java

Scanner sc = new Scanner(System.in);
System.out.println("Wpisz tekst:");
String tekst = sc.nextLine();
System.out.println("Podaj indeks początkowy i końcowy:");
int start = sc.nextInt();
int koniec = sc.nextInt();

System.out.println("Podłańcuch: " + tekst.substring(start, koniec));

6. Sprawdzanie wprowadzonego znaku (samogłoska/spółgłoska)
Java

Scanner sc = new Scanner(System.in);
System.out.println("Podaj literę:");
char znak = sc.next().toLowerCase().charAt(0);
String samogloski = "aąeęioóuy";

if (Character.isLetter(znak)) {
    if (samogloski.indexOf(znak) != -1) {
        System.out.println("To jest samogłoska.");
    } else {
        System.out.println("To jest spółgłoska.");
    }
} else {
    System.out.println("To nie jest litera.");
}

7. Liczenie samogłosek i spółgłosek w tablicy znakowej
Java

char[] tablica = {'A', 'b', 'c', 'd', 'e', 'x', '1'};
int sam = 0, spol = 0;
String v = "aeiouyAEIOUY";

for (char c : tablica) {
    if (Character.isLetter(c)) {
        if (v.indexOf(c) != -1) sam++;
        else spol++;
    }
}
System.out.println("Samogłoski: " + sam + ", Spółgłoski: " + spol);

8. Nazwa dnia tygodnia (1-7)
Java

Scanner sc = new Scanner(System.in);
System.out.print("Podaj numer dnia (1-7): ");
int dzien = sc.nextInt();
switch (dzien) {
    case 1 -> System.out.println("Poniedziałek");
    case 2 -> System.out.println("Wtorek");
    case 3 -> System.out.println("Środa");
    case 4 -> System.out.println("Czwartek");
    case 5 -> System.out.println("Piątek");
    case 6 -> System.out.println("Sobota");
    case 7 -> System.out.println("Niedziela");
    default -> System.out.println("Nieprawidłowy numer.");
}

9. Rok przestępny
Java

Scanner sc = new Scanner(System.in);
System.out.print("Podaj rok: ");
int rok = sc.nextInt();

if ((rok % 4 == 0 && rok % 100 != 0) || (rok % 400 == 0)) {
    System.out.println("To jest rok przestępny.");
} else {
    System.out.println("To NIE jest rok przestępny.");
}

10. Zliczanie samogłosek w łańcuchu
Java

Scanner sc = new Scanner(System.in);
System.out.println("Wpisz tekst:");
String s = sc.nextLine().toLowerCase();
int licznik = 0;
String samogloski = "aąeęioóuy";

for (int i = 0; i < s.length(); i++) {
    if (samogloski.indexOf(s.charAt(i)) != -1) {
        licznik++;
    }
}
System.out.println("Liczba samogłosek: " + licznik);

11. Sprawdzanie palindromu
Java

Scanner sc = new Scanner(System.in);
System.out.println("Podaj słowo:");
String slowo = sc.next();
String odwrocone = new StringBuilder(slowo).reverse().toString();

if (slowo.equalsIgnoreCase(odwrocone)) {
    System.out.println("To jest palindrom.");
} else {
    System.out.println("To nie jest palindrom.");
}

12. NWD metodą Euklidesa
Java

Scanner sc = new Scanner(System.in);
System.out.println("Podaj dwie liczby:");
int a = sc.nextInt();
int b = sc.nextInt();

while (b != 0) {
    int temp = b;
    b = a % b;
    a = temp;
}
System.out.println("Największy Wspólny Dzielnik: " + a);

13. Liczby Catalana (< 1 000 000)
Java

int k = 0;
int parzyste = 0, nieparzyste = 0;
System.out.println("Liczby Catalana mniejsze od 1 000 000:");

while (true) {
    // Obliczanie silni
    long silnia2k = 1, silniaKplus1 = 1, silniaK = 1;
    for (int i = 1; i <= 2 * k; i++) silnia2k *= i;
    for (int i = 1; i <= k + 1; i++) silniaKplus1 *= i;
    for (int i = 1; i <= k; i++) silniaK *= i;

    long catalan = silnia2k / (silniaKplus1 * silniaK);

    if (catalan >= 1000000) break;

    System.out.print(catalan + " ");
    if (catalan % 2 == 0) parzyste++;
    else nieparzyste++;
    k++;
}
System.out.println("\nParzystych: " + parzyste + ", Nieparzystych: " + nieparzyste);

14. Liczba doskonała
Java

Scanner sc = new Scanner(System.in);
System.out.print("Podaj liczbę: ");
int n = sc.nextInt();
int sumaDzielnikow = 0;

for (int i = 1; i <= n / 2; i++) {
    if (n % i == 0) {
        sumaDzielnikow += i;
    }
}

if (sumaDzielnikow == n && n != 0) {
    System.out.println("To jest liczba doskonała.");
} else {
    System.out.println("To nie jest liczba doskonała.");
}

15. Ilość cyfr i ich suma
Java

Scanner sc = new Scanner(System.in);
System.out.print("Podaj liczbę naturalną: ");
int n = sc.nextInt();
int temp = n;
int suma = 0;
int ilosc = 0;

while (temp > 0) {
    suma += temp % 10;
    temp /= 10;
    ilosc++;
}
System.out.println("Ilość cyfr: " + ilosc);
System.out.println("Suma cyfr: " + suma);

16. Tabela losowa [-1, 1]
Java

import java.util.Random;
// ... w main:
int[] tablica = new int[5];
Random rand = new Random();

System.out.println("Wylosowana tablica:");
for (int i = 0; i < tablica.length; i++) {
    // nextInt(3) zwraca 0, 1 lub 2. Odejmujemy 1, by mieć -1, 0, 1.
    tablica[i] = rand.nextInt(3) - 1;
    System.out.println("Indeks " + i + ": " + tablica[i]);
}

17. Znajdowanie powtórzonego podciągu
Java

Scanner sc = new Scanner(System.in);
System.out.println("Podaj ciąg znaków:");
String str = sc.nextLine();
boolean znaleziono = false;

System.out.println("Powtórzone podciągi (dłuższe niż 1 znak):");
for (int i = 0; i < str.length(); i++) {
    for (int j = i + 2; j <= str.length(); j++) {
        String sub = str.substring(i, j);
        // Sprawdź czy ten podciąg występuje dalej w tekście
        if (str.indexOf(sub, i + 1) != -1) {
            System.out.println(sub);
            znaleziono = true;
        }
    }
}
if (!znaleziono) System.out.println("Brak powtórzeń.");

18. Średnia arytmetyczna i geometryczna
Java

Scanner sc = new Scanner(System.in);
double suma = 0;
double iloczyn = 1;

System.out.println("Podaj 10 liczb:");
for (int i = 0; i < 10; i++) {
    double liczba = sc.nextDouble();
    suma += liczba;
    iloczyn *= liczba;
}

double srArytm = suma / 10;
// Pierwiastek 10-tego stopnia to potęga 1/10 (czyli 0.1)
double srGeom = Math.pow(iloczyn, 0.1); 

System.out.println("Średnia arytmetyczna: " + srArytm);
System.out.println("Średnia geometryczna: " + srGeom);

19. Liczby Armstronga (1 - 100 000)
Java

System.out.println("Liczby Armstronga (1-100000):");
for (int i = 1; i <= 100000; i++) {
    int temp = i;
    int suma = 0;
    int dlugosc = String.valueOf(i).length();

    while (temp > 0) {
        int cyfra = temp % 10;
        suma += Math.pow(cyfra, dlugosc);
        temp /= 10;
    }

    if (suma == i) {
        System.out.print(i + " ");
    }
}
System.out.println();

20. Sprawdzenie czy liczba jest liczbą Armstronga
Java

Scanner sc = new Scanner(System.in);
System.out.print("Podaj liczbę: ");
int liczba = sc.nextInt();
int temp = liczba;
int suma = 0;
int dlugosc = String.valueOf(liczba).length();

while (temp > 0) {
    int cyfra = temp % 10;
    suma += Math.pow(cyfra, dlugosc);
    temp /= 10;
}

if (suma == liczba) {
    System.out.println("To jest liczba Armstronga.");
} else {
    System.out.println("To NIE jest liczba Armstronga.");
}

21. Sprawdzenie ISBN-10
Java

Scanner sc = new Scanner(System.in);
System.out.println("Podaj numer ISBN-10 (10 cyfr):");
String isbn = sc.next();

if (isbn.length() == 10) {
    int suma = 0;
    for (int i = 0; i < 10; i++) {
        int cyfra = Character.getNumericValue(isbn.charAt(i));
        suma += cyfra * (10 - i);
    }
    if (suma % 11 == 0) {
        System.out.println("Prawidłowy ISBN-10.");
    } else {
        System.out.println("Nieprawidłowy ISBN-10.");
    }
} else {
    System.out.println("Nieprawidłowa długość.");
}

22. Sprawdzenie ISBN-13
Java

Scanner sc = new Scanner(System.in);
System.out.println("Podaj numer ISBN-13 (13 cyfr):");
String isbn = sc.next();

if (isbn.length() == 13) {
    int suma = 0;
    for (int i = 0; i < 13; i++) {
        int cyfra = Character.getNumericValue(isbn.charAt(i));
        if (i % 2 == 0) suma += cyfra * 1;
        else suma += cyfra * 3;
    }
    if (suma % 10 == 0) {
        System.out.println("Prawidłowy ISBN-13.");
    } else {
        System.out.println("Nieprawidłowy ISBN-13.");
    }
} else {
    System.out.println("Nieprawidłowa długość.");
}

23. Liczba proniczna

Liczba proniczna to iloczyn dwóch kolejnych liczb całkowitych (n×(n+1)).
Java

Scanner sc = new Scanner(System.in);
System.out.print("Podaj liczbę: ");
int liczba = sc.nextInt();
boolean proniczna = false;

for (int i = 0; i <= Math.sqrt(liczba); i++) {
    if (i * (i + 1) == liczba) {
        proniczna = true;
        break;
    }
}

if (proniczna) System.out.println("To jest liczba proniczna.");
else System.out.println("To nie jest liczba proniczna.");

24. Liczba "twarda" (Harshad/Niven)

Liczba podzielna przez sumę swoich cyfr.
Java

Scanner sc = new Scanner(System.in);
System.out.print("Podaj liczbę: ");
int n = sc.nextInt();
int temp = n;
int sumaCyfr = 0;

while (temp > 0) {
    sumaCyfr += temp % 10;
    temp /= 10;
}

if (n % sumaCyfr == 0) {
    System.out.println("To jest liczba twarda (Harshad).");
} else {
    System.out.println("To nie jest liczba twarda.");
}

25. Liczba deficytowa

Suma dzielników właściwych jest mniejsza od samej liczby.
Java

Scanner sc = new Scanner(System.in);
System.out.print("Podaj liczbę: ");
int n = sc.nextInt();
int sumaDzielnikow = 0;

for (int i = 1; i <= n / 2; i++) {
    if (n % i == 0) {
        sumaDzielnikow += i;
    }
}

if (sumaDzielnikow < n) {
    System.out.println("To jest liczba deficytowa.");
} else {
    System.out.println("To nie jest liczba deficytowa.");
}

26. Liczba dni w miesiącu
Java

Scanner sc = new Scanner(System.in);
System.out.print("Podaj rok: ");
int rok = sc.nextInt();
System.out.print("Podaj numer miesiąca (1-12): ");
int miesiac = sc.nextInt();
int dni = 0;

switch (miesiac) {
    case 1, 3, 5, 7, 8, 10, 12:
        dni = 31;
        break;
    case 4, 6, 9, 11:
        dni = 30;
        break;
    case 2:
        if ((rok % 4 == 0 && rok % 100 != 0) || (rok % 400 == 0)) {
            dni = 29;
        } else {
            dni = 28;
        }
        break;
    default:
        System.out.println("Nieprawidłowy miesiąc.");
}
if (dni != 0) System.out.println("Liczba dni: " + dni);