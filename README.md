# JpGames — API REST (POO Web II)

## Autor

**João Pedro Bohrer Monti**

Curso Superior de Tecnologia em Sistemas para Internet — Universidade Federal de Santa Maria (UFSM)

Disciplina: DPADP0346 — Programação Orientada a Objetos para Web II — Prof. Alencar Machado

---

## Sobre o projeto

O JpGames é uma loja virtual de jogos digitais. Na disciplina de POO Web I ele foi desenvolvido com Spring MVC, JSP e JDBC. Em POO Web II o sistema foi refatorado para uma **API REST** (sem frontend), com Spring Boot, JPA, Flyway, documentação Swagger, autenticação JWT e Docker.

## Diferenças entre POO Web I e POO Web II

A versão da Web I continua no histórico do repositório (tag `v1.0`). A tabela resume o que mudou na refatoração.

| Aspecto | POO Web I (`v1.0`) | POO Web II (esta versão) |
| --- | --- | --- |
| Tipo de aplicação | Site com telas (Spring MVC + JSP), empacotado como WAR | API REST sem frontend, empacotada como JAR e executada em contêiner |
| Framework | Spring MVC 6 configurado manualmente (`web.xml`, `WebAppInitializer`, `AppConfig`) | Spring Boot 3.3.2 com configuração automática |
| Acesso ao banco | JDBC puro com classes DAO e SQL escrito à mão (`ConexaoDB`) | Spring Data JPA/Hibernate com repositories e entidades mapeadas |
| Estrutura do banco | Script SQL executado manualmente (`script_banco.sql`) | Migrations versionadas com Flyway (V1 estrutura, V2 dados iniciais) e `ddl-auto=validate` |
| Camadas | Controller + DAO | Controller + Service (regras de negócio) + Repository, com DTOs de entrada e saída |
| Retorno | Páginas JSP e redirecionamentos | JSON com os códigos HTTP corretos (200, 201, 204, 400, 401, 403, 404, 409) e cabeçalho `Location` |
| Validação | Feita nos controllers/telas | Bean Validation nos DTOs (`@Valid`) e tratamento global de erros com `@RestControllerAdvice` |
| Autenticação | Login por sessão HTTP (`HttpSession`), com a senha comparada diretamente no SQL | Spring Security com JWT sem estado, perfis `admin` e `cliente` e senhas com BCrypt |
| Relacionamentos | Tabelas ligadas por consultas SQL | `@ManyToOne`, `@OneToMany` e muitos-para-muitos Usuário–Jogo (entidade `Biblioteca`) |
| Documentação | Nenhuma | Swagger UI (Springdoc OpenAPI) com exemplos e respostas de erro |
| Testes | Manuais, pelo navegador | Coleção Postman com 57 requisições e 79 asserções automatizadas |
| Execução | Servidor de aplicação instalado na máquina e banco configurado à mão | `docker compose up -d --build` sobe a API e o PostgreSQL |

Funcionalidades das telas da Web I que não fazem parte desta entrega (sem frontend): carrinho, checkout e a página "Minha conta". A parte de compra foi refeita como biblioteca do usuário, por meio dos endpoints `/api/biblioteca`.

---

## Links da entrega

- Repositório: https://github.com/PedroBMonti/pooWeb-ecommerce-jpGames
- Vídeo de apresentação: [LINK_DO_VIDEO](https://drive.google.com/file/d/1U_6bVblJrNHZEg0tnkuOYELDy8Gh2o3D/view?usp=sharing)

---

## Tecnologias

- Java 17 e Maven
- Spring Boot 3.3.2 (Web, Validation, Data JPA, Security)
- Hibernate / JPA com `@ManyToOne` (Jogo → Categoria), `@OneToMany` (Categoria → Jogos) e relação muitos-para-muitos entre Usuário e Jogo, mapeada pela entidade de associação `Biblioteca`
- PostgreSQL 16
- Flyway (migrations V1 e V2)
- Springdoc OpenAPI / Swagger UI 2.6.0
- Spring Security com JWT (biblioteca `java-jwt` 4.4.0) e senhas com BCrypt
- Docker e Docker Compose
- Postman (coleção de testes)

---

## Como executar

Pré-requisito: Docker Desktop instalado e em execução.

```bash
git clone https://github.com/PedroBMonti/pooWeb-ecommerce-jpGames.git
cd pooWeb-ecommerce-jpGames
docker compose up -d --build
```

Depois que subir (cerca de 10 segundos após o build):

- API: http://localhost:8080
- Swagger: http://localhost:8080/swagger-ui/index.html

O Flyway cria as tabelas e carrega os dados iniciais automaticamente na primeira execução.

Para parar: `docker compose down`. Para apagar também o banco e recomeçar do zero: `docker compose down -v`.

### Executar pela IDE

Suba só o banco com `docker compose up -d db` e rode a classe `JpGamesApplication`. Por padrão ela conecta em `localhost:5432`.

### Variáveis de ambiente

| Variável | Padrão | Uso |
| --- | --- | --- |
| `DB_URL` | `jdbc:postgresql://localhost:5432/jpgames` | URL do banco |
| `DB_USER` | `postgres` | Usuário do banco |
| `DB_PASSWORD` | `1234` | Senha do banco |
| `JWT_SECRET` | segredo de desenvolvimento | Chave usada para assinar os tokens JWT |

Em produção, defina `JWT_SECRET` e `DB_PASSWORD` com valores próprios.

---

## Usuário de teste

| Perfil | E-mail | Senha |
| --- | --- | --- |
| admin | `admin@jpgames.com` | `admin123` |

O admin é criado pela migration V2. Clientes se cadastram pelo endpoint público `POST /api/usuarios` (o perfil é sempre `cliente`).

---

## Autenticação (JWT)

1. Faça `POST /api/login` com `{"email": "...", "senha": "..."}` e copie o `token` da resposta.
2. Envie o token no cabeçalho `Authorization: Bearer <token>`.
3. No Swagger, clique em **Authorize** e cole apenas o token (sem a palavra Bearer).

O token vale 2 horas. Sem token ou com token inválido a API responde `401`; com um perfil sem permissão, `403`.

---

## Endpoints

| Método | Rota | Acesso |
| --- | --- | --- |
| POST | `/api/login` | Público |
| POST | `/api/usuarios` | Público (cadastro de cliente) |
| GET | `/api/usuarios/me` | Usuário logado |
| GET | `/api/usuarios`, `/api/usuarios/{id}` | Admin |
| PUT | `/api/usuarios/{id}` | Admin |
| DELETE | `/api/usuarios/{id}` | Admin |
| GET | `/api/categorias`, `/api/categorias/{id}` | Público |
| GET | `/api/categorias/{id}/jogos` | Público |
| POST, PUT, DELETE | `/api/categorias`, `/api/categorias/{id}` | Admin |
| GET | `/api/jogos`, `/api/jogos/{id}` | Público |
| POST, PUT, DELETE | `/api/jogos`, `/api/jogos/{id}` | Admin |
| GET | `/api/biblioteca`, `/api/biblioteca/{jogoId}` | Usuário logado (a própria biblioteca) |
| POST, DELETE | `/api/biblioteca/{jogoId}` | Usuário logado (adiciona ou remove um jogo) |

A documentação completa, com exemplos de requisição e resposta, está no Swagger.

### Regras de negócio e respostas de erro

- Dados inválidos: `400` com a lista de campos e mensagens.
- Recurso inexistente (ou categoria inexistente ao cadastrar um jogo): `404`.
- E-mail ou nome de categoria já cadastrado: `409`.
- Categoria que possui jogos não pode ser excluída: `409`.
- Jogo que está na biblioteca de algum usuário não pode ser excluído, e usuário com jogos na biblioteca não pode ser excluído: `409`.
- Adicionar à biblioteca um jogo que já está nela: `409`; jogo inexistente: `404`.
- As respostas de usuário nunca incluem a senha, que é guardada com BCrypt.

---

## Coleção do Postman

A coleção está em `postman/JpGames-API.postman_collection.json`, com 57 requisições e 79 asserções automatizadas. Ela faz os logins, guarda os tokens em variáveis e cobre os casos de sucesso e de erro (`400`, `401`, `403`, `404`, `409`).

No Postman: importe o arquivo e use **Run collection** com a API em execução.

Sem instalar o Postman, pelo Docker (Newman):

```bash
docker run --rm -v "$(pwd)/postman:/etc/newman" postman/newman run JpGames-API.postman_collection.json --env-var "baseUrl=http://host.docker.internal:8080"
```

---

## Estrutura do projeto

Dentro de `src/main/java`:

- `br/ufsm/jpgames`: `JpGamesApplication` (inicialização e configuração do Swagger)
- `controller/api`: controllers REST
- `service`: regras de negócio
- `repository`: repositórios Spring Data JPA
- `model`: entidades JPA
- `dto`: objetos de entrada e saída da API
- `security`: filtro JWT, geração do token e configuração do Spring Security
- `exception`: exceções e tratamento global de erros

Em `src/main/resources`: o `application.properties` e a pasta `db/migration`, com a V1 (estrutura) e a V2 (dados iniciais).

## Banco de dados

Os dumps do banco da Web I estão no histórico do repositório. A Web II usa as migrations do Flyway (V1 e V2) como banco oficial da entrega.

As tabelas `usuario`, `categoria`, `jogo` e `biblioteca` são criadas pela migration V1. A V2 insere o usuário admin, cinco categorias e três jogos de exemplo. A tabela `biblioteca` liga usuário e jogo (muitos-para-muitos), guarda a data de compra e tem `UNIQUE (usuario_id, jogo_id)`. Por ter colunas além das duas chaves, ela é mapeada como entidade de associação (`Biblioteca`, com dois `@ManyToOne`), e não como `@ManyToMany` simples.
