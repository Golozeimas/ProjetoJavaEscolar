package Icev.Exercicios.SistemaEscolar;

import java.util.Scanner;
import java.util.ArrayList;

public class Turma {
    String nomeTurma;
    ArrayList<Aluno> al = new ArrayList<>();
    Scanner sc = new Scanner(System.in);


    public void adicionarAluno(Aluno alunos) {

        System.out.println("Turma do aluno:");
        this.nomeTurma = sc.nextLine();

        System.out.println("Coloque o nome do aluno:");
        String name = sc.nextLine();

        System.out.println("matricula do aluno:");
        String registration = sc.nextLine();

        System.out.println("Nota do aluno:");
        double note = sc.nextDouble();

        Aluno a = new Aluno(name, registration, note);

        al.add(a);


        System.out.println("Aluno adicionado com sucesso!");
    }

    public void listarAlunos() {
        for (Aluno b : al) {
            System.out.println(b);
        }
    }

    public void buscarAlunoPorMatricula(String registration) {

    }

    public void calcularMediaTurma() {

    }

    public final static void limparConsole() {
        try {
            final String os = System.getProperty("os.name"); // metódo que pega um nome do sistema operacional, não pode ser mudado (final)

            if (os.contains("Windows")) {
                Runtime.getRuntime().exec("cls"); // isso seria para o Windows
            } else {
                Runtime.getRuntime().exec("clear"); // isso seria para o Linux
            }

        } catch (final Exception e) {

        }
    }

}
