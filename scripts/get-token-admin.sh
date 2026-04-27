#!/usr/bin/env bash
set -euo pipefail

KC_BASE_URL=${KC_BASE_URL:-http://localhost:8081}
REALM=${REALM:-demo}
CLIENT_ID=${CLIENT_ID:-backend-client}
USERNAME=${USERNAME:-admin}
PASSWORD=${PASSWORD:-admin123}

RESP=$(curl -s   -d "client_id=${CLIENT_ID}"   -d "username=${USERNAME}"   -d "password=${PASSWORD}"   -d "grant_type=password"   "${KC_BASE_URL}/realms/${REALM}/protocol/openid-connect/token")

TOKEN=$(echo "$RESP" | sed -n 's/.*"access_token":"\([^"]*\)".*//p')

echo "ACCESS_TOKEN: ${TOKEN}"
