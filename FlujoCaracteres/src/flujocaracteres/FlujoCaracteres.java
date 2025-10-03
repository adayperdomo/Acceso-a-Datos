/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package flujocaracteres;

import java.io.FileNotFoundException;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;

/**
 *
 * @author Alumno
 */
public class FlujoCaracteres {

  public static void main(String[] args) {
    try (FileReader fr = new FileReader("C:\\Users\\Alumno.MEDUSAMAQ\\Documents\\texto.txt");
          FileWriter fw = new FileWriter("C:\\Users\\Alumno.MEDUSAMAQ\\Documents\\texto - copia.txt");){
      int charData;
      int contador = 0;
      
      while ((charData = fr.read()) != -1){
        fw.write(charData);
        contador++;
      }
      
      System.out.println("Se han leido " + contador + " caracteres.");
    } catch (FileNotFoundException ex) {
      System.getLogger(FlujoCaracteres.class.getName()).log(System.Logger.Level.ERROR, (String) null, ex);
    }catch (IOException ex) {
      System.getLogger(FlujoCaracteres.class.getName()).log(System.Logger.Level.ERROR, (String) null, ex);
    }
  }
}
