package jp.ac.u_tokai.cc.javaadvanced;

import java.io.BufferedWriter;
import java.io.IOException;
import java.io.UncheckedIOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

import org.apache.commons.csv.CSVFormat;
import org.apache.commons.csv.CSVParser;
import org.apache.commons.csv.CSVPrinter;
import org.apache.commons.csv.CSVRecord;

/**
 * 単語を管理するクラス。
 * 単語の追加、削除、一覧表示、CSV保存・読み込みを行う。
 */
public class 単語管理 {

    /**
     * 単語リスト
     */
    private ArrayList<単語> 単語リスト;

    /**
     * コンストラクタ
     */
    public 単語管理() {
        単語リスト = new ArrayList<>();
    }

    /**
     * 単語を追加する
     * @param word 追加する単語
     */
    public void 単語を追加する(単語 word) {
        if (word == null) {
            throw new IllegalArgumentException("単語がnullです");
        }
        単語リスト.add(word);
    }


    /**
     * 単語を削除する
     * @param word 削除する単語
     */
    public void 単語を削除する(単語 word) {
        if (word == null) {
            throw new IllegalArgumentException("単語がnullです");
        }
        単語リスト.remove(word);
    }
 

    /**
     * 単語一覧を表示する
     */
    public void 単語一覧を表示する() {
        for (単語 word : 単語リスト) {
            System.out.println(word.英単語を取得する());
        }
    }

    /**
     * 外部から直接変更できない単語一覧を取得する。
     *
     * @return 読み取り専用の単語一覧
     */
    public List<単語> 単語一覧を取得する() {
        return Collections.unmodifiableList(new ArrayList<>(単語リスト));
    }
    
    /**
     * 登録された単語をCSVファイルに保存する
     */
    public void 単語を保存する() {

        try (
            BufferedWriter writer = Files.newBufferedWriter(
                Path.of("単語リスト.csv"),
                StandardCharsets.UTF_8
            );

            CSVPrinter printer = new CSVPrinter(
                writer,
                CSVFormat.DEFAULT.builder()
                    .setHeader("英単語", "日本語訳")
                    .build()
            )
        ) {

            for (単語 word : 単語リスト) {

                printer.printRecord(
                    word.英単語を取得する(),
                    word.日本語訳を取得する()
                );
            }

        } catch (IOException e) {
            throw new UncheckedIOException(
                "単語データの保存に失敗しました。",
                e
            );
        }
    }

    /**
     * CSVファイルから単語データを読み込む
     */
    public void 単語を読み込む() {

        ArrayList<単語> 読込結果 = new ArrayList<>();

        try (
            java.io.Reader reader = Files.newBufferedReader(
                Path.of("単語リスト.csv"),
                StandardCharsets.UTF_8
            );

            CSVParser parser = CSVFormat.DEFAULT.builder()
                .setHeader()
                .setSkipHeaderRecord(true)
                .build()
                .parse(reader)
        ) {

            for (CSVRecord record : parser) {

                String englishWord = record.get("英単語");
                String japaneseTranslation =
                    record.get("日本語訳");

                単語 word = new 単語(
                    englishWord,
                    japaneseTranslation
                );

                読込結果.add(word);
            }

            単語リスト.clear();
            単語リスト.addAll(読込結果);

        } catch (IOException e) {
            throw new UncheckedIOException(
                "単語データの読み込みに失敗しました。",
                e
            );
        }
    }

    /**
     * 苦手な単語を取得する
     */
    public void 苦手な単語を取得する() {

    }

    /**
     * 単語をシャッフルする
     */
    public void 単語をシャッフルする() {
        Collections.shuffle(単語リスト);
    }
}