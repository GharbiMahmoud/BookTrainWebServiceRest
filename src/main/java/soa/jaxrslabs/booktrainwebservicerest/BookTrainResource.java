package soa.jaxrslabs.booktrainwebservicerest;

import jakarta.ws.rs.GET;
import jakarta.ws.rs.POST;
import jakarta.ws.rs.PUT;
import jakarta.ws.rs.DELETE;

import jakarta.ws.rs.Path;
import jakarta.ws.rs.PathParam;
import jakarta.ws.rs.QueryParam;
import jakarta.ws.rs.FormParam;
import jakarta.ws.rs.DefaultValue;

import jakarta.ws.rs.Consumes;
import jakarta.ws.rs.Produces;

import jakarta.ws.rs.core.MediaType;
import jakarta.ws.rs.core.Response;

import java.util.ArrayList;
import java.util.List;
import java.util.UUID;

@Produces(MediaType.APPLICATION_XML)
public class BookTrainResource {

    // CREATE: Create a reservation

    @POST
    @Consumes(MediaType.APPLICATION_FORM_URLENCODED)
    @Produces(MediaType.TEXT_PLAIN)
    public Response createBookTrain(

            @FormParam("numTrain") String numTrain,
            @FormParam("numberPlaces") Integer numberPlaces,
            @DefaultValue("anonymous")
            @FormParam("customer") String customer) {

        Train currentTrain = BookTrainBD.findTrain(numTrain);

        if (currentTrain == null) {
            return Response.noContent().build();
        }

        if (numberPlaces == null || numberPlaces <= 0) {

            return Response.status(Response.Status.BAD_REQUEST)
                    .entity("Invalid number of places")
                    .build();
        }

        String bookNumber = UUID.randomUUID().toString();

        BookTrain newBook = new BookTrain();

        newBook.setBookNumber(bookNumber);
        newBook.setCurrentTrain(currentTrain);
        newBook.setNumberPlaces(numberPlaces);
        newBook.setCustomer(customer);

        BookTrainBD.getBookTrains().add(newBook);

        return Response.ok(bookNumber).build();
    }

    // READ: Get all reservations

    @GET
    public Response getBookTrains(
            @QueryParam("customer") String customer) {

        System.out.println("getBookTrains");

        List<BookTrain> results = new ArrayList<>();

        for (BookTrain book : BookTrainBD.getBookTrains()) {

            if (customer == null
                    || customer.equalsIgnoreCase(
                            book.getCustomer())) {

                results.add(book);
            }
        }

        return XmlResponses.ok(
                new XmlResponses.BookTrains(results)
        );
    }

    // READ: Get one reservation by identifier

    @GET
    @Path("{id}")
    public Response getBookTrain(
            @PathParam("id") String bookNumber) {

        BookTrain book =
                BookTrainBD.findBookTrain(bookNumber);

        if (book == null) {
            return Response.noContent().build();
        }

        return XmlResponses.ok(book);
    }

    // UPDATE: Modify a reservation

    @PUT
    @Path("{id}")
    @Consumes(MediaType.APPLICATION_FORM_URLENCODED)
    public Response updateBookTrain(

            @PathParam("id") String bookNumber,
            @FormParam("numTrain") String numTrain,
            @FormParam("numberPlaces") Integer numberPlaces,
            @FormParam("customer") String customer) {

        BookTrain book =
                BookTrainBD.findBookTrain(bookNumber);

        if (book == null) {
            return Response.noContent().build();
        }

        Train train = BookTrainBD.findTrain(numTrain);

        if (train == null) {
            return Response.noContent().build();
        }

        if (numberPlaces == null || numberPlaces <= 0) {

            return Response.status(Response.Status.BAD_REQUEST)
                    .build();
        }

        book.setCurrentTrain(train);
        book.setNumberPlaces(numberPlaces);

        if (customer != null) {
            book.setCustomer(customer);
        }

        return XmlResponses.ok(book);
    }

    // DELETE: Delete a reservation

    @DELETE
    @Path("{id}")
    public Response removeBookTrain(
            @PathParam("id") String bookNumber) {

        BookTrain book =
                BookTrainBD.findBookTrain(bookNumber);

        if (book == null) {
            return Response.noContent().build();
        }

        BookTrainBD.getBookTrains().remove(book);

        return Response.status(Response.Status.ACCEPTED)
                .build();
    }
}