#!/bin/sh
# コンテナの DB を最初に作るときだけ、自動で実行される
set -e
psql -v ON_ERROR_STOP=1 -U postgres -f /sql/00_create_database.sql
for f in 01_create_table 02_master_data 03_sample_data; do
  PGPASSWORD=kenko_pass psql -v ON_ERROR_STOP=1 -U kenko_app -d kenko -f "/sql/$f.sql"
done
