package soa.jaxrslabs.booktrainwebservicerest;

import jakarta.ws.rs.core.Response;
import jakarta.ws.rs.core.MediaType;

import jakarta.xml.bind.JAXBContext;
import jakarta.xml.bind.JAXBException;
import jakarta.xml.bind.Marshaller;

import jakarta.xml.bind.annotation.XmlRootElement;
import jakarta.xml.bind.annotation.XmlElement;
import jakarta.xml.bind.annotation.XmlAccessorType;
import jakarta.xml.bind.annotation.XmlAccessType;

import java.io.StringWriter;
import java.util.ArrayList;
import java.util.List;

public class XmlResponses {

    public static Response ok(Object object) {

        try {

            JAXBContext context =
                    JAXBContext.newInstance(object.getClass());

            Marshaller marshaller = context.createMarshaller();

            marshaller.setProperty(
                    Marshaller.JAXB_FORMATTED_OUTPUT, true);

            StringWriter writer = new StringWriter();

            marshaller.marshal(object, writer);

            return Response.ok(
                    writer.toString(),
                    MediaType.APPLICATION_XML
            ).build();

        } catch (JAXBException e) {

            throw new IllegalStateException(
                    "Unable to generate XML", e);
        }
    }

    @XmlRootElement(name = "trains")
    @XmlAccessorType(XmlAccessType.FIELD)
    public static class Trains {

        @XmlElement(name = "train")
        public List<Train> trains = new ArrayList<>();

        public Trains() {
        }

        public Trains(List<Train> trains) {
            this.trains = trains;
        }
    }

    @XmlRootElement(name = "booktrains")
    @XmlAccessorType(XmlAccessType.FIELD)
    public static class BookTrains {

        @XmlElement(name = "booktrain")
        public List<BookTrain> bookings = new ArrayList<>();

        public BookTrains() {
        }

        public BookTrains(List<BookTrain> bookings) {
            this.bookings = bookings;
        }
    }
}