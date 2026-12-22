package agenda;

import agenda.modelo.Contato;
import agenda.servico.Agenda;

import java.util.List;
import java.util.Optional;

public class Main {
    public static void main(String[] args) {
        Contato c1 = new Contato("Ana", List.of("21934567901", "71983778887"), "testedeemail@gmail.com");
        Contato c2 = new Contato("Renato", List.of("71981825891"));
        Contato c3 = new Contato("Thomas", List.of("83940253895"));
        Contato c4 = new Contato(" Beatriz ", List.of("82963210049"));
        Agenda agenda = new Agenda();

        agenda.adicionar(c1);
        agenda.adicionar(c2);
        agenda.adicionar(c3);
        agenda.adicionar(c4);
        agenda.listarTodos();


        Optional<Contato> achar = agenda.buscarPorNome("Pedro");
        Optional<Contato> achar2 = agenda.buscarPorNome("   ANA   ");

        if (achar.isPresent()) {
            System.out.println(achar.get());
        } else {
            System.out.println("Contato não encontrado.");
        }

        if (achar2.isPresent()) {
            System.out.println(achar2.get());
        } else {
            System.out.println("Contato não encontrado");
        }
    }
}
