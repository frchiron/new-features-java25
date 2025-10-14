package org.example.exercise3;

import java.util.ArrayList;
import java.util.List;
import java.util.stream.Gatherer;
import java.util.stream.Gatherers;

public class TemperatureAnalyzer {

    /**
     * Analyse les températures avec des fenêtres glissantes de 3 jours
     * Retourne la température moyenne de chaque fenêtre
     */
    public List<Double> averageByWindow(List<Double> temperatures, int windowSize) {
        // TODO: Utiliser Gatherers.windowSliding
        // TODO: Calculer la moyenne de chaque fenêtre
     /*   return temperatures.stream()
                .gather(TODO)
                .map(window ->  TODO: calculer la moyenne )
                .toList();*/
        return null;
    }

    /**
     * Détecte les séquences de températures croissantes
     * Retourne une liste de séquences (chaque séquence = liste de températures)
     */
    public List<List<Double>> findIncreasingSequences(List<Double> temperatures) {
        // TODO: Créer un gatherer personnalisé
        // Indice: utiliser Gatherer.ofSequential(), voir https://blog.sciam.fr/2025/04/03/gatherers-java24.html
        //

        List<List<Double>> sequences = new ArrayList<>();
        List<Double> currentSequence = new ArrayList<>();

        // TODO: Implémenter la logique de détection
        // Une nouvelle séquence commence quand la température diminue

        return sequences;
    }

}