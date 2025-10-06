package kz.kaznu.nursultan;

import java.util.Objects;

public class Box {
    private String colour;
    private int size;

    public Box(String colour, int size) {
        this.colour = colour;
        this.size = size;
    }

    @Override
    public String toString() {
        return "Box:" + colour + " " + size;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        Box box = (Box) o;
        return size == box.size && Objects.equals(colour, box.colour);
    }

    @Override
    public int hashCode() {
        return colour.hashCode() + size * 21;
    }

}
