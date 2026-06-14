package org.example.presentation;

import org.example.dao.DaoImpl;
import org.example.metier.MetierImpl;

public class PresStatique {
    public static void main(String[] args) {
        System.out.println("=== Injection par instanciation statique ===");

        DaoImpl dao = new DaoImpl();

        MetierImpl metier = new MetierImpl();
        metier.setDao(dao);

        System.out.println("Résultat : " + metier.calcul());
    }
}
