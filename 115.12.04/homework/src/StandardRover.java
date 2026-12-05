public class StandardRover extends Rover {
    // 建構子：能源與樣本交給父類別 Rover 保存。
    public StandardRover(int energy, int samples) {
        super(energy, samples);
    }

    // TODO 1：自行覆寫探索產量方法。一般車每次探索取得 2 份。
    @Override
    protected int exploreYield() {
        return 2;
    }
}