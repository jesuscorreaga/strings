package primeros.strings;

import java.util.Scanner;

public class factores {
  public static void main(String[] args) {
    Scanner sc = new Scanner(System.in);
    int numero = 0;
    String factorial = "";
    System.out.println("Ingrese un valor númerico");
    numero = sc.nextInt();
    while (numero > 1) {
      if (numero % 2 == 0) {
        numero = numero / 2;
        factorial = factorial + " 2 *";
      } else if (numero % 3 == 0) {
        numero = numero / 3;
        factorial = factorial + " 3 *";
      } else if (numero % 5 == 0) {
        numero = numero / 5;
        factorial = factorial + " 5 *";
      } else if (numero % 7 == 0) {
        numero = numero / 7;
        factorial = factorial + " 7 *";
      } else {
        factorial = "" + numero;
        numero = numero/numero;
        factorial = factorial + "*";
        ///factorial = " " + numero + " *";
        ///numero = 1;
      }

    }
    factorial = factorial + " 1";
    System.out.println(factorial);
  }
}