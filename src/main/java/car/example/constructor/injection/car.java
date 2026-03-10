package car.example.constructor.injection;

public class car {

    Specifications specifications;

    public car(Specifications specifications) {
        this.specifications = specifications;
    }

    public void displayDetails()
    {
        System.out.println("Details: " + specifications.toString());
    }
}
