FROM tomcat:9.0-jdk8-temurin
ENV TZ=Asia/Tokyo LANG=C.UTF-8
RUN apt-get update \
 && apt-get install -y --no-install-recommends cron less procps vim-tiny \
 && rm -rf /var/lib/apt/lists/*
# サーバー用の接続設定。war の中の META-INF/context.xml より優先される
COPY kenko-kanri.xml /usr/local/tomcat/conf/Catalina/localhost/kenko-kanri.xml
