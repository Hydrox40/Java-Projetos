package agenda;

import agenda.modelo.Contato;
import agenda.servico.Agenda;

import java.util.List;

public class AgendaTest {

    static void testeValidarNome() {
        try {
            new Contato("", List.of("83915022940"));
            assert false : "lançar exceção por conta do nome";
        } catch (IllegalArgumentException e) {
            System.out.println("Nome em branco recusado.");
        }


    }

    static void testeNomes() {
        try {
            Contato contato = new Contato("Ana", List.of("83915022940"));
            Contato contato1 = new Contato("ana", List.of("83915022945"));
            Agenda agenda = new Agenda();
            agenda.adicionar(contato);
            agenda.adicionar(contato1);
            assert false : "lançar exceção para nomes coexistentes";
        } catch (IllegalArgumentException e) {
            System.out.println("Nomes coexistentes não permanecem.");
        }
    }

    static void testeRemoverNome() {
        String nome = "Pedro";
        Agenda agenda = new Agenda();
        boolean condicao = agenda.removerContato(nome);
        assert !condicao : "removeu um contato que não existe";
    }

    public static void main(String[] args) {
        testeValidarNome();
        System.out.println("Fim do primeiro teste.");
        testeNomes();
        System.out.println("Fim do segundo teste.");
        testeRemoverNome();
        System.out.println("Fim do terceiro teste.");
    }
}

