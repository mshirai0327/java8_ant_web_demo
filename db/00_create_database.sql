-- DB とアプリ用のユーザーを作る。最初の1回だけ、postgres ユーザーで実行する
-- パスワードは手元の練習用。サーバーに置くときは必ず変える
CREATE ROLE kenko_app LOGIN PASSWORD 'kenko_pass';
CREATE DATABASE kenko OWNER kenko_app TEMPLATE template0 ENCODING 'UTF8' LC_COLLATE 'C' LC_CTYPE 'C';
