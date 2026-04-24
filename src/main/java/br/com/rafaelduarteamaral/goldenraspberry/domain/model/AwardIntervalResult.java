package br.com.rafaelduarteamaral.goldenraspberry.domain.model;

import java.util.List;

public record AwardIntervalResult(
        List<AwardInterval> min,
        List<AwardInterval> max
) {
}
