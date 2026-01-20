// ui/canteen/CanteenFragment.java
package com.example.fjnuserviceapp.ui.life.sub;

import android.os.Bundle;
import androidx.fragment.app.Fragment;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;

import com.example.fjnuserviceapp.R;
import com.example.fjnuserviceapp.base.entity.CanteenMenu;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Date;

public class CanteenFragment extends Fragment {

    private RecyclerView recyclerView;
    private CanteenAdapter adapter;

    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container,
                             Bundle savedInstanceState) {
        return inflater.inflate(R.layout.fragment_canteen, container, false);
    }

    @Override
    public void onViewCreated(View view, Bundle savedInstanceState) {
        recyclerView = view.findViewById(R.id.recyclerView);
        recyclerView.setLayoutManager(new LinearLayoutManager(getContext()));

        // 模拟数据（实际可从网络或本地加载）
        ArrayList<CanteenMenu> menus = new ArrayList<>();
        menus.add(new CanteenMenu(
                "1",
                "南区食堂",
                new Date(),
                Arrays.asList("红烧排骨", "清炒时蔬", "紫菜蛋花汤", "米饭")
        ));
        menus.add(new CanteenMenu(
                "2",
                "北区食堂",
                new Date(),
                Arrays.asList("鱼香肉丝", "麻婆豆腐", "冬瓜汤", "馒头")
        ));

        adapter = new CanteenAdapter(menus);
        recyclerView.setAdapter(adapter);
    }
    static class CanteenAdapter extends RecyclerView.Adapter<CanteenAdapter.ViewHolder> {
        private final ArrayList<CanteenMenu> menus;

        public CanteenAdapter(ArrayList<CanteenMenu> menus) {
            this.menus = menus;
        }

        @Override
        public ViewHolder onCreateViewHolder(ViewGroup parent, int viewType) {
            View view = LayoutInflater.from(parent.getContext())
                    .inflate(R.layout.item_canteen_menu, parent, false);
            return new ViewHolder(view);
        }

        @Override
        public void onBindViewHolder(ViewHolder holder, int position) {
            CanteenMenu menu = menus.get(position);
            holder.tvCanteenName.setText(menu.getCanteenName());
            holder.tvDate.setText(android.text.format.DateFormat.format("yyyy-MM-dd", menu.getDate()));
            holder.tvDishes.setText(String.join("\n", menu.getDishes()));
        }

        @Override
        public int getItemCount() {
            return menus.size();
        }

        static class ViewHolder extends RecyclerView.ViewHolder {
            TextView tvCanteenName, tvDate, tvDishes;
            public ViewHolder(View itemView) {
                super(itemView);
                tvCanteenName = itemView.findViewById(R.id.tvCanteenName);
                tvDate = itemView.findViewById(R.id.tvDate); // 注意：XML 中 ID 应为 tvDate
                tvDishes = itemView.findViewById(R.id.tvDishes);
            }
        }
    }
}
// 可放在 CanteenFragment 内部（静态）
