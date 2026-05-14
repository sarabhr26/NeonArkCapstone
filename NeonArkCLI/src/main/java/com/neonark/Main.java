package com.neonark;

import com.neonark.menu.MainMenu;

/*
 * Entry point for Neon Ark CLI.
 */
public class Main {

    public static void main(String[] args) {

        MainMenu menu = new MainMenu();

        menu.start();
    }
}