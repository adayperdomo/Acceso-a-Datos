package datosjugadores;

import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;
import java.util.Locale;
import java.util.Scanner;

public class DatosJugadores {

  public static void main(String[] args) {
    final String fileName = "C:\\Users\\Alumno.MEDUSAMAQ\\Documents\\onceIdeal.txt";
    String line = "";
    int totalPlayers = 0;
    int totalAge = 0;
    double totalHeight = 0;
    String[] data;
    
    try(BufferedReader br = new BufferedReader(new FileReader(fileName))){
      Scanner sc;
      while ((line = br.readLine()) != null) {
        /* Versión 1.
        data = line.split(",");
        // System.out.println(data[0].trim() + "," + data[1] + "," + data[2]);
        totalAge += Integer.parseInt(data[1].trim());
        totalHeight += Double.parseDouble(data[2].trim());
        totalPlayers++;
        */
        sc = new Scanner(line).useLocale(Locale.US);
        sc.useDelimiter("\\s*,\\s*");
        
        sc.next();
        totalAge += sc.nextInt();
        totalHeight += sc.nextDouble();
        totalPlayers++;
      }
      // Mostrar resultados
      System.out.println("Numero de jugadores: " + totalPlayers + ".");
      System.out.printf("Edad Media: %2.2f años.\n", ((double)totalAge / totalPlayers));
      System.out.printf("Altura Media: %2.2f metros.\n", (totalHeight / totalPlayers));
    }catch (IOException ioe) {
      System.out.println("Error");
    }
  }
  
}
