
package com.aday.xmlclubsocios;

import jakarta.xml.bind.annotation.XmlAccessType;
import jakarta.xml.bind.annotation.XmlAccessorType;
import jakarta.xml.bind.annotation.XmlElement;
import jakarta.xml.bind.annotation.XmlElementWrapper;
import jakarta.xml.bind.annotation.XmlRootElement;
import jakarta.xml.bind.annotation.XmlTransient;
import jakarta.xml.bind.annotation.XmlType;
import java.util.Arrays;

@XmlRootElement(name = "club")
@XmlType(propOrder = {"nombreClub", "listaSocios"})
@XmlAccessorType(XmlAccessType.FIELD)

public class Club {
  @XmlElement(name = "nombre") 
  private String nombreClub;
  @XmlElementWrapper(name = "socios")
  @XmlElement(name = "socio") 
  private Socio[] listaSocios;
  @XmlTransient
  private String nif;
  
  public Club(){
    
  }
  
  public Club(String nombreClub, String nif){
    this.nombreClub = nombreClub;
    this.nif = nif;
    this.listaSocios = new Socio[0];
  }
  
  public void nuevoSocio(Socio socio){
    this.listaSocios = Arrays.copyOf(this.listaSocios, this.listaSocios.length + 1);
    this.listaSocios[this.listaSocios.length - 1] = socio;
  }

  public String getNombreClub() {
    return nombreClub;
  }

  public Socio[] getListaSocios() {
    return listaSocios;
  }

  public String getNif() {
    return nif;
  }

  public void setNombreClub(String nombreClub) {
    this.nombreClub = nombreClub;
  }

  public void setListaSocios(Socio[] listaSocios) {
    this.listaSocios = listaSocios;
  }

  public void setNif(String nif) {
    this.nif = nif;
  }

  @Override
  public String toString() {
    return "Club{" + "nombreClub=" + nombreClub + ", listaSocios=" + Arrays.toString(listaSocios) + ", nif=" + nif + '}';
  }
  
  
}
