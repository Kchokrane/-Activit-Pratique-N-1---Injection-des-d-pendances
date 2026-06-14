package org.example.presentation;

import org.example.metier.IMetier;
import org.springframework.context.ApplicationContext;
import org.springframework.context.annotation.AnnotationConfigApplicationContext;
import org.springframework.context.annotation.ComponentScan;

@ComponentScan(basePackages = "org.example")
public class PresSpringAnnotation {
    public static void main(String[] args) {
        System.out.println("=== Injection avec Spring version Annotations ===");

        ApplicationContext context = new AnnotationConfigApplicationContext(PresSpringAnnotation.class);

        IMetier metier = context.getBean(IMetier.class);

        System.out.println("Résultat : " + metier.calcul());
    }
}
