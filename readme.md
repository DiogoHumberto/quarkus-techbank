# 🏦 Sistema de Análise de Risco e Proposta de Crédito

Sistema distribuído para análise de risco e propostas de crédito, seguindo arquitetura hexagonal e padrões reativos com Quarkus.

---

## 📋 Índice

- [Visão Geral](#-visão-geral)
- [Arquitetura do Sistema](#-arquitetura-do-sistema)
- [Serviços](#-serviços)
- [Tecnologias Utilizadas](#-tecnologias-utilizadas)
- [Como Executar](#-como-executar)
- [API Documentation](#-api-documentation)
- [Monitoramento com Prometheus](#-monitoramento-com-prometheus)
- [Padrões de Design](#-padrões-de-design-implementados)
- [Casos de Uso](#-casos-de-uso)
- [Próximas Evoluções](#-próximas-evoluções)
- [Contribuição](#-contribuição)
- [Licença](#-licença)
- [Autores](#-autores)
- [Dúvidas e Suporte](#-dúvidas-e-suporte)

---

## 🌟 Visão Geral

Este projeto é um case de estudo pensado para sistema de análise de risco para propostas de crédito, desenvolvido com arquitetura moderna baseada em microsserviços e padrões reativos. O sistema é composto por três serviços principais que trabalham em conjunto para fornecer uma solução completa de avaliação de crédito.

---

## 🏗️ Arquitetura do Sistema

### Diagrama de Arquitetura

![fluxo-arq.png](fluxo-arq.png)


### Fluxo de Processamento

1. Cliente envia proposta para o Orchestrator
2. Orchestrator valida e encaminha para análise de risco
3. Proposal-Risk-Manager realiza análise de risco
4. Orchestrator consulta múltiplos Credit-Providers
5. Sistema consolida melhores opções de crédito
6. Cliente recebe proposta com condições ideais

---

## 🚀 Serviços

### 1. Core-Proposal (Orchestrator)

- **Porta**: `8083`
- Centraliza comunicação entre clientes e provedores com resiliência e circuit breaker.

**Principais Endpoints:**

- `POST /orchestrator/eligible` – Verifica elegibilidade
- `GET /orchestrator/proposals/{id}` – Consulta proposta
- `GET /orchestrator/metrics` – Métricas

---

### 2. Credit-Provider

- **Porta**: `8082`
- Simula condições de crédito de diferentes fornecedores.

**Principais Endpoints:**

- `POST /credit-providers/eligible` – Retorna opções de crédito
- `GET /credit-providers/providers` – Lista provedores
- `PUT /credit-providers/providers/{id}` – Atualiza provedor

---

### 3. Proposal-Risk-Manager

- **Porta**: `8081`
- Realiza análise de risco com métricas Prometheus.

**Principais Endpoints:**

- `POST /proposals` – Submete proposta
- `GET /proposals/{id}` – Consulta proposta
- `GET /q/metrics` – Métricas Prometheus

---

## 🛠️ Tecnologias Utilizadas

### Backend

- **Quarkus** – Java nativo para Kubernetes
- **Mutiny** – Programação reativa
- **Hibernate Reactive** – Persistência reativa
- **PostgreSQL** – Banco de dados
- **Prometheus** – Monitoramento
- **RESTEasy Reactive** – APIs reativas

### Padrões de Arquitetura

- Arquitetura Hexagonal
- Domain-Driven Design
- Reactive Programming
- Circuit Breaker

### Ferramentas

- IntelliJ IDEA
- Docker
- Maven
- Postman

---

## 🚀 Como Executar

### Pré-requisitos

- Java 21+
- Maven 3.8+
- Docker
- PostgreSQL

### Execução Local

```bash
git clone https://github.com/seu-usuario/credit-proposal-system.git
cd credit-proposal-system
Suba o banco de dados:
bash
Copiar código
docker-compose up -d
Execute os serviços:
bash
Copiar código
# Terminal 1 - Proposal-Risk-Manager
cd proposal-risk-manager
mvn quarkus:dev

# Terminal 2 - Credit-Provider
cd credit-provider
mvn quarkus:dev

# Terminal 3 - Core-Proposal
cd core-proposal
mvn quarkus:dev
Testando a Aplicação
bash
Copiar código
# Teste de elegibilidade
curl -X POST "http://localhost:8083/orchestrator/eligible" \
-H "Content-Type: application/json" \
-d '{
  "proposalAmount": 25000.50,
  "installments": 24,
  "clientId": "12345"
}'

# Consulta de métricas
curl http://localhost:8081/q/metrics

```


### 📈 Visualização com Grafana

Importe o dashboard `quarkus-micrometer.json` no Grafana para visualizar as métricas em tempo real.

Necessario rodar prometheus e grafana
```bash
docker run -d --name prometheus -p 9090:9090 -v {path-host}/proposal-risk-manager/prometheus.yaml:/etc/prometheus/prometheus.yml prom/prometheus

docker run --name grafana -p 3000:3000 grafana/grafana
```


---

## 🎯 Padrões de Design Implementados

###  Arquitetura Hexagonal

- Domínio isolado da infraestrutura
- Ports & Adapters
- Alta testabilidade

---

## 💼 Casos de Uso

### 1. Análise Completa de Crédito

```java
// 1. Cliente submete proposta
// 2. Sistema analisa risco
// 3. Consulta múltiplos provedores
// 4. Retorna melhores opções

```
### 2. Expansão de Provedores
```java
// 1. Implementar interface CreditProvider
// 2. Registrar no service discovery
// 3. Disponível automaticamente no orchestrator
```

### 3. Monitoramento em Tempo Real
```java
// Métricas automáticas para:
// - Performance por provedor
// - Taxa de rejeição
// - Tempo de resposta
```

---

## 🔮 Próximas Evoluções

### Short-term

- Cache distribuído com Redis
- Autenticação JWT
- Logging distribuído
- Kubernetes deployment

### Medium-term

- Machine learning para análise de risco
- Dashboard administrativo
- Integração com sistemas legados

### Long-term

- Suporte a open banking
- Análise preditiva
- Blockchain para auditoria

---

## 🤝 Contribuição

Contribuições são bem-vindas!

1. Fork o projeto
2. Crie sua branch:
   ```bash
   git checkout -b feature/NovaFeature

---
## 📄 Licença

Este projeto está sob a licença MIT. Veja o arquivo LICENSE para mais detalhes.

---
## 👥 Autores

[GitHub](https://github.com/DiogoHumberto) | [LinkedIn](https://linkedin.com/in/diogo-humberto)




