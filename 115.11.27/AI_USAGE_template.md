# 第八週AI使用與驗證紀錄

學生姓名／學號：A114222050 吳庭宇
一次主要活動填一列即可；沒有真實AI也能用課堂模擬完成。不要上傳帳密、個資或未授權內容。

| 使用目的與來源 | Prompt／建議摘要 | 採納或拒絕及理由 | 人工驗證方式與結果 | 最終修改 |
|---|---|---|---|---|
| 釐清物件導向覆寫與多型設計（真實 AI 工具） | 詢問如何透過繼承與方法覆寫讓 `HeavyRover` 調整探索產量並支援指令 4（鑽探），同時保持 `Rover` 與 `Mission` 封裝。AI 建議在 `Rover` 改用 `exploreYield()` 取得產量，並於 `HeavyRover` 使用 `@Override` 覆寫 `exploreYield()` 與 `execute()`。 | 採納。因直接寫 `private explore()` 無法覆寫父類別方法，改覆寫 `protected exploreYield()` 符合多型設計；`execute()` 僅攔截指令 4 並用 `super.execute()` 處理其餘指令，避免重複程式碼。 | 獨立編譯並執行 `HeavyRoverTry` 與 `DrillMissionTry` 檢查程式，比對各測試案例的狀態（能源／樣本／行動次數／鑽探次數）與任務結果，所有輸出皆顯示「相符」。 | 調整 `Rover.explore()` 改呼叫 `exploreYield()`；於 `HeavyRover` 新增 `@Override` 覆寫 `exploreYield()` 回傳 3 及 `execute(4)` 呼叫 `drill()`；並在 `CompareMissions` 建立兩台 `Rover` 型態變數完成任務比較。 |

## 虛構填寫示範（非學生本人紀錄，非真實AI對話）

| 使用目的與來源 | Prompt／建議摘要 | 採納或拒絕及理由 | 人工驗證方式與結果 | 最終修改 |
|---|---|---|---|---|
| 課堂Code Review，教師設計的模擬AI | 讓重型車探索得3份；建議在子類別新增同名private explore | 拒絕此做法；父類別private方法不被覆寫，execute仍走父類別流程 | 先預測可編譯但不改產量；HeavyRoverTry的「探索後」與「完成後狀態維持」顯示「不符」；加@Override編譯失敗；修正後同入口十五行都顯示「相符」 | 移除無效private方法，改覆寫protected int exploreYield()，保留drill與execute |

本人E1預測：待填。
修正前commit／證據：待填。修正後commit／相同案例重測：待填。
三至五句補強Prompt：待填。

若另用真實AI，新增一列，記工具及日期，分開說明哪些建議採納、哪些由本人修改。AI宣稱通過不算人工驗證。
