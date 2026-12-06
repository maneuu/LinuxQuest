# 10. Status do Projeto & Próximos Passos — LinuxQuest

Quadro informativo do estado de implementação atual das funcionalidades do projeto.

---

## 📊 Tabela de Status

| Módulo / Funcionalidade | Status | Detalhes da Implementação |
| :--- | :--- | :--- |
| **Modelos de Dados & Repositories** | `Implementado` | Leitura assíncrona e deserialização das coleções do Firestore. |
| **Injeção de Dependência (Koin)** | `Implementado` | Gerenciamento e injeção centralizada de Singletons (Repos), Database e ViewModels. |
| **Persistência Local (Room)** | `Implementado` | Banco de dados local SQLite para o CRUD de Anotações (Notes) com reatividade StateFlow. |
| **Trilha Visual Duolingo com Curvas Bézier** | `Implementado` | Renderização dinâmica de níveis e lições reais do Firestore. |
| **Fluxo de Missão em 4 Etapas** | `Implementado` | Cenário, Aprendizado, Terminal Simulado e Feedback. |
| **Navegação com Ocultamento da Bottom Bar** | `Implementado` | Alternância de abas e modo tela cheia durante exercícios. |
| **Tela Dicionário** | `Implementado` | Busca com filtros por categoria consumindo a API REST do Mankier via Retrofit, com tela de detalhes do comando (exemplos TL;DR e seções do manual). |
| **Telas de Progresso e Perfil** | `Parcialmente Implementado` | Estruturas de telas criadas, pendente integração com dados do usuário. |
| **Persistência de Progresso, XP e Ofensiva** | `Planejado` | Gravação do progresso do usuário e contagem de XP no Firestore. |
| **Autenticação de Usuários** | `Planejado` | Telas de login e cadastro integradas ao Firebase Auth. |
