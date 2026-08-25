package PROJETOS_02.Backend;

import java.util.Scanner;
public class Main {
    public static void main(String[] args) {
            Scanner entrada = new Scanner(System.in);

            System.out.println("Digite o nome da obra: ");
            String nomeObra = entrada.nextLine();
            Obra obra = new Obra(nomeObra);

            //loop para colher dados de entrada para os 3 engenheiros
            for(int i = 1; i <= 3; i++){
                System.out.println("\n--- Cadastro do Engenheiro "+ i + "---");
                System.out.println("Nome: ");
                String nomeEng = entrada.nextLine();
                
                System.out.println("CREA Regional (Ex: SP12345678): ");
                String creaEng = entrada.nextLine();

                Engenheiro eng = new Engenheiro(nomeEng, creaEng);
                obra.adiicionarEngenheiro(eng);
            }

        //Tenta disparar o gatilho de inicio avaliando as entradas fornecidas
        obra.Iniciar();

        entrada.close();


        }
}
