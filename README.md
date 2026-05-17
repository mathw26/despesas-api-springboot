# 💰 API REST de Controle de Despesas

Projeto backend desenvolvido com Java + Spring Boot para gerenciamento de despesas financeiras utilizando arquitetura RESTful, integração com Oracle SQL e operações CRUD completas.

---

## 🚀 Tecnologias Utilizadas

- Java 26
- Spring Boot
- Spring Web
- Spring Data JPA
- Hibernate
- Oracle SQL
- Maven
- IntelliJ IDEA

---

## 📚 Conceitos Aplicados

- API RESTful
- CRUD completo
- Arquitetura em camadas
- Injeção de Dependência
- JPA/Hibernate
- Mapeamento de entidades
- Manipulação de JSON
- Integração com banco Oracle
- HTTP Status Code
- Repository Pattern

---

## 📂 Estrutura do Projeto

```bash
src/main/java/br/com/fiap/despesas
│
├── controller
│   └── DespesaController.java
│
├── service
│   └── DespesaService.java
│
├── repository
│   └── DespesaRepository.java
│
├── model
│   └── Despesa.java
│
└── DespesaApplication.java
```

---

# 🔄 Fluxo da Aplicação

```text
Cliente → Controller → Service → Repository → Banco de Dados
```

- **Controller** → recebe requisições HTTP
- **Service** → aplica regras de negócio
- **Repository** → realiza operações no banco
- **Oracle SQL** → persistência dos dados

---

# 📌 Endpoints da API

## ➕ Criar Despesa

```http
POST /api/despesas
```

### JSON

```json
{
  "nome": "Internet",
  "valor": 120.00,
  "dataDespesa": "2026-05-16"
}
```

---

## 📄 Buscar Todas as Despesas

```http
GET /api/despesas
```

---

## 🔍 Buscar Despesa por ID

```http
GET /api/despesas/{id}
```

Exemplo:

```http
GET /api/despesas/1
```

---

## ✏️ Atualizar Despesa

```http
PUT /api/despesas/{id}
```

---

## ❌ Excluir Despesa

```http
DELETE /api/despesas/{id}
```

---

# 🛠️ Funcionalidades

- Cadastro de despesas
- Listagem de despesas
- Busca por ID
- Atualização de registros
- Exclusão de despesas
- Persistência em banco Oracle

---

# 🧠 Aprendizados no Projeto

Durante o desenvolvimento deste projeto foram praticados conceitos importantes do ecossistema Java backend, como:

- Criação de APIs REST
- Estruturação de projetos Spring Boot
- Integração com banco de dados Oracle
- Uso de Hibernate/JPA
- Organização em camadas
- Manipulação de requisições HTTP
- Conversão JSON ↔ Java Objects

---

# ⚠️ Projeto em Desenvolvimento

Este projeto continua em evolução e novos recursos serão adicionados futuramente, como:

- DTOs
- Validações com Bean Validation
- Swagger/OpenAPI
- Tratamento global de exceções
- Paginação
- Autenticação JWT
- Testes unitários

---

# 👨‍💻 Autor

Desenvolvido por Matheus Wesley

- Estudante de Análise e Desenvolvimento de Sistemas — FIAP
- Focado em Backend Java + Spring Boot
- Em transição para desenvolvimento Fullstack
