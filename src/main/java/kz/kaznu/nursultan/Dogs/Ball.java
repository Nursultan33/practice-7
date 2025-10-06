package kz.kaznu.nursultan.Dogs;

public class Ball {
    private String colour;
    private Dog owner;

    public Dog getOwner() {
        return owner;
    }

    public void setOwner(Dog owner) {
        this.owner = owner;
    }

    public Ball(String colour) {
        this.colour = colour;
    }

    @Override
    public String toString() {
        return "Ball: " + colour;
    }

}
