# Biblioteca: CRUD de livros em Java puro

> **Aviso:** o código deste projeto foi desenvolvido **sem auxílio de Inteligência Artificial**, com **propósitos educacionais**. O objetivo foi praticar os fundamentos de Java, HTTP, JDBC e JSON, sem frameworks e sem atalhos.

## Sobre o projeto

Backend de um CRUD (cadastrar, listar, buscar, alterar e apagar) de livros, escrito em Java puro:

- **Servidor HTTP** com `com.sun.net.httpserver.HttpServer`, que já vem no JDK (sem Spring nem outro framework).
- **Parser de JSON feito à mão** (`ConversorLivro`), sem bibliotecas como Jackson ou Gson.
- **Persistência em MySQL** via JDBC (`mysql-connector-j`).
- **Padrão Repository**: a interface `Repository` tem duas implementações, uma com banco de dados (`RepositoryBanco`) e outra em memória (`RepositoryLista`).

### Estrutura

| Arquivo | Responsabilidade |
|---|---|
| `src/Start.java` | Ponto de entrada. Sobe o servidor na porta `9000`. Também tem um menu de terminal (`iniciarMenu`), que não é chamado por padrão. |
| `src/RequestHandler.java` | Recebe as requisições HTTP e envia cada rota para o método que a trata. |
| `src/ResponseDTO.java` | Guarda o corpo e o código de status da resposta. |
| `src/Livro.java` | Modelo de livro (`id`, `titulo`, `genero`, `paginas`). |
| `src/ConversorLivro.java` | Converte `Livro` para JSON e JSON para `Livro`, além de listas de livros. |
| `src/Repository.java` | Interface com as operações do CRUD. |
| `src/RepositoryBanco.java` | Implementação com MySQL. |
| `src/RepositoryLista.java` | Implementação em memória, com `ArrayList`. |
| `src/TesteMySQL.java` | Classe auxiliar usada para testar a conexão com o banco. |

## Pré-requisitos

- **JDK 21 ou superior** (o código usa `List.getLast()`, que existe a partir do Java 21).
- **MySQL** rodando em `localhost:3306`.
- **MySQL Connector/J 9.7.0** (`mysql-connector-j-9.7.0.jar`). O projeto do IntelliJ procura o jar em `../jdbc/mysql-connector-j-9.7.0.jar`, ou seja, numa pasta `jdbc` ao lado da pasta do projeto. Ele pode ser baixado em <https://dev.mysql.com/downloads/connector/j/> (escolha "Platform Independent").

## Como subir

### 1. Criar o banco de dados

No MySQL, execute:

```sql
CREATE DATABASE livros;

USE livros;

CREATE TABLE livros (
    id                INT AUTO_INCREMENT PRIMARY KEY,
    titulo            VARCHAR(255) NOT NULL,
    numero_de_paginas INT,
    genero            VARCHAR(100)
);
```

### 2. Configurar as variáveis de ambiente

As credenciais do banco não ficam no código. Elas são lidas das variáveis de ambiente `MYSQL_USER` e `MYSQL_PASSWORD`.

**Windows (PowerShell):**
```powershell
$env:MYSQL_USER = "seu_usuario"
$env:MYSQL_PASSWORD = "sua_senha"
```

**Linux/macOS:**
```bash
export MYSQL_USER=seu_usuario
export MYSQL_PASSWORD=sua_senha
```

> No IntelliJ, as variáveis podem ser definidas em *Run > Edit Configurations... > Environment variables*.

### 3. Executar

#### Pelo IntelliJ IDEA

1. Abra a pasta do projeto no IntelliJ.
2. Confirme que o jar do conector está em `../jdbc/mysql-connector-j-9.7.0.jar`. Se estiver em outro lugar, ajuste em *File > Project Structure > Libraries*.
3. Configure as variáveis de ambiente (passo 2) na configuração de execução.
4. Execute a classe `Start`.

#### Pelo terminal

Na pasta do projeto:

**Windows:**
```powershell
javac -cp ..\jdbc\mysql-connector-j-9.7.0.jar -d out src\*.java
java -cp "out;..\jdbc\mysql-connector-j-9.7.0.jar" Start
```

**Linux/macOS:**
```bash
javac -cp ../jdbc/mysql-connector-j-9.7.0.jar -d out src/*.java
java -cp "out:../jdbc/mysql-connector-j-9.7.0.jar" Start
```

Se tudo der certo, o terminal mostra:

```
Servidor iniciado
```

A API fica disponível em `http://localhost:9000`.

## Endpoints

| Método | Rota | Descrição | Sucesso |
|---|---|---|---|
| `GET` | `/livros/buscar-todos` | Lista todos os livros | `200` + JSON (array) |
| `GET` | `/livros/buscar?id={id}` | Busca um livro pelo id | `200` + JSON / `404` |
| `POST` | `/livros/salvar` | Cadastra um livro (JSON no corpo) | `200` |
| `PUT` | `/livros/alterar?id={id}` | Altera um livro (JSON no corpo) | `200` / `404` |
| `DELETE` | `/livros/deletar?id={id}` | Apaga um livro | `200` / `404` |

Rotas que precisam de `id` respondem `400` quando o parâmetro não é informado. Rotas inexistentes respondem `404`, e erros inesperados respondem `500`.

### Formato do JSON

```json
{"titulo": "Dom Casmurro", "genero": "Romance", "paginas": 256}
```

### Exemplos com `curl`

```bash
# Cadastrar
curl -X POST http://localhost:9000/livros/salvar -d "{\"titulo\": \"Dom Casmurro\", \"genero\": \"Romance\", \"paginas\": 256}"

# Listar todos
curl http://localhost:9000/livros/buscar-todos

# Buscar por id
curl "http://localhost:9000/livros/buscar?id=1"

# Alterar
curl -X PUT "http://localhost:9000/livros/alterar?id=1" -d "{\"titulo\": \"Dom Casmurro\", \"genero\": \"Classico\", \"paginas\": 300}"

# Apagar
curl -X DELETE "http://localhost:9000/livros/deletar?id=1"
```

> No PowerShell, use `curl.exe` em vez de `curl`. Sem o `.exe`, o PowerShell chama o alias `Invoke-WebRequest`, que aceita outros parâmetros.

## Limitações conhecidas

Como o projeto é de estudo, algumas soluções são propositalmente simples:

- O parser de JSON não aceita valores com vírgula (`,`) ou dois-pontos (`:`), nem objetos aninhados.
- As queries SQL são montadas por concatenação de strings. Em produção, o certo é usar `PreparedStatement` para evitar SQL Injection.
- A URL do banco (`jdbc:mysql://localhost:3306/livros`) está fixa no código.
