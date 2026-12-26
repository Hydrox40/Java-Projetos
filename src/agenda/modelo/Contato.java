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

    private String validarNome(String nome) {
        if (nome == null || nome.isBlank()) {
            throw new IllegalArgumentException("Nome não declarado.");
        }
        return nome.trim();
    }

    private static void validarNumero(String numero) {
        boolean resposta = numero.matches("\\d{2}9\\d{8}");

        if (resposta == false){
            throw new IllegalArgumentException("Telefone inválido! A sequência é: DDD+9+número.");
        }

    }


    public Contato(String nome, List<String> telefone) {
        this(nome, telefone, null);
    }

    public Contato(String nome, List<String> telefone, String email) {
        this.nome = validarNome(nome);
        for (String numero : telefone){
        validarNumero(numero);
        }
        this.telefone = telefone;
        this.email = email;
    }


    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = validarNome(nome);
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
