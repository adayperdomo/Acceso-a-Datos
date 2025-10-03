/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package flujobytes;

import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.IOException;

/**
 *
 * @author Alumno
 */
public class FlujoBytes {

  /**
   * @param args the command line arguments
   */
  public static void main(String[] args) {
    int byteData;
    int contador = 0;
    
    try(FileInputStream fis = new FileInputStream("iesharia.png");
      FileOutputStream fos = new FileOutputStream("iesHaria-copia.png");){
      
      byteData = fis.read();
      while (byteData != -1){ // Lee byte por byte
        contador++;
        fos.write(byteData); // Escribe el byte leído
        byteData = fis.read();
      }
      System.out.println("Número de lecturas: " + contador);
    } catch(FileNotFoundException e){
      System.out.println("Error: fichero no encontrado");
    } catch (IOException ioe){
      System.out.println("Error de salida / entrada");
    } 
  }
}
