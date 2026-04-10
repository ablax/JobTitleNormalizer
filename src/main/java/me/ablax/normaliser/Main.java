package me.ablax.normaliser;

import me.ablax.normaliser.service.Normaliser;

public class Main {
    public static void main(String[] args) {
        Normaliser normaliser = new Normaliser();
        String jobTitle = "Java developer";
        String normalisedTitle = normaliser.normalise(jobTitle);
        System.out.println("Original job title: " + jobTitle);
        System.out.println("Normalised job title: " + normalisedTitle);
    }
}