package PROJETOS_02.Backend;

import java.util.regex.Pattern;

public class Engenheiro {
    private String nome;
    private String crea;
    
    public Engenheiro(String nome, String crea){
        this.nome = nome;
        this.crea = crea.toUpperCase().trim();
    }

    //Regra de validacao Regional do CREA(Ex: SP12345678)
    public boolean isCreadValido(){
        //// Explicação da Regex: ^[A-Z]{2} (duas letras da sigla do estado) \\d{6,10}$ (entre 6 e 10 números)
        String regexCrea = "^[A-Z]{2}\\d{6,10}$";
        return Pattern.matches(regexCrea, this.crea);
    }

    public String getNome(){
        return nome;
    }
    public String getCrea(){
        return crea;
    }
}
