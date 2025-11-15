# 🏛️ Documento de Arquitetura - Sistema de Chamados

Este documento descreve a arquitetura técnica, o modelo de dados e os padrões de design adotados para o Sistema de Chamados.

---

## 1. Arquitetura de Software: RESTful API (Camadas)

O sistema seguirá uma arquitetura em **3 Camadas (Layers)**, padrão em aplicações Spring Boot, para garantir a separação de responsabilidades (Separation of Concerns).

1.  **Camada de Controle (`Controller`)**
    * **Responsabilidade:** Expor a API REST para o mundo externo (front-end, mobile, etc.).
    * **Tarefas:** Receber requisições HTTP (JSON), validar dados de entrada (DTOs) e orquestrar a chamada para a camada de serviço. Não contém regras de negócio.
    * **Exemplo:** `ChamadoController.java`

2.  **Camada de Serviço (`Service`)**
    * **Responsabilidade:** Conter toda a **lógica de negócio** (business logic) do sistema.
    * **Tarefas:** Orquestrar transações, validar regras de negócio (ex: "um técnico não pode fechar um chamado que não é dele"), e coordenar o acesso aos dados.
    * **Exemplo:** `ChamadoService.java`

3.  **Camada de Repositório (`Repository`)**
    * **Responsabilidade:** Abstrair o acesso ao banco de dados (CRUD).
    * **Tarefas:** Utilizar a interface do Spring Data JPA para buscar, salvar, atualizar e deletar entidades no banco.
    * **Exemplo:** `ChamadoRepository.java`



---

## 2. Modelo de Dados (Banco de Dados)

O modelo de dados foi projetado para atender aos requisitos de forma normalizada, minimizando redundância e garantindo a integridade dos dados.

### Diagrama Entidade-Relacionamento (ER) Simulado

(Este documento descreve o que estaria em um `modelo_ER.png` real)

* **Tabela: `usuarios`**
    * `id` (PK, Serial): Chave primária.
    * `nome` (Varchar): Nome do usuário.
    * `email` (Varchar, Unique): Email para login.
    * `senha` (Varchar): Hash da senha (bcrypt).
    * `perfil` (Varchar): Tipo de usuário (ADMIN, TECNICO, FUNCIONARIO).

* **Tabela: `chamados`**
    * `id` (PK, Serial): Chave primária.
    * `titulo` (Varchar): Título do chamado.
    * `descricao` (Text): Detalhes do problema.
    * `status` (Varchar): (ABERTO, EM_ANDAMENTO, FECHADO).
    * `prioridade` (Varchar): (BAIXA, MEDIA, ALTA).
    * `data_abertura` (Timestamp): Data de criação.
    * `data_fechamento` (Timestamp): Data de resolução.
    * `solicitante_id` (FK): Chave estrangeira para `usuarios(id)`.
    * `tecnico_id` (FK): Chave estrangeira para `usuarios(id)`, pode ser nula.

### Relacionamentos

* **`usuarios` 1 : N `chamados` (como Solicitante):** Um usuário (funcionário) pode abrir *vários* chamados.
* **`usuarios` 1 : N `chamados` (como Técnico):** Um usuário (técnico) pode ser responsável por *vários* chamados.

---

## 3. Padrões de Design e Boas Práticas

* **DTO (Data Transfer Object):** Será usado para transferir dados entre as camadas `Controller` e `Service`, evitando expor as entidades JPA (modelo de dados) diretamente na API.
* **Injeção de Dependência (DI):** Usada extensivamente pelo Spring para gerenciar a criação de objetos (`Services`, `Repositories`).
* **SOLID:** O design das classes de serviço seguirá os princípios SOLID, especialmente a Responsabilidade Única (SRP).