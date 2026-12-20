package jp.ac.u_tokai.cc.javaadvanced.screen;


/**
 * 英単語学習アプリの英単語と日本語訳を管理する画面入力用クラス
 *
 * 単語.javaとは別に、画面入力を行うために使用する。
 */
public class Word {
    /**
     * 英単語
     */
    private String englishWord;

    /**
     * 日本語訳
     */
    private String japaneseTranslation;

    /**
     * コンストラクタ
     */
    public Word() {
    }

    /**
     * 英単語を取得する
     * @return 英単語
     */
    public String getEnglishWord() {
        return englishWord;
    }
 
    /**
     * 英単語を設定する
     * @param englishWord 英単語
     */
    public void setEnglishWord(String englishWord) {
        this.englishWord = englishWord;
    }

    /**
     * 日本語訳を取得する
     * @return 日本語訳
     */
    public String getJapaneseTranslation() {
        return japaneseTranslation;
    }

    /**
     * 日本語訳を設定する
     * @param japaneseTranslation 日本語訳
     */

    public void setJapaneseTranslation(
            String japaneseTranslation) {
        this.japaneseTranslation = japaneseTranslation;
    }
}


    