package org.example;

public class Main {
    public static void main(String[] args) {

        Usuario usuario1 = Usuario.builder()
                .id(1L)
                .nombre("Ignacio")
                .email("ignaciobevilacqua2003@gmail.com")
                .build();

        Usuario usuario2 = Usuario.builder()
                .id(2L)
                .nombre("Emilia")
                .email("Emiliatorres@mail.com")
                .build();

        System.out.println("Usuario 1: " + usuario1);
        System.out.println("Usuario 2: " + usuario2);
    }
}
