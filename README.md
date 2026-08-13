# Projeto AlgaWorks - Gerenciador de Contatos

> 📚 Projeto Acadêmico desenvolvido com Spring Boot

## 📋 Sobre o Projeto

Este é um projeto acadêmico desenvolvido como parte dos estudos em desenvolvimento web com **Spring Boot**. O objetivo é criar uma aplicação simples de gerenciamento de contatos, permitindo criar, listar e gerenciar informações de contatos através de uma interface web intuitiva.

## 🛠️ Tecnologias Utilizadas

### Backend
- **Java 25** - Linguagem de programação
- **Spring Boot 4.1.0** - Framework web
  - **Spring Web MVC** - Controladores e roteamento
  - **Thymeleaf** - Template engine para renderizar views HTML

### Frontend
- **HTML5** - Marcação
- **CSS3** - Estilização (arquivo `estilo.css`)

### Build & Dependências
- **Maven 3.x** - Gerenciador de dependências e build
- **JDK 25** - Java Development Kit

## 📁 Estrutura do Projeto

```
projeto-algaWorks/
├── src/
│   ├── main/
│   │   ├── java/com/estudos/projeto_algaWorks/
│   │   │   ├── ProjetoAlgaWorksApplication.java    # Classe principal
│   │   │   ├── Contato.java                         # Modelo de dados
│   │   │   └── ContatosControle.java                # Controlador
│   │   └── resources/
│   │       ├── application.properties                # Configurações
│   │       ├── static/
│   │       │   └── estilo.css                        # Estilos CSS
│   │       └── templates/
│   │           ├── index.html                        # Página inicial
│   │           ├── formulario.html                   # Formulário de contatos
│   │           └── lista.html                        # Listagem de contatos
│   └── test/
│       └── java/.../ProjetoAlgaWorksApplicationTests.java
├── pom.xml                                           # Configuração Maven
└── mvnw                                              # Maven wrapper
```

## 🚀 Como Executar

### Pré-requisitos
- JDK 25 ou superior instalado
- Maven instalado (ou usar o Maven Wrapper incluído)

### Passos para Executar

1. **Clone o repositório**
   ```bash
   git clone https://github.com/AllanMaaxSa/projeto-algaWorks.git
   cd projeto-algaWorks
   ```

2. **Compile e execute a aplicação**
   ```bash
   # Usando Maven
   mvn spring-boot:run
   
   # Ou usando Maven Wrapper (Windows)
   .\mvnw.cmd spring-boot:run
   
   # Ou usando Maven Wrapper (Linux/Mac)
   ./mvnw spring-boot:run
   ```

3. **Acesse a aplicação**
   Abra seu navegador e acesse: `http://localhost:8080`

## 📖 Funcionalidades

- ✅ **Listar Contatos** - Visualize todos os contatos cadastrados
- ✅ **Adicionar Contatos** - Crie novos contatos através do formulário
- ✅ **Visualizar Detalhes** - Acesse informações de cada contato
- ✅ **Interface Responsiva** - Layout adaptável para diferentes dispositivos

## 🏗️ Arquitetura

A aplicação segue o padrão **MVC (Model-View-Controller)**:

- **Model**: Classe `Contato` - Representa a estrutura de dados
- **View**: Templates Thymeleaf (HTML) - Interface do usuário
- **Controller**: Classe `ContatosControle` - Lógica de negócio e roteamento

## 📝 Classes Principais

### Contato.java
Modelo que representa um contato com atributos como nome, email, telefone, etc.

### ContatosControle.java
Controlador responsável por:
- Mapear rotas HTTP
- Processar requisições
- Passar dados para as views

### ProjetoAlgaWorksApplication.java
Classe principal que inicializa a aplicação Spring Boot.

## 🧪 Testes

Para executar os testes:

```bash
# Usando Maven
mvn test

# Ou usando Maven Wrapper
./mvnw test
```

## 📚 Recursos de Aprendizado

Este projeto foi desenvolvido para aprender:
- Conceitos fundamentais do Spring Boot
- Padrão MVC
- Roteamento com Spring Web MVC
- Template engines (Thymeleaf)
- Desenvolvimento web com Java

## 👤 Autor

**Allan** - Desenvolvedor em formação

## 📄 Licença

Este projeto é de caráter acadêmico e pode ser usado livremente para fins educacionais.

## 🤝 Contribuições

Contribuições são bem-vindas! Sinta-se à vontade para:
- Reportar problemas
- Sugerir melhorias
- Fazer fork e enviar pull requests

---

**Nota**: Este é um projeto educacional em desenvolvimento. Novas funcionalidades e melhorias serão adicionadas continuamente.
