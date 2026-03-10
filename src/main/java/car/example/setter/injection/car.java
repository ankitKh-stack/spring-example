package car.example.setter.injection;

public class car {

    Specifications specifications;

    public void setSpecifications(Specifications specifications) {
        this.specifications = specifications;
    }

    public void showDetails()
    {
        System.out.println("Details: " + specifications.toString());
    }
}
