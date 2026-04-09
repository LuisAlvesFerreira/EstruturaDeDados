package CadastroDeAlunos;

import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class CadastraAluno {

    private List<Aluno> lista;

    public CadastraAluno() {
        this.lista = new ArrayList<>();
    }

    public void adicionarAluno(Aluno a) {
        if (a != null) {
            lista.add(a);
        }
    }

    public static void cadastrarAluno(CadastraAluno cadastro, Scanner sc) {

        System.out.println("Digite o nome:");
        String nome = sc.nextLine();

        System.out.println("Digite o RA:");
        int ra = Integer.parseInt(sc.nextLine());

        System.out.println("Digite a idade:");
        int idade = Integer.parseInt(sc.nextLine());

        System.out.println("Digite o sexo:");
        char sexo = sc.nextLine().toLowerCase().charAt(0);

        System.out.println("Digite a média:");
        double media = Double.parseDouble(sc.nextLine());

        Aluno aluno = new Aluno(nome, ra, idade, sexo, media);
        cadastro.adicionarAluno(aluno);
        aluno.result();
        aluno.aprovar();





        System.out.println("Aluno cadastrado com sucesso!");
    }


    public List<Aluno> getLista() {
        return new ArrayList<>(lista);
    }

    public Aluno[] getVetor() {
        return lista.toArray(new Aluno[0]);
    }
}