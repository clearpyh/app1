package com.example.fjnuserviceapp.ui.mine;

import android.content.Intent;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;

import com.example.fjnuserviceapp.R;
import com.example.fjnuserviceapp.auth.manager.SessionManager;
import com.example.fjnuserviceapp.auth.manager.TokenManager;
import com.example.fjnuserviceapp.auth.ui.AuthActivity;

public class MineSettingsFragment extends Fragment {

    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container,
            @Nullable Bundle savedInstanceState) {
        return inflater.inflate(R.layout.fragment_mine_settings, container, false);
    }

    @Override
    public void onViewCreated(@NonNull View view, @Nullable Bundle savedInstanceState) {
        super.onViewCreated(view, savedInstanceState);

        view.findViewById(R.id.btn_logout).setOnClickListener(v -> {
            // 1. 清除会话信息
            TokenManager tokenManager = new TokenManager(requireContext().getApplicationContext());
            SessionManager sessionManager = SessionManager.getInstance(tokenManager);
            sessionManager.clearSession();

            // 2. 跳转到登录页 (AuthActivity)
            Intent intent = new Intent(requireActivity(), AuthActivity.class);
            // 清空任务栈，确保用户按返回键不会回到主页
            intent.setFlags(Intent.FLAG_ACTIVITY_NEW_TASK | Intent.FLAG_ACTIVITY_CLEAR_TASK);
            startActivity(intent);

            // 3. 结束当前 Activity (通常是 MainActivity)
            requireActivity().finish();
        });
    }
}
