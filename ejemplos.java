package primeros.strings;

public class ejemplos {
  public static void main(String[] args) {
    String prueba = "   Hol a   ";
    System.out.println(prueba.length());
    prueba.trim();
    System.out.println(prueba.trim());
    System.out.println(prueba.isBlank());
    System.out.println(prueba.isEmpty());

    /// Concatenación

    String a = "7", b = "8", c = "9";
    String d = a.concat(b).concat(".").concat(c).concat("gr");
    System.out.println(d);
    System.out.println(prueba.toLowerCase());
    System.out.println(prueba.toUpperCase());

    String mayus = "Hola", minuscula = "hola";
    System.out.println(mayus.equals(minuscula));
    System.out.println(mayus.equalsIgnoreCase(minuscula)); /// Ignora las mayusculas
    System.out.println(mayus.compareTo(minuscula)); /// Si el valor es < 0 el valor es False y si es 0 el valor es true
    System.out.println(mayus.compareToIgnoreCase(minuscula)); /// Si el valor es < 0 el valor es False y si es 0 el
                                                              /// valor es true

    String x = "Hola mundo la!";
    System.out.println(x.contains("Hola")); /// Muestra un boolean
    System.out.println(x.indexOf("mundo")); /// Muestra un string que es donde inicia la posicion según el index el
                                            /// index siempre empieza en 0
    System.out.println(x.replace("la", "lo")); /// Remplaza el target de la cadena, ejemplo si cambias la o, se cambia
                                               /// en todo el string
    String xl = x.substring(5); /// Se toma un indice puedes tomar desde donde inicia la cadena o fragmentos
    String xy = x.substring(5, 10);
    System.out.println(xl);
    System.out.println(xy);

    String[] xz = x.split(" "); // Devuelve un vector, pero aún no hemos visto eso, se envía un criterio para
                                // splitearlo por ejemplo el espacio
    for (String i : xz) {
      System.out.println(i);
    }

    /// Recorrer una cadena, se debe hacer con un ciclo
    ///
    char letra = '.';
    for (int index = 0; index < x.length(); index++) {
      letra = x.charAt(index);
      System.out.println(letra);
    }
  }
}
