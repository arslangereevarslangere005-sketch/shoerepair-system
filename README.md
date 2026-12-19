<<<<<<< HEAD
# Ремонт обуви
<<<<<<< HEAD
=======
HEAD
Версия: 1.0.0-rc1 (ветка conflict-demo)
Версия: 1.0.0-rc2 (ветка develop)
develop
Версия: 1.0.0
>>>>>>> develop
=======
# Ремонт обуви — система учёта ремонтов

Учебный проект по дисциплине «Введение в DevSecOps». Система из трёх сервисов за API Gateway.

## Архитектура

- **API Gateway** (nginx, порт 8080) — маршрутизация, лимит 5 запросов/с, 404 на чужие адреса
- **clients-service** — клиенты (`/api/clients`)
- **shoe-repairs-service** — ремонты обуви (`/api/shoe-repairs`), кэш в Redis
- **notify-service** — уведомления (`/api/notifications`), пишет в лог (имитация SMS-шлюза)
- **PostgreSQL** — БД `shoerepair` (таблицы `clients`, `shoe_repairs`)
- **Redis** — кэш списка ремонтов

Схемы C4: [`docs/architecture.md`](docs/architecture.md)

## Быстрый старт

1. Скопируй `.env.example` в `.env` и заполни:
   ```bash
   cp .env.example .env
   chmod 600 .env
   nano .env
   ```
2. Запусти систему:
   ```bash
   docker compose up -d --build
   ```
3. Проверь:
   ```bash
   ./scripts/check.sh
   ```

## API

| Метод | Маршрут | Описание |
|---|---|---|
| GET | `/api/clients/` | Список клиентов |
| POST | `/api/clients/` | Создать клиента |
| GET | `/api/shoe-repairs/` | Список ремонтов |
| POST | `/api/shoe-repairs/` | Создать ремонт |
| GET | `/api/notifications/` | Список уведомлений |

Пример:
```bash
curl -X POST http://localhost:8080/api/clients/ \
  -H "Content-Type: application/json" \
  -d '{"fullName":"Иван Иванов","phone":"+79990001122"}'
```

## Образы Docker Hub

- `qweidh/shoerepair-clients:1.0`
- `qweidh/shoerepair-shoe-repairs:1.0`
- `qweidh/shoerepair-notify:1.0`
- `qweidh/shoerepair-gateway:1.0`

## CI/CD

GitHub Actions собирает все четыре образа при push и PR (`.github/workflows/ci.yml`).

## Безопасность

- Пароли только в `.env` (не в git, права `600`)
- В `docker-compose.yml` только `${DB_PASSWORD}` и `${DOCKERHUB_USER}`
- Чек-лист: [`docs/security-checklist.md`](docs/security-checklist.md)

## Структура проекта

```
shoerepair-system/
├── .github/workflows/ci.yml
├── .env.example
├── .gitignore
├── docker-compose.yml
├── gateway/
├── clients-service/
├── shoe-repairs-service/
├── notify-service/
├── scripts/check.sh
├── docs/
├── git-conflict.md
├── portfolio/
└── README.md
```
>>>>>>> develop
