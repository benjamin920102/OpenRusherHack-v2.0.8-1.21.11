# OpenRusherHack v2.0.8 — Conservative ASM optimization

基準：GitHub Actions artifact 15978381413，run 47627532992，commit d1d9f14a7116a4378dc13058e6176508fb78019c。原基準 JAR 的 SHA-256 已核對。這個專案由修改後的 class 重新輸出 ASMifier emitter，不是原 repository ZIP 的逐檔補丁；不需要原始 JAR 或 Minecraft 依賴即可重建。保留原 JAR 資源與授權聲明。僅在有合法權限時使用或發布。

## 直接使用與建置

- `dist/RusherHack-Optimized.jar`：需以 optimizer 及基準 JAR 產生；清理版 ZIP 不包含任何 JAR。
- `dist/RusherHack-Rebuilt.jar`：執行建置後由本 ZIP 的全部 2,144 個 emitter 重新建置的版本，ASM Trace 與 Optimized.jar 一致；2,060 個 class 位元組一致。
- Linux/macOS/Git Bash：`bash build.sh`；Windows：`powershell -ExecutionPolicy Bypass -File build.ps1`。JDK 21，建議至少 4 GB 可用記憶體。純 Java，無 Python、Maven、Gradle 依賴。
- 重新建置後輸出 `dist/RusherHack-Rebuilt.jar`。建置基準是最佳化後的 ASM Trace，不是最佳化前的雜湊。預設拒絕變更；有意修改 emitter 可用 `--allow-changes`，不代表語義驗證。

## 本次結果

- 2,144 classes；1,079 changed classes；3,205 changed methods；7,213 JVM instructions removed。
- 124 個非 class 資源完全一致；1,065 個 class 位元組完全一致；無候選遭 ASM BasicVerifier 拒絕。
- 實際套用：無效常數/區域變數載入與 POP、無作用純運算、死區域變數 store、區域變數 copy、冗餘 this CHECKCAST、整數恆等運算、GOTO 到下一區塊。
- 保留所有初始化方法（<init>、<clinit>）、安全與存取政策相關類別、第三方類別；未刪除方法、欄位、字串解密初始化、動態反射、MethodHandle wrapper、Mixin metadata、例外處理表。常數分支折疊規則存在，但本次沒有實際套用；未強制解開扁平化 dispatcher。
- ASM BasicVerifier、獨立方法呼叫/欄位指令序列及 frame 形狀比較皆通過；JVM -Xverify:all 非初始化載入比較：247 個修改類別雙方成功，832 個具有相同失敗結果，0 新增 VerifyError。未安裝 Minecraft/Fabric/全部第三方依賴，未做遊戲整合測試；不宣稱全部功能已證明完全等價。

## 報告

`docs/optimization-summary.txt`、`docs/optimization.tsv`（逐方法修改）、`docs/rejected.tsv`、`docs/audit.txt`、`docs/linkage-summary.txt`、`docs/linkage-differences.tsv`、`docs/rebuild-summary.txt`、`docs/rebuild-verification.tsv`、`docs/baseline-sha256.txt`。

## 重新執行 optimizer / audit

在 JDK 21 下執行 `bash optimize.sh /path/to/baseline.jar`，輸出 `optimized-output/`，內含 JAR 與報告。這個程序不會執行輸入 JAR 的程式碼，也不會改寫原輸入檔。LinkCheck 為選用的非初始化類別連結測試；不會呼叫 mod 方法或初始化 class。若已有 Minecraft/Fabric 依賴，仍應做完整實機測試。重新輸出 emitter 使用 `Prepare optimized.jar new-project`（需 JDK internal ASM exports，見 build.sh）。

## CI

手動觸發 GitHub Actions，編譯全部 emitter，核對 SHA-256 與 trace，並上傳 artifact。僅私有 repository 可手動選擇 prerelease（需具有合法發布權限）。本地已驗證建置；未實際觸發 GitHub workflow。

## Source-only distribution
本版不附 build、dist、optimized-output 或編譯產物。`src/main/resources/local-resources/cache/` 為程式讀取的內嵌語系與 mappings 資源，並非可任意刪除的建置快取，因此保留。
