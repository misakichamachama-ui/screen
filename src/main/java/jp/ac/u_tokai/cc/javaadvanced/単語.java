package jp.ac.u_tokai.cc.javaadvanced;

/**
 * 単語の情報を管理するクラス
 */

public class 単語 {
    /**
     * 英単語
     */
    private String 英単語;

    /**
     * 日本語訳
     */
    private String 日本語訳;

    /**
     * 正解数
     */
    private int 正解数;

    /**
     * 誤答数
     */
    private int 誤答数;

    /**
     * コンストラクタ
     * @param 英単語 英単語
     * @param 日本語訳 日本語訳
     */
    public 単語(String 英単語, String 日本語訳) {
        this.英単語 = 英単語;
        this.日本語訳 = 日本語訳;
        正解数 = 0;
        誤答数 = 0;
    }

    /**
     * 英単語を取得する
     * @return 英単語
     */
    public String 英単語を取得する() {
        return 英単語;
    }

    /**
     * 日本語訳を取得する
     * @return 日本語訳
     */
    public String 日本語訳を取得する() {
        return 日本語訳;
    }

    /**
     * 正解数を追加する
     */
    public void 正解数を追加する() {
        正解数++;
    }

    /**
     * 誤答数を追加する
     */
    public void 誤答数を追加する() {
        誤答数++;
    }

    /**
     * 正答率を取得する
     * @return 正答率（%）
     */
    public double 正答率を取得する() {
        int 合計 = 正解数 + 誤答数;

        if (合計 == 0) {
            return 0.0;
        }

        return (double) 正解数 / 合計 * 100;
    }  
    
}
