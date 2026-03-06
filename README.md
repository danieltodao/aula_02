# Sistema de Estudantes

API REST simples desenvolvida em Spring Boot para consulta de informações de estudantes e cursos.

## Endpoints

### Informações do sistema
GET /api/sistema/info

### Listar cursos
GET /api/cursos

### Buscar curso por ID
GET /api/cursos/{id}

Exemplo:
http://localhost:8080/api/cursos/1

### Buscar estudante por matrícula
GET /api/estudantes/{matricula}

Exemplo:
http://localhost:8080/api/estudantes/2024001

### Endpoint criativo - buscar estudantes por curso
GET /api/estudantes/curso/{curso}

Exemplo:
http://localhost:8080/api/estudantes/curso/software

## Como executar

1. Clonar o repositório
2. Abrir no IntelliJ
3. Rodar a classe DemoApplication

## Autor

Daniel Henrique Todão  
Matrícula: 03