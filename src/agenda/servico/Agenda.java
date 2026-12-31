package agenda.servico;

import agenda.modelo.Contato;

import java.io.*;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

public class Agenda {
    private List<Contato> contatos = new ArrayList<>();

    public void adicionar(Contato contato) {
        if (buscarPorNome(contato.getNome()).isPresent()) {
            throw new IllegalArgumentException("Já existe um contato com este nome.");
        }
        this.contatos.add(contato);
    }

    public void listarTodos() {
        for (Contato contato : contatos) {
            System.out.println(contato);
        }
    }

    public boolean removerContato(String nome) {
        Optional<Contato> encontrar = buscarPorNome(nome);
        if (encontrar.isPresent()) {
            contatos.remove(encontrar.get());
            return true;
        }
        return false;
    }

    public Optional<Contato> buscarPorNome(String nome) {
        for (Contato contato : contatos) {
            if (contato.getNome().equalsIgnoreCase(nome.trim())) {
                return Optional.of(contato);
            }
        }
        return Optional.empty();

    }

    private static final String ARQUIVO = "contato.txt";

    public void salvarArquivo() {
        try (BufferedWriter escrita = new BufferedWriter(new FileWriter(ARQUIVO));) {
            for (Contato contato : contatos) {
                escrita.write(contato.escrevendoContatos());
                escrita.newLine();
            }

        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    public void lerArquivo() {
        try (BufferedReader ler = new BufferedReader(new FileReader(ARQUIVO))) {
            String linha;
            while ((linha = ler.readLine()) != null) {
                try {
                    String[] campo = linha.split(";", -1);

                    List<String> telefones = new ArrayList<>();

                    if (campo.length != 4) {
                        System.out.println(linha + ": possui conteúdo inválido.");
                        System.out.println("");
                        continue;

                    }
                    String nome = campo[0];
                    String telefone = campo[1];
                    String telefone2 = campo[2];
                    String email = campo[3];

                    telefones.add(telefone);


                    if (!telefone2.isBlank()) {
                        telefones.add(telefone2);
                    }

                    if (email.isBlank()) {
                        email = null;
                    }

                    Contato contato = new Contato(nome, telefones, email);

                    adicionar(contato);

                } catch (IllegalArgumentException e) {
                    System.out.println(linha + ": " + e.getMessage());
                }
            }
        } catch (FileNotFoundException e) {
            System.out.println("Ainda não há contatos salvos.");
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

}
