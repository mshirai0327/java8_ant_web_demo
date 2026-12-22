-- Windows の psql でも文字化けしないように、このファイルの文字コードを宣言する
SET client_encoding TO 'UTF8';

-- テーブル定義（PostgreSQL）
-- 注意: 先にテーブルを消すので、データはすべてなくなる
DROP TABLE IF EXISTS t_interview;
DROP TABLE IF EXISTS t_checkup;
DROP TABLE IF EXISTS m_user;
DROP TABLE IF EXISTS m_employee;
DROP TABLE IF EXISTS m_department;
DROP TABLE IF EXISTS m_code;

-- 汎用コードマスタ。区分値の名前を1つのテーブルにまとめて持つ
CREATE TABLE m_code (
  code_type   VARCHAR(20)  NOT NULL,
  code_value  VARCHAR(10)  NOT NULL,
  code_name   VARCHAR(50)  NOT NULL,
  sort_no     INTEGER      NOT NULL,
  PRIMARY KEY (code_type, code_value)
);

CREATE TABLE m_department (
  dept_cd     CHAR(4)      NOT NULL PRIMARY KEY,
  dept_name   VARCHAR(50)  NOT NULL,
  sort_no     INTEGER      NOT NULL
);

CREATE TABLE m_employee (
  emp_no      CHAR(6)      NOT NULL PRIMARY KEY,
  emp_name    VARCHAR(50)  NOT NULL,
  emp_kana    VARCHAR(50)  NOT NULL,
  gender_kbn  CHAR(1)      NOT NULL,              -- m_code: GENDER
  birth_date  DATE         NOT NULL,
  dept_cd     CHAR(4)      NOT NULL REFERENCES m_department (dept_cd),
  hire_date   DATE         NOT NULL,
  retire_date DATE,                               -- NULL なら在籍中
  created_by  VARCHAR(20)  NOT NULL,
  created_at  TIMESTAMP    NOT NULL,
  updated_by  VARCHAR(20)  NOT NULL,
  updated_at  TIMESTAMP    NOT NULL,
  version     INTEGER      NOT NULL DEFAULT 1     -- 同時更新の検出に使う
);

-- システムの利用者。従業員とは別に管理する
CREATE TABLE m_user (
  user_id       VARCHAR(20)  NOT NULL PRIMARY KEY,
  user_name     VARCHAR(50)  NOT NULL,
  password_hash VARCHAR(200) NOT NULL,            -- 方式は PasswordUtil を参照
  role_kbn      CHAR(1)      NOT NULL             -- m_code: ROLE
);

-- 健康診断の結果。1人につき1年度1件
CREATE TABLE t_checkup (
  checkup_id    SERIAL       NOT NULL PRIMARY KEY,
  emp_no        CHAR(6)      NOT NULL REFERENCES m_employee (emp_no),
  fiscal_year   INTEGER      NOT NULL,
  checkup_date  DATE         NOT NULL,
  height        NUMERIC(4,1) NOT NULL,            -- cm
  weight        NUMERIC(4,1) NOT NULL,            -- kg
  bp_high       INTEGER      NOT NULL,            -- 収縮期血圧 mmHg
  bp_low        INTEGER      NOT NULL,            -- 拡張期血圧 mmHg
  hba1c         NUMERIC(3,1) NOT NULL,            -- %
  ldl           INTEGER      NOT NULL,            -- mg/dL
  judge_kbn     CHAR(1)      NOT NULL,            -- m_code: JUDGE（登録時に計算して保存）
  created_by    VARCHAR(20)  NOT NULL,
  created_at    TIMESTAMP    NOT NULL,
  updated_by    VARCHAR(20)  NOT NULL,
  updated_at    TIMESTAMP    NOT NULL,
  version       INTEGER      NOT NULL DEFAULT 1,
  UNIQUE (emp_no, fiscal_year)
);

-- 産業医の面談記録
CREATE TABLE t_interview (
  interview_id   SERIAL        NOT NULL PRIMARY KEY,
  emp_no         CHAR(6)       NOT NULL REFERENCES m_employee (emp_no),
  interview_date DATE          NOT NULL,
  reason_kbn     CHAR(1)       NOT NULL,          -- m_code: REASON
  work_kbn       CHAR(1)       NOT NULL,          -- m_code: WORK
  memo           VARCHAR(1000) NOT NULL,
  created_by     VARCHAR(20)   NOT NULL,
  created_at     TIMESTAMP     NOT NULL
);
CREATE INDEX idx_interview_emp ON t_interview (emp_no, interview_date);
