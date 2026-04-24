package br.com.rafaelduarteamaral.goldenraspberry.application.port.out;

import java.util.List;
import java.util.Optional;

public interface ProducerRepository {

    Optional<Long> findIdByName(String name);

    Long persist(String name);

    List<ProducerWinsProjection> findProducersWithWinningYears();

    record ProducerWinsProjection(String producer, List<Integer> winningYears) {
    }
}
