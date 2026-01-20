// app/src/main/java/com/example/fjnuserviceapp/utils/NoticeStorageUtil.java
package com.example.fjnuserviceapp.utils;

import android.content.Context;
import android.content.SharedPreferences;
import com.example.fjnuserviceapp.base.entity.CampusNotice;
import com.google.gson.Gson;
import com.google.gson.reflect.TypeToken;
import java.lang.reflect.Type;
import java.util.ArrayList;
import java.util.List;

public class NoticeStorageUtil {
    private static final String PREF_NAME = "campus_notices";
    private static final String KEY_NOTICES = "notices";

    public static void saveNotices(Context context, List<CampusNotice> notices) {
        SharedPreferences prefs = context.getSharedPreferences(PREF_NAME, Context.MODE_PRIVATE);
        Gson gson = new Gson();
        String json = gson.toJson(notices);
        prefs.edit().putString(KEY_NOTICES, json).apply();
    }

    public static List<CampusNotice> loadNotices(Context context) {
        SharedPreferences prefs = context.getSharedPreferences(PREF_NAME, Context.MODE_PRIVATE);
        String json = prefs.getString(KEY_NOTICES, null);
        if (json == null) {
            List<CampusNotice> sample = createSampleNotices();
            saveNotices(context, sample);
            return sample;
        }
        Gson gson = new Gson();
        Type type = new TypeToken<List<CampusNotice>>(){}.getType();
        return gson.fromJson(json, type);
    }

    private static List<CampusNotice> createSampleNotices() {
        List<CampusNotice> list = new ArrayList<>();
        CampusNotice n1 = new CampusNotice();
        n1.setId("notice_1");
        n1.setTitle("五一假期安排");
        n1.setContent("根据校历，2026年五一劳动节放假5天，4月30日（周三）至5月4日（周日）放假调休，共5天。4月27日（周日）、5月6日（周一）上班。");
        n1.setTime(System.currentTimeMillis() - 2 * 24 * 3600 * 1000); // 2天前
        list.add(n1);

        CampusNotice n2 = new CampusNotice();
        n2.setId("notice_2");
        n2.setTitle("图书馆闭馆通知");
        n2.setContent("因设备维护，图书馆将于2026年1月25日（周六）全天闭馆，请同学们提前做好安排。");
        n2.setTime(System.currentTimeMillis() - 1 * 3600 * 1000); // 1小时前
        list.add(n2);

        CampusNotice n3 = new CampusNotice();
        n3.setId("notice_3");
        n3.setTitle("春季体测安排");
        n3.setContent("2026年春季学生体质健康测试将于3月10日开始，请各学院按 schedule 参加。");
        n3.setTime(System.currentTimeMillis() - 5 * 24 * 3600 * 1000); // 5天前
        list.add(n3);

        return list;
    }
}