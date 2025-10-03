package com.aday.jsonjugadores;

import com.fasterxml.jackson.core.type.TypeReference;
import com.fasterxml.jackson.databind.ObjectMapper;
import java.io.File;
import java.io.IOException;
import java.util.List;

public class JSONJugadores {

  public static void main(String[] args) {
    ObjectMapper om = new ObjectMapper();
    String fileName = "C:\\Users\\Alumno.MEDUSAMAQ\\Documents\\onceIdeal.json";
    
    int totalPlayers = 0;
    int totalAge = 0;
    double totalHeight = 0;
    
    try{
      List<Jugador> jugadores;
      jugadores = om.readValue(new File(fileName), new TypeReference<List<Jugador>>(){});
      
      System.out.println("\n Listado de jugadores:");
      for(Jugador j : jugadores){
        System.out.println(j);
        totalPlayers++;
        totalAge += j.getEdad();
        totalHeight += j.getAltura();
      }
      System.out.println("Numero de jugadores: " + totalPlayers + ".");
      System.out.printf("Edad Media: %2.2f años.\n", ((double)totalAge / totalPlayers));
      System.out.printf("Altura Media: %2.2f metros.\n", (totalHeight / totalPlayers));
    }catch(IOException ioe){
      ioe.printStackTrace();
    }
  }
}
