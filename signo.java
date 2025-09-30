package primeros.strings;

import java.time.LocalDate;
import java.util.Scanner;

public class signo {
  public static void main(String[] args) {
    Scanner sc = new Scanner(System.in);
    String nombres = "", apellidos = "", signo = "";
    int yearN = 0, mesN = 0, diaN = 0, yearReal = 0, mesReal = 0, diaReal = 0;
    LocalDate hoy = LocalDate.now();
    int yearA = hoy.getYear();
    int mesA = hoy.getMonthValue();
    int diaA = hoy.getDayOfMonth();

    System.out.println("Ingrese sus nombres");
    nombres = sc.nextLine();
    System.out.println("Ingrese sus apellidos");
    apellidos = sc.nextLine();
    System.out.println("Ingrese el año de nacimiento");
    yearN = sc.nextInt();
    System.out.println("Ingrese el mes de nacimiento");
    mesN = sc.nextInt();
    System.out.println("Ingrese el día de nacimiento");
    diaN = sc.nextInt();

    if (diaA >= diaN) {
      diaReal = diaA - diaN;
    } else {
      diaA += 30;
      mesA--;
      diaReal = diaA - diaN;
    }
    if (mesA >= mesN) {
      mesReal = mesA - mesN;
    } else {
      mesA += 12;
      yearA--;
      mesReal = mesA - mesN;
    }
    if (yearA >= yearN) {
      yearReal = yearA - yearN;
    }

    if (mesN == 1 && diaN >= 20 || mesN == 2 && diaN <= 18) {
      signo = "Acuario";
    } else if (mesN == 2 && diaN >= 19 || mesN == 3 && diaN <= 20) {
      signo = "Piscis";
    } else if (mesN == 3 && diaN >= 21 || mesN == 4 && diaN <= 19) {
      signo = "Aries";
    } else if (mesN == 4 && diaN >= 20 || mesN == 5 && diaN <= 20) {
      signo = "Tauro";
    } else if (mesN == 5 && diaN >= 21 || mesN == 6 && diaN <= 20) {
      signo = "Géminis";
    } else if (mesN == 6 && diaN >= 21 || mesN == 7 && diaN <= 22) {
      signo = "Cáncer";
    } else if (mesN == 7 && diaN >= 23 || mesN == 8 && diaN <= 22) {
      signo = "Leo";
    } else if (mesN == 8 && diaN >= 23 || mesN == 9 && diaN <= 22) {
      signo = "Virgo";
    } else if (mesN == 9 && diaN >= 23 || mesN == 10 && diaN <= 22) {
      signo = "Libra";
    } else if (mesN == 10 && diaN >= 23 || mesN == 11 && diaN <= 21) {
      signo = "Escorpio";
    } else if (mesN == 11 && diaN >= 22 || mesN == 12 && diaN <= 21) {
      signo = "Sagitario";
    } else if (mesN == 12 && diaN >= 22 || mesN == 1 && diaN <= 19) {
      signo = "Capricorno";
    }

    System.out.println(nombres + " " + apellidos + " tiene : " + yearReal + " años " + mesReal + " meses y " + diaReal
        + " dias y su signo es: " + signo);
  }
}
