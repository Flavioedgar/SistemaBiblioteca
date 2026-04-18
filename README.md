# 📖 Sistema de Gerenciamento de Biblioteca (Java Backend)

Este projeto é uma aplicação robusta de console desenvolvida para gerenciar o fluxo operacional de uma biblioteca. 
O foco principal foi aplicar conceitos avançados de **Orientação a Objetos (POO)** e a separação de responsabilidades através do padrão **DAO/Repository**,
integrando a linguagem Java com persistência em dados reais via **MySQL**.

---

## 🛠️ Arquitetura e Organização

O projeto foi dividido em pacotes para facilitar a manutenção e escalabilidade:

* **`SistemaBiblioteca.Dominio`**: Contém as entidades de negócio (Livro, Cliente, Emprestimo). Aqui são definidas as regras de como os dados se comportam.
* **`SistemaBiblioteca.Persistencia`**: Camada responsável pela comunicação com o banco de dados. Implementa o padrão Repository, isolando o código SQL da lógica principal.
* **`SistemaBiblioteca.Main`**: Interface de linha de comando que gerencia a interação com o usuário.

---

## ⚙️ Funcionalidades Detalhadas

### 1. Gestão de Livro (Livros)
* **Cadastro Inteligente:** Armazena título, autor, ano de publicação e quantidade em estoque.
* **Controle de Inventário:** Listagem em tempo real de todos os títulos disponíveis.
* **Manutenção de Dados:** Permite atualizar informações de livros existentes ou removê-los do catálogo.

### 2. Gestão de Usuários (Clientes)
* **Base de Dados de Clientes:** Registro completo com nome, e-mail e telefone para contato.
* **Rastreabilidade:** Cada cliente possui um ID único, essencial para o histórico de movimentações.

### 3. Fluxo de Empréstimos e Devoluções (Lógica de Negócio)
* **Validação de Estoque:** O sistema verifica automaticamente se há exemplares disponíveis antes de realizar um empréstimo.
* **Baixa Automática:** Ao realizar um empréstimo, o sistema reduz uma unidade do estoque do livro.
* **Estorno de Estoque:** Ao registrar uma devolução, o livro retorna automaticamente ao inventário disponível.
* **Estados do Empréstimo:** Controle através de Status (ATIVO, DEVOLVIDO, ATRASADO).

---

## 💻 Tecnologias e Conceitos Aplicados

* **Java SE 17:** Uso de `LocalDate`, `Listas Generics` e `Streams`.
* **MySQL 8.0:** Modelagem de dados relacional com Chaves Estrangeiras (Foreign Keys).
* **JDBC (Driver Connector/J):** Manipulação de `PreparedStatement` para evitar **SQL Injection** e garantir segurança.
* **Generics:** Interface de Repositório Genérica para padronizar o CRUD.

---

## 🚀 Como Executar o Projeto

1.  **Banco de Dados:**
    * Crie o schema `biblioteca` no seu MySQL.
    * Execute o script localizado em `/src/script.sql`.
2.  **Configuração da IDE:**
    * Importe o projeto no IntelliJ IDEA.
    * Adicione o `mysql-connector-j.jar` em `Project Structure > Libraries`.
3.  **Ajuste de Conexão:**
    * No arquivo `FabricaConexao.java`, insira seu usuário e senha do MySQL.
4.  **Execução:**
    * Rode a classe `Main.java` e utilize o menu numérico no console.

---

## 📈 Próximos Passos (Roadmap)

- [ ] Implementar busca de livros por título ou autor.
- [ ] Criar sistema de multas para devoluções em atraso.
- [ ] Migrar a interface para uma API REST com Spring Boot.

---

## 👤 Desenvolvedor

**Flavio Junior**
Estudante de Análise e Desenvolvimento de Sistemas (ADS). Atualmente focado em transição de carreira para o desenvolvimento Backend com Java.

[![LinkedIn](https://img.shields.io/badge/LinkedIn-0077B5?style=for-the-badge&logo=linkedin&logoColor=white)](https://www.linkedin.com/in/SEU-PERFIL)
[![GitHub](https://img.shields.io/badge/GitHub-100000?style=for-the-badge&logo=github&logoColor=white)](https://github.com/flavioedgar)
