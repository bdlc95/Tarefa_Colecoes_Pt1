package br.com.brunodelima;

import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class GruposPessoas {

    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);

        // Coleções para separar os grupos
        List<String> masculino = new ArrayList<>();
        List<String> feminino = new ArrayList<>();

        String continuar = "s";

        // Loop para cadastrar as pessoas
        while (continuar.equalsIgnoreCase("s")) {

            System.out.print("Digite o nome: ");
            String nome = scanner.nextLine();

            System.out.print("Digite o sexo (M/F): ");
            String sexo = scanner.nextLine();

            // Separação por grupo
            if (sexo.equalsIgnoreCase("M")) {
                masculino.add(nome);
            } else if (sexo.equalsIgnoreCase("F")) {
                feminino.add(nome);
            } else {
                System.out.println("Sexo inválido, pessoa não cadastrada.");
            }

            System.out.print("Deseja cadastrar outra pessoa? (S/N): ");
            continuar = scanner.nextLine();
        }

        // Exibição dos grupos
        System.out.println("\n--- Grupo Masculino ---");
        if (masculino.isEmpty()) {
            System.out.println("Nenhuma pessoa cadastrada.");
        } else {
            for (String nome : masculino) {
                System.out.println("- " + nome);
            }
        }

        System.out.println("\n--- Grupo Feminino ---");
        if (feminino.isEmpty()) {
            System.out.println("Nenhuma pessoa cadastrada.");
        } else {
            for (String nome : feminino) {
                System.out.println("- " + nome);
            }
        }

        scanner.close();
    }
}
