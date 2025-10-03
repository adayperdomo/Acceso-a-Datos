package com.aday.jsonjugadores;

public class Jugador {
  private String nombre;
  private int edad;
  private double altura;
  
  public Jugador(){
  }
  
public String getNombre(){
  return nombre;
}
  
public void setNombre(String nombre){
  this.nombre = nombre;
}

public int getEdad(){
  return edad;
}

public void setEdad(int edad){
  this.edad = edad;
}
  
public double getAltura(){
  return altura;
}

public void setAltura(double altura){
  this.altura = altura;
}

  @Override
  public String toString() {
    return "Jugador: " + this.nombre + ", edad: " + this.edad + ", altura: " + this.altura + '.';
  }


}
