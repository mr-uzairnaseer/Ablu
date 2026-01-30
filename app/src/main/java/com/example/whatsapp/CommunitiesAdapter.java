package com.example.whatsapp;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;
import java.util.List;

public class CommunitiesAdapter extends RecyclerView.Adapter<RecyclerView.ViewHolder> {

    private List<CommunityModel> items;

    public CommunitiesAdapter(List<CommunityModel> items) {
        this.items = items;
    }

    @Override
    public int getItemViewType(int position) {
        return items.get(position).getType();
    }

    @NonNull
    @Override
    public RecyclerView.ViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        LayoutInflater inflater = LayoutInflater.from(parent.getContext());
        switch (viewType) {
            case CommunityModel.TYPE_NEW_COMMUNITY:
                return new ViewHolderNew(inflater.inflate(R.layout.item_community_new, parent, false));
            case CommunityModel.TYPE_HEADER:
                return new ViewHolderHeader(inflater.inflate(R.layout.item_community_header, parent, false));
            case CommunityModel.TYPE_SUB_ITEM:
                return new ViewHolderSubItem(inflater.inflate(R.layout.item_community_sub_item, parent, false));
            case CommunityModel.TYPE_VIEW_ALL:
                return new ViewHolderViewAll(inflater.inflate(R.layout.item_community_view_all, parent, false));
            case CommunityModel.TYPE_DIVIDER:
                return new ViewHolderDivider(inflater.inflate(R.layout.item_section_divider, parent, false));
            default:
                throw new IllegalArgumentException("Invalid view type");
        }
    }

    @Override
    public void onBindViewHolder(@NonNull RecyclerView.ViewHolder holder, int position) {
        CommunityModel item = items.get(position);
        if (holder instanceof ViewHolderHeader) {
            ((ViewHolderHeader) holder).bind(item);
        } else if (holder instanceof ViewHolderSubItem) {
            ((ViewHolderSubItem) holder).bind(item);
        }
        // Other types are static
    }

    @Override
    public int getItemCount() {
        return items.size();
    }

    // ViewHolders
    static class ViewHolderNew extends RecyclerView.ViewHolder {
        ViewHolderNew(View itemView) {
            super(itemView);
        }
    }

    static class ViewHolderHeader extends RecyclerView.ViewHolder {
        TextView name;
        ImageView image;

        ViewHolderHeader(View itemView) {
            super(itemView);
            name = itemView.findViewById(R.id.tv_community_name);
            image = itemView.findViewById(R.id.img_community_logo);
        }

        void bind(CommunityModel item) {
            name.setText(item.getTitle());
            image.setImageResource(item.getImageRes());
        }
    }

    static class ViewHolderSubItem extends RecyclerView.ViewHolder {
        TextView name, message, time;

        ViewHolderSubItem(View itemView) {
            super(itemView);
            name = itemView.findViewById(R.id.tv_sub_name);
            message = itemView.findViewById(R.id.tv_sub_message);
            time = itemView.findViewById(R.id.tv_sub_time);
        }

        void bind(CommunityModel item) {
            name.setText(item.getTitle());
            message.setText(item.getSubtitle());
            time.setText(item.getTime());
        }
    }

    static class ViewHolderViewAll extends RecyclerView.ViewHolder {
        ViewHolderViewAll(View itemView) {
            super(itemView);
        }
    }

    static class ViewHolderDivider extends RecyclerView.ViewHolder {
        ViewHolderDivider(View itemView) {
            super(itemView);
        }
    }
}
