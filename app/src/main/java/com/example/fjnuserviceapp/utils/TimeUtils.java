// app/src/main/java/com/example/fjnuserviceapp/util/TimeUtils.java
package com.example.fjnuserviceapp.utils;

import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.Locale;

public class TimeUtils {
    public static String formatTime(long timestamp) {
        if (timestamp <= 0) return "未知时间";
        long diff = System.currentTimeMillis() - timestamp;
        if (diff < 60 * 1000) return "刚刚";
        if (diff < 3600 * 1000) return (diff / (60 * 1000)) + "分钟前";
        if (diff < 86400 * 1000) return (diff / (3600 * 1000)) + "小时前";
        if (diff < 2592000 * 1000) return (diff / (86400 * 1000)) + "天前";
        return new SimpleDateFormat("yyyy-MM-dd HH:mm", Locale.CHINA).format(new Date(timestamp));
    }
}