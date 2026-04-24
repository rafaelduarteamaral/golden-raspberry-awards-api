package br.com.rafaelduarteamaral.goldenraspberry.application.port.out;

import br.com.rafaelduarteamaral.goldenraspberry.infrastructure.persistence.entity.MovieEntity;

public interface MovieRepository {

    long countAll();

    void persist(MovieEntity movie);
}
