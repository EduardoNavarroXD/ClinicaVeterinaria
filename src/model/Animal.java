package model;

public class Animal {
    private int id;
    private String nome;
    private String especie;
    private int idade;
    private Tutor tutor;

    public Animal(int id, String nome, String especie, int idade, Tutor tutor) {
        this.id = id;
        this.nome = nome;
        this.especie = especie;
        this.idade = idade;
        this.tutor = tutor;
    }
//getters and setters
    public int getId() { return id; }
    public String getNome() { return nome; }
    public Tutor getTutor() { return tutor; }
    public String getEspecie() {return especie;}
    public int getIdade() {return idade;}

    public void setNome(String nome) { this.nome = nome; }
    public void setEspecie(String especie) { this.especie = especie; }
    public void setIdade(int idade) { this.idade = idade; }
    public void setTutor(Tutor tutor) {this.tutor =  tutor;}
}