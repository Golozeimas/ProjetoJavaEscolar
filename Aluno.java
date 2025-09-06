package Icev.Exercicios.SistemaEscolar;

import java.util.Scanner;

public class Aluno {
    private String name;
    private String registration;
    private double note;

    Scanner scanner = new Scanner(System.in);

    public Aluno(String name, String registration, double note) { // se trata de um construtor
        this.name = "";
        this.registration = "";
        this.note = 0;
    }

    public void setNote() {
        this.note = note;

    }

    public double getNote(double note) {
        return note;
    }


    public String getRegistration(String registration) { // terá só um por não mudar com o tempo
        return registration;
    }

    public void setName() {
        this.name = name;
    }

    public String getName(String name) {
        return name;
    }

    public void exibirInfo() {
        System.out.println(name);
        System.out.println(registration);
        System.out.println(note);
    }

}
