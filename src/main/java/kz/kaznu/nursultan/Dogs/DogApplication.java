package kz.kaznu.nursultan.Dogs;

public class DogApplication {
    public static void main(String[] args) {
        Ball ball1 = new Ball("Red");
        Ball ball2 = new Ball("Green");
        Dog dog1 = new Dog("Belka");
        Dog dog2 = new Dog("Strelka");

        dog1.play(ball1);
        dog1.play(ball1);
        dog1.play(ball2);
        dog2.play(ball2);
        dog2.play(ball1);
    }
}
