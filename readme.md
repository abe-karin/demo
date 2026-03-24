📊 Monitor-Infra Pro: Dashboard & Alerts

Uma solução completa de monitoramento de infraestrutura desenvolvida em Java com Spring Boot. O sistema monitora recursos de hardware em tempo real, possui um painel visual (NOC) e dispara alertas inteligentes via e-mail.
🌟 Novas Funcionalidades

    🤖 Monitoramento Automático: Um robô interno (@Scheduled) verifica o status do disco a cada 10 segundos, sem necessidade de intervenção humana.

    🖥️ Dashboard Visual: Painel web interativo desenvolvido com Thymeleaf, permitindo visualizar o status atual e o histórico com indicadores coloridos (Verde, Amarelo, Vermelho).

    📧 Alertas Inteligentes (Filtro de Ruído): Sistema de notificação via Mailtrap/SMTP que só dispara e-mails se um erro crítico persistir por mais de 5 minutos, evitando "fadiga de alertas".

    🧹 Gestão de Dados: Botões integrados no painel para limpeza rápida do histórico e atualização manual.

🛠️ Stack Tecnológica

    Java 17 / Spring Boot 3

    Spring Data JPA (Persistência H2)

    Spring Mail (Notificações SMTP)

    Thymeleaf (Interface Web/Frontend)

    Spring Security (Proteção de Endpoints)

🚦 Guia de Acesso
Recurso	Endpoint	Formato
Painel de Controle	/dashboard	HTML (Interface)
Status Atual	/status	JSON (API)
Histórico Completo	/historico	JSON (API)
Limpeza Manual	/limpar	DELETE (API)
⚙️ Configuração do Ambiente

Para rodar este projeto, você precisará configurar as credenciais de e-mail no arquivo src/main/resources/application.properties:
Properties

# Exemplo de configuração (Mailtrap ou Gmail)
spring.mail.host=sandbox.smtp.mailtrap.io
spring.mail.port=2525
spring.mail.username=seu_usuario
spring.mail.password=sua_senha

    ⚠️ Importante: Nunca suba suas senhas reais para o GitHub. Utilize variáveis de ambiente ou adicione o arquivo .properties ao seu .gitignore.

🏗️ Estrutura do Sistema

    MonitorController.java: Gerencia a lógica de monitoramento e API.

    WebController.java: Responsável por renderizar o Dashboard HTML.

    StatusInfra.java: Modelo de dados para o banco de dados.

    templates/index.html: Interface visual do monitoramento.

🚀 Próximos Passos (Roadmap)

    [ ] Implementar monitoramento de memória RAM.

    [ ] Adicionar gráficos de linha com Chart.js para tendências de uso.

    [ ] Dockerizar a aplicação para facilitar o deploy em servidores Linux.

Como rodar

    Clone o repositório.

    Configure as credenciais de e-mail.

    Execute ./mvnw spring-boot:run.

    Acesse http://localhost:8080/dashboard.