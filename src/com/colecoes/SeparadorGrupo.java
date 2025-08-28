package com.colecoes;

import java.util.Scanner;
import java.util.Set;
import java.util.TreeSet;

public class SeparadorGrupo {
    public static void main(String[] args) {

        // Crie os conjuntos para agrupar as pessoas
        // Usando TreeSet para que os nomes sejam ordenados automaticamente
        Set<String> grupoMasculino = new TreeSet<>();
        Set<String> grupoFeminino = new TreeSet<>();

        Scanner leitor = new Scanner(System.in);
        String entrada = "";

        System.out.println("Digite o nome e o sexo separados por vírgula (Ex: João,M). Digite 'sair' para encerrar:");

        while (!entrada.equalsIgnoreCase("sair")) {
            System.out.print("Entrada: ");
            entrada = leitor.nextLine();

            if (entrada.equalsIgnoreCase("sair")) {
                break;
            }

            // Separa o nome e o sexo usando a vírgula
            String[] dados = entrada.split(",");

            if (dados.length == 2) {
                String nome = dados[0].trim();
                String sexo = dados[1].trim().toUpperCase();

                // Adiciona o nome ao grupo correspondente
                if (sexo.equals("M")) {
                    grupoMasculino.add(nome);
                } else if (sexo.equals("F")) {
                    grupoFeminino.add(nome);
                } else {
                    System.out.println("Sexo inválido. Use 'M' para masculino ou 'F' para feminino.");
                }
            } else {
                System.out.println("Formato inválido. Tente novamente (Ex: Maria,F)");
            }
        }

        leitor.close();

        // Imprime os grupos separados e ordenados
        System.out.println("\n--- Grupo Masculino ---");
        grupoMasculino.forEach(System.out::println);

        System.out.println("\n--- Grupo Feminino ---");
        grupoFeminino.forEach(System.out::println);
    }
}