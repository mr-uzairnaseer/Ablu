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

public class Chat_frag extends Fragment {

    private RecyclerView recyclerView;
    private ChatAdapter chatAdapter;
    private List<ChatModel> chatList;

    public Chat_frag() {
        // Required empty public constructor
    }

    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container,
            Bundle savedInstanceState) {
        // Inflate the layout for this fragment
        View view = inflater.inflate(R.layout.fragment_chat_frag, container, false);

        recyclerView = view.findViewById(R.id.chat_recycler_view);
        recyclerView.setLayoutManager(new LinearLayoutManager(getContext()));
        recyclerView.addItemDecoration(new androidx.recyclerview.widget.DividerItemDecoration(getContext(),
                androidx.recyclerview.widget.DividerItemDecoration.VERTICAL));

        // Initialize dummy data
        chatList = new ArrayList<>();
        chatList.add(new ChatModel("Alice", "Hey, how are you?", "10:30 AM", R.mipmap.ic_launcher_round));
        chatList.add(new ChatModel("Bob", "Meeting at 3 PM", "09:15 AM", R.mipmap.ic_launcher_round));
        chatList.add(new ChatModel("Charlie", "Can you send the docs?", "Yesterday", R.mipmap.ic_launcher_round));
        chatList.add(new ChatModel("David", "See you later", "Yesterday", R.mipmap.ic_launcher_round));
        chatList.add(new ChatModel("Eve", "Thanks!", "2 days ago", R.mipmap.ic_launcher_round));
        chatList.add(new ChatModel("Frank", "Okay, cool.", "2 days ago", R.mipmap.ic_launcher_round));
        chatList.add(new ChatModel("Grace", "Let's catch up soon.", "Last week", R.mipmap.ic_launcher_round));
        chatList.add(new ChatModel("Heidi", "Did you see that?", "Last week", R.mipmap.ic_launcher_round));
        chatList.add(new ChatModel("Ivan", "Happy Birthday!", "2 weeks ago", R.mipmap.ic_launcher_round));
        chatList.add(new ChatModel("Judy", "Are we still on?", "2 weeks ago", R.mipmap.ic_launcher_round));

        chatAdapter = new ChatAdapter(chatList);
        recyclerView.setAdapter(chatAdapter);

        return view;
    }
}
