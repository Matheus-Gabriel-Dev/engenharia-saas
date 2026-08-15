# MER — Sistema de Gestão de Obras

---

## 1. Entidades e Atributos

### Cliente
- **id_cliente** (PK)
- nome
- cpf_cnpj
- telefone
- email
- endereco

### Obra
- **id_obra** (PK)
- id_cliente (FK)
- nome
- endereco
- data_inicio
- data_termino_previsto
- data_termino_real
- status

### Contrato
- **id_contrato** (PK)
- id_obra (FK)
- valor
- prazo
- condicoes
- data_assinatura

### Projeto
- **id_projeto** (PK)
- id_obra (FK)
- descricao
- versao

### Documento_Projeto
- **id_documento** (PK)
- id_projeto (FK)
- tipo (planta / especificação / revisão)
- arquivo
- data

### Cronograma
- **id_cronograma** (PK)
- id_obra (FK)
- data_criacao

### Etapa
- **id_etapa** (PK)
- id_cronograma (FK)
- nome
- descricao
- inicio_previsto
- termino_previsto
- inicio_real
- termino_real
- status
- ordem

### Funcionario
- **id_funcionario** (PK)
- nome
- cpf
- funcao
- telefone

### Obra_Funcionario (associativa — participação)
- id_obra (FK)
- id_funcionario (FK)
- funcao
- data_entrada
- data_saida
- custo

### Fornecedor
- **id_fornecedor** (PK)
- nome
- cnpj
- contato

### Pedido_Compra
- **id_pedido** (PK)
- id_obra (FK)
- id_fornecedor (FK)
- data_pedido
- valor_total
- status

### Item_Pedido_Compra
- **id_item_pedido** (PK)
- id_pedido (FK)
- id_material (FK)
- quantidade
- valor_unitario

### Entrega
- **id_entrega** (PK)
- id_pedido (FK)
- data_entrega
- quantidade_entregue

### Material
- **id_material** (PK)
- nome
- unidade_medida
- categoria

### Estoque
- **id_estoque** (PK)
- id_obra (FK)
- id_material (FK)
- quantidade_disponivel

### Consumo_Material
- **id_consumo** (PK)
- id_obra (FK)
- id_etapa (FK)
- id_material (FK)
- quantidade
- custo
- data

### Equipamento
- **id_equipamento** (PK)
- nome
- tipo
- estado

### Utilizacao_Equipamento
- **id_utilizacao** (PK)
- id_obra (FK)
- id_equipamento (FK)
- data_inicio
- data_fim
- horas_uso
- custo

### Vistoria
- **id_vistoria** (PK)
- id_obra (FK, opcional)
- id_equipamento (FK, opcional)
- tipo (obra / equipamento)
- data
- estado
- observacao

### Ocorrencia
- **id_ocorrencia** (PK)
- id_obra (FK)
- id_etapa (FK, opcional)
- id_funcionario (FK, opcional)
- id_material (FK, opcional)
- id_equipamento (FK, opcional)
- id_fornecedor (FK, opcional)
- id_vistoria (FK, opcional)
- data
- descricao

### Orcamento
- **id_orcamento** (PK)
- id_obra (FK)
- data_criacao
- valor_total_previsto

### Item_Orcamento
- **id_item_orcamento** (PK)
- id_orcamento (FK)
- descricao
- categoria (material / equipamento / mão de obra / etc.)
- valor_orcado
- valor_realizado

### Medicao
- **id_medicao** (PK)
- id_obra (FK)
- id_etapa (FK)
- data
- percentual_executado
- valor

### Nota_Fiscal
- **id_nota_fiscal** (PK)
- id_fornecedor (FK)
- id_pedido (FK)
- numero
- data_emissao
- valor

### Fluxo_Caixa
- **id_movimentacao** (PK)
- id_obra (FK)
- tipo (entrada / saida)
- valor
- data
- id_fornecedor (FK, opcional)
- id_funcionario (FK, opcional)
- id_material (FK, opcional)
- id_equipamento (FK, opcional)
- id_nota_fiscal (FK, opcional)
- id_contrato (FK, opcional)

### EPI_EPC
- **id_entrega_epi** (PK)
- id_funcionario (FK)
- id_equipamento (FK, opcional — quando for EPC ligado a um equipamento)
- descricao
- quantidade
- data_entrega
- validade

### Treinamento
- **id_treinamento** (PK)
- id_funcionario (FK)
- id_obra (FK, opcional)
- nome
- data
- validade

### Subempreiteira
- **id_subempreiteira** (PK)
- nome
- cnpj
- contato

### Obra_Subempreiteira (associativa)
- id_obra (FK)
- id_subempreiteira (FK)
- id_etapa (FK)
- id_contrato (FK, opcional)
- valor

---

## 2. Relacionamentos e Cardinalidades

| Entidade A | Cardinalidade | Entidade B | Descrição |
|---|---|---|---|
| Cliente | 1:N | Obra | Um cliente pode ter várias obras |
| Obra | 1:N | Contrato | Uma obra pode ter um ou mais contratos |
| Obra | 1:N | Projeto | Uma obra possui projeto(s) |
| Projeto | 1:N | Documento_Projeto | Um projeto tem várias plantas/revisões |
| Obra | 1:1 | Cronograma | Uma obra tem um cronograma |
| Cronograma | 1:N | Etapa | Um cronograma tem várias etapas |
| Obra | N:N | Funcionario (via Obra_Funcionario) | Funcionário pode atuar em várias obras |
| Obra | N:N | Fornecedor (via Pedido_Compra) | Fornecedor atende várias obras |
| Pedido_Compra | 1:N | Item_Pedido_Compra | Um pedido tem vários itens/materiais |
| Material | 1:N | Item_Pedido_Compra | Um material aparece em vários pedidos |
| Pedido_Compra | 1:N | Entrega | Um pedido pode ser entregue em partes |
| Entrega | 1:N | Estoque | Entregas abastecem o estoque |
| Obra | 1:N | Estoque | Estoque vinculado à obra |
| Material | 1:N | Estoque | Material controlado em estoque |
| Obra | 1:N | Consumo_Material | Consumo de material por obra |
| Etapa | 1:N | Consumo_Material | Consumo vinculado a uma etapa |
| Material | 1:N | Consumo_Material | Material consumido |
| Obra | N:N | Equipamento (via Utilizacao_Equipamento) | Equipamento usado em várias obras |
| Equipamento | 1:N | Vistoria | Vistorias periódicas de equipamento |
| Obra | 1:N | Vistoria | Vistorias da obra |
| Vistoria | 1:N | Ocorrencia | Uma vistoria pode gerar ocorrências |
| Obra | 1:N | Ocorrencia | Ocorrências registradas na obra |
| Obra | 1:1 | Orcamento | Uma obra tem um orçamento |
| Orcamento | 1:N | Item_Orcamento | Orçamento composto por itens |
| Obra | 1:N | Medicao | Medições da execução |
| Etapa | 1:N | Medicao | Medição referente a etapa |
| Fornecedor | 1:N | Nota_Fiscal | Fornecedor emite notas fiscais |
| Pedido_Compra | 1:N | Nota_Fiscal | Nota fiscal ligada a um pedido |
| Obra | 1:N | Fluxo_Caixa | Movimentações financeiras da obra |
| Funcionario | 1:N | EPI_EPC | Entregas de EPI/EPC ao funcionário |
| Funcionario | 1:N | Treinamento | Funcionário realiza treinamentos |
| Obra | N:N | Subempreiteira (via Obra_Subempreiteira) | Subempreiteira executa etapas de obras |

---

## 3. Diagrama (Mermaid ER Diagram)

Este bloco pode ser colado em [Mermaid Live Editor](https://mermaid.live), no GitHub/GitLab (renderiza automaticamente em arquivos `.md`), VS Code (extensão Mermaid) ou convertido para outros formatos — e usado como referência para remontar visualmente no BRModelo.

```mermaid
erDiagram
    CLIENTE ||--o{ OBRA : possui
    OBRA ||--o{ CONTRATO : possui
    OBRA ||--o{ PROJETO : possui
    PROJETO ||--o{ DOCUMENTO_PROJETO : contem
    OBRA ||--|| CRONOGRAMA : possui
    CRONOGRAMA ||--o{ ETAPA : contem

    OBRA ||--o{ OBRA_FUNCIONARIO : envolve
    FUNCIONARIO ||--o{ OBRA_FUNCIONARIO : participa

    OBRA ||--o{ PEDIDO_COMPRA : gera
    FORNECEDOR ||--o{ PEDIDO_COMPRA : atende
    PEDIDO_COMPRA ||--o{ ITEM_PEDIDO_COMPRA : contem
    MATERIAL ||--o{ ITEM_PEDIDO_COMPRA : referencia
    PEDIDO_COMPRA ||--o{ ENTREGA : gera
    ENTREGA ||--o{ ESTOQUE : abastece
    OBRA ||--o{ ESTOQUE : possui
    MATERIAL ||--o{ ESTOQUE : compoe

    OBRA ||--o{ CONSUMO_MATERIAL : registra
    ETAPA ||--o{ CONSUMO_MATERIAL : consome
    MATERIAL ||--o{ CONSUMO_MATERIAL : eh_consumido

    OBRA ||--o{ UTILIZACAO_EQUIPAMENTO : usa
    EQUIPAMENTO ||--o{ UTILIZACAO_EQUIPAMENTO : eh_usado
    EQUIPAMENTO ||--o{ VISTORIA : recebe
    OBRA ||--o{ VISTORIA : recebe
    VISTORIA ||--o{ OCORRENCIA : gera

    OBRA ||--o{ OCORRENCIA : registra
    ETAPA ||--o{ OCORRENCIA : relaciona
    FUNCIONARIO ||--o{ OCORRENCIA : relaciona
    MATERIAL ||--o{ OCORRENCIA : relaciona
    EQUIPAMENTO ||--o{ OCORRENCIA : relaciona
    FORNECEDOR ||--o{ OCORRENCIA : relaciona

    OBRA ||--|| ORCAMENTO : possui
    ORCAMENTO ||--o{ ITEM_ORCAMENTO : contem

    OBRA ||--o{ MEDICAO : possui
    ETAPA ||--o{ MEDICAO : refere

    FORNECEDOR ||--o{ NOTA_FISCAL : emite
    PEDIDO_COMPRA ||--o{ NOTA_FISCAL : gera

    OBRA ||--o{ FLUXO_CAIXA : possui
    CONTRATO ||--o{ FLUXO_CAIXA : refere
    FORNECEDOR ||--o{ FLUXO_CAIXA : refere
    FUNCIONARIO ||--o{ FLUXO_CAIXA : refere
    MATERIAL ||--o{ FLUXO_CAIXA : refere
    EQUIPAMENTO ||--o{ FLUXO_CAIXA : refere
    NOTA_FISCAL ||--o{ FLUXO_CAIXA : refere

    FUNCIONARIO ||--o{ EPI_EPC : recebe
    EQUIPAMENTO ||--o{ EPI_EPC : refere

    FUNCIONARIO ||--o{ TREINAMENTO : realiza
    OBRA ||--o{ TREINAMENTO : exige

    OBRA ||--o{ OBRA_SUBEMPREITEIRA : contrata
    SUBEMPREITEIRA ||--o{ OBRA_SUBEMPREITEIRA : executa
    ETAPA ||--o{ OBRA_SUBEMPREITEIRA : refere
    CONTRATO ||--o{ OBRA_SUBEMPREITEIRA : rege
```

---

## 4. Observações de modelagem

- **Entidades associativas** (Obra_Funcionario, Obra_Subempreiteira, Item_Pedido_Compra, Item_Orcamento etc.) resolvem relacionamentos N:N e guardam atributos próprios da relação (data, custo, função etc.), exatamente como discutido no texto original.
- **Vistoria** e **Ocorrencia** foram modeladas de forma genérica (com FKs opcionais) para poderem se relacionar com diferentes entidades (obra, etapa, funcionário, material, equipamento, fornecedor), conforme sugerido no documento.
- **Orçamento vs. Realizado**: `Item_Orcamento` guarda `valor_orcado` e `valor_realizado` lado a lado para permitir a comparação mencionada no texto.
- Este é um MER conceitual/lógico — antes de implementar em banco de dados, ainda valeria revisar tipos de dado, obrigatoriedade dos campos e possíveis normalizações adicionais.

#  5. Mapa inicial do dominio

                                                                                  CLIENTE
                                                                                    │
                                                                                    ↓
                                                                                   OBRA
                                                                                     │
                                                            ┌───────────────┬────────┼───────────────┐
                                                            ↓               ↓        ↓               ↓
                                                        CONTRATO         PROJETO  CRONOGRAMA      ORÇAMENTO
                                                                                    │               │
                                                                                    ↓               ↓
                                                                                ETAPAS         ITENS ORÇAMENTO
                                                                                    │
                                                            ┌──────────────┬───────┼───────────┬─────────────┐
                                                            ↓              ↓       ↓           ↓             ↓
                                                        FUNCIONÁRIOS     MATERIAIS EQUIPAMENTOS VISTORIAS   OCORRÊNCIAS
                                                            │              │       │
                                                            ↓              ↓       ↓
                                                        EPI/EPC         ESTOQUE  MANUTENÇÃO
                                                            │
                                                        TREINAMENTO


                                                            FORNECEDOR
                                                                │
                                                                ↓
                                                        PEDIDO COMPRA
                                                                │
                                                                ↓
                                                            ENTREGA
                                                                │
                                                                ↓
                                                            ESTOQUE


                                                        FORNECEDOR
                                                            │
                                                            ↓
                                                        NOTA FISCAL
                                                            │
                                                            ↓
                                                        FLUXO DE CAIXA


                                                        SUBEMPREITEIRA
                                                            │
                                                            ├── CONTRATO
                                                            ├── ETAPA
                                                            └── MEDIÇÃO









# Nucleo inicial

## Obra
O que representa: Uma obra representa um projeto de construção que está sendo executado por um engenheiro

Informações:
identificador
nome
endereço/localização
descrição
cliente
responsável
data de início
data prevista de término
data real de término
status
orçamento associado
etapas
funcionários associados
equipamentos associados
ocorrências

Comportamentos:
iniciar obra
finalizar obra
alterar status
adicionar etapa
adicionar funcionário
adicionar equipamento
registrar ocorrência

Quais informações precisa guardar:     

nome
endereço
cliente
responsável
data de início
data prevista de término
data real de término
valor previsto
status
descrição

O que ela pode fazer:Uma obra pode:
ser iniciada;
ser finalizada;
alterar seu status;
adicionar uma etapa;
registrar uma ocorrência;
associar um funcionário;
associar um equipamento;
registrar uma medição.

Com quais outras entidades se relaciona:Obra
Cliente
Funcionário
Etapa
Orçamento
Material
Equipamento
Ocorrência
Contrato
Projeto
Cronograma


## Cliente
O que representa

A pessoa ou empresa que contratou a execução da obra.

Informações
identificador
nome/razão social
CPF/CNPJ
telefone
email
endereço
obras associadas

Comportamentos:

atualizar informações
adicionar obra
consultar obras
Relacionamentos
Cliente → Obra

Aqui existe uma coisa importante:

Um cliente pode ter uma ou várias obras.

## Funcionário

O que representa:

Uma pessoa que trabalha na execução ou apoio da obra.

Informações:
identificador
nome
CPF
função
contato
data de admissão
tipo de contrato
salário/remuneração
status

Comportamentos:
atualizar informações
registrar presença
registrar ausência
associar-se a uma obra
Relacionamentos
Funcionário ↔ Obra
Funcionário → Treinamento
Funcionário → EPI/EPC

## Etapa
O que representa

Uma parte específica da execução da obra.

Exemplos:

Fundação
Estrutura
Alvenaria
Instalações elétricas
Instalações hidráulicas
Acabamento

Informações:

identificador
nome
descrição
data prevista de início
data prevista de término
data real de início
data real de término
status
percentual de conclusão

Comportamentos:
iniciar
concluir
atualizar progresso
alterar prazo

Relacionamentos:
Etapa → Obra
Etapa → Material
Etapa → Equipamento
Etapa → Funcionário
Etapa → Ocorrência

## Orçamento
O que representa:

O planejamento financeiro da obra, contendo os custos previstos para sua execução.

Informações:

identificador
valor total previsto
data de criação
versão
status
itens do orçamento
obra associada

Comportamentos:
adicionar item
remover item
atualizar item
calcular total
comparar previsto vs. realizado

Relacionamentos:
Orçamento → Obra
Orçamento → Item de orçamento
## Material
O que representa:

Um recurso físico utilizado na execução da obra.

Informações:

identificador
nome
descrição
unidade de medida
quantidade
custo unitário
fornecedor
estoque mínimo

Comportamentos:
registrar entrada
registrar saída
atualizar quantidade
consultar disponibilidade

Relacionamentos:
Material → Fornecedor
Material → Obra
Material → Estoque
Material → Etapa

## Equipamento

O que representa:

Uma máquina, ferramenta ou equipamento utilizado na execução da obra.

Exemplos:

escavadeira
betoneira
guindaste
compactador

Informações:
identificador
nome
tipo
fabricante
modelo
número de identificação
estado
data de aquisição/locação
custo
status

Comportamentos:
associar à obra
registrar utilização
registrar manutenção
registrar vistoria
registrar indisponibilidade

## Ocorrência
O que representa:

Um acontecimento relevante durante a execução da obra que precisa ser registrado para acompanhamento, análise ou justificativa futura.

Exemplos:
Atraso de material
Falta de funcionário
Falha de equipamento
Chuva
Acidente
Problema de execução
Alteração de projeto

Informações:
identificador
título
descrição
data/hora
tipo
gravidade
status
responsável pelo registro
etapa afetada
impacto
observações

Comportamentos:
registrar ocorrência
atualizar ocorrência
encerrar ocorrência
associar a uma etapa
registrar impacto
Relacionamentos
Ocorrência → Obra
Ocorrência → Etapa
Ocorrência → Funcionário
Ocorrência → Material
Ocorrência → Equipamento


-----------------------
Fornecedor
PedidoCompra
Entrega
Estoque
-------------------------
Contrato
Projeto
Cronograma
Medição
Vistoria
NotaFiscal
FluxoCaixa
-------------------------
Subempreiteira
EPI/EPC
Treinamento


