package soa.jaxrslabs.booktrainwebservicerest;

import java.util.ArrayList;
import java.util.List;

public class BookTrainBD {

    private static final List<Train> trains =
            new ArrayList<>();

    private static final List<BookTrain> bookTrains =
            new ArrayList<>();

    static {

        trains.add(new Train(
                "TR123", "Poitiers", "Paris", 1250, "Monday"));

        trains.add(new Train(
                "TR127", "Poitiers", "Paris", 1420, "Monday"));

        trains.add(new Train(
                "TR129", "Poitiers", "Paris", 1710, "Tuesday"));
    }

    public static List<Train> getTrains() {
        return trains;
    }

    public static List<BookTrain> getBookTrains() {
        return bookTrains;
    }

    public static Train findTrain(String numTrain) {

        for (Train train : trains) {

            if (train.getNumTrain().equals(numTrain)) {
                return train;
            }
        }

        return null;
    }

    public static BookTrain findBookTrain(String bookNumber) {

        for (BookTrain book : bookTrains) {

            if (book.getBookNumber().equals(bookNumber)) {
                return book;
            }
        }

        return null;
    }
}