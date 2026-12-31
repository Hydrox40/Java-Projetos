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
        if (nome == null || nome.isBlank() || nome.contains(";")) {
            throw new IllegalArgumentException("Nome não declarado ou declarado de forma incorreta com ';'.");
        }
        return nome.trim();
    }

    private static void validarNumero(String numero) {
        assert numero != null : "Nenhum telefone foi passado para contato.";
        boolean resposta = numero.matches("\\d{2}9\\d{8}");

        if (resposta == false) {
            throw new IllegalArgumentException("Telefone inválido! A sequência é: DDD+9+número.");
        }
    }

    private static void validarTelefones(List<String> telefones) {
        if ((telefones == null || telefones.isEmpty()) || telefones.size() > 2) {
            throw new IllegalArgumentException("Informe 1 ou 2 números de telefone para contato.");
        }
        for (String telefone : telefones) {
            validarNumero(telefone);
        }
    }

    private String validarEmail(String email) {

        if (email != null && (email.length() > 50 || email.contains(";"))) {
            throw new IllegalArgumentException("E-mail só pode conter até no máximo 50 caracteres e sem ';'.");
        }
        return email;
    }

    public String escrevendoContatos() {
        String emailcorrente;
        String primeiroTelefone = "" + telefone.get(0);
        String segundoTelefone;

        if (telefone.size() == 2) {
            segundoTelefone = telefone.get(1);
        } else {
            segundoTelefone = "";
        }

        if (email == null) {
            emailcorrente = "";
        } else {
            emailcorrente = email;
        }

        return nome + ";" + primeiroTelefone + ";" + segundoTelefone + ";" + emailcorrente;
    }

    public Contato(String nome, List<String> telefone) {
        this(nome, telefone, null);
    }

    public Contato(String nome, List<String> telefone, String email) {
        this.nome = validarNome(nome);
        validarTelefones(telefone);

        this.telefone = telefone;
        this.email = validarEmail(email);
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
        validarTelefones(telefone);
        this.telefone = telefone;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        validarEmail(email);
        this.email = email;
    }
}
