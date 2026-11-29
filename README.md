# 👥 CRUD de Pessoas — Jakarta EE + JDBC

[![Java](https://img.shields.io/badge/Java-21-007396?style=for-the-badge&logo=openjdk&logoColor=white)](https://openjdk.org/)
[![Jakarta EE](https://img.shields.io/badge/Jakarta_EE-10-FF6D00?style=for-the-badge&logo=jakartaee&logoColor=white)](https://jakarta.ee/)
[![Maven](https://img.shields.io/badge/Maven-C71A36?style=for-the-badge&logo=apachemaven&logoColor=white)](https://maven.apache.org/)
[![MySQL](https://img.shields.io/badge/MySQL-4479A1?style=for-the-badge&logo=mysql&logoColor=white)](https://www.mysql.com/)
[![Tomcat](https://img.shields.io/badge/Tomcat-10.1-F8DC75?style=for-the-badge&logo=apachetomcat&logoColor=black)](https://tomcat.apache.org/)

> Aplicação web **Jakarta EE** com um CRUD completo de pessoas (**C**adastrar, **C**onsultar, **E**ditar e E**x**cluir), usando **Servlets + JSP** nas telas, **JDBC** com **pool de conexões HikariCP** para o banco e **BCrypt** para hash de senha. Inclui um endpoint **REST (JAX-RS)** de exemplo.

---

## 📋 Sobre o projeto

Projeto didático que demonstra, na prática, os fundamentos de uma aplicação web Java "clássica" bem feita: o padrão **MVC com Servlets**, acesso a banco com **JDBC + prepared statements** (prevenindo SQL Injection), **pool de conexões** para eficiência e **armazenamento seguro de senhas** com BCrypt. É empacotado como **WAR** e roda em qualquer Tomcat 10.1+.

## ✨ Funcionalidades

- **Cadastrar** pessoa (com confirmação de senha e hash BCrypt)
- **Consultar** todas as pessoas cadastradas
- **Editar** nome e e-mail
- **Excluir** registro com confirmação
- Endpoint **REST (JAX-RS)** de exemplo

## 🧰 Stack

| Camada | Tecnologias |
|---|---|
| **Linguagem** | Java 21 |
| **Web** | Jakarta EE (Servlet 6, JSP, JSTL, CDI, JAX-RS) |
| **Banco** | MySQL / MariaDB · MySQL Connector/J |
| **Pool de conexões** | HikariCP |
| **Segurança** | jBCrypt (hash de senha) |
| **Build & Deploy** | Maven (`war`) · Apache Tomcat 10.1+ (via plugin Cargo) |

## 🗂️ Estrutura

```
NewProject004/
├── pom.xml
├── script.sql                         # cria o banco tomcat_database e a tabela pessoa
├── src/main/java/
│   ├── classes/Pessoa.java            # modelo + DAO (prepared statements + BCrypt)
│   ├── utils/Conexao.java             # pool de conexões HikariCP
│   └── com/example/newproject004/
│       ├── PessoaServlet.java         # controller MVC (@WebServlet "/pessoas")
│       ├── HelloApplication.java      # @ApplicationPath "/api"
│       └── HelloResource.java         # recurso REST @Path "/hello-world"
└── src/main/webapp/
    ├── index.html                     # menu inicial
    └── WEB-INF/views/                 # JSPs do CRUD
```

## ✅ Pré-requisitos

- **JDK 21**
- **MySQL** ou **MariaDB** em execução
- (opcional) IntelliJ IDEA ou outra IDE

## ▶️ Como rodar

### 1. Criar o banco de dados
Execute o [`script.sql`](script.sql) — ele cria o banco `tomcat_database` e a tabela `pessoa`:

```bash
mysql -u root -p < script.sql
```

### 2. Configurar a conexão
Ajuste as credenciais no [`src/main/java/utils/Conexao.java`](src/main/java/utils/Conexao.java) conforme o seu ambiente (a conexão é montada via **HikariCP**):

```java
config.setJdbcUrl("jdbc:mysql://localhost:3306/tomcat_database");
config.setUsername("root");
config.setPassword("");  // a sua senha do MySQL, se houver
```

### 3. Executar (Tomcat embutido via Cargo — recomendado)
Não precisa instalar o Tomcat à parte: o plugin **Cargo** baixa o Tomcat 10.1 e sobe a aplicação. Na raiz do projeto:

```bash
./mvnw package cargo:run        # Linux / macOS / WSL
mvnw.cmd package cargo:run      # Windows
```

Quando aparecer `Press Ctrl-C to stop the container`, acesse:

| O quê | URL |
|---|---|
| 🖥️ CRUD de pessoas | http://localhost:8080/NewProject004/pessoas |
| 🏠 Página inicial | http://localhost:8080/NewProject004/ |
| 🔌 Endpoint REST | http://localhost:8080/NewProject004/api/hello-world |

Para parar: **Ctrl+C**.

## 🧩 Destaques técnicos

- **MVC com Servlet** — o `PessoaServlet` centraliza as ações (`?acao=novo|editar|excluir`) e encaminha para as JSPs; a lógica fica fora das telas.
- **Pool de conexões (HikariCP)** — conexões reaproveitadas em vez de abrir/fechar a cada request (performance + estabilidade).
- **Prepared statements** — todo acesso ao banco é parametrizado, **prevenindo SQL Injection**.
- **BCrypt** — senhas gravadas sempre como **hash** (nunca em texto puro), com verificação segura no login.
- **JAX-RS** — um recurso REST de exemplo convivendo com o CRUD web, mostrando duas abordagens no mesmo WAR.

## 🔒 Segurança (projeto didático)

- Senhas com **hash BCrypt**.
- Acesso ao banco via **prepared statements**.
- As credenciais do banco estão no código apenas por simplicidade; em produção o ideal é usar **variáveis de ambiente** ou um **DataSource** configurado no servidor.
- `root` sem senha serve apenas para **desenvolvimento local**.

## 📄 Licença

Distribuído sob a licença **MIT**. Veja [`LICENSE`](LICENSE) para mais detalhes.

## 👤 Autor

**Santhiago** · [GitHub](https://github.com/santhiago3434)