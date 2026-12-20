package jp.ac.u_tokai.cc.javaadvanced.screen;

import java.io.UncheckedIOException;
import java.nio.file.Files;
import java.nio.file.Path;

import jp.ac.u_tokai.cc.javaadvanced.単語;
import jp.ac.u_tokai.cc.javaadvanced.単語管理;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.ModelAttribute;

/**
 * 英単語登録画面を制御するクラス。
 * 入力内容を単語管理クラスに登録し、CSVファイルに保存する。
 */
@Controller
public class WordController {

    /**
     * 登録した単語を管理するオブジェクト
     */
    private final 単語管理 manager = new 単語管理();

    /**
     * コンストラクタ。
     * 保存済みの単語データがあれば読み込む。
     */
    public WordController() {
        if (Files.exists(Path.of("単語リスト.csv"))) {
            manager.単語を読み込む();
        }
    }

    /**
     * 単語入力画面を表示する。
     *
     * @param model HTMLファイルに渡すデータ
     * @return HTMLファイル名
     */
    @GetMapping("/word")
    public String start(Model model) {

        Word word = new Word();

        model.addAttribute("obj", word);

        return "word";
    }

    /**
     * 画面から入力された英単語と日本語訳を登録する。
     *
     * @param word 入力された単語
     * @param model HTMLファイルに渡すデータ
     * @return HTMLファイル名
     */
    @PostMapping("/word")
    public String process(
            @ModelAttribute("obj") Word word,
            Model model) {

        String english = word.getEnglishWord();
        String japanese = word.getJapaneseTranslation();

        // 未入力を確認する
        if (english == null || english.isBlank()
                || japanese == null || japanese.isBlank()) {

            model.addAttribute(
                "message",
                "英単語と日本語訳を入力してください。"
            );

            return "word";
        }

        // 入力内容から単語オブジェクトを作成する
        単語 newWord = new 単語(
            english.trim(),
            japanese.trim()
        );

        // 単語管理クラスに登録する
        manager.単語を追加する(newWord);

        // CSVファイルへ保存する
        try {
            manager.単語を保存する();

            model.addAttribute(
                "message",
                "単語を登録しました。"
            );

        } catch (UncheckedIOException e) {

            manager.単語を削除する(newWord);

            model.addAttribute(
                "message",
                "保存に失敗しました。"
            );
        }

        return "word";
    }
}
