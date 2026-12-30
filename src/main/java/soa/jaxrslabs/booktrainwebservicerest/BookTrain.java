package soa.jaxrslabs.booktrainwebservicerest;

import jakarta.xml.bind.annotation.XmlRootElement;
import jakarta.xml.bind.annotation.XmlAccessType;
import jakarta.xml.bind.annotation.XmlAccessorType;

@XmlRootElement(name = "booktrain")
@XmlAccessorType(XmlAccessType.FIELD)
public class BookTrain {

    private String bookNumber;
    private Train currentTrain;
    private int numberPlaces;
    private String customer;

    public BookTrain() {
    }

    public BookTrain(String bookNumber, Train currentTrain,
                     int numberPlaces, String customer) {

        this.bookNumber = bookNumber;
        this.currentTrain = currentTrain;
        this.numberPlaces = numberPlaces;
        this.customer = customer;
    }

    public String getBookNumber() {
        return bookNumber;
    }

    public void setBookNumber(String bookNumber) {
        this.bookNumber = bookNumber;
    }

    public Train getCurrentTrain() {
        return currentTrain;
    }

    public void setCurrentTrain(Train currentTrain) {
        this.currentTrain = currentTrain;
    }

    public int getNumberPlaces() {
        return numberPlaces;
    }

    public void setNumberPlaces(int numberPlaces) {
        this.numberPlaces = numberPlaces;
    }

    public String getCustomer() {
        return customer;
    }

    public void setCustomer(String customer) {
        this.customer = customer;
    }
}