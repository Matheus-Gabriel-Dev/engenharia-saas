package PROJETOS_02.Backend;

import java.time.LocalDate;
public class Obra {
    long identificador;
    String nome;
    String descricao;
    String endereco;
    LocalDate data_inicio;

    public Obra(String nome){
        this.nome = nome;
    }
        public static void main(String[] args) {
            
            Obra minhaObra = new Obra("Predio central");
            System.out.println("Obra criada com o nome: "+minhaObra.nome);
            }
}
