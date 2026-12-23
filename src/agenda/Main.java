package agenda;

import agenda.modelo.Contato;
import agenda.servico.Agenda;

import java.util.List;
import java.util.Optional;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        int opcao = 0;

        Contato c1 = new Contato("Ana", List.of("21934567901", "71983778887"), "testedeemail@gmail.com");
        Contato c2 = new Contato("Renato", List.of("71981825891"));
        Contato c3 = new Contato("Thomas", List.of("83940253895"));
        Contato c4 = new Contato(" Beatriz ", List.of("82963210049"));
        Agenda agenda = new Agenda();

        agenda.adicionar(c1);
        agenda.adicionar(c2);
        agenda.adicionar(c3);
        agenda.adicionar(c4);

        do {
            System.out.println(" -------- AGENDA --------");
            System.out.println("1. Cadastrar");
            System.out.println("2. Listar");
            System.out.println("3. Buscar");
            System.out.println("0. Sair");
            opcao = scanner.nextInt();
            scanner.nextLine();

            switch (opcao) {
                case 1:
                    System.out.println("Cadastre o contato");
                    break;
                case 2:
                    System.out.println("Todos os contatos a seguir:");
                    agenda.listarTodos();
                    break;
                case 3:
                    System.out.println("Buscar contato por nome: ");
                    String nome = scanner.nextLine().trim();

                    Optional<Contato> achar = agenda.buscarPorNome(nome);

                    if (achar.isPresent()) {
                        System.out.println(achar.get());
                    } else {
                        System.out.println("Contato não encontrado.");
                    }

                    break;
                case 0:
                    System.out.println("Saindo do programa...");
                    break;
                default:
                    System.out.println("Número inválido!");
                    break;
            }

        } while (opcao != 0);


        scanner.close();
    }
}
