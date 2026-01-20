package com.example.fjnuserviceapp.ui.life.sub;

import android.content.Intent;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;

import androidx.activity.result.ActivityResultLauncher;
import androidx.activity.result.contract.ActivityResultContracts;
import androidx.annotation.NonNull;
import androidx.appcompat.app.AppCompatActivity;
import androidx.fragment.app.Fragment;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.example.fjnuserviceapp.R;
import com.example.fjnuserviceapp.base.entity.LostAndFound;
import com.example.fjnuserviceapp.ui.life.adapter.LostAndFoundAdapter;
import com.example.fjnuserviceapp.ui.life.detail.LostAndFoundDetailActivity;
import com.example.fjnuserviceapp.ui.life.detail.LostPublishActivity;
import com.example.fjnuserviceapp.ui.life.detail.LostSearchActivity;
import com.example.fjnuserviceapp.utils.DataStorageUtil;

import java.util.ArrayList;
import java.util.List;

public class LostAndFoundFragment extends Fragment {

    private LostAndFoundAdapter adapter;
    private final ActivityResultLauncher<Intent> publishLauncher = registerForActivityResult(
            new ActivityResultContracts.StartActivityForResult(),
            result -> loadData()
    );

    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, ViewGroup container,
                             Bundle savedInstanceState) {
        return inflater.inflate(R.layout.fragment_lost_and_found, container, false);
    }

    @Override
    public void onViewCreated(@NonNull View view, Bundle savedInstanceState) {
        super.onViewCreated(view, savedInstanceState);

        RecyclerView rvLost = view.findViewById(R.id.rvLost);
        Button btnPublish = view.findViewById(R.id.btnPublish);
        Button btnSearch = view.findViewById(R.id.btnSearch);

        btnPublish.setOnClickListener(v ->
                publishLauncher.launch(new Intent(getContext(), LostPublishActivity.class))
        );

        btnSearch.setOnClickListener(v ->
                startActivity(new Intent(getContext(), LostSearchActivity.class))
        );

        adapter = new LostAndFoundAdapter(new ArrayList<>(), item -> {
            Intent intent = new Intent(getContext(), LostAndFoundDetailActivity.class);
            intent.putExtra("item_id", item.getId());
            startActivity(intent);
        });

        rvLost.setLayoutManager(new LinearLayoutManager(getContext()));
        rvLost.setAdapter(adapter);

        loadData();
    }

    private void loadData() {
        List<LostAndFound> items = DataStorageUtil.loadLostItems(requireContext());
        adapter.updateData(items);
    }
}