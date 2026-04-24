package br.com.rafaelduarteamaral.goldenraspberry.api;

import br.com.rafaelduarteamaral.goldenraspberry.application.service.AwardIntervalService;
import br.com.rafaelduarteamaral.goldenraspberry.domain.model.AwardIntervalResult;
import jakarta.ws.rs.GET;
import jakarta.ws.rs.Path;
import jakarta.ws.rs.Produces;
import jakarta.ws.rs.core.MediaType;

@Path("/producers/intervals")
@Produces(MediaType.APPLICATION_JSON)
public class AwardResource {

    private final AwardIntervalService awardIntervalService;

    public AwardResource(AwardIntervalService awardIntervalService) {
        this.awardIntervalService = awardIntervalService;
    }

    @GET
    public AwardIntervalResult getIntervals() {
        return awardIntervalService.getAwardIntervals();
    }
}
