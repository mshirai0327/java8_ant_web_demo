-- Windows の psql でも文字化けしないように、このファイルの文字コードを宣言する
SET client_encoding TO 'UTF8';

-- 練習用のデータ。人物も健診の値も、すべて架空のもの

-- ログイン用の利用者
--   staff01  / kenko-staff  （健康管理担当）
--   doctor01 / kenko-doctor （産業医）
INSERT INTO m_user (user_id, user_name, password_hash, role_kbn) VALUES
  ('staff01', '健康管理 担当', '210000:v5hgAZ0z8lIb3S6UtaFfiw==:I9I+dIYYPmxtAs3c53z6yCOrVSha9XP5rSr+LuSi64E=', '1'),
  ('doctor01', '産業医 先生', '210000:EHllOFdmJg/bhrB31iBYsQ==:h/CFGlWF23nMGXeUMczMG8jBn40LZDtDpTWDmduSL8w=', '2');

INSERT INTO m_employee (emp_no, emp_name, emp_kana, gender_kbn, birth_date, dept_cd, hire_date, retire_date,
                        created_by, created_at, updated_by, updated_at) VALUES
  ('100001', '青葉 太郎', 'アオバ タロウ', '1', '1994-11-22', '4000', '2019-04-01', NULL, 'init', CURRENT_TIMESTAMP, 'init', CURRENT_TIMESTAMP),
  ('100002', '若草 花', 'ワカクサ ハナ', '2', '1980-04-04', '3000', '2003-04-01', NULL, 'init', CURRENT_TIMESTAMP, 'init', CURRENT_TIMESTAMP),
  ('100003', '朝日 健', 'アサヒ ケン', '1', '1990-06-07', '2000', '2012-04-01', NULL, 'init', CURRENT_TIMESTAMP, 'init', CURRENT_TIMESTAMP),
  ('100004', '夕凪 美咲', 'ユウナギ ミサキ', '2', '1967-01-19', '3000', '1990-04-01', NULL, 'init', CURRENT_TIMESTAMP, 'init', CURRENT_TIMESTAMP),
  ('100005', '白波 誠', 'シラナミ マコト', '1', '1967-08-18', '3000', '1992-04-01', NULL, 'init', CURRENT_TIMESTAMP, 'init', CURRENT_TIMESTAMP),
  ('100006', '深山 由紀', 'ミヤマ ユキ', '2', '1965-08-14', '2000', '1988-04-01', '2026-03-31', 'init', CURRENT_TIMESTAMP, 'init', CURRENT_TIMESTAMP),
  ('100007', '春野 翔', 'ハルノ ショウ', '1', '1990-07-28', '1000', '2012-04-01', NULL, 'init', CURRENT_TIMESTAMP, 'init', CURRENT_TIMESTAMP),
  ('100008', '秋風 恵', 'アキカゼ メグミ', '2', '1997-05-01', '2000', '2019-04-01', NULL, 'init', CURRENT_TIMESTAMP, 'init', CURRENT_TIMESTAMP),
  ('100009', '冬木 隆', 'フユキ タカシ', '1', '1987-06-17', '2000', '2009-04-01', NULL, 'init', CURRENT_TIMESTAMP, 'init', CURRENT_TIMESTAMP),
  ('100010', '夏川 葵', 'ナツカワ アオイ', '9', '1998-03-23', '4000', '2023-04-01', NULL, 'init', CURRENT_TIMESTAMP, 'init', CURRENT_TIMESTAMP),
  ('100011', '星野原 徹', 'ホシノハラ トオル', '1', '1970-06-18', '3000', '1995-04-01', NULL, 'init', CURRENT_TIMESTAMP, 'init', CURRENT_TIMESTAMP),
  ('100012', '月岡台 薫', 'ツキオカダイ カオル', '2', '1981-12-16', '4000', '2006-04-01', NULL, 'init', CURRENT_TIMESTAMP, 'init', CURRENT_TIMESTAMP),
  ('100013', '雲井 修', 'クモイ オサム', '1', '1974-04-06', '4000', '1998-04-01', NULL, 'init', CURRENT_TIMESTAMP, 'init', CURRENT_TIMESTAMP),
  ('100014', '霧島沢 彩', 'キリシマザワ アヤ', '2', '1992-01-23', '3000', '2017-04-01', NULL, 'init', CURRENT_TIMESTAMP, 'init', CURRENT_TIMESTAMP),
  ('100015', '風見 剛', 'カザミ ツヨシ', '1', '1993-11-05', '3000', '2017-04-01', '2025-09-30', 'init', CURRENT_TIMESTAMP, 'init', CURRENT_TIMESTAMP),
  ('100016', '雪野 舞', 'ユキノ マイ', '2', '1967-11-28', '3000', '1990-04-01', NULL, 'init', CURRENT_TIMESTAMP, 'init', CURRENT_TIMESTAMP),
  ('100017', '波多 光', 'ハタ ヒカル', '9', '1979-11-03', '2000', '2001-04-01', NULL, 'init', CURRENT_TIMESTAMP, 'init', CURRENT_TIMESTAMP),
  ('100018', '森影 進', 'モリカゲ ススム', '1', '1991-02-13', '2000', '2013-04-01', NULL, 'init', CURRENT_TIMESTAMP, 'init', CURRENT_TIMESTAMP),
  ('100019', '小川辺 玲', 'オガワベ レイ', '2', '1989-05-15', '2000', '2014-04-01', NULL, 'init', CURRENT_TIMESTAMP, 'init', CURRENT_TIMESTAMP),
  ('100020', '大空 実', 'オオゾラ ミノル', '1', '1975-09-12', '3000', '1999-04-01', NULL, 'init', CURRENT_TIMESTAMP, 'init', CURRENT_TIMESTAMP),
  ('100021', '石垣原 純', 'イシガキハラ ジュン', '1', '1979-02-17', '4000', '2004-04-01', NULL, 'init', CURRENT_TIMESTAMP, 'init', CURRENT_TIMESTAMP),
  ('100022', '花園 千晴', 'ハナゾノ チハル', '2', '1979-01-22', '1000', '2003-04-01', NULL, 'init', CURRENT_TIMESTAMP, 'init', CURRENT_TIMESTAMP),
  ('100023', '竹中島 望', 'タケナカジマ ノゾミ', '2', '1987-02-26', '4000', '2011-04-01', NULL, 'init', CURRENT_TIMESTAMP, 'init', CURRENT_TIMESTAMP),
  ('100024', '松風 勇', 'マツカゼ イサム', '1', '1990-05-21', '3000', '2014-04-01', NULL, 'init', CURRENT_TIMESTAMP, 'init', CURRENT_TIMESTAMP);

-- 健診結果。judge_kbn は JudgeLogic で計算した値
INSERT INTO t_checkup (emp_no, fiscal_year, checkup_date, height, weight, bp_high, bp_low, hba1c, ldl, judge_kbn,
                       created_by, created_at, updated_by, updated_at) VALUES
  ('100001', 2025, '2025-08-21', 165.8, 56.8, 118, 77, 5.4, 108, 'A', 'init', CURRENT_TIMESTAMP, 'init', CURRENT_TIMESTAMP),
  ('100001', 2026, '2026-07-21', 165.8, 58.5, 119, 76, 5.6, 84, 'B', 'init', CURRENT_TIMESTAMP, 'init', CURRENT_TIMESTAMP),
  ('100002', 2025, '2025-10-05', 164.9, 55.1, 120, 86, 5.4, 93, 'B', 'init', CURRENT_TIMESTAMP, 'init', CURRENT_TIMESTAMP),
  ('100002', 2026, '2026-10-23', 164.9, 56.2, 119, 87, 5.6, 103, 'B', 'init', CURRENT_TIMESTAMP, 'init', CURRENT_TIMESTAMP),
  ('100003', 2025, '2025-08-19', 167.2, 61.3, 127, 90, 5.4, 108, 'C', 'init', CURRENT_TIMESTAMP, 'init', CURRENT_TIMESTAMP),
  ('100003', 2026, '2026-07-20', 167.2, 63.2, 126, 80, 4.9, 80, 'A', 'init', CURRENT_TIMESTAMP, 'init', CURRENT_TIMESTAMP),
  ('100004', 2025, '2025-09-13', 159.3, 53.3, 125, 94, 5.6, 127, 'C', 'init', CURRENT_TIMESTAMP, 'init', CURRENT_TIMESTAMP),
  ('100005', 2025, '2025-07-10', 174.6, 65.6, 133, 83, 5.3, 93, 'B', 'init', CURRENT_TIMESTAMP, 'init', CURRENT_TIMESTAMP),
  ('100005', 2026, '2026-09-16', 174.6, 65.9, 129, 92, 5.2, 105, 'C', 'init', CURRENT_TIMESTAMP, 'init', CURRENT_TIMESTAMP),
  ('100006', 2025, '2025-07-10', 157.0, 52.7, 143, 98, 5.7, 126, 'C', 'init', CURRENT_TIMESTAMP, 'init', CURRENT_TIMESTAMP),
  ('100007', 2025, '2025-10-09', 179.8, 72.6, 134, 79, 5.2, 95, 'B', 'init', CURRENT_TIMESTAMP, 'init', CURRENT_TIMESTAMP),
  ('100007', 2026, '2026-10-01', 179.8, 69.9, 115, 79, 4.9, 124, 'B', 'init', CURRENT_TIMESTAMP, 'init', CURRENT_TIMESTAMP),
  ('100008', 2025, '2025-09-21', 160.0, 52.8, 117, 78, 5.4, 76, 'A', 'init', CURRENT_TIMESTAMP, 'init', CURRENT_TIMESTAMP),
  ('100009', 2025, '2025-08-10', 165.1, 59.7, 138, 87, 5.1, 116, 'B', 'init', CURRENT_TIMESTAMP, 'init', CURRENT_TIMESTAMP),
  ('100009', 2026, '2026-06-23', 165.1, 60.1, 137, 88, 5.7, 115, 'B', 'init', CURRENT_TIMESTAMP, 'init', CURRENT_TIMESTAMP),
  ('100010', 2026, '2026-09-23', 158.3, 55.6, 113, 83, 4.9, 123, 'B', 'init', CURRENT_TIMESTAMP, 'init', CURRENT_TIMESTAMP),
  ('100011', 2025, '2025-08-14', 167.1, 57.5, 137, 82, 5.6, 101, 'B', 'init', CURRENT_TIMESTAMP, 'init', CURRENT_TIMESTAMP),
  ('100011', 2026, '2026-07-14', 167.1, 55.9, 133, 85, 5.3, 98, 'B', 'init', CURRENT_TIMESTAMP, 'init', CURRENT_TIMESTAMP),
  ('100012', 2025, '2025-10-28', 167.2, 58.4, 141, 87, 5.1, 125, 'C', 'init', CURRENT_TIMESTAMP, 'init', CURRENT_TIMESTAMP),
  ('100013', 2025, '2025-09-10', 170.4, 61.4, 136, 82, 5.5, 87, 'B', 'init', CURRENT_TIMESTAMP, 'init', CURRENT_TIMESTAMP),
  ('100013', 2026, '2026-09-10', 170.4, 61.0, 122, 90, 5.1, 118, 'C', 'init', CURRENT_TIMESTAMP, 'init', CURRENT_TIMESTAMP),
  ('100014', 2025, '2025-10-16', 155.0, 52.0, 137, 77, 5.0, 101, 'B', 'init', CURRENT_TIMESTAMP, 'init', CURRENT_TIMESTAMP),
  ('100014', 2026, '2026-09-07', 155.0, 54.0, 118, 82, 6.4, 81, 'C', 'init', CURRENT_TIMESTAMP, 'init', CURRENT_TIMESTAMP),
  ('100016', 2025, '2025-08-23', 159.9, 55.2, 140, 94, 5.6, 129, 'C', 'init', CURRENT_TIMESTAMP, 'init', CURRENT_TIMESTAMP),
  ('100017', 2025, '2025-08-24', 167.2, 57.1, 127, 81, 5.6, 125, 'B', 'init', CURRENT_TIMESTAMP, 'init', CURRENT_TIMESTAMP),
  ('100017', 2026, '2026-06-22', 167.2, 60.6, 119, 81, 5.0, 127, 'B', 'init', CURRENT_TIMESTAMP, 'init', CURRENT_TIMESTAMP),
  ('100018', 2025, '2025-08-26', 177.3, 78.0, 124, 85, 5.5, 86, 'B', 'init', CURRENT_TIMESTAMP, 'init', CURRENT_TIMESTAMP),
  ('100018', 2026, '2026-08-28', 177.3, 75.3, 135, 85, 5.2, 101, 'B', 'init', CURRENT_TIMESTAMP, 'init', CURRENT_TIMESTAMP),
  ('100019', 2025, '2025-10-11', 165.0, 55.9, 126, 84, 5.7, 112, 'B', 'init', CURRENT_TIMESTAMP, 'init', CURRENT_TIMESTAMP),
  ('100019', 2026, '2026-08-14', 165.0, 53.8, 132, 79, 6.5, 94, 'D', 'init', CURRENT_TIMESTAMP, 'init', CURRENT_TIMESTAMP),
  ('100020', 2025, '2025-08-02', 170.4, 70.6, 135, 95, 5.2, 102, 'C', 'init', CURRENT_TIMESTAMP, 'init', CURRENT_TIMESTAMP),
  ('100021', 2025, '2025-09-23', 177.3, 76.0, 121, 86, 5.2, 90, 'B', 'init', CURRENT_TIMESTAMP, 'init', CURRENT_TIMESTAMP),
  ('100021', 2026, '2026-07-18', 177.3, 75.6, 136, 91, 5.1, 106, 'C', 'init', CURRENT_TIMESTAMP, 'init', CURRENT_TIMESTAMP),
  ('100022', 2025, '2025-07-03', 158.2, 57.4, 138, 89, 5.0, 89, 'B', 'init', CURRENT_TIMESTAMP, 'init', CURRENT_TIMESTAMP),
  ('100022', 2026, '2026-08-16', 158.2, 60.2, 131, 89, 5.5, 125, 'B', 'init', CURRENT_TIMESTAMP, 'init', CURRENT_TIMESTAMP),
  ('100023', 2025, '2025-08-08', 168.9, 62.3, 124, 83, 5.5, 88, 'A', 'init', CURRENT_TIMESTAMP, 'init', CURRENT_TIMESTAMP),
  ('100023', 2026, '2026-06-27', 168.9, 61.0, 136, 90, 5.0, 100, 'C', 'init', CURRENT_TIMESTAMP, 'init', CURRENT_TIMESTAMP),
  ('100024', 2025, '2025-08-04', 179.0, 78.2, 133, 88, 4.9, 93, 'B', 'init', CURRENT_TIMESTAMP, 'init', CURRENT_TIMESTAMP);
