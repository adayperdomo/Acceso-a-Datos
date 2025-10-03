/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.acceso_datos;

import java.io.File;

/**
 *
 * @author Alumno
 */
public class Acceso_Datos {

    public static void main(String[] args) {
        String nombreArchivo;
        
        nombreArchivo = "C:\\Users\\Alumno.MEDUSAMAQ\\Documents\\PRO\\Ejercicios con Python";
        
        File file = new File(nombreArchivo);
        if (!file.exists()){
          System.out.println("El archivo no existe");
        }else{
          if(file.isDirectory()){
            System.out.println("Es un directorio. Contenido: ");
            File[] files = file.listFiles();
            String texto;
            for (File f : files){
              if (f.isDirectory()) {
                texto = "\\";
              }else{
                texto = " ";
              }
              texto = f.isDirectory() ? "\\" : " ";
              System.out.println(texto + f.getName());
            }
          }else{
            System.out.println("Es un archivo");
          }
          System.out.println("Todo ok");
        }
    }
}
