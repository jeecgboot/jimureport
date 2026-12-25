[中文](./README.md) | [English](./.github/README.md) | 日本語



# JimuReport（積木レポート）—— 無料・オープンソースの帳票＆BI ツール

v2.6.0 | 2026-12-25


[![](https://img.shields.io/badge/Author-北京国炬信息技术-orange.svg)](https://guojusoft.com)
[![](https://img.shields.io/badge/Website-JimuReport-blue.svg)](http://jimureport.com)
[![](https://img.shields.io/badge/Docs-ドキュメント-9cf.svg)](https://help.jimureport.com)
[![](https://img.shields.io/badge/無料-商用利用可-success.svg)](https://jimureport.com/vip)
[![](https://img.shields.io/badge/AI-帳票%20%26%20ChatBI-ff5722.svg)](https://jimureport.com/skills)
[![GitHub stars](https://img.shields.io/github/stars/jeecgboot/JimuReport.svg?style=social&label=Stars)](https://github.com/jeecgboot/JimuReport)
[![GitHub forks](https://img.shields.io/github/forks/jeecgboot/JimuReport.svg?style=social&label=Fork)](https://github.com/jeecgboot/JimuReport)

> [!TIP]
> **🚀 新製品：[Prompt2App](https://prompt2app.dev/?utm_source=github_jimureport&utm_medium=readme) —— ひとこと伝えるだけで、AI がアプリを丸ごと生成。** [無料で試す →](https://prompt2app.dev/?utm_source=github_jimureport&utm_medium=readme)


> **JimuReport：無料・オープンソースの帳票＆BI ツール。ビジュアル帳票設計、データ大画面、ダッシュボード、印刷設計、データ入力をこれ一つで。AI がひとことで帳票や大画面を生成し、Chat2BI による対話型データ分析、Excel ライクなオンライン設計、中国国産データベースにも対応。FineReport や RunQian Report の無料の代替ツールです。** ✨


## 製品紹介

JimuReport は、ビジュアル帳票設計、データ大画面、ダッシュボード、印刷設計、データ入力、Chat2BI による対話型データ分析を一体化した**無料・オープンソースの帳票＆BI ツール**です。機能は無料で商用利用も可能、FineReport や RunQian Report の無料の代替としてご利用いただけます。

**AI 時代の帳票製品**：ひとことで帳票・大画面・ポータルを生成し、対話しながら帳票や大画面を修正できます。手作業から解放され、「使い方がわからない」という悩みもなくなります。

- **✨ AI アシスタント**：デザイナーに AI の入口を内蔵し、設定すればすぐに使えます。要件をひとことで伝えるか、スクリーンショットをアップロードするだけで、帳票・大画面・ダッシュボードを自動生成。気に入らなければ続けて話しかけるだけで、AI が修正と最適化を重ねます。
- **🎨 スマート大画面**：ひとことで完全なデータ大画面を生成。グラフの配置、配色テーマ、データバインドまで一度に完了します。Word ライクな設計で、コンポーネントを自由にドラッグして微調整できます。
- **💡 Chat2BI 対話型データ分析（JimuChatBI）**：初の無料・オープンソースの対話型 BI。SQL もドラッグ操作による設定も不要で、質問するだけで表・グラフ・グループ集計が得られます。
- **⚡ AI Skills**：オープンソースの Claude Code スキル集（[jeecgboot/skills](https://github.com/jeecgboot/skills)）。Claude Code 上で、自然言語から直接、帳票・大画面・ダッシュボード・ChatBI を作成できます。
- **📝 Excel ライクなデザイナー**：オンラインでドラッグ＆ドロップ、WYSIWYG。複雑な帳票も細かく調整できます。
- **💎 エンタープライズ機能**：グループ / クロス集計 / 親子帳票、**複数シート帳票**、データのドリルダウン、**ワンクリック印刷**、定型用紙への重ね印刷・請求書印刷、**データ入力**、**モバイル帳票**、QR コード / バーコードなど。
- **🚀 あらゆるシーンに対応**：大画面、ダッシュボード、ポータル、モバイルまで、一度の開発で各端末に対応。中国国産データソースとも互換性があります。

> - **オープンソースに注力** —— 「プロフェッショナル・使いやすい・AI でスマート」なデータ可視化帳票、大画面、ポータルを目指しています
> - **ライセンス** —— 機能は無料、商用利用可、コードは非公開


## 開発の背景

帳票は企業の IT 構築に欠かせない要素ですが、無料で使いやすい製品は長らく不足していました。無料のものは機能が弱くスマートさに欠け、商用の帳票ツールは高価です。だからこそ、私たちは無料の帳票ツールを作ろうと考えました。

では、どのような帳票ツールを作るべきでしょうか。ローコードの考え方が広まるにつれ、「先にツールでテンプレートを設計し、その後システムに組み込む」という従来の方式は時代遅れになりつつあります。私たちが目指すのは、完全オンライン設計、ビジュアル、誰でもすぐ使える操作性を備えた、本当にシンプルで使いやすくスマートな帳票ツールです。

さらに AI の波を受け、JimuReport は **AI 機能**を取り入れました。Claude Code スキルを内蔵し、ひとことで帳票・大画面・ダッシュボード、そして **JimuChatBI による対話型分析**を生成できます。帳票設計は「ドラッグ」から「対話」へと進化し、真のスマートさと効率を実現します。

**JimuChatBI —— 初の無料・オープンソースの対話型インテリジェントデータ分析製品（Chat2BI）**：本物の AI 帳票が誕生しました。チャットのように分析要件を伝えるだけで、表・グラフ・グループ集計を自動生成。対話による AI の修正と最適化にも対応し、複雑な帳票も楽にこなせます。


## JimuReport を選ぶ理由

>    **永久無料 · AI 搭載 · あらゆるシーンに対応** —— **JimuChatBI：初の無料・オープンソースの対話型インテリジェントデータ分析製品（Chat2BI）**。ひとことで帳票とデータ大画面を生成し、Excel ライクなドラッグ操作で設計。30 以上のデータソース、複雑な帳票、精密な印刷、データ入力、大画面、ダッシュボードまで揃った、ローコード時代の帳票ツールの決定版です！

- **JimuChatBI 登場**：**初の無料・オープンソースの対話型インテリジェントデータ分析製品（Chat2BI）**。AI にひとこと伝えるだけで、表・グラフ・グループ集計を自動生成。データ大画面も同じくひとことで完成し、データ分析を AI 時代へ導きます。
- **素早い統合**：SpringBoot ベースのプロジェクトであれば、すばやく組み込めます。
- **AI の活用**：Claude Code スキル（AI 帳票 / 大画面 / ダッシュボード / ChatBI）を内蔵。ひとこと、または一枚のスクリーンショットから編集可能なビジュアルページを自動生成し、対話による AI の修正と最適化にも対応します。
- **Excel ライクなデザイナー**：Web 上でドラッグ設計、WYSIWYG。複数シート、行・列数無制限、ウィンドウ枠の固定に加え、SUMIFS / VLOOKUP / IF などの帳票関数や式による自動集計に対応します。
- **複雑な帳票**：グループ、クロス集計、親子、明細、複数ヘッダー、データのドリルダウン、アラート、条件検索、QR コード / バーコード帳票を網羅。
- **データ連動とビッグデータ**：30 以上のデータソース（MySQL、Oracle、DM（達夢）、KingbaseES、Hive、ClickHouse、Doris、ES、MongoDB、ファイル / 複数ファイルなど）に対応。SQL / API / JSON / WebSocket の複数ソースのバインドと、グラフの連動・ドリルダウンをサポートします。
- **中国国産環境（信創）への対応**：DM（達夢）、KingbaseES、ShenTong、Huawei GaussDB などの国産データベースに適合し、Kylin、UOS などの国産 OS 上で動作します。
- **精密な印刷とデータ入力**：定型用紙への重ね印刷、背景印刷に対応し、請求書や証明書もずれなく印刷。オンライン入力からデータベースへの書き戻し、Excel / PDF / Word / 画像へのエクスポートが可能です。
- **大画面とダッシュボード**：ECharts の 28 種類以上のグラフ、Word ライクなドラッグ操作の大画面、24 列グリッドのダッシュボードに、ポータルの業務ボードを組み合わせられます。
- **モバイルを含む全シーン対応**：帳票・大画面・ダッシュボードを一度開発すれば、PC / モバイル / 大画面 / ポータルに対応します。



## クイック統合

> SpringBoot ベースのプロジェクトにすばやく組み込めます。SpringBoot4 版は JDK17 以上、SpringBoot2 版は JDK8 以上が必要です。詳しい設定は[クイック統合ドキュメント](https://help.jimureport.com/quick.html)をご覧ください。

> ⚠️ **v2.5.4 以降、署名の仕組みが変更されました**：JimuReport と JimuBI は必ず同時にアップグレードし、JimuChatBI は `1.2.0` を使用してください。そうしないと署名検証に失敗します。

#### ステップ 1：JimuReport の依存関係を追加

-   springboot3（AI アシスタント対応）

```
 <dependency>
    <groupId>org.jeecgframework.jimureport</groupId>
    <artifactId>jimureport-spring-boot3-starter</artifactId>
    <version>2.6.0</version>
 </dependency>
 <!-- MongoDB、Redis、ファイルデータセットのサポートパッケージ（必要に応じて追加） -->
 <dependency>
    <groupId>org.jeecgframework.jimureport</groupId>
    <artifactId>jimureport-nosql-starter3</artifactId>
    <version>2.6.0</version>
 </dependency>
 <!-- バックエンドのエクスポート API 用 ECharts グラフサポートパッケージ（必要に応じて追加） -->
 <dependency>
    <groupId>org.jeecgframework.jimureport</groupId>
    <artifactId>jimureport-echarts-starter</artifactId>
    <version>2.3.0</version>
 </dependency>
```

-   springboot4（AI アシスタント対応）

```
 <dependency>
    <groupId>org.jeecgframework.jimureport</groupId>
    <artifactId>jimureport-spring-boot4-starter</artifactId>
    <version>2.6.0</version>
 </dependency>
```

-   springboot2（AI アシスタント非対応）

```
 <dependency>
    <groupId>org.jeecgframework.jimureport</groupId>
    <artifactId>jimureport-spring-boot-starter</artifactId>
    <version>2.5.4.1</version>
 </dependency>
 <dependency>
    <groupId>org.jeecgframework.jimureport</groupId>
    <artifactId>jimureport-nosql-starter</artifactId>
    <version>2.1.0</version>
 </dependency>
 <dependency>
    <groupId>org.jeecgframework.jimureport</groupId>
    <artifactId>jimureport-echarts-starter</artifactId>
    <version>2.3.0</version>
 </dependency>
```

#### ステップ 2：JimuBI の依存関係を追加（大画面とダッシュボード）

-   springboot3（AI アシスタント対応）

```
<dependency>
  <groupId>org.jeecgframework.jimureport</groupId>
  <artifactId>jimubi-spring-boot3-starter</artifactId>
  <version>2.6.0</version>
</dependency>
```

-   springboot4（AI アシスタント対応）

```
<dependency>
  <groupId>org.jeecgframework.jimureport</groupId>
  <artifactId>jimubi-spring-boot4-starter</artifactId>
  <version>2.6.0</version>
</dependency>
```

-   springboot2（AI アシスタント非対応）

```
 <dependency>
   <groupId>org.jeecgframework.jimureport</groupId>
   <artifactId>jimubi-spring-boot-starter</artifactId>
   <version>2.3.2</version>
 </dependency>
```

#### ステップ 3：JimuChatBI の依存関係を追加（対話型インテリジェントデータ分析）

springboot4 版
```
<!-- ChatBI 対話型データ分析 -->
<dependency>
    <groupId>org.jeecgframework.jimureport</groupId>
    <artifactId>jimuchatbi-spring-boot4-starter</artifactId>
    <version>1.2.0</version>
</dependency>
```
springboot3 版
```
<!-- ChatBI 対話型データ分析 -->
<dependency>
    <groupId>org.jeecgframework.jimureport</groupId>
    <artifactId>jimuchatbi-spring-boot3-starter</artifactId>
    <version>1.2.0</version>
</dependency>
```

#### ステップ 4：SQL の初期化と必要な設定

- https://help.jimureport.com/quick.html


## 技術ドキュメント

| リソース | URL |
| --- | --- |
| 🎯 オンラインデモ | http://jimureport.com/login （携帯電話番号で簡単登録、無料で利用可能） |
| 📖 開発ドキュメント | https://help.jimureport.com |
| 🤖 AI アシスタント | https://help.jimureport.com/rumen/aiAssistant/ |
| 🧩 AI Skills | https://github.com/jeecgboot/skills |
| 🎬 動画チュートリアル | http://jimureport.com/doc/video |
| 🐛 問題の報告 | https://github.com/jeecgboot/JimuReport/issues/new |
| 💬 QQ グループ | 873666520、854804538（満員）、③596660273（満員）、①212391162（満員）、②929646317（満員） |



## AI アシスタントの設定

> AI アシスタントは **SpringBoot4 / SpringBoot3**（`jimureport-spring-boot4-starter` / `jimureport-spring-boot3-starter`）に対応しています。設定が完了すると、帳票デザイナーに AI の入口が自動的に表示されます。**追加のデプロイは不要**で、すぐに使えます。
>
> 詳細：[AI アシスタント設定ドキュメント](https://help.jimureport.com/rumen/aiAssistant/) · [設定チュートリアル](https://my.oschina.net/jeecg/blog/19711672)

`application.yml` に以下の設定を追加します：

```yaml
jeecg:
  jmreport:
    ai:
      # OpenAI 互換 API のアドレス（必須）
      base-url: https://api.deepseek.com
      # API Key（必須。空の場合、AI 機能は利用できません）
      api-key: sk-xxxxxxxxxxxxxxxxxxxx
      # モデル名（必須）
      model: deepseek-flash
      # 1 回の生成における最大 token 数（任意）。DeepSeek の有効範囲は [1, 393216]
      max-tokens:
      # サンプリング温度（任意）。0 を推奨（出力が安定します）
      temperature: 0
      # chat-completions のパス（任意）。デフォルトは /v1/chat/completions
      completions-path: /v1/chat/completions
      # AI によるテーブル自動作成スイッチ：指定データソースでの DDL/DML の実行を AI に許可します
      # ⚠️ セキュリティ警告：この機能はデータベースを直接操作します。本番環境では必ず false に設定してください
      autoTableEnabled: false
```

#### 対応している AI プロバイダー

JimuReport は **OpenAI Chat Completions API** と互換性のあるすべてのプロバイダーに対応しています。よく使われるものは次のとおりです：

| プロバイダー | base-url | 推奨モデル |
| --- | --- | --- |
| DeepSeek（推奨） | `https://api.deepseek.com` | `deepseek-flash` |
| OpenAI | `https://api.openai.com` | `gpt-4o` |
| Qwen（Alibaba Cloud） | `https://dashscope.aliyuncs.com/compatible-mode` | `qwen-max` |
| ERNIE Bot（Baidu） | `https://qianfan.baidubce.com/v2` | `ernie-4.5-8k` |
| Kimi（Moonshot AI） | `https://api.moonshot.cn` | `moonshot-v1-32k` |
| Azure OpenAI | `https://<your-resource>.openai.azure.com` | `gpt-4o` |

> OpenAI Chat Completions API 形式に対応したプロバイダーであれば、`base-url` に該当アドレスを指定するだけで接続できます。


## デプロイと実行

#### jimureport-example の動作環境

- JDK17 以上（本プロジェクトは SpringBoot4 構成）
- MySQL 5.7 以上。`db/jimureport.mysql5.7.create.sql` を手動で実行すると、jimureport データベースが自動的に作成されます
- プロジェクト設定：`src/main/resources/application-dev.yml`
- Redis（任意）

#### インストール不要版

- [統合版をソースコードから実行](https://github.com/jeecgboot/JimuReport/tree/master/jimureport-example)
- [Docker でクイック起動](https://help.jimureport.com/docker.html)
- [インストール不要版](https://pan.baidu.com/s/1z9VmMz4HCc7GMVbzugetLQ?pwd=xafr)

> デフォルトアカウント：admin。パスワードのデフォルトは 123456 ではなくなりました。未設定の場合は起動のたびにランダム生成され、起動ログに出力されます。環境変数 `JIMU_ADMIN_PASSWORD` または設定 `spring.security.user.password` で固定できます。[パスワードの変更も可能です](https://help.jimureport.com/qa?_highlight=%E5%AF%86%E7%A0%81#4-jimureport-example%E9%A1%B9%E7%9B%AE%E6%80%8E%E4%B9%88%E4%BF%AE%E6%94%B9%E9%BB%98%E8%AE%A4%E5%AF%86%E7%A0%81)


## AI による自動生成

> [AI アシスタントの設定](#ai-アシスタントの設定)が完了すると、帳票デザイナーですぐに AI を利用できます。要件をひとことで伝えるか、スクリーンショットをアップロードするだけで、AI が完全な**帳票、大画面、ダッシュボード、対話型 BI** を自動生成。データ可視化の全シーンをカバーし、面倒なドラッグ操作は不要です。
>
> **🎉 JimuChatBI —— 初の無料・オープンソースの対話型インテリジェントデータ分析製品（Chat2BI）**：AI にひとこと伝えるだけで、表・グラフ・グループ集計を自動生成し、複雑な帳票も楽にこなせます。データ大画面も同じくひとことで完成。対話による AI の修正と最適化にも対応し、データ分析を AI 時代へ導きます。

#### 🤖 AI アシスタントの機能一覧

| シーン | 機能の説明 | プロンプト例 |
| --- | --- | --- |
| **AI 帳票** | 自然言語のひとことで、グループ・クロス集計・親子など各種の複雑な帳票を生成 | 部門別にグループ化した給与集計帳票を作って |
| **AI 大画面** | ひとことで完全な大画面を生成し、グラフの配置、配色テーマ、データバインドまで自動で完了 | スマート物流の監視大画面を作って |
| **AI ダッシュボード** | KPI ボードや業務ダッシュボードを自動生成し、複数グラフの組み合わせに対応 | 営業・販売の KPI ボードを生成して |
| **AI 対話型 BI（JimuChatBI）** | **初の無料・オープンソースの対話型インテリジェントデータ分析製品（Chat2BI）**。自然言語での対話によりデータを自動検索し、可視化されたインサイトを生成。対話による AI の修正と最適化にも対応 | 今年の地域別売上の推移は？；部門別にグループ化した給与集計帳票を作って |
| **スクリーンショットからの復元** | 帳票 / 大画面のスクリーンショットをアップロードすると、AI が自動認識して編集可能なテンプレートに復元 | —— |
| **AI によるテーブル自動作成** | 帳票の要件に応じて AI がテーブルを自動作成し、サンプルデータを投入して効果をすばやく検証 | `autoTableEnabled: true` の設定が必要 |

> プロンプト例集：[AI 帳票](https://help.jimureport.com/rumen/jimureport-prompts) · [AI 大画面](https://help.jimureport.com/rumen/bigscreen-prompts)

#### 🚀 JimuReport Skills

Claude Code 上で、ひとことで帳票・大画面・ダッシュボードを生成できます。インストール方法は公式サイトをご覧ください：[https://jimureport.com/skills](https://jimureport.com/skills)


## 対応データベース

中国国産データベース、一般的なデータベース、NoSQL など 30 種類以上のデータソースに対応。DM（達夢）、KingbaseES、ShenTong、Huawei GaussDB などの国産データベースに全面的に適合し、CSV や MongoDB などの非物理データベースも SQL で検索できます。

|  データベース   |  対応   |
| --- | --- |
|   MySQL   |  √   |
|  Oracle、Oracle9i   |  √   |
|  SqlServer、SqlServer2012   |  √   |
|   PostgreSQL   |  √   |
|   DB2、Informix   |  √   |
|   MariaDB   |  √   |
|  SQLite、Hsqldb、Derby、H2   |  √   |
|   DM（達夢）、KingbaseES、ShenTong   |  √   |
|   Huawei GaussDB、XuGu、HighGo、TDengine   |  √   |
|   Alibaba Cloud PolarDB、PPAS、HerdDB   |  √   |
|  Hive、HBase、CouchBase   |  √   |
|  Excel、CSV、JSON ファイルのインポートデータセット   |  √   |
|  SQLite、TiDB、Doris、ClickHouse、MongoDB-BI   |  √   |
|  Elasticsearch、MongoDB  |  √   |

スクリプトが提供されていないデータベースについては、[ドキュメント](https://my.oschina.net/jeecg/blog/4905722)を参考にご自身で変換してください。


## 機能一覧

その他の機能一覧：[http://jimureport.com/plan](http://jimureport.com/plan)

<details>
<summary><b>帳票デザイナーの機能一覧（クリックして展開）</b></summary>

```
├─帳票デザイナー
│  ├─AI による自動生成
│  │  ├─自然言語のひとことで帳票を生成（Claude Code スキル）
│  │  ├─スクリーンショットを認識し、編集可能なテンプレートに復元
│  ├─データソース / データセット
│  │  ├─Oracle、MySQL、SQLServer、PostgreSQL など主要データベースに対応
│  │  ├─SQL 作成画面の入力支援（データソース内のテーブル一覧とフィールド一覧を表示）
│  │  ├─SQL データセット
│  │  ├─API データセット（API 経由でデータを取得）
│  │  ├─JSON データセット
│  │  ├─ストアドプロシージャデータセット
│  │  ├─パラメータ対応
│  │  ├─単一 / 複数データソースの設定に対応
│  │  ├─マルチソース帳票（1 つの帳票に複数データセットを関連付け、データベースを横断して取得）
│  ├─セルの書式
│  │  ├─罫線
│  │  ├─フォントサイズ
│  │  ├─フォントの色
│  │  ├─背景色
│  │  ├─太字
│  │  ├─水平・垂直方向の均等割り付け
│  │  ├─文字の自動折り返し設定
│  │  ├─画像を背景に設定
│  │  ├─行数・列数無制限
│  │  ├─デザイナー内でのウィンドウ枠の固定
│  │  ├─セルの内容や書式のコピー、貼り付け、削除など
│  │  ├─その他
│  ├─帳票要素
│  │  ├─テキスト型：テキストを直接入力。数値テキストは小数桁数を設定可能
│  │  ├─画像型：画像のアップロードに対応
│  │  ├─グラフ型
│  │  ├─関数型
│  │  └─合計
│  │  └─平均値
│  │  └─最大値
│  │  └─最小値
│  ├─背景
│  │  ├─背景色の設定
│  │  ├─背景画像の設定
│  │  ├─背景の透明度の設定
│  │  ├─背景サイズの設定
│  ├─データディクショナリ
│  ├─帳票印刷
│  │  ├─カスタム印刷
│  │  └─処方箋、逮捕状、紹介状などカスタム様式の設計・印刷
│  │  ├─シンプルなデータ印刷
│  │  └─入出庫伝票、販売表の印刷
│  │  └─パラメータ付き印刷
│  │  └─ページ分割印刷
│  │  ├─定型用紙への重ね印刷
│  │  └─不動産証書の印刷
│  │  └─請求書の印刷
│  ├─データ帳票
│  │  ├─グループ帳票
│  │  └─横方向のデータグループ化
│  │  └─縦方向のデータグループ化
│  │  └─多段ループヘッダーのグループ化
│  │  └─横方向グループの小計
│  │  └─縦方向グループの小計
│  │  └─総計
│  │  ├─クロス集計帳票
│  │  ├─明細表
│  │  ├─条件検索付き帳票
│  │  ├─式を使った帳票
│  │  ├─QR コード / バーコード付き帳票
│  │  ├─複数ヘッダーの複雑な帳票
│  │  ├─親子帳票
│  │  ├─アラート帳票
│  │  ├─ドリルダウン帳票
│  │  ├─複数シート帳票
│  ├─データ入力
│  │  ├─オンライン入力
│  │  ├─データベースへの書き戻し
│  │  ├─入力検証ルール
│  │  ├─ドロップダウン / ディクショナリ / 日付などの入力コントロール
│  │  ├─入力データの一括インポート
│  ├─グラフ帳票
│  │  ├─縦棒グラフ
│  │  ├─折れ線グラフ
│  │  ├─円グラフ
│  │  ├─複合グラフ（折れ線＋縦棒）
│  │  ├─散布図
│  │  ├─ファネルチャート
│  │  ├─レーダーチャート
│  │  ├─ピクトグラム
│  │  ├─地図
│  │  ├─ゲージ
│  │  ├─関係図
│  │  ├─グラフの背景
│  │  ├─グラフの動的更新
│  │  ├─グラフのデータディクショナリ
│  ├─パラメータ
│  │  ├─パラメータ設定
│  │  ├─パラメータ管理
│  ├─インポート / エクスポート
│  │  ├─Excel のインポート
│  │  ├─Excel、PDF、Word、画像のエクスポート
│  ├─印刷設定
│  │  ├─印刷範囲の設定
│  │  ├─プリンターの設定
│  │  ├─プレビュー
│  │  ├─ページ番号の印刷設定
│  ├─モバイル対応
│  │  ├─モバイルでの帳票 / グラフの閲覧
│  │  ├─モバイルでのデータ入力
│  ├─高度な機能
│  │  ├─データの定期更新
│  │  ├─セルのハイパーリンク / 画面遷移
│  │  ├─ドリルダウン連動
│  │  ├─データキャッシュ
│  │  ├─JS / バックエンド拡張
```

</details>

<details>
<summary><b>大画面デザイナーの機能一覧（クリックして展開）</b></summary>

```
├─大画面デザイナー
│  ├─システム機能
│  │  ├─静的 / 動的データソースの設定
│  │  ├─基本機能
│  │  └─ドラッグ＆ドロップ設計
│  │  └─大画面の追加、削除、変更、検索
│  │  └─大画面のデータとスタイルのコピー
│  │  └─大画面のプレビューと共有
│  │  └─データの自動保存と手動復元
│  │  └─大画面のパスワード設定
│  │  └─コンポーネントレイヤーの削除、グループ化、上下移動、最前面 / 最背面への移動など
│  │  ├─背景設定
│  │  └─大画面の幅と高さの設定
│  │  └─大画面の説明の設定
│  │  └─背景色、背景画像の設定
│  │  └─カバー画像の設定
│  │  └─拡大縮小率の設定
│  │  └─環境アドレスの設定
│  │  └─透かしの設定
│  │  ├─地図設定
│  │  └─地図の追加
│  │  └─地図データの分離
│  ├─グラフ
│  │  ├─縦棒グラフ
│  │  ├─折れ線グラフ
│  │  ├─複合グラフ（折れ線＋縦棒）
│  │  ├─円グラフ
│  │  ├─ピクトグラム
│  │  ├─レーダーチャート
│  │  ├─散布図
│  │  ├─ファネルチャート
│  │  ├─テキストボックス
│  │  ├─マーキー
│  │  ├─ハイパーリンク
│  │  ├─リアルタイム時計
│  │  ├─地図
│  │  ├─全国物流地図
│  │  ├─地理座標地図
│  │  ├─都市配送地図
│  │  ├─画像
│  │  ├─画像フレーム
│  │  ├─カルーセル
│  │  ├─スライドコンポーネント
│  │  ├─iframe
│  │  ├─video
│  │  ├─フリップカウンター
│  │  ├─ドーナツグラフ
│  │  ├─プログレスバー
│  │  ├─ゲージ
│  │  ├─ワードクラウド
│  │  ├─表
│  │  ├─タブ
│  │  ├─汎用コンポーネント
└─その他のモジュール
   └─さらに多くの機能を開発中…
```

</details>

<details>
<summary><b>ダッシュボードデザイナーの機能一覧（クリックして展開）</b></summary>

```
├─ダッシュボードデザイナー
│  ├─基本機能
│  │  └─ドラッグ＆ドロップ設計
│  │  └─ダッシュボードの追加、削除、変更、検索
│  │  └─ダッシュボードのデータとスタイルのコピー
│  │  └─ダッシュボードのプレビューと共有
│  │  └─ダッシュボードの保護コードの設定
│  │  └─ダッシュボードの PC モード / モバイルモードの設定
│  │  └─ダッシュボードのコントロールの追加、削除、移動など
│  ├─データソース
│  │  └─Oracle、MySQL、SQLServer、PostgreSQL など主要データベースに対応
│  │  └─SQL 作成画面の入力支援（データソース内のテーブル一覧とフィールド一覧を表示）
│  │  └─パラメータ対応
│  ├─データセット
│  │  └─SQL
│  │  └─API
│  │  └─JSON
│  │  └─WebSocket
│  │  └─静的データセット
│  ├─データ
│  │  └─データ件数の設定
│  │  └─データのフィルタリング
│  │  └─データの定期更新
│  ├─グラフ
│  │  └─縦棒グラフ
│  │  └─円グラフ
│  │  └─ナイチンゲールローズチャート
│  │  └─折れ線グラフ
│  │  └─ドーナツグラフ
│  │  └─面グラフ
│  │  └─進捗グラフ
│  │  └─ピクトグラム
│  │  └─ゲージ
│  │  └─散布図
│  │  └─ファネルチャート
│  │  └─レーダーチャート
│  ├─よく使う部品
│  │  └─検索条件
│  │  └─カルーセル
│  │  └─Iframe
│  │  └─カレンダー
│  │  └─画像
│  │  └─テキスト
│  │  └─数値
│  │  └─ボタン
│  │  └─現在時刻
│  │  └─リッチテキスト
│  ├─レイアウト
│  │  └─タブ
│  │  └─グリッド
│  ├─データ
│  │  └─データテーブル
│  │  └─データリスト
│  │  └─共通コンポーネント
│  ├─地図
│  │  └─散布地図
│  │  └─フライトライン地図
│  │  └─棒グラフ地図
│  │  └─タイムライン付きフライトライン地図
│  │  └─棒グラフランキング地図
│  │  └─ヒートマップ地図
│  │  └─地域地図
│  ├─ホーム
│  │  └─クイックナビゲーション
│  │  └─統計カード
│  │  └─プロジェクト一覧
│  │  └─シンプルカード
│  │  └─ToDo
│  │  └─最新の動向
│  ├─個性的な部品
│  │  └─牛気衝天（上昇相場チャート）
│  │  └─五行相克図
│  │  └─ガントチャート
│  ├─スタイル設定
│  │  └─基本設定
│  │  └─タイトルの設定
│  │  └─サブタイトルの設定
│  │  └─X 軸の設定
│  │  └─Y 軸の設定
│  │  └─ツールチップの設定
│  │  └─座標軸の余白
│  │  └─凡例の設定
│  │  └─カスタム配色
│  │  └─カードの設定
│  │  └─カスタム属性
│  │  └─数値の設定
│  ├─インタラクション設定
│  │  └─連動設定
│  │  └─検索設定
│  │  └─画面遷移の設定
│  │  └─ドリルダウン設定
│  │  └─カスタム JS
└─ エクスポート
    └─画像
    └─PDF
    └─Excel
```

</details>


## 画面イメージ

### 帳票ワークベンチ

<table>
<tr>
<td width="50%"><b>帳票デザイナー</b> · 完全オンライン設計<br/><img width="100%" src="https://oscimg.oschina.net/oscnet/up-752b454f64ed87c798b3e8a083fbd6622d4.gif"/></td>
<td width="50%"><b>グラフ帳票</b> · 28 種類以上のグラフに対応<br/><img width="100%" src="https://oscimg.oschina.net/oscnet/up-3eda428ef182cb64a1a8e132e4bfeb87718.png"/></td>
</tr>
<tr>
<td><b>データ帳票</b> · グループ<br/><img width="100%" src="https://oscimg.oschina.net/oscnet/up-fe2ac0dfc3933734961924de0538b3049d2.png"/></td>
<td><b>印刷設計</b> · 定型用紙への重ね印刷<br/><img width="100%" src="https://oscimg.oschina.net/oscnet/up-8863ea4e67c02dbd844bb8022652f1be651.png"/></td>
</tr>
<tr>
<td><b>データ帳票</b> · クロス集計 / 総計<br/><img width="100%" src="https://oscimg.oschina.net/oscnet/up-be956cbc19287e4df9cc46c9d15e96da99d.png"/></td>
<td><b>グラフ帳票</b> · 28 種類のグラフ<br/><img width="100%" src="https://oscimg.oschina.net/oscnet/up-22096123c5b6a10a801967c33cc33a7af11.png"/></td>
</tr>
<tr>
<td><b>印刷設計</b> · 病院の伝票印刷<br/><img width="100%" src="https://oscimg.oschina.net/oscnet/up-9b6cd73719de68e0e45e1cf95cd6104a103.png"/></td>
<td><b>データ入力</b> · 従業員情報登録表<br/><img width="100%" src="https://oscimg.oschina.net/oscnet/up-0139eb90f2d255152aa69d3b37fcc85e4a2.png"/></td>
</tr>
<tr>
<td><b>データ入力</b> · 販売注文の入力<br/><img width="100%" src="https://oscimg.oschina.net/oscnet/up-ded4831b7e25638f9ba6033a1f4ba87474f.png"/></td>
<td><b>データ入力</b> · 親子フォームの入力<br/><img width="100%" src="https://oscimg.oschina.net/oscnet/up-f7c1a3a4cd6673038727ba49c3ee97e216b.png"/></td>
</tr>
<tr>
<td align="center"><b>モバイル帳票</b> · モバイル向け帳票<br/><img height="420" src="https://oscimg.oschina.net/oscnet/up-b50ba7d60fdd9c88106a192af5d4b94144b.png"/></td>
<td align="center"><b>モバイル帳票</b> · モバイル向けグラフ<br/><img height="420" src="https://oscimg.oschina.net/oscnet/up-00827ce793c32519e6e9ad0fe364bc4f9a5.png"/></td>
</tr>
</table>

### 大画面の設計例

<table>
<tr>
<td width="50%"><img width="100%" src="https://oscimg.oschina.net/oscnet/up-402a6034124474bfef8dfc5b4b2bac1ce5c.png"/></td>
<td width="50%"><img width="100%" src="https://oscimg.oschina.net/oscnet/up-6f7ba2e2ebbeea0d203db8d69fd87644c9f.png"/></td>
</tr>
<tr>
<td><img width="100%" src="https://oscimg.oschina.net/oscnet/up-ee8d34f318da466b8a6070a6e3111d12ce7.png"/></td>
<td><img width="100%" src="https://oscimg.oschina.net/oscnet/up-826f13c88f23c24ff218687f57f03d802a8.png"/></td>
</tr>
<tr>
<td><img width="100%" src="https://oscimg.oschina.net/oscnet/up-61dfc52c383f86a4055e20d030503bef93c.png"/></td>
<td><img width="100%" src="https://oscimg.oschina.net/oscnet/up-3aabd991c6c5af43f35b204d3ec94caf468.png"/></td>
</tr>
<tr>
<td><img width="100%" src="https://oscimg.oschina.net/oscnet/up-3b75fde569ab528d8607596e147b8bb7d5e.png"/></td>
<td><img width="100%" src="https://oscimg.oschina.net/oscnet/up-3b8d034341d0190156d63484ce09a863c9c.png"/></td>
</tr>
<tr>
<td><b>全画面ポップアップ</b> · クリックで一覧ページを表示<br/><img width="100%" src="https://oscimg.oschina.net/oscnet/up-5a4d68eb1999f84a4a0205c2904a94b24ad.gif"/></td>
<td><b>アダプティブダイアログ</b> · ポップアップした大画面の明細ページ<br/><img width="100%" src="https://oscimg.oschina.net/oscnet/up-1868dddbbef4ddeccb4099b92c68636d20e.gif"/></td>
</tr>
<tr>
<td><b>画面の自動切り替え</b> · 5 分ごとに自動切り替え<br/><img width="100%" src="https://oscimg.oschina.net/oscnet/up-4f8f995c055810a91eda0327b737d61f6c9.gif"/></td>
<td><b>Amap（高徳地図）</b> · 車両のリアルタイム位置<br/><img width="100%" src="https://oscimg.oschina.net/oscnet/up-eb73f595417712f2a51ddea4755fca3da67.png"/></td>
</tr>
</table>

### ダッシュボードとポータルの設計

<table>
<tr>
<td width="50%"><img width="100%" src="https://jeecgos.oss-cn-beijing.aliyuncs.com/files/darg20240726105556.png"/></td>
<td width="50%"><img width="100%" src="https://jeecgos.oss-cn-beijing.aliyuncs.com/files/drag20240724135626.png"/></td>
</tr>
<tr>
<td><img width="100%" src="https://jeecgos.oss-cn-beijing.aliyuncs.com/files/drag20240724135619.png"/></td>
<td><img width="100%" src="https://jeecgos.oss-cn-beijing.aliyuncs.com/files/drag20240724135630.png"/></td>
</tr>
<tr>
<td align="center"><b>モバイルダッシュボード</b><br/><img height="420" src="https://oscimg.oschina.net/oscnet/up-6961e4ad456c4ab98414c11bc9f710b509f.png"/></td>
<td align="center"><b>モバイルポータル</b><br/><img height="420" src="https://oscimg.oschina.net/oscnet/up-af054839a6f1e2ce8d1cea1dd8a5c5e072a.png"/></td>
</tr>
</table>


## ライセンス

オープンソース版は LGPL の条項に基づいて公開されています。LGPL を受け入れられず、かつ著作権情報（プレビュー画面の "Powered by 积木报表"、"JimuReport ロゴ" などの著作権表示とリンク）を残さずに本プロジェクトを商用利用したい場合は、
お客様の正当な権利を守るため、[商用ライセンス](http://jimureport.com/vip)の購入が必要です。


## 寄付

気に入っていただけたら、作者にコーヒーを一杯ごちそうしてください ☺

![](https://static.oschina.net/uploads/img/201903/08155608_0EFX.png)


## 免責事項

JimuReport（積木レポート）は、[GPL-3.0](https://www.gnu.org/licenses/gpl-3.0.html) オープンソースライセンスとその[追加補足条項](./LICENSE)（デュアルライセンス方式）に基づいて配布されています。商用ライセンスについては [http://jimureport.com/vip](http://jimureport.com/vip) をご覧ください。本ソフトウェアを使用する前に、以下の声明をよくお読みください：

1. **「現状有姿」での提供**  
   本ソフトウェアおよび関連ドキュメントは「現状有姿」（AS IS）で提供され、商品性、特定目的への適合性、非侵害性の保証を含むがこれらに限定されない、明示または黙示のいかなる保証も伴いません。

2. **使用リスクは自己負担**  
   使用者は、本ソフトウェアが自身の業務シーンに適しているかを自ら評価し、本ソフトウェアのダウンロード、インストール、使用、改変または二次開発によって生じるすべてのリスク（データの損失、業務の中断、収益の損失、その他あらゆる形態の損害を含むがこれらに限定されない）を負うものとします。

3. **責任の制限**  
   適用法が許容する最大限の範囲において、JimuReport の作者、貢献者および関連する著作権者は、本ソフトウェアの使用により使用者または第三者が被った直接的、間接的、偶発的、特別、懲罰的または結果的損害について、一切の責任を負いません。

4. **競合製品の禁止**  
   `LICENSE` ファイルの「オープンソースライセンス補足」第 2 条の規定に基づき、使用者は、本ソフトウェアを改変・再パッケージして JimuReport と類似の機能を持つ製品を公開または販売しては**ならず**、いかなる形でも同種のソフトウェア製品市場で JimuReport と競合してはなりません。本条項への違反は権利侵害行為にあたり、権利者は侵害の停止を求め、それによって生じた経済的損失の賠償を請求する権利を有します。

5. **著作権表示の保持**  
   `LICENSE` ファイルの「オープンソースライセンス補足」第 3 条の規定に基づき、使用者は本ソフトウェアの二次開発、統合またはデプロイの際に、JimuReport 公式の著作権情報を保持しなければなりません。これには、プレビューページの **"Powered by 积木报表"** の表記、**JimuReport ロゴ**および関連する公式リンクが含まれますが、これらに限定されません。

本ソフトウェアをダウンロード、コピー、インストール、またはその他の方法で使用した場合、上記の免責事項および `LICENSE` のすべての条項を読み、理解し、同意したものとみなされます。
