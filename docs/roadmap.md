# ロードマップ

大まかな順番。細かい中身は毎日の issue で決める。終わったら `[x]` にして issue 番号を書く。

## 1. 素の Java（フレームワークなし）

Swift の [GameLogic.swift](https://github.com/hiromuota166/BLE_HitAndBlow/blob/main/BLE_HitAndBlow/Model/GameLogic.swift) を手本に、入力チェックと判定を Java で書く。
サーバーでも「端末から届いた値を信じずに確かめる」ために使う。

プロジェクトは最初から Spring Boot の形で作るが、この段階では Spring の機能は使わない（JUnit のテストだけ）。

- [x] JDK 21 を入れ、Spring Initializr でプロジェクトを作って `./gradlew test` を通す（#1）
- [x] `Code` クラス：3桁かどうかのチェック（例外を投げる）（#2）
- [x] `Code` クラス：重複と 0〜9 の範囲のチェック（#3）
- [x] テストを自分で考えて書く（#11）
- [x] 判定の結果を表す `GuessResult` を `record` で作る（#12）
- [ ] Hit と Blow の判定（`GuessResult` を返す）（#13）

## 2. Spring Boot で API

- [ ] `build.gradle` に Web を自分で足して、`GET /hello` を返す（#17）
- [ ] JSON を返す（`record` と Jackson）（#18）
- [ ] `POST /judge`：答えと予想を受け取って Hit / Blow を返す
- [ ] 入力がおかしいときに 400 を返す（例外の扱い）

## 3. DB（SQL を自分で書く）

- [ ] H2（メモリの DB）で表を作る
- [ ] MyBatis か JdbcTemplate を選ぶ
- [ ] 戦績を保存する `POST /games`
- [ ] 戦績を読む `GET /games`
- [ ] PostgreSQL か MySQL に切り替える

## 4. 自宅サーバーで動かす

- [ ] jar を作って Ubuntu で動かす
- [ ] systemd で常駐、nginx の裏に置く（ServerStudy の健康診断 API と同じ形）
- [ ] Cloudflare Tunnel で公開する

## 5. その先（要求設計のあとで決める）

- ユーザー登録、ランキング、iOS アプリからの呼び出し など

## 苦手メモ

レビューで分かった「あやしい所」をここに1行ずつ足す。次の issue で復習に使う。

- `throw` のあとの `else` は要らない。ダメな条件を上から縦に並べる（#2、#3）
- メソッドの名前は動詞から始める（`digitsCheck` → `checkDigits`）（#3）
- `0`・`9` のような数をそのまま書かず、`static final` の定数にする（#3）
- 変数は、使う場所の近くで作る（#3）
