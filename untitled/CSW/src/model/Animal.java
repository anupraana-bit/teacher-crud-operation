package model;

// S — Single Responsibility: only holds animal data, nothing else
public class Animal {
    private final String name;
    private final String sound;

    public Animal(String name, String sound) {
        this.name  = name;
        this.sound = sound;
    }

    public String getName()  { return name;  }
    public String getSound() { return sound; }
}

