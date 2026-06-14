package org.example.presentation;

import org.example.metier.IMetier;
import org.springframework.context.ApplicationContext;
import org.springframework.context.support.ClassPathXmlApplicationContext;

public class PresSpringXml {
    public static void main(String[] args) {
        System.out.println("=== Injection avec Spring version XML ===");

        ApplicationContext context = new ClassPathXmlApplicationContext("applicationContext.xml");

        IMetier metier = context.getBean(IMetier.class);

        System.out.println("Résultat : " + metier.calcul());
    }
}
