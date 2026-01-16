public class POO_Actividad_1 {
public static void main(String[] args) {
    car c1 = new car();
    c1.brand = "Volkswagen";
    c1.model = "Beetle";
    c1.year = 1997;
    c1.color = "Navy Blue";
    c1.plates = "POO-18-26";

c1.mostrarInfo();
}
}

class car {
    String brand;
    String model;
    int year;
    String color;
    String plates;

    public void mostrarInfo() {
        System.out.println("\nTHE CAR IS AS FOLLOWS:");
        System.out.println("------------------------");
        System.out.println("Brand: " + brand);
        System.out.println("Model: " + model);
        System.out.println("Year: " + year);
        System.out.println("Color: " + color);
        System.out.println("Plates: " + plates);
        System.out.println("------------------------");
    }
    }


