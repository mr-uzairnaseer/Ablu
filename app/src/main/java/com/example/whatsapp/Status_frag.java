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

public class Status_frag extends Fragment {

    private RecyclerView recyclerView;
    private StatusAdapter statusAdapter;
    private List<StatusModel> statusList;

    public Status_frag() {
        // Required empty public constructor
    }

    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container,
            Bundle savedInstanceState) {
        View view = inflater.inflate(R.layout.fragment_status_frag, container, false);

        // Status List (Horizontal)
        RecyclerView statusRecyclerView = view.findViewById(R.id.recycler_status);
        statusRecyclerView
                .setLayoutManager(new LinearLayoutManager(getContext(), LinearLayoutManager.HORIZONTAL, false));

        List<StatusModel> statusList = new ArrayList<>();
        // Add "My Status" or just generic ones for now
        statusList.add(new StatusModel("My Status", "Tap to add status update", R.drawable.ic_default_avatar)); // Need
                                                                                                                // to
                                                                                                                // handle
                                                                                                                // differently
                                                                                                                // ideally,
                                                                                                                // but
                                                                                                                // for
                                                                                                                // now
                                                                                                                // generic
        statusList.add(new StatusModel("Alice", "10:30 AM", R.drawable.ic_default_avatar));
        statusList.add(new StatusModel("Bob", "Yesterday", R.drawable.ic_default_avatar));
        statusList.add(new StatusModel("Charlie", "Yesterday", R.drawable.ic_default_avatar));

        StatusCardAdapter statusAdapter = new StatusCardAdapter(statusList);
        statusRecyclerView.setAdapter(statusAdapter);

        // Channels List (Vertical)
        RecyclerView channelRecyclerView = view.findViewById(R.id.recycler_channels);
        channelRecyclerView.setLayoutManager(new LinearLayoutManager(getContext()));
        channelRecyclerView.setNestedScrollingEnabled(false);

        List<ChatModel> channelList = new ArrayList<>();
        channelList.add(
                new ChatModel("WhatsApp", "Welcome to WhatsApp Channels!", "Yesterday", R.drawable.ic_default_avatar));
        channelList
                .add(new ChatModel("Real Madrid C.F.", "Match day! \u26BD", "12:00 PM", R.drawable.ic_default_avatar));
        channelList.add(
                new ChatModel("Netflix", "New season out now \uD83C\uDF7F", "10:00 AM", R.drawable.ic_default_avatar));
        channelList.add(
                new ChatModel("NASA", "Check out this nebula \uD83D\uDE80", "Yesterday", R.drawable.ic_default_avatar));

        ChannelAdapter channelAdapter = new ChannelAdapter(channelList);
        channelRecyclerView.setAdapter(channelAdapter);
        channelRecyclerView.addItemDecoration(new androidx.recyclerview.widget.DividerItemDecoration(getContext(),
                androidx.recyclerview.widget.DividerItemDecoration.VERTICAL));

        return view;
    }
}
