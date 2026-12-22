-- Windows の psql でも文字化けしないように、このファイルの文字コードを宣言する
SET client_encoding TO 'UTF8';

-- マスタデータ
INSERT INTO m_code (code_type, code_value, code_name, sort_no) VALUES
  ('GENDER', '1', '男性', 1),
  ('GENDER', '2', '女性', 2),
  ('GENDER', '9', 'その他・回答しない', 3),
  ('ROLE',   '1', '健康管理担当', 1),
  ('ROLE',   '2', '産業医', 2),
  ('JUDGE',  'A', '異常なし', 1),
  ('JUDGE',  'B', '軽度異常', 2),
  ('JUDGE',  'C', '要経過観察', 3),
  ('JUDGE',  'D', '要医療機関受診', 4),
  ('REASON', '1', '健診結果', 1),
  ('REASON', '2', '長時間労働', 2),
  ('REASON', '3', '本人の希望', 3),
  ('REASON', '4', '復職', 4),
  ('WORK',   '1', '通常勤務', 1),
  ('WORK',   '2', '就業制限', 2),
  ('WORK',   '3', '要休業', 3);

INSERT INTO m_department (dept_cd, dept_name, sort_no) VALUES
  ('1000', '管理部', 1),
  ('2000', '営業部', 2),
  ('3000', '製造部', 3),
  ('4000', '情報システム部', 4);
