#!/usr/bin/env bash
set -euo pipefail

curl -s 'http://localhost:18080/auto/hello?name=smoke' | jq . || true
curl -s 'http://localhost:18081/provider/hello?name=smoke' | jq . || true
curl -s 'http://localhost:18084/sentinel/hello' | jq . || true
curl -s -X POST 'http://localhost:18085/lock/deduct?count=1' | jq . || true
