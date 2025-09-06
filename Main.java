package Icev.Exercicios.SistemaEscolar;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);
        Aluno aluno = new Aluno("", "", 0);
        Turma turma = new Turma();
        int sc;
        do {
            System.out.println("========= Sistema Escolar =========");
            System.out.println("| 1 - Adicionar aluno             |");
            System.out.println("| 2 - Listar aluno                |");
            System.out.println("| 3 - Buscar aluno por matricula  |");
            System.out.println("| 4 - Remover aluno               |");
            System.out.println("| 5 - Calcular média do aluno     |");
            System.out.println("| 6 - Sair                        |");

            sc = scanner.nextInt();

            switch (sc) {
                case 1:
                    turma.limparConsole();
                    turma.adicionarAluno(aluno);
                case 2:
                    turma.limparConsole();
                    turma.listarAlunos();
                case 3:

                case 4:

                case 5:

                case 6:
                    turma.limparConsole();
            }
        } while (sc != 6);
    }
}
