#!/usr/bin/env bash
set -euo pipefail

cd "$(dirname "$0")/.."
docker compose up -d nacos redis rabbitmq zookeeper sentinel-dashboard seata

echo "Nacos:              http://localhost:8848/nacos"
echo "Sentinel Dashboard: http://localhost:8858"
echo "RabbitMQ:           http://localhost:15672"
echo "Seata Console:      http://localhost:7091"
