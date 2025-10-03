/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package acceso_datoss;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.io.File;
/**
 *
 * @author Alumno
 */

public class Acceso_Datoss {

    public static void main(String[] args) {
        String nombreArchivo = "C:\\Users\\Alumno.MEDUSAMAQ\\Documents\\PRO\\Ejercicios con Python";
        File file = new File(nombreArchivo);

        if (!file.exists()) {
            System.out.println("El archivo no existe");
        } else {
            SimpleDateFormat sdf = new SimpleDateFormat("dd/MM/yyyy HH:mm:ss");
            
            if (file.isDirectory()) {
                System.out.println("Es un directorio. Contenido: ");
                File[] files = file.listFiles();
                if (files != null) {
                    for (File f : files) {
                        String fechaMod = sdf.format(new Date(f.lastModified()));
                        if (f.isDirectory()) {
                            System.out.println("\\" + f.getName() + fechaMod);
                        } else {
                            System.out.println(" " + f.getName() + " | " + f.length() + " bytes | " + fechaMod);
                        }
                    }
                }
            }
        }
    }
}


