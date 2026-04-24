package br.com.rafaelduarteamaral.goldenraspberry.infrastructure.persistence.repository;

import br.com.rafaelduarteamaral.goldenraspberry.application.port.out.MovieRepository;
import br.com.rafaelduarteamaral.goldenraspberry.infrastructure.persistence.entity.MovieEntity;
import io.quarkus.hibernate.orm.panache.PanacheRepository;
import jakarta.enterprise.context.ApplicationScoped;

@ApplicationScoped
public class PanacheMovieRepository implements MovieRepository, PanacheRepository<MovieEntity> {

    @Override
    public long countAll() {
        return count();
    }

    @Override
    public void persist(MovieEntity movie) {
        PanacheRepository.super.persist(movie);
    }
}
