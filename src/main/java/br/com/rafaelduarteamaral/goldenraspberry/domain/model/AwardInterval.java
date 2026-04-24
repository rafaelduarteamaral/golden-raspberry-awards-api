package br.com.rafaelduarteamaral.goldenraspberry.domain.model;

public record AwardInterval(
        String producer,
        int interval,
        int previousWin,
        int followingWin
) {
}
