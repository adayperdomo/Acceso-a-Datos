
package com.aday.xmlclubsocios;

import jakarta.xml.bind.annotation.XmlAccessType;
import jakarta.xml.bind.annotation.XmlAccessorType;
import jakarta.xml.bind.annotation.XmlAttribute;
import jakarta.xml.bind.annotation.XmlElement;
import jakarta.xml.bind.annotation.XmlRootElement;
import jakarta.xml.bind.annotation.XmlType;

@XmlRootElement(name="socio")
@XmlType(propOrder = {"nombre", "direccion", "fechaAlta"})
@XmlAccessorType(XmlAccessType.FIELD)

public class Socio{
  @XmlAttribute(name = "id", required = true)
  private int id;
  @XmlElement(name = "nombre")
  private String nombre;
  @XmlElement(name = "direccion")
  private String direccion;
  @XmlElement(name = "alta")
  private String fechaAlta;

  public Socio(){
    
  }
  
  public Socio(int id, String nombre, String direccion, String fechaAlta) {
    this.id = id;
    this.nombre = nombre;
    this.direccion = direccion;
    this.fechaAlta = fechaAlta;
  }

  public int getId() {
    return id;
  }

  public String getNombre() {
    return nombre;
  }

  public String getDireccion() {
    return direccion;
  }

  public String getFechaAlta() {
    return fechaAlta;
  }

  @Override
  public String toString() {
    return "Socio{" + "id=" + id + ", nombre=" + nombre + ", direccion=" + direccion + ", fechaAlta=" + fechaAlta + '}';
  }
}
