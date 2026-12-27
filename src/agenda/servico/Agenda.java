package agenda.servico;

import agenda.modelo.Contato;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

public class Agenda {
    private List<Contato> contatos = new ArrayList<>();

    public void adicionar(Contato contato) {
        this.contatos.add(contato);
    }

    public void listarTodos() {
        for (Contato contato : contatos) {
            System.out.println(contato);
        }
    }

    public boolean removerContato(String nome) {
        Optional<Contato> encontrar = buscarPorNome(nome);
        if (encontrar.isPresent()){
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


}
