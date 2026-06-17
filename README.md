# カラオケ デンモク（電子目次本）システム サンプル

Java 8 + Maven + JSF（Mojarra）で作った、カラオケのデンモク（リモコン端末）を模したサンプル Web アプリです。

## 機能

メインメニューから以下の操作ができます。

| 機能 | 内容 |
| --- | --- |
| 🎵 曲名検索 | 曲名・よみがなであいまい検索し、曲を予約 |
| 🎤 歌手検索 | 歌手名で検索、または歌手一覧から選んで曲を予約 |
| 📜 履歴 | 予約（歌唱）した曲の履歴を新しい順に表示。クリアも可能 |
| ⭐ 採点 | 履歴の曲を採点（70〜100点をシミュレート、ランク判定付き） |

## 技術スタック

- Java 8（`source`/`target` 1.8）
- Maven（war パッケージング）
- JSF 2.2 / Mojarra（Facelets, `@ManagedBean`）
- Jetty（`jetty-maven-plugin` で起動）

## ディレクトリ構成

```
src/main/java/com/example/karaoke/
  model/    Song, HistoryEntry
  service/  KaraokeService（アプリスコープのデータ管理）
  bean/     SongSearchBean / ArtistSearchBean / HistoryBean / ScoreBean
src/main/webapp/
  index.xhtml                  メインメニュー
  pages/                       各機能の画面
  WEB-INF/templates/layout.xhtml  共通レイアウト
  resources/css/style.css      スタイル
```

## ビルドと実行

```bash
# ビルド（WAR を生成）
mvn clean package

# 開発サーバーで起動
mvn jetty:run
```

起動後、ブラウザで <http://localhost:8080/> を開いてください。

> データはメモリ上に保持されるため、サーバーを再起動すると履歴はクリアされます。
