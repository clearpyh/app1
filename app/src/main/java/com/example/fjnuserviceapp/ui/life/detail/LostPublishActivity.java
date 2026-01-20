package com.example.fjnuserviceapp.ui.life.detail;

import android.os.Bundle;
import android.text.TextUtils;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

import com.example.fjnuserviceapp.base.entity.LostAndFound;
import com.example.fjnuserviceapp.databinding.ActivityLostPublishBinding;
import com.example.fjnuserviceapp.utils.DataStorageUtil;

import java.util.List;
import java.util.UUID;

public class LostPublishActivity extends AppCompatActivity {
    private ActivityLostPublishBinding binding;
    private boolean isEditMode = false;
    private String editItemId = null;
    private LostAndFound editItem = null;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        binding = ActivityLostPublishBinding.inflate(getLayoutInflater());
        setContentView(binding.getRoot());

        if (getIntent().getBooleanExtra("edit_mode", false)) {
            isEditMode = true;
            editItemId = getIntent().getStringExtra("item_id");
            loadDataForEdit();
            binding.btnSubmit.setText("保存修改");
        } else {
            binding.btnSubmit.setText("发布");
        }

        binding.btnBack.setOnClickListener(v -> finish());
        binding.btnSubmit.setOnClickListener(v -> handleSubmit());
    }

    private void loadDataForEdit() {
        if (editItemId == null) return;

        List<LostAndFound> allItems = DataStorageUtil.loadLostItems(this);
        for (LostAndFound item : allItems) {
            if (editItemId.equals(item.getId())) {
                editItem = item;
                binding.etTitle.setText(item.getTitle());
                binding.etDesc.setText(item.getDesc());
                binding.etLocation.setText(item.getLocation());
                binding.etContact.setText(item.getContact());

                if (item.getCategory() == 0) {
                    binding.radioLost.setChecked(true);
                } else {
                    binding.radioFound.setChecked(true);
                }
                return;
            }
        }

        Toast.makeText(this, "未找到要编辑的内容", Toast.LENGTH_SHORT).show();
        finish();
    }

    private void handleSubmit() {
        String title = binding.etTitle.getText().toString().trim();
        String contact = binding.etContact.getText().toString().trim();
        if (TextUtils.isEmpty(title) || TextUtils.isEmpty(contact)) {
            Toast.makeText(this, "标题和联系方式不能为空", Toast.LENGTH_SHORT).show();
            return;
        }

        List<LostAndFound> allItems = DataStorageUtil.loadLostItems(this);

        if (isEditMode && editItem != null) {
            editItem.setTitle(title);
            editItem.setDesc(binding.etDesc.getText().toString().trim());
            editItem.setLocation(binding.etLocation.getText().toString().trim());
            editItem.setContact(contact);
            editItem.setCategory(binding.radioLost.isChecked() ? 0 : 1);
            editItem.setTime(System.currentTimeMillis());
        } else {
            LostAndFound newItem = new LostAndFound();
            newItem.setId(UUID.randomUUID().toString());
            newItem.setUserId("user_123");
            newItem.setTitle(title);
            newItem.setDesc(binding.etDesc.getText().toString().trim());
            newItem.setLocation(binding.etLocation.getText().toString().trim());
            newItem.setContact(contact);
            newItem.setCategory(binding.radioLost.isChecked() ? 0 : 1);
            newItem.setTime(System.currentTimeMillis());
            allItems.add(newItem);
        }

        DataStorageUtil.saveLostItems(this, allItems);
        Toast.makeText(this, isEditMode ? "修改成功" : "发布成功", Toast.LENGTH_SHORT).show();

        setResult(AppCompatActivity.RESULT_OK);
        finish();
    }
}