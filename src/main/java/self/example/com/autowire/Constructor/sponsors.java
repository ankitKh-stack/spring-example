package self.example.com.autowire.Constructor;

public class sponsors {
    private String sponsorName;
    private int SponsorID;

    public String getSponsorName() {
        return sponsorName;
    }

    public void setSponsorName(String sponsorName) {
        this.sponsorName = sponsorName;
    }

    public int getSponsorID() {
        return SponsorID;
    }

    public void setSponsorID(int sponsorID) {
        SponsorID = sponsorID;
    }

    @Override
    public String toString() {
        return "sponsors{" +
                "sponsorName='" + sponsorName + '\'' +
                ", SponsorID=" + SponsorID +
                '}';
    }
}
