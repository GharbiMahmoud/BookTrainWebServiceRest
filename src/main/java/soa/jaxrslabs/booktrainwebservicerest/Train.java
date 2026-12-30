package soa.jaxrslabs.booktrainwebservicerest;

import jakarta.xml.bind.annotation.XmlRootElement;
import jakarta.xml.bind.annotation.XmlAccessType;
import jakarta.xml.bind.annotation.XmlAccessorType;

@XmlRootElement(name = "train")
@XmlAccessorType(XmlAccessType.FIELD)
public class Train {

    private String numTrain;
    private String villeDepart;
    private String villeArrivee;
    private int heureDepart;
    private String jourDepart;

    public Train() {
    }

    public Train(String numTrain, String villeDepart,
                 String villeArrivee, int heureDepart) {

        this.numTrain = numTrain;
        this.villeDepart = villeDepart;
        this.villeArrivee = villeArrivee;
        this.heureDepart = heureDepart;
    }

    public Train(String numTrain, String villeDepart,
                 String villeArrivee, int heureDepart,
                 String jourDepart) {

        this(numTrain, villeDepart, villeArrivee, heureDepart);
        this.jourDepart = jourDepart;
    }

    public String getNumTrain() {
        return numTrain;
    }

    public void setNumTrain(String numTrain) {
        this.numTrain = numTrain;
    }

    public String getVilleDepart() {
        return villeDepart;
    }

    public void setVilleDepart(String villeDepart) {
        this.villeDepart = villeDepart;
    }

    public String getVilleArrivee() {
        return villeArrivee;
    }

    public void setVilleArrivee(String villeArrivee) {
        this.villeArrivee = villeArrivee;
    }

    public int getHeureDepart() {
        return heureDepart;
    }

    public void setHeureDepart(int heureDepart) {
        this.heureDepart = heureDepart;
    }

    public String getJourDepart() {
        return jourDepart;
    }

    public void setJourDepart(String jourDepart) {
        this.jourDepart = jourDepart;
    }
}