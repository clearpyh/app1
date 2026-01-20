package com.example.fjnuserviceapp.ui.life.detail;

import android.os.Bundle;
import androidx.appcompat.app.AppCompatActivity;
import com.example.fjnuserviceapp.base.entity.LostAndFound;
import com.example.fjnuserviceapp.databinding.ActivityLostAndFoundDetailBinding;
import com.example.fjnuserviceapp.utils.DataStorageUtil;
import com.example.fjnuserviceapp.utils.TimeUtils; // 👈 确保导入

public class LostAndFoundDetailActivity extends AppCompatActivity {

    private ActivityLostAndFoundDetailBinding binding;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        binding = ActivityLostAndFoundDetailBinding.inflate(getLayoutInflater());
        setContentView(binding.getRoot());

        String itemId = getIntent().getStringExtra("item_id");
        if (itemId == null) {
            finish();
            return;
        }

        // 从本地存储查找 item
        LostAndFound item = null;
        for (LostAndFound it : DataStorageUtil.loadLostItems(this)) {
            if (itemId.equals(it.getId())) {
                item = it;
                break;
            }
        }

        if (item == null) {
            finish();
            return;
        }

        // 填充数据
        binding.tvTitle.setText(item.getTitle());
        binding.tvDesc.setText(item.getDesc());
        binding.tvLocation.setText(item.getLocation());
        binding.tvContact.setText(item.getContact());

        // ✅ 关键修复：使用 TimeUtils 格式化时间
        binding.tvTime.setText(TimeUtils.formatTime(item.getTime()));

        binding.btnBack.setOnClickListener(v -> finish());
    }
}