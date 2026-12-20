package jp.ac.u_tokai.cc.javaadvanced;

/**
 * 実行確認用クラス
 */

public class 実行確認 {
    /**
     * メインメソッド
     * @param args コマンドライン引数
     */
    public static void main(String[] args) {
        単語管理 単語管理 = new 単語管理();

        // 単語を追加する
        単語管理.単語を追加する(new 単語("inquiry", "質問"));
        単語管理.単語を追加する(new 単語("barely", "ほとんど～ない"));
        単語管理.単語を追加する(new 単語("conflict", "競合"));

        // 単語一覧を表示する
        System.out.println("単語一覧:");
        単語管理.単語一覧を表示する();

        // 単語を削除する
        単語管理.単語を削除する(new 単語("conflict", "競合"));

        // 単語一覧を表示する
        System.out.println("\n単語一覧（削除後）:");
        単語管理.単語一覧を表示する();

        // 単語を保存する
        単語管理.単語を保存する();
        System.out.println("保存完了");

        // 単語を読み込む
        単語管理.単語を読み込む();
        System.out.println("\n単語一覧（読み込み後）:");
        単語管理.単語一覧を表示する();
}
}
