package br.com.rafaelduarteamaral.goldenraspberry.infrastructure.csv;

import java.util.Set;

public record CsvMovieRecord(
        int year,
        String title,
        String studios,
        Set<String> producers,
        boolean winner
) {
}
