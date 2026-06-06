package com.example.recruit.service;

import org.springframework.mail.SimpleMailMessage;
import org.springframework.mail.javamail.JavaMailSender;
import org.springframework.stereotype.Service;

import com.example.recruit.form.ApplicationForm;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class MailService {

    private final JavaMailSender mailSender;

    public void sendApplicationMail(ApplicationForm form) {

        SimpleMailMessage message = new SimpleMailMessage();

        message.setTo("kaedegumi-kobayashi@gmail.com");
        message.setSubject("【楓組HP】求人応募・お問い合わせがありました");

        message.setText(
                "楓組ホームページから応募・お問い合わせがありました。\n\n" +
                "お名前：" + form.getName() + "\n" +
                "ふりがな：" + form.getFurigana() + "\n" +
                "生年月日：" + form.getBirthYear() + "年" + form.getBirthMonth() + "月" + form.getBirthDay() + "日\n" +
                "年齢：" + form.getAge() + "\n" +
                "電話番号：" + form.getPhone() + "\n" +
                "メールアドレス：" + form.getEmail() + "\n" +
                "経験：" + form.getExperience() + "\n" +
                "内容：" + form.getMessage()
        );

        mailSender.send(message);
    }
}