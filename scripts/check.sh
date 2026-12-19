#!/usr/bin/env bash
set -e
BASE="http://localhost:8080"

echo "1. Проверка Gateway..."
curl -s -o /dev/null -w "%{http_code}\n" $BASE/api/clients/ | grep -q 200

echo "2. Создание клиента..."
ID=$(curl -s -X POST $BASE/api/clients/ -H "Content-Type: application/json" \
  -d '{"fullName":"Тест Тестов","phone":"+70000000000"}' | grep -o '"id":[0-9]*' | cut -d: -f2)
echo "client id=$ID"

echo "3. Создание ремонта..."
curl -s -X POST $BASE/api/shoe-repairs/ -H "Content-Type: application/json" \
  -d "{\"clientId\":$ID,\"shoeType\":\"ботинки\",\"work\":\"замена подошвы\",\"price\":1500,\"ready\":false}" > /dev/null

echo "4. Проверка 404..."
curl -s -o /dev/null -w "%{http_code}\n" $BASE/api/unknown | grep -q 404

echo "OK: все проверки пройдены"
