package org.example;

import org.assertj.core.api.ListAssert;
import org.junit.jupiter.api.Test;

import java.util.List;
import java.util.stream.Gatherers;

import static org.assertj.core.api.ListAssert.assertThatList;
import static org.junit.jupiter.api.Assertions.assertEquals;

public class TemperatureAnalyzerTest {


    @Test
    void average_by_window_returns_averages(){
        TemperatureAnalyzer analyzer = new TemperatureAnalyzer();

        List<Double> temps = List.of(
                15.0, 16.5, 18.0, 17.0, 16.0, 19.0, 22.0,
                24.0, 23.0, 21.0, 20.0, 22.0, 25.0, 27.0
        );

        List<Double> averages = analyzer.averageByWindow(temps, 3);

        assertEquals(List.of(16.5, 17.166666666666668, 17.0, 17.333333333333332,
                19.0, 21.666666666666668, 23.0, 22.666666666666668,
                21.333333333333332, 21.0, 22.333333333333332, 24.666666666666668),
                averages);
    }



    @Test
    void findIncreasingSequences_returns_increasing_sequences(){
        TemperatureAnalyzer analyzer = new TemperatureAnalyzer();

        List<Double> temps = List.of(
                15.0, 16.5, 18.0, 17.0, 16.0, 19.0, 22.0,
                24.0, 23.0, 21.0, 20.0, 22.0, 25.0, 27.0
        );

        List<List<Double>> increasingSequences = analyzer.findIncreasingSequences(temps);

        assertThatList(increasingSequences).hasSize(6);
        assertEquals(List.of(15.0,16.5,18.0), increasingSequences.get(0));
        assertEquals(List.of(17.0), increasingSequences.get(1));
        assertEquals(List.of(16.0,19.0,22.0,24.0), increasingSequences.get(2));
        assertEquals(List.of(23.0), increasingSequences.get(3));
        assertEquals(List.of(21.0), increasingSequences.get(4));
        assertEquals(List.of(20.0,22.0,25.0,27.0), increasingSequences.get(5));
    }
}
