package utils;

public class Validacao {

    // -------------------------------
    //  Nome válido (apenas letras)
    // -------------------------------
    public static boolean nomeValido(String nome) {
        if (nome == null || nome.trim().isEmpty()) return false;
        return nome.matches("^[A-Za-zÀ-ÿ ]+$");
    }

    // -------------------------------
    //  Email válido
    // -------------------------------
    public static boolean emailValido(String email) {
        if (email == null || email.trim().isEmpty()) return false;
        return email.matches("^[\\w._%+-]+@[\\w.-]+\\.[A-Za-z]{2,6}$");
    }

    // -------------------------------
    //  Senha mínima
    // -------------------------------
    public static boolean senhaMinima(String senha) {
        return senha != null && senha.length() >= 6;
    }

    // -------------------------------
    //  Senhas iguais
    // -------------------------------
    public static boolean senhasIguais(String s1, String s2) {
        return s1 != null && s1.equals(s2);
    }

    // -------------------------------
    //  CRM válido -> XXXXXX-XX
    // -------------------------------
    public static boolean crmValido(String crm) {
        if (crm == null) return false;
        return crm.matches("^\\d{6}-\\d{2}$");
    }

    // -------------------------------
    //  Telefone válido -> (99) 99999-9999
    // -------------------------------
    public static boolean telefoneValido(String t) {
        if (t == null) return false;

        String limpo = t.replaceAll("[()\\-\\s_]", "");

        return limpo.matches("\\d{11}");
    }

    // -------------------------------
    //  CPF válido (com cálculo real)
    // -------------------------------
    public static boolean cpfValido(String cpf) {

        if (cpf == null) return false;

        // Remover máscara
        cpf = cpf.replaceAll("[^0-9]", "");

        // Verificar tamanho
        if (cpf.length() != 11) return false;

        // Rejeitar CPFs repetidos
        if (cpf.matches("(\\d)\\1{10}")) return false;

        try {
            // Calcular 1º dígito
            int soma = 0;
            for (int i = 0; i < 9; i++) {
                soma += (cpf.charAt(i) - '0') * (10 - i);
            }
            int dig1 = 11 - (soma % 11);
            dig1 = (dig1 > 9) ? 0 : dig1;

            // Calcular 2º dígito
            soma = 0;
            for (int i = 0; i < 10; i++) {
                soma += (cpf.charAt(i) - '0') * (11 - i);
            }
            int dig2 = 11 - (soma % 11);
            dig2 = (dig2 > 9) ? 0 : dig2;

            // Comparar com os dígitos do CPF
            return dig1 == (cpf.charAt(9) - '0') && dig2 == (cpf.charAt(10) - '0');

        } catch (Exception e) {
            return false;
        }
    }
}
