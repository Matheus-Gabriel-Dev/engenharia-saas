package PROJETOS_02.Backend;

import java.time.LocalDate;
public class Obra {
    long identificador;
    private String nomeDaObra;
    String nome;
    String descricao;
    String endereco;
    LocalDate dataInicio;
    LocalDate dataTermino;
    LocalDate dataRealTermino; //apenas para confirmacao exata, ja que previsao eh uma estimativa
    private Engenheiro [] engenheirosResponsaveis;
    private int contadorEngenheiros;
    double orcamento;
    Enum etapas;
    String funcionarios;
    String equipamentos;
    String ocorrencias;
    private StatusObra status;


    //Nome da Obra
    public Obra(String nomeDaObra){
        this.nome = nomeDaObra;
        this.status = StatusObra.PLANEJADA;
        this.engenheirosResponsaveis = new Engenheiro[3];
        this.contadorEngenheiros = 0;
    }

    //Metodo para adiicionar engenheiro respeitando o limite maximo
    public void adiicionarEngenheiro(Engenheiro eng){
        if(contadorEngenheiros < 3){
            engenheirosResponsaveis[contadorEngenheiros] = eng;
            contadorEngenheiros++;
        }else{
            System.out.println("Limite maximo de 3 engenheiros atingido");
        }
    }

    // Regra de Negócio: Método para iniciar a obra
    public void Iniciar(){
        System.out.println("-----------PROCESSANDO VALIDACAO DE INICIO DA OBRA----------");

        //Validacao para ver se possui responsavel tecnico
        if(contadorEngenheiros == 0){
            System.out.println("Status: REJEITADO - Motivo: Nao ha nenhum engenheiro responsavel vinculado");
            System.out.println("Resultado: A obra "+this.nomeDaObra+"NAO foi inciada");
            return;
        }

        boolean possuiResponsavelValido = false;

        //Varre a lista de engenheiros cadastrados validando um por um
        for(int i=0; i< contadorEngenheiros; i++){
            Engenheiro eng = engenheirosResponsaveis[i];

            if(eng.isCreadValido()){
                System.out.println("Engenheiro: "+eng.getNome()+ "| CREA: " +eng.getCrea() + " -> [Status: ACEITO]");
                possuiResponsavelValido = true; //Achou pelo menos 1 CREA correto
            }else{
                System.out.println("Engenheiro: " +eng.getNome() + "| CREA: "+eng.getCrea()+"-> [Status: INVALIDO]");

            }
        }

    // Regra final baseada nos status encontrados
    if(possuiResponsavelValido){
        this.status = StatusObra.EM_ANDAMENTO;
        System.out.println("Resultado: Sucesso! A obra "+this.nomeDaObra+"foi inciada");
    }else{
        System.out.println("Resultado: Rejeitado~ Nenhum engenheiro possui um registro CREA valido.");
        System.out.println("Resultado: A obra "+this.nomeDaObra+"NAO FOI INICIADA");
    }

      
    }
    //Getters e Setters
    // Retorna o array com os 3 engenheiros guardados
    public Engenheiro[] getEngenheirosResponsaveis() {
        return this.engenheirosResponsaveis;
    }
    

    public StatusObra getstatus(){
        return this.status;
    }
            
            
}

