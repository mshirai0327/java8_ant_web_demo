# 設計メモ

## 処理の流れ

```
ブラウザ → フィルタ → サーブレット → Service → DAO → PostgreSQL
                          ↓
                         JSP
```

| パッケージ | 役割 |
| --- | --- |
| `filter` | 文字コード → ログインと権限 → トークン（CSRF 対策）の順に確認する |
| `servlet` | 画面の値を受け取り、次の画面を決める。URL との対応は `web.xml` にある |
| `service` | 入力チェック、業務の処理、トランザクション |
| `dao` | SQL。接続は Service からもらう |
| `dto` | データの入れ物。`〜Form` は画面の値をそのまま持つので、すべて文字列 |
| `batch` | 画面のないプログラム。Tomcat の外で動く |
| `common`、`util` | 共通のクラス |

## 画面

| URL | 画面 | JSP |
| --- | --- | --- |
| `/login` | ログイン | `login.jsp` |
| `/menu` | メニュー | `menu.jsp` |
| `/employee/list` | 従業員一覧 | `employee/list.jsp` |
| `/employee/input` → `confirm` → `complete` | 従業員の登録・変更 | `employee/input.jsp`、`confirm.jsp` |
| `/checkup/list` | 健診結果一覧 | `checkup/list.jsp` |
| `/checkup/csv` | CSV 出力 | なし |
| `/checkup/input` → `confirm` → `complete` | 健診結果の登録・変更 | `checkup/input.jsp`、`confirm.jsp` |
| `/interview/list` | 面談の対象者（産業医のみ） | `interview/list.jsp` |
| `/interview/register` | 面談記録（産業医のみ） | `interview/register.jsp` |

確認画面を開いたとき、入力内容をセッションに入れます。`complete` はそれを取り出して保存し、一覧へリダイレクトします。

## テーブル

| テーブル | 内容 |
| --- | --- |
| `m_code` | 区分値の名称（性別、判定、面談理由など）を1つにまとめたもの |
| `m_department` | 部署 |
| `m_employee` | 従業員 |
| `m_user` | システムの利用者。従業員とは別 |
| `t_checkup` | 健診結果。1人につき1年度1件 |
| `t_interview` | 面談記録。変更はできない |

`m_` はマスタ、`t_` はトランザクション（日々増えるデータ）です。年度は4月始まりです。
`version` は更新のたびに1増えます。更新する時に読んだときの値と違えば、ほかの人が先に更新したと分かります。

## 判定

項目ごとに A〜D を付け、いちばん悪いものを全体の判定にします（`JudgeLogic`）。

| 項目 | A | B | C | D |
| --- | --- | --- | --- | --- |
| BMI | 18.5〜24.9 | — | 左以外 | — |
| 血圧（上） | 〜129 | 130〜 | 140〜 | 160〜 |
| 血圧（下） | 〜84 | 85〜 | 90〜 | 100〜 |
| HbA1c | 〜5.5 | 5.6〜 | 6.0〜 | 6.5〜 |
| LDL | 〜119 | 120〜 | 140〜 | 180〜 |

## わざと古い形、ばらばらな形にした所

長く使われたシステムでは、書いた人や時期によって書き方が違います。それを見比べられるようにしました。

- 従業員一覧の JSP だけ、スクリプトレット（`<% %>`）で書いてある。ほかは JSTL と EL
- 面談の入力チェックだけ、Service ではなくサーブレットに書いてある
- `finally` で1つずつ閉じる、古い JDBC の書き方
- URL とクラスの対応を、アノテーションではなく `web.xml` に書いてある
- 単体テストがない

一方で、SQL インジェクション、XSS、CSRF の対策とパスワードのハッシュ化は、古い形にせずきちんと入れてあります。
