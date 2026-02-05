package com.moncours;

import jakarta.persistence.EntityManagerFactory;
import jakarta.persistence.Persistence;

/**
 * Hello world!
 *
 */
public class App {
  public static void main(String[] args) {
  try(EntityManagerFactory emf = Persistence.createEntityManagerFactory("pu")){
    System.out.println(emf);
  } 
  }
}
