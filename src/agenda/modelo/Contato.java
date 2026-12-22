package agenda.modelo;

import java.util.List;

public class Contato {
    private String nome;
    private List<String> telefone;
    private String email;

    @Override
    public String toString() {
        String emailTexto;
        if (email == null) {
            emailTexto = "não informado";
        } else {
            emailTexto = email;
        }
        return "Contato \n" +
                "Nome: " + nome
                + " | Tel: " + String.join(", ", telefone)
                + " | E-mail: " + emailTexto;
    }

    public Contato(String nome, List<String> telefone) {
        this.nome = nome.trim();
        this.telefone = telefone;
    }

    public Contato(String nome, List<String> telefone, String email) {
        this.nome = nome.trim();
        this.telefone = telefone;
        this.email = email;
    }

    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome.trim();
    }

    public List<String> getTelefone() {
        return telefone;
    }

    public void setTelefone(List<String> telefone) {
        this.telefone = telefone;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }
}
