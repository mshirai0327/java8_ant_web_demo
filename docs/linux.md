# Linux の課題

開発は Windows、本番のサーバーは Linux、という現場はよくあります。サーバーには画面がなく、配置もログの調査もコマンドで行います。

ここでは Docker のコンテナを、本番サーバー `kenko-ap01` に見立てて練習します。

| 実際の現場 | この練習 |
| --- | --- |
| `ssh kenko-ap01` | `docker compose -f docker/compose.yml exec server bash` |
| `scp ファイル kenko-ap01:場所` | `docker compose -f docker/compose.yml cp ファイル server:場所` |
| サーバーの再起動 | `docker compose -f docker/compose.yml restart server` |

## 準備

Windows に Docker Desktop を入れ、このフォルダの PowerShell で実行します。

```
docker compose -f docker/compose.yml up -d
docker compose -f docker/compose.yml exec server bash
```

プロンプトが `root@kenko-ap01` になれば、Linux の中です。`exit` で戻ります。

## 1. サーバーの中を見る

- [ ] 今いる場所と、ファイルの一覧を見る — `pwd`、`ls -la`
- [ ] Tomcat のログの場所を見つける — `ls -lt logs`
- [ ] Java が動いているか、どんな引数で動いているかを見る — `ps -ef | grep java`
- [ ] ディスクとメモリの空きを見る — `df -h`、`free -m`
- [ ] `kenko` という文字を含む設定ファイルを探す — `grep -rl kenko conf`

## 2. war を配置する

1. Windows の Ant で `dist/kenko-kanri.war` を作る
2. サーバーへ送る

   ```
   docker compose -f docker/compose.yml cp dist/kenko-kanri.war server:/usr/local/tomcat/webapps/
   ```

3. サーバーの中でログを見ながら、起動を待つ — `tail -f logs/catalina.*.log`（Ctrl+C で終わる）
4. <http://localhost:8081/kenko-kanri/> を開く

考えること

- [ ] war を置く前のログに `SEVERE` がある。何と言っているか
- [ ] war の中の接続先は `localhost` なのに、なぜサーバーでも DB につながるのか（`conf/Catalina/localhost` を見る）
- [ ] 配置に失敗したとき、すぐ前の版に戻すには、置く前に何をしておくか
- [ ] 配置中に画面を使っていた人には、何が起きるか

## 3. 障害のログを調べる

`/practice/logs` に、2026年12月10日のログがあります（架空のもの）。

> 10時すぎに、利用者から「画面がエラーになる」と電話が来た。10時半ごろには直っていた。何が起きたのか、報告してほしい。

- `localhost_access_log.〜.txt` — どの URL に、いつ、どこからアクセスがあり、結果が何番だったか
- `catalina.〜.log` — アプリと Tomcat のログ

使うコマンド: `less`（`/` で検索、`q` で終わる）、`grep`、`awk`、`sort`、`uniq -c`、`wc -l`、`head`、`tail`

- [ ] ステータスが 500 のアクセスは何件か。最初と最後は何時何分か
- [ ] エラーの根本の原因は何か（`Caused by`）
- [ ] 障害の直前に、ふだんと違うアクセスはなかったか。どの端末の、誰か
- [ ] どうやって直ったのか
- [ ] この日のログには、障害とは**別の問題**がもう1つある。何か
- [ ] 「事実」と「推測」を分けて、報告を5行で書く

<details>
<summary>ヒント: コマンドの例</summary>

```
# 500 の件数（9列目がステータス）
awk '$9 == 500' localhost_access_log.2026-12-10.txt | wc -l

# 1分ごとの件数
awk '$9 == 500 { print substr($4, 14, 5) }' localhost_access_log.2026-12-10.txt | sort | uniq -c

# アクセス元ごとの件数の上位
awk '{ print $1 }' localhost_access_log.2026-12-10.txt | sort | uniq -c | sort -rn | head

# 原因の種類ごとの件数
grep 'Caused by' catalina.2026-12-10.log | sort | uniq -c
```

</details>

<details>
<summary>答え</summary>

- 500 は46件。10:17:21 から 10:30:52 まで
- DB のコネクションプールから接続を借りられず、10秒待って失敗している
- 10:15:48 から、`192.0.2.23`（`staff13`）が CSV 出力を38回続けて実行している。これが接続を使い切った可能性が高いが、このログだけでは断定できない
- 10:31 に Tomcat を再起動している。原因はなくなっていないので、また起きうる
- 別の問題: 2:13 から `203.0.113.77` がログインに412回失敗している。パスワードの総当たりが疑われる。このアプリには、失敗が続いたときに止める仕組みがない

</details>

## 4. バッチを cron で動かす

1. Windows で `ant batch` を実行する
2. サーバーへ送る

   ```
   docker compose -f docker/compose.yml cp dist/batch server:/opt/kenko-batch
   ```

3. サーバーの中で `batch.properties` を作り、`vi` で DB の接続先を直す

   ```
   cd /opt/kenko-batch
   cp batch.properties.example batch.properties
   vi batch.properties
   ```

   `vi` の基本: `i` で入力、Esc で戻る、`:wq` で保存して終了、`:q!` で保存せず終了
4. 手で動かす — `./not_examined.sh`、続けて `echo $?`（0 なら正常）
5. CSV を見る。そのままだと文字化けする — `iconv -f MS932 -t UTF-8 out/〜.csv`
6. `cron` を起動し、`EDITOR=vi crontab -e` で毎分動くように登録する

   ```
   * * * * * /opt/kenko-batch/not_examined.sh >> /tmp/not_examined.log 2>&1
   ```

- [ ] 手では動いたのに、cron では失敗する。ログを読んで、原因を見つけて直す
- [ ] `./not_examined.sh: Permission denied` と出たら、何を確認するか — `ls -l`、`chmod`
- [ ] 毎朝6時に動くように直す
- [ ] バッチが失敗したことに、翌朝だれがどうやって気づくか

<details>
<summary>答え: cron で失敗する理由</summary>

cron は、ログインしたときの環境変数（`PATH` など）を引き継がない。そのため `java` が見つからない。
シェルスクリプトの中で `PATH` を設定するか、`java` を絶対パス（`which java` で分かる）で書く。

</details>

## 5. もう一歩

- [ ] 前の版の war を日付付きの名前で残してから、新しい war を置くシェルスクリプトを書く
- [ ] 30日より古いログを圧縮するコマンドを書く — `find`、`gzip`（先に `find` だけで対象を確かめる）
- [ ] 「ログにエラーが出ていたら終了コード1を返す」シェルスクリプトを書く
- [ ] Windows で作ったシェルスクリプトが `bad interpreter: /bin/sh^M` で動かない。原因は何か

## 片付け

```
docker compose -f docker/compose.yml down       # 止める。DB のデータは残る
docker compose -f docker/compose.yml down -v    # DB のデータも消す
```
