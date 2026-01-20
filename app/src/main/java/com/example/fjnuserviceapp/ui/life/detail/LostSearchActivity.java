package com.example.fjnuserviceapp.ui.life.detail;

import android.os.Bundle;
import android.text.TextUtils;
import android.view.inputmethod.EditorInfo;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;

import com.example.fjnuserviceapp.base.entity.LostAndFound;
import com.example.fjnuserviceapp.databinding.ActivityLostSearchBinding;
import com.example.fjnuserviceapp.ui.life.adapter.LostAndFoundAdapter;
import com.example.fjnuserviceapp.utils.DataStorageUtil;

import java.util.ArrayList;
import java.util.List;

public class LostSearchActivity extends AppCompatActivity {

    private ActivityLostSearchBinding binding;
    private LostAndFoundAdapter adapter;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        binding = ActivityLostSearchBinding.inflate(getLayoutInflater());
        setContentView(binding.getRoot());

        adapter = new LostAndFoundAdapter(new ArrayList<>(), item ->
                Toast.makeText(this, "点击了: " + item.getTitle(), Toast.LENGTH_SHORT).show()
        );

        binding.recycler.setLayoutManager(new LinearLayoutManager(this));
        binding.recycler.setAdapter(adapter);

        binding.btnBack.setOnClickListener(v -> finish());
        binding.btnSearch.setOnClickListener(v -> doSearch());
        binding.etKeyword.setOnEditorActionListener((v, actionId, event) -> {
            if (actionId == EditorInfo.IME_ACTION_SEARCH) {
                doSearch();
                return true;
            }
            return false;
        });
    }

    private void doSearch() {
        String kw = binding.etKeyword.getText().toString().trim();
        if (TextUtils.isEmpty(kw)) {
            Toast.makeText(this, "请输入关键词", Toast.LENGTH_SHORT).show();
            return;
        }

        List<LostAndFound> allItems = DataStorageUtil.loadLostItems(this);
        List<LostAndFound> results = new ArrayList<>();
        String keyword = kw.toLowerCase();

        for (LostAndFound item : allItems) {
            boolean matchTitle = item.getTitle() != null &&
                    item.getTitle().toLowerCase().contains(keyword);
            boolean matchDesc = item.getDesc() != null &&
                    item.getDesc().toLowerCase().contains(keyword);
            if (matchTitle || matchDesc) {
                results.add(item);
            }
        }

        adapter.updateData(results);
    }
}