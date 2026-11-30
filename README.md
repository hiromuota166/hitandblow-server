# hitandblow-server

Hit & Blow のバックエンド API。クライアントは iOS アプリ [BLE_HitAndBlow](https://github.com/hiromuota166/BLE_HitAndBlow)。

## 技術

| もの | 使うもの |
|---|---|
| 言語 | Java 21 |
| フレームワーク | Spring Boot |
| ビルド | Gradle（Groovy DSL） |
| DB | SQL を直接書く（MyBatis か JdbcTemplate） |
| テスト | JUnit 5 |

## ルール

- 答え（`Code`）は 3 桁、数字の重複なし、各桁 0〜9
- Hit：数字と位置が両方合っている
- Blow：数字は合っているが位置が違う
