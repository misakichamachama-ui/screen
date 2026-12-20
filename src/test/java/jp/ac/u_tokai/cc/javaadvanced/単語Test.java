package jp.ac.u_tokai.cc.javaadvanced;
import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

/**
 * 単語クラスのテスト
 */
public class 単語Test {
    /**
     * 英単語取得テスト
     */
    @Test
    public void testGet英単語() {
        単語 単語 = new 単語("inquiry", "質問");
        assertEquals(
            "inquiry",
            単語.英単語を取得する()
        );
    }

    /**
     * 日本語訳取得テスト
     */
    @Test
    public void testGet日本語訳() {
        単語 単語 = new 単語("inquiry", "問い合わせ");

        assertEquals(
            "問い合わせ",
            単語.日本語訳を取得する()
        );
    }
    /**
     * 正答率取得テスト
     */
    @Test
    public void test正答率() {

    単語 単語 =
        new 単語(
            "inquiry",
            "問い合わせ"
        );

    単語.正解数を追加する();

    assertEquals(
        100.0,
        単語.正答率を取得する()
    );
}
    
}
