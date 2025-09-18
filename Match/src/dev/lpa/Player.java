package dev.lpa;

enum Position {
    GOALKEEPER, DEFENDER, MIDFIELDER, STRIKER
}
public class Player extends Person{

    private Position position ;


    public Player(String name, int age, Position position) {
        super(name, age);
        this.position = position;
    }

    @Override
    public String toString() {
        return "Player{" +
                "position=" + position +
                ", name='" + name + '\'' +
                ", age=" + age +
                "} " ;
    }
}
