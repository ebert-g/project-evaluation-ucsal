import os

readme_content = """# ProfEvalu - UCSAL Professor Evaluation System

Sistema de avaliação de professores para estudantes da UCSAL, desenvolvido com **Spring Boot**, **PostgreSQL** e **Docker**.

## 🚀 Tecnologias Utilizadas
* **Java 21**
* **Spring Boot 4.0**
* **Spring Data JPA** (Persistência de dados)
* **Lombok** (Productividade com Annotations)
* **PostgreSQL** (Banco de dados relacional)
* **Docker & Docker Compose** (Containerização)

## 🛠️ Arquitetura e Regras de Negócio
O sistema foi construído seguindo o padrão de camadas (Controller, Service, Repository, Model):

1.  **Authentication**: Apenas e-mails `@ucsal.edu.br` podem realizar login. O sistema realiza auto-cadastro caso o e-mail seja válido e novo.
2.  **Professors**: Listagem de professores com foto e média de avaliação atualizada em tempo real.
3.  **Evaluations**:
    * Cada aluno pode avaliar um professor apenas uma vez.
    * Se o aluno avaliar novamente o mesmo professor, o sistema atualiza a nota anterior.
    * O cálculo da média (`avgEvaluation`) do professor é disparado automaticamente a cada novo voto.

## 📋 Endpoints da API

### Auth
* `POST /api/auth/login` - Realiza login ou cadastro via e-mail institucional.

### Professors
* `GET /api/professors` - Retorna a lista de todos os professores e suas médias.

### Evaluations
* `POST /api/evaluations` - Registra ou atualiza um voto (Score de 1 a 5).
  ```json
  {
    "student": { "id": 1 },
    "professor": { "id": 1 },
    "score": 5
  }