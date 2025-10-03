/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.aday.josnarticles;

/**
 *
 * @author Alumno
 */
public class Article {
  private String category;
  private String name;
  private double price;

  public Article() {
  }

  public Article(String category, String name, double price){
    this.category = category;
    this.name = name;
    this.price = price;
  }

  public String getCategory() {
    return category;
  }

  public String getName() {
    return name;
  }

  public double getPrice() {
    return price;
  }

  public void setCategory(String category) {
    this.category = category;
  }

  public void setName(String name) {
    this.name = name;
  }

  public void setPrice(double price) {
    this.price = price;
  }

  @Override
  public String toString() {
    return "Articulo: \n" +
            "categoria: " + this.getCategory() + ".\n" +
            " Nombre " + this.getName() + ".\n" +
            " Precio " + this.getPrice() + '}' + " euros.\n";
  }
  
  
}



