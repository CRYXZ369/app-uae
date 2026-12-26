#!/bin/sh
set -eu

if [ -n "${DB_CA_CERT_BASE64:-}" ]; then
  mkdir -p "$HOME/.postgresql"
  printf '%s' "$DB_CA_CERT_BASE64" | base64 -d > "$HOME/.postgresql/root.crt"
  chmod 600 "$HOME/.postgresql/root.crt"
fi

exec java -XX:MaxRAMPercentage=75.0 -Djava.security.egd=file:/dev/./urandom -jar /app/app.jar
