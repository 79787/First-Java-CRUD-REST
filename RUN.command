#!/bin/sh
cd "$(dirname "$0")" || exit 1
if ! command -v java >/dev/null 2>&1; then
  echo 'Install Java JDK 21 first.'
  read -r reply
  exit 1
fi
sh ./mvnw spring-boot:run
