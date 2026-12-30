package soa.jaxrslabs.booktrainwebservicerest;

import jakarta.ws.rs.GET;
import jakarta.ws.rs.Path;
import jakarta.ws.rs.PathParam;
import jakarta.ws.rs.QueryParam;
import jakarta.ws.rs.Produces;

import jakarta.ws.rs.core.MediaType;
import jakarta.ws.rs.core.Response;

import java.util.ArrayList;
import java.util.List;

@Path("/trains")
@Produces(MediaType.APPLICATION_XML)
public class TrainResource {

    public TrainResource() {
    }

    // 1. Get all trains

    @GET
    public Response getTrains() {

        System.out.println("getTrains");

        return XmlResponses.ok(
                new XmlResponses.Trains(BookTrainBD.getTrains())
        );
    }

    // 2. Get a train by its identifier

    @GET
    @Path("numTrain-{id}")
    public Response getTrain(
            @PathParam("id") String numTrain) {

        System.out.println("getTrain");

        Train train = BookTrainBD.findTrain(numTrain);

        if (train == null) {
            return Response.noContent().build();
        }

        return XmlResponses.ok(train);
    }

    // 3. Search trains by criteria

    @GET
    @Path("/search")
    public Response searchTrainsByCriteria(

            @QueryParam("departure") String departure,
            @QueryParam("arrival") String arrival,
            @QueryParam("arrivalhour") Integer arrivalHour,
            @QueryParam("day") String day,
            @QueryParam("from") Integer from,
            @QueryParam("to") Integer to) {

        System.out.println("searchTrainsByCriteria");

        List<Train> results = new ArrayList<>();

        for (Train train : BookTrainBD.getTrains()) {

            if (departure != null
                    && !train.getVilleDepart()
                             .equalsIgnoreCase(departure)) {
                continue;
            }

            if (arrival != null
                    && !train.getVilleArrivee()
                             .equalsIgnoreCase(arrival)) {
                continue;
            }

            if (arrivalHour != null
                    && train.getHeureDepart() != arrivalHour) {
                continue;
            }

            if (day != null
                    && !day.equalsIgnoreCase(
                            train.getJourDepart())) {
                continue;
            }

            if (from != null
                    && train.getHeureDepart() < from) {
                continue;
            }

            if (to != null
                    && train.getHeureDepart() > to) {
                continue;
            }

            results.add(train);
        }

        return XmlResponses.ok(
                new XmlResponses.Trains(results)
        );
    }

    // 4. Reservation sub-resource locator

    @Path("/booktrains")
    public BookTrainResource getBookTrainResource() {

        return new BookTrainResource();
    }
}