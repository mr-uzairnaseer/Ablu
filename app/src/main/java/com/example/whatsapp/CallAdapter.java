package com.example.whatsapp;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import java.util.List;

public class CallAdapter extends RecyclerView.Adapter<CallAdapter.CallViewHolder> {

    private List<CallModel> callList;

    public CallAdapter(List<CallModel> callList) {
        this.callList = callList;
    }

    @NonNull
    @Override
    public CallViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(parent.getContext()).inflate(R.layout.item_call, parent, false);
        return new CallViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull CallViewHolder holder, int position) {
        CallModel call = callList.get(position);
        holder.tvName.setText(call.getName());
        holder.tvTime.setText(call.getTime());
        if (call.getImageId() != 0) {
            holder.imgProfile.setImageResource(call.getImageId());
        } else {
            holder.imgProfile.setImageResource(R.mipmap.ic_launcher_round);
        }

        // Reset rotation and color first
        holder.imgCallType.setRotation(0);

        switch (call.getCallType()) {
            case INCOMING:
                // Arrow pointing down-left (simulated by rotating arrow_up_right 180 degrees)
                holder.imgCallType.setImageResource(R.drawable.ic_call_made);
                holder.imgCallType.setRotation(180);
                holder.imgCallType
                        .setColorFilter(holder.itemView.getContext().getResources().getColor(R.color.colorAccent)); // Green
                break;
            case OUTGOING:
                // Arrow pointing up-right
                holder.imgCallType.setImageResource(R.drawable.ic_call_made);
                holder.imgCallType
                        .setColorFilter(holder.itemView.getContext().getResources().getColor(R.color.colorAccent)); // Green
                break;
            case MISSED:
                // Arrow pointing down-left (simulated by rotating arrow_up_right 180 degrees)
                holder.imgCallType.setImageResource(R.drawable.ic_call_made);
                holder.imgCallType.setRotation(180);
                holder.imgCallType.setColorFilter(
                        holder.itemView.getContext().getResources().getColor(android.R.color.holo_red_dark)); // Red
                break;
        }
    }

    @Override
    public int getItemCount() {
        return callList.size();
    }

    public static class CallViewHolder extends RecyclerView.ViewHolder {
        ImageView imgProfile, imgCallType;
        TextView tvName, tvTime;

        public CallViewHolder(@NonNull View itemView) {
            super(itemView);
            imgProfile = itemView.findViewById(R.id.img_profile);
            imgCallType = itemView.findViewById(R.id.img_call_type);
            tvName = itemView.findViewById(R.id.tv_name);
            tvTime = itemView.findViewById(R.id.tv_time);
        }
    }
}
