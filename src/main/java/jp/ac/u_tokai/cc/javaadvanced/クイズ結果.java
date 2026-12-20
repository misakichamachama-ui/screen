package jp.ac.u_tokai.cc.javaadvanced;

/**
 * クイズ結果を管理するクラス
 */
public class クイズ結果 {
    /**
     * 総正解数
     */
    private int 総正解数;

    /**
     * 総誤答数
     */
    private int 総誤答数;

    /**
     * コンストラクタ
     */
    public クイズ結果() {
        総正解数 = 0;
        総誤答数 = 0;
    }

    /**
 　　* 総正解数を追加する
 　　*/
    public void 総正解数を追加する() {
        総正解数++;
    }

    /**
     * 総誤答数を追加する
     */
    public void 総誤答数を追加する() {
        総誤答数++;
    }
    
    /**
     * 正答率を取得する
     * @return 正答率
     */
    public double 正答率を取得する() {

        int 合計 = 総正解数 + 総誤答数;

        if (合計 == 0) {
            return 0.0;
        }

        return (double) 総正解数 / 合計 * 100;
    }

    /**
     * 結果を表示する
     */
    public void 結果を表示する() {
        System.out.println("総正解数 : " + 総正解数);
        System.out.println("総誤答数 : " + 総誤答数);
    }
    
}
