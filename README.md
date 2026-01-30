# API de Cadastro de Usuários - Spring Boot

API REST desenvolvida em **Java com Spring Boot** para gerenciamento de usuários, utilizando boas práticas como **DTO**, **Service Layer**, **JPA Repository** e **padrão REST**.

---

## Tecnologias Utilizadas

- Java 17+
- Spring Boot
- Spring Web
- Spring Data JPA
- Hibernate
- Lombok
- Banco de dados: H2 / MySQL / PostgreSQL (configurável)
- Maven

---

## Estrutura do Projeto

```
br.com.usuario.rian
 ├── controller
 │    └── UsuarioController.java
 ├── dto
 │    ├── UsuarioRequestDTO.java
 │    └── UsuarioResponseDTO.java
 ├── model
 │    └── Usuario.java
 ├── repository
 │    └── UsuarioRepository.java
 └── service
      └── UsuarioService.java
```

---

## Funcionalidades

- Cadastrar usuário  
- Buscar usuário por ID  
- Atualizar usuário  
- Deletar usuário  
- Uso de DTO para segurança e organização  

---

## Padrão DTO

### UsuarioRequestDTO

```json
{
  "nome": "Rian",
  "email": "rian@email.com",
  "senha": "123456"
}
```

### UsuarioResponseDTO

```json
{
  "id": 1,
  "nome": "Rian",
  "email": "rian@email.com"
}
```

---

## Endpoints da API

### Cadastrar Usuário

**POST** `/api/usuario`

---

### Buscar Usuário por ID

**GET** `/api/usuario?id=1`

---

### Atualizar Usuário

**PUT** `/api/usuario?id=1`

---

### Deletar Usuário

**DELETE** `/api/usuario?id=1`

---

## Como Executar

```bash
git clone https://github.com/Rian-dev-cod/api-usuario-spring-boot.git
cd seu-repositorio
mvn spring-boot:run
```

---


Projeto criado para fins de estudo e aprendizado.
