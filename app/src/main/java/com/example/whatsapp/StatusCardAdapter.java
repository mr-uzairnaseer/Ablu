package com.example.whatsapp;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;
import java.util.List;

public class StatusCardAdapter extends RecyclerView.Adapter<StatusCardAdapter.ViewHolder> {

    private List<StatusModel> statusList;

    public StatusCardAdapter(List<StatusModel> statusList) {
        this.statusList = statusList;
    }

    @NonNull
    @Override
    public ViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(parent.getContext()).inflate(R.layout.item_status_card, parent, false);
        return new ViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull ViewHolder holder, int position) {
        StatusModel status = statusList.get(position);
        holder.tvName.setText(status.getName());
        holder.imgProfile.setImageResource(status.getImageId());

        if (position == 0) {
            // "Add Status" Item
            holder.imgBadge.setVisibility(View.VISIBLE);
            holder.viewRing.setVisibility(View.GONE);
            holder.tvName.setText("Add status");
        } else {
            // Normal Status Item
            holder.imgBadge.setVisibility(View.GONE);
            holder.viewRing.setVisibility(View.VISIBLE);
        }
    }

    @Override
    public int getItemCount() {
        return statusList.size();
    }

    public static class ViewHolder extends RecyclerView.ViewHolder {
        ImageView imgStatusThumb, imgProfile, imgBadge;
        TextView tvName;
        View viewRing;

        public ViewHolder(@NonNull View itemView) {
            super(itemView);
            imgStatusThumb = itemView.findViewById(R.id.img_status_thumb);
            imgProfile = itemView.findViewById(R.id.img_profile);
            tvName = itemView.findViewById(R.id.tv_name);
            imgBadge = itemView.findViewById(R.id.img_badge);
            viewRing = itemView.findViewById(R.id.view_ring);
        }
    }
}
