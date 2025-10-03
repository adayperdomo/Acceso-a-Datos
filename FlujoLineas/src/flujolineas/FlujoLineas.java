package flujolineas;

import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;
import java.util.Scanner;

public class FlujoLineas {

  public static void main(String[] args) {
    String fileName = "C:\\Users\\Alumno.MEDUSAMAQ\\Documents\\NetBeansProjects\\FlujoCaracteres\\src\\flujocaracteres\\flujocaracteres.java";
    String line ="";
    int contador = 0;
    Scanner sc;
    
    System.out.print("Hola, ?como te llamas?");
    sc = new Scanner(System.in);
    String nombre = sc.next();
    System.out.println("Tu nombre es " + nombre);
    
    try (BufferedReader br = new BufferedReader(new FileReader(fileName))){
      while((line = br.readLine()) != null){
        System.out.println(line);
        contador ++;
      }
      System.out.println(contador + " lineas.");
    } catch (IOException e) {
      System.out.println("Error");
    }
  }
  
}
