// 類別：MissionStep（任務日誌的一步）
// 意義：任務日誌中「已經發生的一步」，保存那一步的指令、執行後能源與結果。
// 作用：讓同一步的三個值放在同一個物件裡；建立後只能讀取、不能修改（沒有 setter）。
// 契約：energy 為 0..20，result 為非 null 的既有結果代碼；command 可為任何 int。
public class MissionStep {
    private int command;
    private int energy;
    private String result;

    public MissionStep(int command, int energy, String result) {
        this.command = command;
        this.energy = energy;
        this.result = result;
    }

    public int getCommand() {
        return command;
    }

    public int getEnergy() {
        return energy;
    }

    public String getResult() {
        return result;
    }

    public boolean isSuccessful() {
        return "成功".equals(result);
    }
}