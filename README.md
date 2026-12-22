# 健康管理システム（レガシー Java の練習用）

従業員の健康診断と産業医面談を管理する Web アプリです。
フレームワークを使わない古い形の MVC（サーブレット + JSP + JDBC）を、**Windows の Eclipse で開発して Linux サーバーで動かす**練習のために作りました。

人物、健診の値、障害のログは、すべて架空のものです。判定の基準値も練習用で、実際の健康の判断には使えません。

| 使うもの | バージョン |
| --- | --- |
| Java | 8 |
| Tomcat | 9（10 以降では動きません。`javax.servlet` を使っているため） |
| PostgreSQL | 16 で確認 |
| Ant | 1.10（Eclipse に同梱のものでよい） |

## できること

- ログイン（健康管理担当と産業医で権限が違う）
- 従業員の検索・登録・変更
- 健診結果の登録と A〜D の自動判定、未受診者の確認、CSV 出力
- 産業医面談の記録（産業医だけ）
- 未受診者一覧のバッチ（画面のないプログラム）

## Windows で動かす

### 1. 入れるもの

- JDK 8（Eclipse Temurin など）
- Eclipse（Enterprise Java and Web Developers 版。Pleiades なら Java の Full Edition）
- Tomcat 9（zip を展開するだけ）
- PostgreSQL。または Docker Desktop

**1つずつの入れ方は、[Windows の開発環境を作る](docs/setup-windows.md) にあります。** Docker を使わず、PC をなるべく汚さない手順です。

### 2. DB を作る

**Docker を使う場合**（このフォルダで実行）

```
docker compose -f docker/compose.yml up -d db
```

テーブルとサンプルデータも自動で入ります。

**PostgreSQL を PC に入れた場合**（コマンドプロンプトで。[くわしい手順](docs/setup-windows.md#6-db-とテーブルを作る)）

```
psql -h localhost -U postgres -f db/00_create_database.sql
psql -h localhost -U kenko_app -d kenko -f db/01_create_table.sql
psql -h localhost -U kenko_app -d kenko -f db/02_master_data.sql
psql -h localhost -U kenko_app -d kenko -f db/03_sample_data.sql
```

1行目は PostgreSQL の管理者のパスワード、2行目からは `kenko_pass` を入力します。
両方を同時に使うと、ポート 5432 がぶつかります。

### 3. 接続設定を作る

`WebContent/META-INF/context.xml.example` を、同じ場所に `context.xml` という名前でコピーします。上の手順どおりなら、中身はそのままで動きます。

### 4. Eclipse に取り込む

1. **ウィンドウ → 設定 → Java → インストール済みの JRE** に JDK 8 を追加する
2. **ウィンドウ → 設定 → サーバー → ランタイム環境** に Tomcat 9 を追加し、JRE に JDK 8 を選ぶ
3. **ファイル → インポート → 既存プロジェクトをワークスペースへ** で、このフォルダを選ぶ
4. プロジェクトを右クリック → **デバッグ → サーバーでデバッグ** → Tomcat 9

<http://localhost:8080/kenko-kanri/> を開き、次のどちらかでログインします。

| ユーザーID | パスワード | 権限 |
| --- | --- | --- |
| `staff01` | `kenko-staff` | 健康管理担当 |
| `doctor01` | `kenko-doctor` | 産業医 |

### 5. Ant で war を作る

`build.xml` を右クリック → **実行 → 外部ツールの構成** → **JRE** タブで「別の JRE」に JDK 8 を選び、実行します。`dist/kenko-kanri.war` ができます。

コマンドなら `ant war`、バッチは `ant batch` です。

## うまく動かないとき

| 症状 | 確認すること |
| --- | --- |
| 画面が 500 エラーになる | Eclipse のコンソールで、いちばん下の `Caused by` を読む |
| `DB の接続設定が見つかりません` | `context.xml` を作ったか。作ったあと Tomcat を再起動したか |
| `Connection refused` | PostgreSQL が動いているか。ポートは 5432 か |
| `javax.servlet` が見つからない | Tomcat 10 以降を使っていないか |
| `javac` が見つからない | Ant の JRE が、JDK ではなく JRE になっていないか |
| 直したのに動きが変わらない | **プロジェクト → クリーン**、サーバーを右クリック → **クリーン** |

## 次に読むもの

- [Windows の開発環境を作る](docs/setup-windows.md) — Docker を使わない手順
- [設計メモ](docs/design.md) — 画面、テーブル、処理の流れ
- [課題](docs/tasks.md) — システムを大きくしていく練習
- [Linux の課題](docs/linux.md) — 配置、ログ調査、cron

## 同梱している jar

古い Ant のプロジェクトによくある形に合わせ、jar を Git に入れています。

| jar | 用途 | ライセンス |
| --- | --- | --- |
| `postgresql-42.7.15.jar` | JDBC ドライバ | BSD-2-Clause |
| `taglibs-standard-spec/impl-1.2.5.jar` | JSTL | Apache-2.0 |
| `servlet-api.jar` | コンパイル用（Tomcat 9.0.125 のもの） | Apache-2.0。中の XML スキーマ定義（`.xsd`）の一部は CDDL-1.0 |

どれも公式の配布物を変更せずに置いています。著作権表示とライセンスの全文は、各 jar の `META-INF` にあります。CDDL-1.0 のファイルの一覧と入手元は、`servlet-api.jar` の `META-INF/NOTICE` に書かれています。

## ライセンス

このリポジトリの [LICENSE](LICENSE)（Unlicense）は、ここで作ったコードと文書だけに適用されます。
同梱している jar には適用されません。jar は、上の表にあるそれぞれのライセンスに従います。
