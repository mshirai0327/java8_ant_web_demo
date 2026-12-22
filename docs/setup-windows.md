# Windows の開発環境を作る（Docker を使わない方法）

Java、Eclipse、Tomcat、PostgreSQL を、Windows に直接入れて動かす手順です。

古くからある現場では、この形がよくあります。コンテナがなかった頃に作られた手順書が残っていたり、社内の決まりで Docker を使えなかったりするためです。

| | PC に直接入れる | Docker |
| --- | --- | --- |
| 準備 | 1つずつ入れて設定する | 設定ファイルからまとめて作る |
| 環境の差 | 人によってバージョンや設定がずれやすい | そろえやすい |
| Eclipse からのデバッグ | そのままできる | 追加の設定がいる |
| 片付け | 自分で消す | コンテナを消すだけ |

「DB だけ Docker、Java と Tomcat は PC に直接」という混ぜ方もできます。その場合は、この手順の 4 を飛ばして [README](../README.md) の Docker の手順で DB を作ります。

## PC を汚さない考え方

- **できるだけ zip 版を使い、`C:\dev` の下にまとめる。** 不要になったら、フォルダを消せば終わる
- **Windows 全体の環境変数を変えない。** 必要なときだけ、`setenv.bat` で設定する（手順 5）
- Java は、フォルダを分ければ複数のバージョンを同時に置ける

できあがりの形:

```
C:\dev\
  jdk8\           Java 8
  eclipse\        Eclipse
  tomcat9\        Tomcat 9
  ant\            Ant（コマンドで使う場合だけ）
  pgsql\          PostgreSQL の本体（zip 版の場合）
  pgdata\         PostgreSQL のデータ（zip 版の場合）
  workspace\      Eclipse のワークスペース
  java8_ant_web_demo\   このリポジトリ
  setenv.bat      環境変数の設定
```

`C:\Program Files` のような空白を含む場所や、日本語を含む場所は避けます。古いツールが動かないことがあるためです。

## 1. Java 8（JDK）

1. <https://adoptium.net/temurin/releases/> を開き、バージョン **8**、**Windows**、**x64**、**JDK** を選んで **zip** をダウンロードする（JRE ではない）
2. 展開し、`bin` フォルダが `C:\dev\jdk8\bin` になるように置く
3. コマンドプロンプトで確かめる

   ```
   C:\dev\jdk8\bin\java -version
   C:\dev\jdk8\bin\javac -version
   ```

   どちらも `1.8.0_〜` と出れば成功。

## 2. Eclipse

1. <https://www.eclipse.org/downloads/packages/> から **Eclipse IDE for Enterprise Java and Web Developers** の Windows 版（zip）をダウンロードする。日本語で使いたい場合は、Pleiades All in One の Java 用でもよい
2. `C:\dev\eclipse` に展開する。展開先のパスが長いと失敗することがあるので、浅い場所に置く
3. 起動し、ワークスペースに `C:\dev\workspace` を指定する

新しい Eclipse は、**Eclipse 自身を動かす Java** に 8 より新しいものが必要です。これは、**アプリを動かす Java 8** とは別に指定できます。

## 3. Tomcat 9

1. <https://tomcat.apache.org/download-90.cgi> の **Core** から **64-bit Windows zip** をダウンロードする
2. `C:\dev\tomcat9` に展開する（`C:\dev\tomcat9\bin` ができる形）

Tomcat は Eclipse から起動します。**Windows Service Installer は使いません。** サービスとして常に動き、Eclipse の Tomcat とポート 8080 がぶつかるためです。

## 4. PostgreSQL

次のどちらかを選びます。バージョンは 16 で確認しています。

### A. インストーラーを使う（現場でよくある形）

1. <https://www.postgresql.org/download/windows/> から、EDB のインストーラーをダウンロードして実行する
2. 途中の設定
   - コンポーネント: **PostgreSQL Server**、**pgAdmin 4**、**Command Line Tools**。Stack Builder は不要
   - パスワード: 管理者 `postgres` のもの。**忘れないように控える**
   - ポート: `5432`
   - ロケール: `C`（わからなければ初期値でよい。このアプリの DB は別に指定して作る）
3. Windows のサービスとして登録され、PC を起動するたびに自動で動く

自動で動かしたくない場合は、`services.msc` で `postgresql-x64-16` を開き、「スタートアップの種類」を**手動**にします。使うときだけ、管理者の PowerShell で動かします。

```
Start-Service postgresql-x64-16
Stop-Service  postgresql-x64-16
```

コマンドは `C:\Program Files\PostgreSQL\16\bin` に入ります。

### B. zip 版を使う（PC を汚さない形）

サービスの登録も管理者の権限もいりません。

1. <https://www.enterprisedb.com/download-postgresql-binaries> から 16 の Windows x86-64 をダウンロードし、`C:\dev\pgsql` に展開する（`C:\dev\pgsql\bin` ができる形）
2. データの置き場所を作る。最初の1回だけ、**管理者ではない**普通のコマンドプロンプトで実行する

   ```
   C:\dev\pgsql\bin\initdb -D C:\dev\pgdata -U postgres -W -A scram-sha-256 -E UTF8 --locale=C
   ```

   聞かれたパスワードが、管理者 `postgres` のものになる
3. 使う前に起動し、終わったら止める

   ```
   C:\dev\pgsql\bin\pg_ctl -D C:\dev\pgdata -l C:\dev\pg.log start
   C:\dev\pgsql\bin\pg_ctl -D C:\dev\pgdata status
   C:\dev\pgsql\bin\pg_ctl -D C:\dev\pgdata stop
   ```

起動しないときは、`C:\dev\pg.log` を見ます。DLL が足りないと言われたら、Microsoft Visual C++ 再頒布可能パッケージ（x64）を入れます。

## 5. 環境変数を設定するファイルを作る

`C:\dev\setenv.bat` を次の内容で作ります。A を選んだ場合は、`PGBIN` を `C:\Program Files\PostgreSQL\16\bin` に変えます。

```bat
@echo off
set "JAVA_HOME=C:\dev\jdk8"
set "ANT_HOME=C:\dev\ant"
set "PGBIN=C:\dev\pgsql\bin"
set "PATH=%JAVA_HOME%\bin;%ANT_HOME%\bin;%PGBIN%;%PATH%"
```

コマンドプロンプトを開くたびに `C:\dev\setenv.bat` を実行します。設定はその画面を閉じると消えるので、ほかの作業に影響しません。PowerShell では効かないので、**コマンドプロンプト（cmd）** で使います。

```
C:\dev\setenv.bat
java -version
psql --version
```

コマンドで Ant を使う場合は、<https://ant.apache.org/bindownload.cgi> の zip を `C:\dev\ant` に展開します。Eclipse から使うだけなら不要です。

## 6. DB とテーブルを作る

PostgreSQL を起動し、`setenv.bat` を実行したコマンドプロンプトで、このリポジトリのフォルダに移動します。

```
cd /d C:\dev\java8_ant_web_demo
psql -h localhost -U postgres -f db/00_create_database.sql
psql -h localhost -U kenko_app -d kenko -f db/01_create_table.sql
psql -h localhost -U kenko_app -d kenko -f db/02_master_data.sql
psql -h localhost -U kenko_app -d kenko -f db/03_sample_data.sql
```

パスワードは、1行目が 4 で決めた管理者のもの、2行目からは `kenko_pass` です。入力しても画面には何も出ませんが、入力できています。

確かめます。`24` と出れば成功です。

```
psql -h localhost -U kenko_app -d kenko -c "select count(*) from m_employee"
```

### 日本語が文字化けするとき

DB の中身ではなく、**画面の表示だけ**の問題であることがほとんどです。`psql` を使う前に、次を実行します。

```
chcp 65001
set PGCLIENTENCODING=UTF8
```

中身を見るだけなら、pgAdmin や A5:SQL Mk-2 などの画面のあるツールが楽です。Eclipse の Data Source Explorer でも見られます。

## 7. Eclipse につなぐ

[README](../README.md) の「3. 接続設定を作る」に戻ります。場所は次のとおりです。

| 設定 | 場所 |
| --- | --- |
| インストール済みの JRE | `C:\dev\jdk8` |
| Tomcat のランタイム | `C:\dev\tomcat9` |

## うまく動かないとき

| 症状 | 確認すること |
| --- | --- |
| `'psql' は、内部コマンドまたは外部コマンド…` | そのコマンドプロンプトで `setenv.bat` を実行したか |
| `Connection refused` | PostgreSQL が動いているか |
| `password authentication failed` | `postgres` と `kenko_app` のパスワードを取り違えていないか |
| `role "kenko_app" already exists` | `00_create_database.sql` は実行済み。次に進んでよい |
| ポート 5432 や 8080 が使われている | `netstat -ano \| findstr :5432` の右端の番号を、タスク マネージャーの「詳細」の PID で探す。Docker の DB が動いたままのことも多い |
| `java -version` が 1.8 にならない | `where java` で、いちばん上に出るものを見る |

## 片付け

**この DB だけ消す**（アプリを止めてから）

```
psql -h localhost -U postgres -c "DROP DATABASE kenko" -c "DROP ROLE kenko_app"
```

**zip 版**: PostgreSQL を `pg_ctl ... stop` で止めてから、`C:\dev` の中の不要なフォルダを消します。`pgdata` を消すと、ほかの練習で作った DB もなくなります。

**インストーラー版**: Windows の「インストールされているアプリ」から PostgreSQL を削除します。データのフォルダ（`C:\Program Files\PostgreSQL\16\data`）は残るので、不要なら自分で消します。

## 課題

- [ ] この手順書だけを見て環境を作り、**足りない説明や間違い**を見つけて直す。現場に入って最初に任されやすい仕事です
- [ ] JDK 8 と、別のバージョンの JDK を同時に置き、`setenv.bat` で切り替える
- [ ] 「自分の PC では動くのに、別の PC では動かない」とき、何を比べるかの一覧を作る
- [ ] Docker 版と比べて、よい点と困る点を3つずつ書く
