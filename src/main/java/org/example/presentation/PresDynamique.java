package org.example.presentation;

import org.example.dao.IDao;
import org.example.metier.IMetier;

import java.io.InputStream;
import java.lang.reflect.Method;
import java.util.Scanner;

public class PresDynamique {
    public static void main(String[] args) throws Exception {
        System.out.println("=== Injection par instanciation dynamique ===");

        InputStream is = PresDynamique.class.getClassLoader().getResourceAsStream("config.txt");
        if (is == null) {
            throw new RuntimeException("Fichier config.txt introuvable dans les ressources");
        }
        Scanner scanner = new Scanner(is);

        String daoClassName = scanner.nextLine();
        Class<?> cDao = Class.forName(daoClassName);
        IDao dao = (IDao) cDao.getDeclaredConstructor().newInstance();

        String metierClassName = scanner.nextLine();
        Class<?> cMetier = Class.forName(metierClassName);
        IMetier metier = (IMetier) cMetier.getDeclaredConstructor().newInstance();

        Method setDao = cMetier.getMethod("setDao", IDao.class);
        setDao.invoke(metier, dao);

        scanner.close();

        System.out.println("Résultat : " + metier.calcul());
    }
}
