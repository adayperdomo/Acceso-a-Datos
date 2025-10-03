package com.aday.josnarticles;

import com.fasterxml.jackson.databind.ObjectMapper;
import java.io.File;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

public class JOSNArticles {

    public static void main(String[] args) {
      // Crear una lista dinámica de artículos
      List<Article> articles = new ArrayList<>();
      
      // Agregar artículos
      articles.add(new Article("Impresoras", "HPLanserjet 2500", 219.0));
      articles.add(new Article("Portatiles", "Google Chromebook", 328.0));
      articles.add(new Article("Impresoras", "HP Injekt 1234", 69.0));
      articles.add(new Article("POrtatiles", "Lenovo ThinkPad 5643", 1219.0));
      articles.add(new Article("Claves", "Cable USC.C a USB 3.0", 19.55));
      
      // Mostrarlos
      for (Article a : articles) {
        System.out.println(a);
      }
      
      // Guardarlos en un JSON
      ObjectMapper om = new ObjectMapper();
      try {
        om.writeValue(new File("articles.json"), articles);
      } catch (IOException ex) {
        System.out.println(ex.getMessage());
      }
    }
}
