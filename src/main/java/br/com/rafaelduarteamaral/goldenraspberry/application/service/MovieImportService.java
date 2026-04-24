package br.com.rafaelduarteamaral.goldenraspberry.application.service;

import br.com.rafaelduarteamaral.goldenraspberry.application.port.out.MovieRepository;
import br.com.rafaelduarteamaral.goldenraspberry.application.port.out.ProducerRepository;
import br.com.rafaelduarteamaral.goldenraspberry.infrastructure.csv.CsvMovieRecord;
import br.com.rafaelduarteamaral.goldenraspberry.infrastructure.csv.CsvMovieReader;
import br.com.rafaelduarteamaral.goldenraspberry.infrastructure.persistence.entity.MovieEntity;
import br.com.rafaelduarteamaral.goldenraspberry.infrastructure.persistence.entity.ProducerEntity;
import jakarta.enterprise.context.ApplicationScoped;
import jakarta.transaction.Transactional;

import java.util.HashSet;
import java.util.Set;

@ApplicationScoped
public class MovieImportService {

    private final CsvMovieReader csvMovieReader;
    private final MovieRepository movieRepository;
    private final ProducerRepository producerRepository;

    public MovieImportService(
            CsvMovieReader csvMovieReader,
            MovieRepository movieRepository,
            ProducerRepository producerRepository
    ) {
        this.csvMovieReader = csvMovieReader;
        this.movieRepository = movieRepository;
        this.producerRepository = producerRepository;
    }

    @Transactional
    public void importIfDatabaseIsEmpty() {
        if (movieRepository.countAll() > 0) {
            return;
        }

        for (CsvMovieRecord record : csvMovieReader.readAll()) {
            movieRepository.persist(toEntity(record));
        }
    }

    private MovieEntity toEntity(CsvMovieRecord record) {
        MovieEntity movie = new MovieEntity();
        movie.setReleaseYear(record.year());
        movie.setTitle(record.title());
        movie.setStudios(record.studios());
        movie.setWinner(record.winner());
        movie.setProducers(resolveProducers(record.producers()));
        return movie;
    }

    private Set<ProducerEntity> resolveProducers(Set<String> names) {
        Set<ProducerEntity> producers = new HashSet<>();
        for (String name : names) {
            Long producerId = producerRepository.findIdByName(name)
                    .orElseGet(() -> producerRepository.persist(name));
            producers.add(ProducerEntity.reference(producerId, name));
        }
        return producers;
    }
}
