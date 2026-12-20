package jp.ac.u_tokai.cc.javaadvanced;

/**
 * クイズを管理するクラス
 */

public class クイズ {
    /**
     * 問題数
     */
    private int 問題数;

    /**
     * 結果
     */
    private クイズ結果 結果;

    /**
     * コンストラクタ
     * @param 問題数 問題数
     */
    public クイズ(int 問題数) {
        this.問題数 = 問題数;
        結果 = new クイズ結果();
    }

    /**
     * クイズを開始する
     */
    public void クイズを始める() {
        for (int 問題番号 = 1; 問題番号 <= 問題数; 問題番号++) {
            回答を判定する();
        }
    }

    /**
     * 回答を判定する
     */
    public void 回答を判定する() {

    }

    /**
     * 結果を表示する
     */
    public void 結果を表示する() {
        結果.結果を表示する();
    }
}
