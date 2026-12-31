package agenda;

import agenda.servico.Agenda;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.assertFalse;

public class JUnitTest {

    @Test
    void testeRemoverNome() {
        String nome = "Pedro";
        Agenda agenda = new Agenda();
        boolean condicao = agenda.removerContato(nome);
        assertFalse(condicao);
    }
}
