# Чек-лист безопасности Ремонт обуви

- [x] `.env` не попадает в git (скрыт `.gitignore`)
- [x] Права на `.env`: `-rw-------` (`chmod 600 .env`)
- [x] В `docker-compose.yml` нет паролей — только `${DB_PASSWORD}` и `${DOCKERHUB_USER}`
- [x] В README и на скриншотах нет паролей
- [x] Gateway возвращает 404 на чужие адреса (`/api/unknown` → 404)
- [x] Лимит 5 запросов/с в nginx (`limit_req zone=api_limit burst=5 nodelay`)
- [x] Образы в Docker Hub не содержат секретов
- [x] Токен GitHub с правами `repo` и `workflow`, хранится вне репозитория
- [x] `.gitignore` содержит `.env` и `target/`
