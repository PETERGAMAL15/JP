package dev.lpa;

public class Referees extends Person {

    public Referees(String name, int age) {
        super(name, age);
    }

    @Override
    public String toString() {
        return "Referees{" +
                "name='" + name + '\'' +
                ", age=" + age +
                "} " ;
    }
}
