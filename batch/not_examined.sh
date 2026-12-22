#!/bin/sh
# 健診の未受診者の一覧を CSV に出す（Linux サーバー用）
# 使い方: ./not_examined.sh [年度]
# 終了コード: 0 = 正常、1 = 引数の誤り、9 = 異常終了
cd "$(dirname "$0")" || exit 9
exec java -Dfile.encoding=UTF-8 -cp "lib/*" jp.example.kenko.batch.NotExaminedListBatch batch.properties "$@"
