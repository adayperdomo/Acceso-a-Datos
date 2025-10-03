package com.aday.xmlclubsocios;

import jakarta.xml.bind.JAXBContext;
import jakarta.xml.bind.JAXBException;
import jakarta.xml.bind.Unmarshaller;
import java.io.File;

public class XMLClubSocios {

    public static void main(String[] args) {
      JAXBContext ctx;
      try{
        ctx = JAXBContext.newInstance(Club.class);
      
        Unmarshaller um = ctx.createUnmarshaller();
        Club club = (Club) um.unmarshal(new File("club.xml"));
        System.out.println(club);
        
      }catch (JAXBException ex) {
        
      }
    }
}
