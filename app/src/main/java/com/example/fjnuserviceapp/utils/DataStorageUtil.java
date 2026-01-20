// app/src/main/java/com/example/fjnuserviceapp/util/DataStorageUtil.java
package com.example.fjnuserviceapp.utils;

import android.content.Context;
import android.content.SharedPreferences;
import com.google.gson.Gson;
import com.google.gson.reflect.TypeToken;
import java.lang.reflect.Type;
import java.util.ArrayList;
import java.util.List;
import com.example.fjnuserviceapp.base.entity.LostAndFound;
import com.example.fjnuserviceapp.base.entity.IdleItem;

public class DataStorageUtil {
    private static final String PREF_NAME = "life_data";
    private static final String KEY_LOST_ITEMS = "lost_items";
    private static final String KEY_IDLE_ITEMS = "idle_items";

    private static SharedPreferences getPrefs(Context context) {
        return context.getSharedPreferences(PREF_NAME, Context.MODE_PRIVATE);
    }

    public static void saveLostItems(Context context, List<LostAndFound> items) {
        String json = new Gson().toJson(items);
        getPrefs(context).edit().putString(KEY_LOST_ITEMS, json).apply();
    }

    public static List<LostAndFound> loadLostItems(Context context) {
        String json = getPrefs(context).getString(KEY_LOST_ITEMS, "[]");
        Type type = new TypeToken<ArrayList<LostAndFound>>(){}.getType();
        return new Gson().fromJson(json, type);
    }

    public static void saveIdleItems(Context context, List<IdleItem> items) {
        String json = new Gson().toJson(items);
        getPrefs(context).edit().putString(KEY_IDLE_ITEMS, json).apply();
    }

    public static List<IdleItem> loadIdleItems(Context context) {
        String json = getPrefs(context).getString(KEY_IDLE_ITEMS, "[]");
        Type type = new TypeToken<ArrayList<IdleItem>>(){}.getType();
        return new Gson().fromJson(json, type);
    }
}