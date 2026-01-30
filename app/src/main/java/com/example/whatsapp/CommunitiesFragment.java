package com.example.whatsapp;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.fragment.app.Fragment;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;
import java.util.List;

public class CommunitiesFragment extends Fragment {

    public CommunitiesFragment() {
        // Required empty public constructor
    }

    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container,
            Bundle savedInstanceState) {
        View view = inflater.inflate(R.layout.fragment_communities, container, false);

        RecyclerView recyclerView = view.findViewById(R.id.recycler_communities);
        recyclerView.setLayoutManager(new LinearLayoutManager(getContext()));

        List<CommunityModel> items = new ArrayList<>();

        // 1. New Community
        items.add(new CommunityModel(CommunityModel.TYPE_NEW_COMMUNITY));
        items.add(new CommunityModel(CommunityModel.TYPE_DIVIDER));

        // 2. Sample Community 1
        items.add(new CommunityModel(CommunityModel.TYPE_HEADER, "OmniCrew", R.drawable.ic_default_avatar));
        items.add(new CommunityModel(CommunityModel.TYPE_SUB_ITEM, "Announcements", "Sharing some insights...",
                "Yesterday"));
        items.add(new CommunityModel(CommunityModel.TYPE_SUB_ITEM, "Free Resources", "Joined from the community",
                "4:40 AM"));
        items.add(new CommunityModel(CommunityModel.TYPE_VIEW_ALL));
        items.add(new CommunityModel(CommunityModel.TYPE_DIVIDER));

        // 3. Sample Community 2
        items.add(new CommunityModel(CommunityModel.TYPE_HEADER, "7th Semester", R.drawable.ic_default_avatar));
        items.add(new CommunityModel(CommunityModel.TYPE_SUB_ITEM, "Announcements", "Welcome to the community!",
                "12/3/25"));
        items.add(
                new CommunityModel(CommunityModel.TYPE_SUB_ITEM, "ANN 7th Morning", "Voice message (0:14)", "1/8/26"));
        items.add(new CommunityModel(CommunityModel.TYPE_VIEW_ALL));
        items.add(new CommunityModel(CommunityModel.TYPE_DIVIDER));

        CommunitiesAdapter adapter = new CommunitiesAdapter(items);
        recyclerView.setAdapter(adapter);

        return view;
    }
}
