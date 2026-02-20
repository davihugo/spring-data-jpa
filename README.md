# 📚 Bookstore API - Spring Data JPA

Uma API RESTful completa para gerenciamento de livraria, desenvolvida com Spring Boot e Spring Data JPA, demonstrando relacionamentos JPA e boas práticas de desenvolvimento.

## 🚀 Tecnologias

- **Java 21**
- **Spring Boot 3.3.0**
- **Spring Data JPA**
- **PostgreSQL**
- **Maven**
- **Bean Validation**

## 📋 Funcionalidades

### Entidades e Relacionamentos

- **Book (Livro)**: Entidade principal com título único
- **Author (Autor)**: Relacionamento Many-to-Many com Book
- **Publisher (Editora)**: Relacionamento One-to-Many com Book
- **Review (Avaliação)**: Relacionamento One-to-One com Book

### Endpoints Disponíveis

#### 📖 Books (`/bookstore/books`)
- `GET /bookstore/books` - Lista todos os livros
- `GET /bookstore/books/{id}` - Busca livro por ID
- `GET /bookstore/books/title/{title}` - Busca livro por título
- `GET /bookstore/books/publisher/{publisherId}` - Lista livros por editora
- `POST /bookstore/books` - Cria novo livro
- `PUT /bookstore/books/{id}` - Atualiza livro existente
- `DELETE /bookstore/books/{id}` - Remove livro

#### ✍️ Authors (`/bookstore/authors`)
- `GET /bookstore/authors` - Lista todos os autores
- `GET /bookstore/authors/{id}` - Busca autor por ID
- `POST /bookstore/authors` - Cria novo autor
- `PUT /bookstore/authors/{id}` - Atualiza autor
- `DELETE /bookstore/authors/{id}` - Remove autor

#### 🏢 Publishers (`/bookstore/publishers`)
- `GET /bookstore/publishers` - Lista todas as editoras
- `GET /bookstore/publishers/{id}` - Busca editora por ID
- `POST /bookstore/publishers` - Cria nova editora
- `PUT /bookstore/publishers/{id}` - Atualiza editora
- `DELETE /bookstore/publishers/{id}` - Remove editora

#### ⭐ Reviews (`/bookstore/reviews`)
- `GET /bookstore/reviews` - Lista todas as avaliações
- `GET /bookstore/reviews/{id}` - Busca avaliação por ID
- `POST /bookstore/reviews` - Cria nova avaliação
- `PUT /bookstore/reviews/{id}` - Atualiza avaliação
- `DELETE /bookstore/reviews/{id}` - Remove avaliação

## 🛠️ Configuração e Instalação

### Pré-requisitos

- Java 21 ou superior
- PostgreSQL 12 ou superior
- Maven 3.6 ou superior

### Configuração do Banco de Dados

1. Crie um banco de dados PostgreSQL:
```sql
CREATE DATABASE "bookstore-jpa";
```

2. Configure as credenciais em `src/main/resources/application.properties`:
```properties
spring.datasource.url=jdbc:postgresql://localhost:5432/bookstore-jpa
spring.datasource.username=seu_usuario
spring.datasource.password=sua_senha
```

### Executando a Aplicação

1. Clone o repositório:
```bash
git clone <url-do-repositorio>
cd spring-data-jpa
```

2. Execute com Maven:
```bash
mvnw spring-boot:run
```

Ou compile e execute o JAR:
```bash
mvnw clean package
java -jar target/jpa-0.0.1-SNAPSHOT.jar
```

A aplicação estará disponível em: `http://localhost:8080`

## 📝 Exemplos de Uso

### Criar um Autor
```bash
POST http://localhost:8080/bookstore/authors
Content-Type: application/json

{
  "name": "J.K. Rowling"
}
```

### Criar uma Editora
```bash
POST http://localhost:8080/bookstore/publishers
Content-Type: application/json

{
  "name": "Bloomsbury Publishing"
}
```

### Criar um Livro com Avaliação
```bash
POST http://localhost:8080/bookstore/books
Content-Type: application/json

{
  "title": "Harry Potter and the Philosopher's Stone",
  "publisherId": "uuid-da-editora",
  "authorIds": ["uuid-do-autor"],
  "reviewComment": "An amazing magical adventure!"
}
```

### Listar Todos os Livros
```bash
GET http://localhost:8080/bookstore/books
```

### Buscar Livro por Título
```bash
GET http://localhost:8080/bookstore/books/title/Harry Potter and the Philosopher's Stone
```

### Atualizar um Livro
```bash
PUT http://localhost:8080/bookstore/books/{id}
Content-Type: application/json

{
  "title": "Harry Potter - Updated",
  "publisherId": "uuid-da-editora",
  "authorIds": ["uuid-do-autor"],
  "reviewComment": "Still amazing!"
}
```

## 🏗️ Arquitetura

### Estrutura do Projeto
```
src/
├── main/
│   ├── java/com/bookstore/jpa/
│   │   ├── controllers/      # Controladores REST
│   │   ├── dtos/             # Data Transfer Objects
│   │   ├── exceptions/       # Exceções customizadas
│   │   ├── models/           # Entidades JPA
│   │   ├── repositories/     # Repositórios Spring Data
│   │   └── services/         # Camada de serviço
│   └── resources/
│       ├── application.properties
│       └── application-dev.properties
```

### Padrões Implementados

- **DTO Pattern**: Separação entre entidades e objetos de transferência
- **Repository Pattern**: Abstração de acesso a dados
- **Service Layer**: Lógica de negócio isolada
- **Exception Handling**: Tratamento centralizado de exceções
- **Bean Validation**: Validação de dados de entrada
- **Transactional Management**: Gerenciamento de transações

## 🔒 Validações

Todas as entradas são validadas usando Bean Validation:

- **Book**: Título obrigatório, pelo menos um autor, editora e avaliação obrigatórios
- **Author**: Nome obrigatório e único
- **Publisher**: Nome obrigatório e único
- **Review**: Comentário obrigatório

## 🚨 Tratamento de Erros

A API retorna respostas padronizadas para erros:

```json
{
  "timestamp": "2024-02-20T15:30:00",
  "status": 404,
  "error": "Not Found",
  "message": "Book not found with id: abc-123",
  "path": "/bookstore/books/abc-123"
}
```

### Códigos de Status HTTP

- `200 OK` - Operação bem-sucedida
- `201 Created` - Recurso criado com sucesso
- `400 Bad Request` - Dados de entrada inválidos
- `404 Not Found` - Recurso não encontrado
- `500 Internal Server Error` - Erro interno do servidor

## 🧪 Testando a API

Você pode usar ferramentas como:
- **Postman**
- **Insomnia**
- **cURL**
- **HTTPie**

Ou importar a collection do Postman (se disponível).

## 📚 Relacionamentos JPA

### One-to-One
- Book ↔ Review (bidirecional)

### One-to-Many / Many-to-One
- Publisher → Books (bidirecional)

### Many-to-Many
- Book ↔ Authors (bidirecional)

## 🔧 Configurações Adicionais

### Perfil de Desenvolvimento
Para usar o perfil de desenvolvimento com logs detalhados:
```bash
mvnw spring-boot:run -Dspring-boot.run.profiles=dev
```

### Propriedades Importantes
- `spring.jpa.hibernate.ddl-auto=update` - Atualiza schema automaticamente
- `spring.jpa.show-sql=true` - Exibe SQL no console (dev)
- `server.port=8080` - Porta da aplicação

## 🤝 Contribuindo

Contribuições são bem-vindas! Sinta-se à vontade para:
1. Fazer fork do projeto
2. Criar uma branch para sua feature (`git checkout -b feature/AmazingFeature`)
3. Commit suas mudanças (`git commit -m 'Add some AmazingFeature'`)
4. Push para a branch (`git push origin feature/AmazingFeature`)
5. Abrir um Pull Request

## 📄 Licença

Este projeto é livre para uso educacional e demonstração.

## 👤 Autor

Desenvolvido como projeto de demonstração de Spring Data JPA e boas práticas de desenvolvimento.

---

⭐ Se este projeto foi útil para você, considere dar uma estrela!
