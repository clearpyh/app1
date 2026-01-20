package com.example.fjnuserviceapp.ui.life;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;
import androidx.viewpager2.adapter.FragmentStateAdapter;
import com.example.fjnuserviceapp.databinding.FragmentLifeBinding;
import com.example.fjnuserviceapp.ui.life.sub.CanteenFragment; // 👈 新增导入
import com.example.fjnuserviceapp.ui.life.sub.IdleTradeFragment;
import com.example.fjnuserviceapp.ui.life.sub.LifeContactFragment;
import com.example.fjnuserviceapp.ui.life.sub.LostAndFoundFragment;

import com.google.android.material.tabs.TabLayoutMediator;

public class LifeFragment extends Fragment {

    private FragmentLifeBinding binding;

    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater,
                             @Nullable ViewGroup container,
                             @Nullable Bundle savedInstanceState) {
        binding = FragmentLifeBinding.inflate(inflater, container, false);
        return binding.getRoot();
    }

    @Override
    public void onViewCreated(@NonNull View view, @Nullable Bundle savedInstanceState) {
        super.onViewCreated(view, savedInstanceState);

        // 创建 ViewPager2 适配器（现在有 4 个页面）
        binding.viewPager.setAdapter(new FragmentStateAdapter(this) {
            @NonNull
            @Override
            public Fragment createFragment(int position) {
                switch (position) {
                    case 0: return new LostAndFoundFragment();       // 失物招领
                    case 1: return new IdleTradeFragment();          // 闲置交易
                    case 2: return new LifeContactFragment();        // 生活联系
                    case 3: return new CanteenFragment();            // 👈 食堂菜单（新增）
                    default: return new LostAndFoundFragment();
                }
            }

            @Override
            public int getItemCount() {
                return 4; // 👈 从 3 改为 4
            }
        });

        // 绑定 Tab 标题
        new TabLayoutMediator(binding.tabLayout, binding.viewPager,
                (tab, position) -> {
                    switch (position) {
                        case 0: tab.setText("失物招领"); break;
                        case 1: tab.setText("闲置交易"); break;
                        case 2: tab.setText("生活联系"); break;
                        case 3: tab.setText("食堂菜单"); break; // 👈 新增
                    }
                }).attach();
    }

    @Override
    public void onDestroyView() {
        super.onDestroyView();
        binding = null;
    }
}