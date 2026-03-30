package model;

import java.time.LocalDateTime;

public class Atendimento {
    private int id;
    private Animal animal;
    private LocalDateTime data;

    public Atendimento(int id, Animal animal, LocalDateTime data) {
        this.id = id;
        this.animal = animal;
        this.data = data;
    }

    public int getId() { return id; }
    public Animal getAnimal() { return animal; }
    public LocalDateTime getData() { return data; }
}