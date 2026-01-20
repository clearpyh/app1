package com.example.fjnuserviceapp.ui.life.adapter;

import android.app.AlertDialog;
import android.content.Context;
import android.content.Intent;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import com.example.fjnuserviceapp.R;
import com.example.fjnuserviceapp.base.entity.LostAndFound;
import com.example.fjnuserviceapp.ui.life.detail.LostPublishActivity;
import com.example.fjnuserviceapp.utils.DataStorageUtil;
import com.example.fjnuserviceapp.utils.TimeUtils;

import java.util.List;

public class LostAndFoundAdapter extends RecyclerView.Adapter<LostAndFoundAdapter.ViewHolder> {

    private List<LostAndFound> items;
    private final OnItemClickListener listener;
    private Context context;

    public interface OnItemClickListener {
        void onItemClick(LostAndFound item);
    }

    public LostAndFoundAdapter(List<LostAndFound> items, OnItemClickListener listener) {
        this.items = items;
        this.listener = listener;
    }

    @NonNull
    @Override
    public ViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        context = parent.getContext();
        return new ViewHolder(LayoutInflater.from(parent.getContext())
                .inflate(R.layout.item_lost_and_found, parent, false));
    }

    @Override
    public void onBindViewHolder(@NonNull ViewHolder holder, int position) {
        LostAndFound item = items.get(position);
        holder.tvTitle.setText(item.getTitle());
        holder.tvDesc.setText(item.getDesc());
        holder.tvTime.setText(TimeUtils.formatTime(item.getTime()));

        holder.itemView.setOnClickListener(v -> listener.onItemClick(item));

        // 长按编辑/删除（仅自己发布的）
        holder.itemView.setOnLongClickListener(v -> {
            String currentUserId = getCurrentUserId();
            if (currentUserId.equals(item.getUserId())) {
                new AlertDialog.Builder(context)
                        .setTitle("操作")
                        .setItems(new String[]{"编辑", "删除"}, (d, which) -> {
                            if (which == 0) {
                                Intent intent = new Intent(context, LostPublishActivity.class);
                                intent.putExtra("edit_mode", true);
                                intent.putExtra("item_id", item.getId());
                                context.startActivity(intent);
                            } else {
                                items.remove(item);
                                notifyItemRemoved(position);
                                DataStorageUtil.saveLostItems(context, items);
                            }
                        })
                        .show();
                return true;
            }
            return false;
        });
    }

    private String getCurrentUserId() {
        return "user_123"; // 实际可用 SharedPreferences 存真实 ID
    }

    @Override
    public int getItemCount() {
        return items.size();
    }

    // ✅ 关键修复：方法名从 updateList 改为 updateData
    public void updateData(List<LostAndFound> newList) {
        this.items = newList;
        notifyDataSetChanged();
    }

    static class ViewHolder extends RecyclerView.ViewHolder {
        TextView tvTitle, tvDesc, tvTime;

        ViewHolder(View itemView) {
            super(itemView);
            tvTitle = itemView.findViewById(R.id.tvTitle);
            tvDesc = itemView.findViewById(R.id.tvDesc);
            tvTime = itemView.findViewById(R.id.tvTime);
        }
    }
}