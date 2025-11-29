#!/bin/bash
set -e
export PGPASSWORD=inzynierka
echo "Starting daily backup at $(date)"
pg_dump -h warehouse-db -U postgres -d warehouse > /tmp/main_backup.sql
psql -h localhost -U postgres -d warehouse -f /tmp/main_backup.sql
echo "Backup completed successfully at $(date)"
