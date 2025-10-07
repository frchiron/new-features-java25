package org.example;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;
import java.util.stream.Gatherer;
import java.util.stream.Gatherers;
import java.util.stream.Stream;

public class TemperatureAnalyzer {

    /**
     * Analyse les températures avec des fenêtres glissantes de 3 jours
     * Retourne la température moyenne de chaque fenêtre
     */
    public List<Double> averageByWindow(List<Double> temperatures, int windowSize) {
        // TODO: Utiliser Gatherers.windowSliding
        // TODO: Calculer la moyenne de chaque fenêtre
        return temperatures.stream()
                .gather(Gatherers.windowSliding(windowSize))
                .map(window -> window.stream().mapToDouble(a -> a).average().orElse(0))
                .toList();
    }

    /**
     * Détecte les séquences de températures croissantes
     * Retourne une liste de séquences (chaque séquence = liste de températures)
     */
    public List<List<Double>> findIncreasingSequences(List<Double> temperatures) {
        // TODO: Créer un gatherer personnalisé

        // TODO a regarder : https://blog.sciam.fr/2025/04/03/gatherers-java24.html
        class State {
            List<Double> increasingTemperatures;
            Double lastTemperature;

            State() {
                increasingTemperatures = new ArrayList<>();
                lastTemperature = Double.MIN_VALUE;
            }
        }

        /*
        <T> – the type of input elements to the gatherer operation
        <A> – the potentially mutable state type of the gatherer operation (often hidden as an implementation detail)
        <R> – the type of output elements from the gatherer operation
         */
        Gatherer<Double, State, List<Double>> gatherForIncreasingSequences = Gatherer.ofSequential(
                // initialize
                State::new,

                // Integrator
                (state, element, downstream) -> {
                    if (element >= state.lastTemperature) {
                        state.increasingTemperatures.add(element);
                        state.lastTemperature = element;
                    } else {
                        downstream.push(List.copyOf(state.increasingTemperatures));
                        state.lastTemperature = element;
                        List<Double> newTemperatures = new ArrayList<>();
                        newTemperatures.add(element);
                        state.increasingTemperatures = newTemperatures;
                    }
                    return true;
                },
                // Finisher
                (state, downstream) -> {
                    if (!state.increasingTemperatures.isEmpty()) {
                        downstream.push(List.copyOf(state.increasingTemperatures));
                    }
                }
        );

        return temperatures.stream()
                .gather(gatherForIncreasingSequences)
                .toList();
    }
}