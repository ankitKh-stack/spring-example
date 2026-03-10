package self.example.com.autowire.Constructor;

public class car {

    Specifications specifications;
    sponsors sponsors;

    public car(Specifications specifications, sponsors sponsors) {
        this.specifications = specifications;
        this.sponsors = sponsors;
    }

    public void displayDetails()
    {
        System.out.println("Details: " + specifications.toString());
        System.out.println("Sponsors: " + sponsors.toString());
    }
}
