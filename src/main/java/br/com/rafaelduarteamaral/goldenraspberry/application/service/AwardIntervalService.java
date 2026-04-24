package br.com.rafaelduarteamaral.goldenraspberry.application.service;

import br.com.rafaelduarteamaral.goldenraspberry.application.port.out.ProducerRepository;
import br.com.rafaelduarteamaral.goldenraspberry.domain.model.AwardInterval;
import br.com.rafaelduarteamaral.goldenraspberry.domain.model.AwardIntervalResult;
import jakarta.enterprise.context.ApplicationScoped;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;

@ApplicationScoped
public class AwardIntervalService {

    private final ProducerRepository producerRepository;

    public AwardIntervalService(ProducerRepository producerRepository) {
        this.producerRepository = producerRepository;
    }

    public AwardIntervalResult getAwardIntervals() {
        List<AwardInterval> intervals = producerRepository.findProducersWithWinningYears().stream()
                .map(this::buildIntervals)
                .flatMap(List::stream)
                .sorted(Comparator.comparingInt(AwardInterval::interval).thenComparing(AwardInterval::producer))
                .toList();

        if (intervals.isEmpty()) {
            return new AwardIntervalResult(List.of(), List.of());
        }

        int minValue = intervals.getFirst().interval();
        int maxValue = intervals.getLast().interval();

        List<AwardInterval> min = intervals.stream()
                .filter(interval -> interval.interval() == minValue)
                .toList();

        List<AwardInterval> max = intervals.stream()
                .filter(interval -> interval.interval() == maxValue)
                .toList();

        return new AwardIntervalResult(min, max);
    }

    private List<AwardInterval> buildIntervals(ProducerRepository.ProducerWinsProjection projection) {
        List<Integer> years = projection.winningYears().stream().sorted().toList();
        List<AwardInterval> intervals = new ArrayList<>();

        for (int index = 1; index < years.size(); index++) {
            int previousWin = years.get(index - 1);
            int followingWin = years.get(index);
            intervals.add(new AwardInterval(
                    projection.producer(),
                    followingWin - previousWin,
                    previousWin,
                    followingWin
            ));
        }

        return intervals;
    }
}
