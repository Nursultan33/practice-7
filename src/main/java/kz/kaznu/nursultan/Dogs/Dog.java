package kz.kaznu.nursultan.Dogs;

public class Dog {
    private String name;
    private Ball ballInTeeth;

    public Dog(String name) {
        this.name = name;
    }

    public void play(Ball ball) {
        if (ball.getOwner() != null && ball.getOwner() != this) {
            System.out.println("С ним играет какая-то злая собака");
            return;
        }
        if (this.ballInTeeth == null) {
            System.out.println(name + " схватила в зубы " + ball);
            ball.setOwner(this);
            this.ballInTeeth = ball;
            return;
        }
        if (this.ballInTeeth == ball) {
            System.out.println("\"Я уже держу этот мяч в зубах\"");
            return;
        }
            System.out.println(name + " выкинула из зубов " + ballInTeeth);
            this.ballInTeeth.setOwner(null);
            this.ballInTeeth = ball;
            System.out.println(name + " схватила вместо него " + this.ballInTeeth);
            this.ballInTeeth.setOwner(this);

    }

}
