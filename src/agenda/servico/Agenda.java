package agenda.servico;

import agenda.modelo.Contato;

import java.io.BufferedWriter;
import java.io.FileWriter;
import java.io.IOException;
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

    public void salvarArquivo() {
        try (BufferedWriter escrita = new BufferedWriter(new FileWriter("contato.txt"));){
            for (Contato contato : contatos){
                escrita.write(contato.escrevendoContatos());
                escrita.newLine();
            }

        } catch (IOException e) {
            e.printStackTrace();
        }
    }


}
