# 📋 Plano de Projeto Backend Java Spring Boot + MCP — Projeto Synthea

Este documento estabelece o plano de desenvolvimento e a arquitetura técnica para a construção de uma API REST e servidor MCP (Model Context Protocol) utilizando **Java 21** e **Spring Boot 3.x**, baseando-se nas regras de negócio e estrutura de dados da **Master Table do Synthea**.

---

## 🎯 1. Visão Geral e Desafios de Negócio

A **master_table** consolidou dados de 8 tabelas do ecossistema Synthea em um modelo desnormalizado (*flat table*). Como engenheiros de backend e analistas de dados, o design da aplicação deve mitigar e solucionar dois desafios críticos descritos na documentação:

1. **Explosão de Linhas:** Devido à granularidade (Paciente + Encontro + Condição + Medicamento + Procedimento) e ao uso de `LEFT JOINs`, um único paciente pode gerar milhares de registros. A aplicação deve ser blindada contra estouro de memória (Out-of-Memory) na JVM.
2. **Sufixos de Colunas:** Colunas homônimas (como `START`, `CODE`, `DESCRIPTION`) receberam sufixos específicos (`_encounter`, `_condition`, `_medication`, `_procedure`) que precisam ser mapeados com precisão cirúrgica na camada de persistência.
3. **Padrões Clínicos:** Manipulação de múltiplos sistemas de codificação internacional (`SNOMED-CT`, `RxNorm`, `FIPS`).

---

## ⚙️ 2. Arquitetura do Sistema e Stack Tecnológica

Adotaremos uma arquitetura em camadas tradicional (Controller-Service-Repository), estendida com uma camada de adaptação para o protocolo MCP.

### Stack Tecnológica
* **Linguagem:** Java 21 (LTS) — Uso de record types e otimização de pattern matching.
* **Framework Base:** Spring Boot 3.x (Spring Web, Spring Data JPA).
* **Banco de Dados:** PostgreSQL (Excelente suporte para indexação de UUIDs e busca textual).
* **Produtividade:** Lombok para redução de boilerplate.
* **Documentação:** Springdoc-openapi (Swagger UI).

### Estrutura de Pacotes
```text
com.synthea.api
├── config            # Configurações de CORS, OpenAPI e Beans globais
├── controller        # Endpoints HTTP REST (CRUD tradicional)
├── mcp               # Handlers, Schemas e Endpoints do Model Context Protocol
├── model             # Entidades JPA (Mapeamento das 104 colunas)
├── repository        # Interfaces Spring Data JPA e Specifications de busca
├── service           # Regras de negócio, enriquecimento de DTOs e cálculos
└── dto               # Data Transfer Objects (Payloads de entrada e saída)