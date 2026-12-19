# Архитектура Ремонт обуви (C4)

## Context — контекст системы

```mermaid
C4Context
  Person(client, "Клиент", "Сдаёт обувь в ремонт")
  System(shoe, "Ремонт обуви", "Учёт клиентов и ремонтов")
  Rel(client, shoe, "HTTP :8080", "curl / браузер")
