package br.com.lanche.cadastrouser;

import java.util.regex.Pattern;

public class CadastroUsuario {
    private static final String EMAIL_REGEX = "^[A-Za-z0-9+_.-]+@[A-Za-z0-9.-]+\\.[A-Za-z]{2,}$";
    private static final Pattern EMAIL_PATTERN = Pattern.compile(EMAIL_REGEX);

    public boolean cadastrarUser(String nome, String email, int idade) {
        validarNome(nome);
        validarEmail(email);
        validarIdade(idade);
        return validarNome(nome) && validarEmail(email) &&  validarIdade(idade);
    }

    private boolean validarNome(String nome) {
        if (nome == null || nome.isEmpty()) {
            return false;
        }
        return true;
    }

    private boolean validarEmail(String email) {
        if (email == null) {
            return false;
        }

        String emailTrim = email.trim();
        if (emailTrim.isEmpty()) {
            return false;
        }

        if (!EMAIL_PATTERN.matcher(emailTrim).matches()) {
            return false;
        }
        return true;
    }

    private boolean validarIdade(int idade) {
        if (idade < 18) {
            return false;
        }
        return true;
    }
}