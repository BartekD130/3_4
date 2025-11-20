// import static org.junit.jupiter.api.Assertions.assertEquals;

// import org.junit.jupiter.api.Test;

import java.util.Scanner;

public class Main 
{

    public static long silnia(int n) 
  {
        long wynik = 1;

        for (int i = 1; i <= n; i++) 
        {
            wynik *= i;
        }

        return wynik;
    }

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.print("Podaj liczbę: ");
        int n = scanner.nextInt();

        if (n < 0) 
        {
            System.out.println("Silnia jest zdefiniowana tylko dla liczb >= 0");
        } 
        else 
        {
            long wynik = silnia(n);
            System.out.println(n + "! = " + wynik);
        }

        scanner.close();
    }
}

  // @Test
  // void addition() {
  //     assertEquals(2, 1 + 1);
  // }
