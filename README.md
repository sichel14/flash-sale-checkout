# Flash-Sale Checkout

A microservice checkout system for flash-sale traffic, built to answer two questions with measurements rather than claims:

1. How do different inventory-deduction strategies trade off throughput, tail latency, and correctness under a flash-sale spike?
2. Can payments stay exactly-once, with a balanced double-entry ledger, when pods, Redis, Kafka, and the database fail mid-load?

**Status:** work in progress. Every number published here will link to a run in [`docs/results/`](docs/results/) with its commit, environment, and command.

## Invariants

Checked automatically after every load test and chaos run:

- **No oversell:** units sold for a SKU never exceed its stock.
- **Exactly-once payments:** every successful charge appears exactly once in the ledger, and every ledger transaction balances to zero.
- **Valid order lifecycle:** orders only move along allowed state transitions.

## Architecture (planned)

```
client ──> gateway ──> order-service ──sync──> inventory-service
              │              │  (outbox)              ▲
              │              ▼                         │
              │           Kafka  <──────── payment-service ──> mock-psp
              │              │
              └──────────────┴──> reconciliation (CronJob)
```

PostgreSQL per service, Redis for rate limiting and hot stock, Kafka for events (transactional outbox + saga). Details: [`docs/design.md`](docs/design.md).

## Stack

Java 21 · Spring Boot · PostgreSQL · Redis · Kafka · k6 · Prometheus/Grafana · OpenTelemetry · Docker · Helm · Kubernetes (kind locally, EKS on AWS via Terraform) · GitHub Actions

## Docs

- [`docs/design.md`](docs/design.md): design, data model, experiments
- [`docs/plan.md`](docs/plan.md): three-week build plan
- [`docs/results/`](docs/results/): benchmark and chaos results, added as they are measured
