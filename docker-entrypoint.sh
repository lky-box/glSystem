#!/bin/bash

# 等待MySQL启动
echo "等待MySQL启动..."
while ! mysqladmin ping -h"$MYSQL_HOST" -P"$MYSQL_PORT" -u"$MYSQL_USER" -p"$MYSQL_PASSWORD" --silent; do
    echo "MySQL未就绪，等待5秒..."
    sleep 5
done

echo "MySQL已就绪，启动应用..."

# 执行传入的命令
exec "$@"
