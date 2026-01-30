package com.example.whatsapp;

import android.os.Bundle;
import android.view.MenuItem;

import androidx.appcompat.app.AppCompatActivity;
import androidx.appcompat.widget.Toolbar;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import java.util.ArrayList;
import java.util.List;

public class SettingsActivity extends AppCompatActivity {

        private RecyclerView recyclerView;
        private SettingsAdapter adapter;
        private List<SettingsItem> settingsList;

        @Override
        protected void onCreate(Bundle savedInstanceState) {
                super.onCreate(savedInstanceState);
                setContentView(R.layout.activity_settings);

                Toolbar toolbar = findViewById(R.id.toolbar);
                setSupportActionBar(toolbar);
                if (getSupportActionBar() != null) {
                        getSupportActionBar().setDisplayHomeAsUpEnabled(true);
                        getSupportActionBar().setTitle("Settings");
                }

                recyclerView = findViewById(R.id.settings_recycler_view);
                recyclerView.setLayoutManager(new LinearLayoutManager(this));

                settingsList = new ArrayList<>();
                settingsList.add(new SettingsItem(R.drawable.ic_account_key, getString(R.string.settings_account),
                                getString(R.string.settings_account_sub)));
                settingsList.add(new SettingsItem(R.drawable.ic_privacy_lock, getString(R.string.settings_privacy),
                                getString(R.string.settings_privacy_sub)));
                settingsList.add(new SettingsItem(R.drawable.ic_avatar_face, getString(R.string.settings_avatar),
                                getString(R.string.settings_avatar_sub)));
                settingsList.add(new SettingsItem(R.drawable.ic_lists, getString(R.string.settings_lists),
                                getString(R.string.settings_lists_sub)));
                settingsList.add(new SettingsItem(R.drawable.ic_chat_filled, getString(R.string.settings_chats),
                                getString(R.string.settings_chats_sub)));
                settingsList.add(new SettingsItem(R.drawable.ic_announcement, getString(R.string.settings_broadcasts),
                                getString(R.string.settings_broadcasts_sub)));
                settingsList.add(new SettingsItem(R.drawable.ic_notifications,
                                getString(R.string.settings_notifications),
                                getString(R.string.settings_notifications_sub)));
                settingsList.add(new SettingsItem(R.drawable.ic_storage_data, getString(R.string.settings_storage),
                                getString(R.string.settings_storage_sub)));
                settingsList.add(new SettingsItem(R.drawable.ic_accessibility,
                                getString(R.string.settings_accessibility),
                                getString(R.string.settings_accessibility_sub)));
                settingsList.add(new SettingsItem(R.drawable.ic_app_language, getString(R.string.settings_language),
                                getString(R.string.settings_language_sub)));
                settingsList.add(new SettingsItem(R.drawable.ic_help, getString(R.string.settings_help),
                                getString(R.string.settings_help_sub)));
                settingsList.add(
                                new SettingsItem(R.drawable.ic_invite_friend, getString(R.string.settings_invite), ""));
                settingsList.add(new SettingsItem(R.drawable.ic_app_updates, getString(R.string.settings_updates), ""));

                adapter = new SettingsAdapter(settingsList);
                recyclerView.setAdapter(adapter);
        }

        @Override
        public boolean onOptionsItemSelected(MenuItem item) {
                if (item.getItemId() == android.R.id.home) {
                        onBackPressed();
                        return true;
                }
                return super.onOptionsItemSelected(item);
        }
}
