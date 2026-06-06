package com.example.recruit.service;

import java.util.List;

import org.springframework.stereotype.Service;

import com.example.recruit.model.News;

@Service
public class NewsService {

    private final List<News> newsList = List.of(
            new News(
                    5L,
                    "2026.07.10",
                    "INSTAGRAM",
                    "Instagramも更新中です",
                    "現場の雰囲気や会社の様子はInstagramでもご覧いただけます。",
                    "/images/news01.jpg",
                    "https://www.instagram.com/kaedegumi.co.jp/"
            ),
            new News(
                    4L,
                    "2026.07.01",
                    "BLOG",
                    "新しい仲間が加わる予定です",
                    "楓組では今後も仲間を増やし、より強いチームづくりを進めています。",
                    "/images/news02.jpg",
                    null
            ),
            new News(
                    3L,
                    "2026.06.15",
                    "RECRUIT",
                    "未経験者の採用を強化しています",
                    "未経験からでも安心して働けるよう、基礎から丁寧に教えます。",
                    "/images/news03.jpg",
                    null
            ),
            new News(
                    2L,
                    "2026.06.10",
                    "BLOG",
                    "現場の様子を更新しました",
                    "日々の現場の雰囲気や仕事の様子を紹介していきます。",
                    "/images/news04.jpg",
                    null
            ),
            new News(
                    1L,
                    "2026.06.06",
                    "NEWS",
                    "ホームページを公開しました",
                    "株式会社楓組の会社情報・採用情報を発信していきます。",
                    "/images/news05.jpg",
                    null
            )
    );

    public List<News> findPage(int page, int size) {
        int fromIndex = Math.min(page * size, newsList.size());
        int toIndex = Math.min(fromIndex + size, newsList.size());

        return newsList.subList(fromIndex, toIndex);
    }

    public int totalPages(int size) {
        return (int) Math.ceil((double) newsList.size() / size);
    }
}