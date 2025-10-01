package org.example;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;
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
        // Indice: utiliser Gatherer.ofSequential()

        List<List<Double>> sequences = new ArrayList<>();
        List<Double> currentSequence = new ArrayList<>();

        // TODO: Implémenter la logique de détection
        // Une nouvelle séquence commence quand la température diminue

        return sequences;
    }

    /**
     * Groupe les températures par tranches de 5°C
     * Ex: 0-5°C, 5-10°C, 10-15°C, etc.
     * Retourne une map: clé = tranche (ex: "5-10"), valeur = liste des températures
     */
    public Map<String, List<Double>> groupByRange(List<Double> temperatures) {
        // TODO: Utiliser les streams et groupingBy
        // TODO: Créer les clés sous forme "min-max"
       // return temperatures.stream()
        //         .collect(/* TODO */);
        return null;
    }

    /**
     * Trouve les pics de température (température > aux 2 voisines)
     * Utilise windowSliding(3)
     */
    public List<Double> findPeaks(List<Double> temperatures) {
        // TODO: Utiliser windowSliding(3)
        // TODO: Vérifier si l'élément du milieu est un pic
       /* return temperatures.stream()
                .gather(Gatherers.windowSliding(3))
                .filter(window ->  TODO: vérifier si c'est un pic )
                .map(window ->  TODO: extraire la température du milieu )
                .toList();*/
        return null;
    }

    /**
     * Calcule les variations de température entre jours consécutifs
     * Utilise mapMulti ou un gatherer personnalisé
     */
    public List<Double> calculateVariations(List<Double> temperatures) {
        // TODO: Pour chaque paire de jours consécutifs, calculer la différence
        // Indice: windowSliding(2)
        return null; // TODO
    }

    // Tests
    public static void main(String[] args) {
        TemperatureAnalyzer analyzer = new TemperatureAnalyzer();

        List<Double> temps = List.of(
                15.0, 16.5, 18.0, 17.0, 16.0, 19.0, 22.0,
                24.0, 23.0, 21.0, 20.0, 22.0, 25.0, 27.0
        );

        // TODO: Tester chaque méthode
        System.out.println("Moyennes par fenêtre de 3: " +
                analyzer.averageByWindow(temps, 3));

        System.out.println("Séquences croissantes: " +
                analyzer.findIncreasingSequences(temps));

        System.out.println("Groupement par tranches: " +
                analyzer.groupByRange(temps));

        System.out.println("Pics de température: " +
                analyzer.findPeaks(temps));

        System.out.println("Variations: " +
                analyzer.calculateVariations(temps));
    }
}