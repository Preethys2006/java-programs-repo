package classandobject;

class mobile {

    private String brand;
    private String model;

    static int wheel = 4;

    public void setbrand(String brand) {
        this.brand = brand;
    }

    public String getbrand() {
        return brand;
    }

    public void setmodel(String model) {
        this.model = model;
    }

    public String getmodel() {
        return model;
    }

}

public class withstatic {

    public static void main(String[] args) {

        mobile m = new mobile();

        m.setbrand("BMW");
        m.setmodel("5TH GEN");

        System.out.println("Brand:" + m.getbrand());
        System.out.println("Model:" + m.getmodel());
        System.out.println("Wheel:" + mobile.wheel);

    }
}