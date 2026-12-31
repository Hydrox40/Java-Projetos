package agenda;

import agenda.modelo.Contato;
import agenda.servico.Agenda;

import java.util.*;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        int opcao = 0;

        Agenda agenda = new Agenda();
        agenda.lerContatos();

        do {
            try {
                System.out.println(" -------- AGENDA --------");
                System.out.println("1. Cadastrar");
                System.out.println("2. Listar");
                System.out.println("3. Buscar");
                System.out.println("4. Remover");
                System.out.println("5. Editar");
                System.out.println("6. Salvar");
                System.out.println("0. Sair");
                opcao = scanner.nextInt();
                scanner.nextLine();

            } catch (InputMismatchException e) {
                scanner.nextLine();
                opcao = 9;
            }

            switch (opcao) {
                case 1:
                    System.out.println("------------ Cadastre o contato abaixo ------------");
                    try {
                        System.out.println("Nome: ");
                        String name = scanner.nextLine();
                        System.out.println("1° número de telefone: ");
                        String telefone = scanner.nextLine();
                        System.out.println("2° número de telefone (opcional): ");
                        String telefone2 = scanner.nextLine();
                        System.out.println("E-mail (opcional): ");
                        String email = scanner.nextLine();
                        List<String> numeroTelefone = new ArrayList<>();
                        numeroTelefone.add(telefone);

                        if (!telefone2.isBlank()) {
                            numeroTelefone.add(telefone2);
                        }

                        if (email.isBlank()) {
                            email = null;
                        }
                        Contato contato = new Contato(name, numeroTelefone, email);
                        agenda.adicionar(contato);
                    } catch (IllegalArgumentException e) {
                        System.out.println(e.getMessage());
                    }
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
                        System.out.println("Contato: " + nome + " não encontrado.");
                    }
                    break;
                case 4:
                    System.out.println("Digite o nome do contato a ser removido: ");
                    String contato = scanner.nextLine().trim();

                    if (agenda.removerContato(contato)) {
                        System.out.println("Contato: " + contato + " removido(a).");
                    } else {
                        System.out.println("Este contato não existe");
                    }
                    break;
                case 5:
                    System.out.println("Editar contato: ");
                    String nomeParaEditar = scanner.nextLine().trim();

                    Optional<Contato> buscar = agenda.buscarPorNome(nomeParaEditar);

                    if (buscar.isPresent()) {
                        System.out.println("Novo nome para substituir o contato: (" + buscar.get().getNome() + ")");
                        String novoNome = scanner.nextLine().trim();
                        System.out.println("Digite o 1° número de telefone: ");
                        String novoTelefone = scanner.nextLine().trim();
                        System.out.println("Digite o 2° número de telefone: ");
                        String novoTelefone2 = scanner.nextLine().trim();
                        System.out.println("Digite o novo e-mail: ");
                        String novoEmail = scanner.nextLine().trim();

                        List<String> numeros = new ArrayList<>(buscar.get().getTelefone());

                        if (!novoNome.isBlank()) {
                            Optional<Contato> procurar = agenda.buscarPorNome(novoNome);
                            if (procurar.isPresent() && procurar.get() != buscar.get()) {
                                System.out.println("Este nome já está cadastrado em outro contato.");
                            } else {
                                buscar.get().setNome(novoNome);
                            }
                        }

                        if (!novoTelefone.isBlank()) {
                            numeros.set(0, novoTelefone);
                        }

                        if (!novoTelefone2.isBlank()) {
                            if (numeros.size() == 2) {
                                numeros.set(1, novoTelefone2);
                            } else {
                                numeros.add(novoTelefone2);
                            }
                        }

                        try {
                            buscar.get().setTelefone(numeros);
                            if (!novoTelefone.isBlank() || !novoTelefone2.isBlank()) {
                                System.out.println("Número(s) cadastrado(s)!");
                            }
                        } catch (IllegalArgumentException e) {
                            System.out.println(e.getMessage());
                        }

                        if (!novoEmail.isBlank()) {
                            try {
                                buscar.get().setEmail(novoEmail);
                                System.out.println("Novo e-mail cadastrado com sucesso!");
                            } catch (IllegalArgumentException e) {
                                System.out.println("E-mail inválido. Lembre-se que só pode conter até 50 caracteres.");
                            }
                        }

                    } else {
                        System.out.println("Contato não encontrado.");
                    }
                    break;
                case 6:
                    System.out.println("Salvando todos os contatos da lista... ");
                    agenda.salvarContatos();
                    break;

                case 0:
                    agenda.salvarContatos();
                    System.out.println("Saindo do programa...");
                    break;
                default:
                    System.out.println("Opção inválida!");
                    break;
            }

        } while (opcao != 0);

        scanner.close();
    }
}
