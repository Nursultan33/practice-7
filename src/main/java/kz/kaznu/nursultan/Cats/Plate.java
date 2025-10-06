package kz.kaznu.nursultan.Cats;

public class Plate {
    private String colour;
    private int food;

    public int getFood() {
        return food;
    }

    public Plate(String colour, int food) {
        this.colour = colour;
        this.food = food;
    }

    public void decreaseFood(int amount) {
        food -= amount;
    }

    public void addFood(FoodPackage foodPackage) {
        if (foodPackage.isEmpty()) {
            System.out.println("Здесь ничего нет");
            return;
        }
        food += foodPackage.transfer();
    }

    @Override
    public String toString() {
        return colour + " plate " + food;
    }

}
