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

public class Call_Frag extends Fragment {

    private RecyclerView recyclerView;
    private CallAdapter callAdapter;
    private List<CallModel> callList;

    public Call_Frag() {
        // Required empty public constructor
    }

    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container,
            Bundle savedInstanceState) {
        // Inflate the layout for this fragment
        View view = inflater.inflate(R.layout.fragment_call_, container, false);

        recyclerView = view.findViewById(R.id.call_recycler_view);
        recyclerView.setLayoutManager(new LinearLayoutManager(getContext()));
        // Divider is not visibly dominant in the screenshot, but safe to keep or
        // remove.
        // Removing divider for cleaner look as per screenshot which has dark theme and
        // subtle separators implies simple list.
        // recyclerView.addItemDecoration(new
        // androidx.recyclerview.widget.DividerItemDecoration(getContext(),
        // androidx.recyclerview.widget.DividerItemDecoration.VERTICAL));

        // Initialize dummy data based on screenshot
        callList = new ArrayList<>();
        callList.add(new CallModel("Musa Kiani", "Yesterday, 3:29 PM", R.mipmap.ic_launcher_round,
                CallModel.CallType.OUTGOING));
        callList.add(
                new CallModel("Dustbin", "Yesterday, 2:40 PM", R.mipmap.ic_launcher_round, CallModel.CallType.MISSED));
        callList.add(new CallModel("Usman Ghani", "Yesterday, 2:14 PM", R.mipmap.ic_launcher_round,
                CallModel.CallType.OUTGOING));
        callList.add(new CallModel("Mustafizur Rahman", "January 15, 10:55 PM", R.mipmap.ic_launcher_round,
                CallModel.CallType.OUTGOING));
        callList.add(new CallModel("Usman Ghani", "January 15, 10:51 PM", R.mipmap.ic_launcher_round,
                CallModel.CallType.OUTGOING));
        callList.add(
                new CallModel("Dustbin", "January 15, 4:49 PM", R.mipmap.ic_launcher_round, CallModel.CallType.MISSED));
        callList.add(new CallModel("Usman Ghani (2)", "January 14, 10:12 PM", R.mipmap.ic_launcher_round,
                CallModel.CallType.OUTGOING));
        callList.add(new CallModel("Angry Bird", "January 14, 8:30 PM", R.mipmap.ic_launcher_round,
                CallModel.CallType.INCOMING));

        callAdapter = new CallAdapter(callList);
        recyclerView.setAdapter(callAdapter);

        return view;
    }
}
