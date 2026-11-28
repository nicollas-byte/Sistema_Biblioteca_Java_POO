package br.com.biblioteca;

import br.com.biblioteca.service.BibliotecaService;
import br.com.biblioteca.ui.Menu;

public class Main {

    public static void main(String[] args) {


        BibliotecaService bibliotecaService = new BibliotecaService();


        Menu menu = new Menu(bibliotecaService);


        menu.iniciar();
    }
}