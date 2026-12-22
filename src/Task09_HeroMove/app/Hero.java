package Task09_HeroMove.app;

import java.util.Objects;
import java.util.Arrays;

public class Hero {
    private String name;
    private int[] coordinates;

    public Hero(String name) {
        this.name = (name == null) ? "NULL" : name;
        this.coordinates = new int[] {0,0};
    }

    public String getName() {
        return name;
    }
    public int[] getCoordinates() {
        return coordinates.clone();
    }

    public void setName(String name) {
        this.name = (name == null) ? "NULL" : name;
    }
    public void setCoordinates(int[] coordinates) {
        if (coordinates == null || coordinates.length != 2) {
            throw new IllegalArgumentException("Некорректные координаты");
        }

        this.coordinates = coordinates.clone();
    }

    public void move(int xMove, int yMove) {
        coordinates[0] += xMove;
        coordinates[1] += yMove;
    }
    public void showInfo(){
        System.out.println("Имя героя: " + name + "\nКоординаты героя: X = " +
                coordinates[0] + ", Y = " + coordinates[1] );
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj) return true;

        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }

        Hero hero = (Hero) obj;

        return Objects.equals(name, hero.name)
                && Arrays.equals(coordinates, hero.coordinates);
    }

    @Override
    public int hashCode() {
        int result = Objects.hash(name);
        result = 31 * result + Arrays.hashCode(coordinates);
        return result;
    }

    @Override
    public String toString() {
        return "Hero{" +
                "name='" + name + '\'' +
                ", coordinates=[" + coordinates[0] + ", " + coordinates[1] + "]" +
                ", hashCode=" + hashCode() +
                '}';
    }
    //git b2
    // git b2

}
