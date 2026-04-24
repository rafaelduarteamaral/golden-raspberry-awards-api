package br.com.rafaelduarteamaral.goldenraspberry.infrastructure.persistence.repository;

import br.com.rafaelduarteamaral.goldenraspberry.application.port.out.ProducerRepository;
import br.com.rafaelduarteamaral.goldenraspberry.infrastructure.persistence.entity.MovieEntity;
import br.com.rafaelduarteamaral.goldenraspberry.infrastructure.persistence.entity.ProducerEntity;
import io.quarkus.hibernate.orm.panache.PanacheRepository;
import jakarta.enterprise.context.ApplicationScoped;

import java.util.List;
import java.util.Optional;

@ApplicationScoped
public class PanacheProducerRepository implements ProducerRepository, PanacheRepository<ProducerEntity> {

    @Override
    public Optional<Long> findIdByName(String name) {
        return find("name", name)
                .firstResultOptional()
                .map(ProducerEntity::getId);
    }

    @Override
    public Long persist(String name) {
        ProducerEntity entity = new ProducerEntity();
        entity.setName(name);
        PanacheRepository.super.persist(entity);
        return entity.getId();
    }

    @Override
    public List<ProducerWinsProjection> findProducersWithWinningYears() {
        List<ProducerEntity> producers = list("select distinct p from ProducerEntity p join fetch p.movies m where m.winner = true");

        return producers.stream()
                .map(producer -> new ProducerWinsProjection(
                        producer.getName(),
                        producer.findWinningYears()
                ))
                .filter(projection -> projection.winningYears().size() > 1)
                .toList();
    }
}
