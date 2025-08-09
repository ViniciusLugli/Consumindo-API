# 🌐 API Consumer & File Writer

Este projeto foi desenvolvido com base no curso **"Java: consumindo API, gravando arquivos e lidando com erros"** da Alura. A aplicação demonstra a criação de um código robusto, capaz de interagir com APIs externas, tratar exceções de forma segura e salvar os dados em um formato organizado.

### 💡 Sobre o Projeto

A aplicação simula um processo de consulta a uma API para obter informações e, em seguida, salva esses dados em um arquivo. O foco principal é a prática de:

- **Tratamento de Exceções Eficiente**: Como lidar com erros de conexão, dados inválidos e outras falhas usando `try/catch` e criando exceções customizadas.
- **Consumo de API**: Como realizar requisições HTTP para uma API externa e processar a resposta.
- **Manipulação de Arquivos**: Como gerar e formatar arquivos no formato **JSON** usando a biblioteca **Gson**.
- **Organização de Código**: Como separar as responsabilidades em classes diferentes, como `ConsultaCep`, `GeradorDeArquivo` e `Principal`, para um código mais limpo e fácil de manter.

### 🛠️ Tecnologias e Conceitos Utilizados

- **Java**: Linguagem de programação principal.
- **Gson**: Biblioteca para a conversão de objetos Java em JSON.
- **HttpClient**: Para realizar requisições HTTP e consumir a API.
- **Tratamento de Exceções**: Uso de `try-catch` e criação de `RuntimeException` customizada.
- **Manipulação de Arquivos**: Uso da classe `FileWriter` para escrever o conteúdo no arquivo.

### ⚙️ Como Rodar a Aplicação

Para executar a aplicação, siga estes passos:

1.  **Pré-requisitos**:

    - Certifique-se de ter o **JDK (Java Development Kit)** instalado.
    - Use uma IDE como **IntelliJ IDEA** configurada para projetos Java.

2.  **Clone o Repositório**:

    ```bash
    git clone [LINK_DO_SEU_REPOSITORIO]
    cd [NOME_DA_PASTA_DO_PROJETO]
    ```

    _(Não se esqueça de substituir `[LINK_DO_SEU_REPOSITORIO]` e `[NOME_DA_PASTA_DO_PROJETO]` pelos dados corretos do seu projeto.)_

3.  **Abra o Projeto na IDE**:

    - No IntelliJ IDEA, selecione "Open" e importe a pasta do projeto. A IDE fará o download das dependências (como Gson) automaticamente.

4.  **Execute a Classe Principal**:

    - Encontre a classe principal (provavelmente `Principal.java`).
    - Execute o método `main` para iniciar a aplicação.
    - A aplicação irá interagir com você através do console, solicitando dados e exibindo os resultados.

---

### 👨‍💻 Autor

- [**Vinícius Lugli / Github: ViniciusLugli**]

---
