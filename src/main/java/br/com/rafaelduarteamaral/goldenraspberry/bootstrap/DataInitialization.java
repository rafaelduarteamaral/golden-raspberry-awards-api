package br.com.rafaelduarteamaral.goldenraspberry.bootstrap;

import br.com.rafaelduarteamaral.goldenraspberry.application.service.MovieImportService;
import io.quarkus.runtime.StartupEvent;
import jakarta.enterprise.context.ApplicationScoped;
import jakarta.enterprise.event.Observes;

@ApplicationScoped
public class DataInitialization {

    private final MovieImportService movieImportService;

    public DataInitialization(MovieImportService movieImportService) {
        this.movieImportService = movieImportService;
    }

    void onStart(@Observes StartupEvent event) {
        movieImportService.importIfDatabaseIsEmpty();
    }
}
