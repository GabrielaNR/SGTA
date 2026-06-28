# GerTrafo

Sistema desktop para gerenciamento de transformadores e emissão de relatórios de análise de óleo.

## Funcionalidades

* Login de usuários
* Cadastro de transformadores
* Cadastro de análises
* Análise físico-química
* Análise cromatográfica
* Análise PCB
* Geração de relatórios em PDF com JasperReports
* Exclusão de registros

## Tecnologias utilizadas

* Java
* Swing
* Maven
* MySQL
* JasperReports

## Como executar

1. Criar o banco de dados MySQL
2. Executar o script SQL
3. Configurar a conexão
4. Executar:

```bash
java -jar GerTrafo-1.0-SNAPSHOT.jar
```

## Estrutura do banco

* transformador
* analise_oleo
* fisico_quimico
* cromatografico
* pcb

## Melhorias futuras

* Exibir TAG no lugar do ID
* Status via ComboBox
* Localização via ComboBox
* Relatórios com imagens
* Comparação histórica entre análises
* Gráficos de tendência

Desenvolvido para disciplina acadêmica.
