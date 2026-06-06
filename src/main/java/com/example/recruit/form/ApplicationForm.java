package com.example.recruit.form;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
import lombok.Data;

@Data
public class ApplicationForm {

    @NotBlank(message = "お名前を入力してください。")
    private String name;

    @NotBlank(message = "ふりがなを入力してください。")
    private String furigana;

    @NotBlank(message = "生年月日の年を選択してください。")
    private String birthYear;

    @NotBlank(message = "生年月日の月を選択してください。")
    private String birthMonth;

    @NotBlank(message = "生年月日の日を選択してください。")
    private String birthDay;

    @NotBlank(message = "年齢を入力してください。")
    private String age;

    @NotBlank(message = "電話番号を入力してください。")
    private String phone;

    @NotBlank(message = "メールアドレスを入力してください。")
    @Email(message = "メールアドレスの形式で入力してください。")
    private String email;

    @NotBlank(message = "応募区分を選択してください。")
    private String experience;

    @NotBlank(message = "質問・自己PR・お問い合わせ内容を入力してください。")
    @Size(min = 20, message = "質問・自己PR・お問い合わせ内容は20文字以上で入力してください。")
    private String message;
}