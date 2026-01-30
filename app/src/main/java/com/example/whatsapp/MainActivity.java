package com.example.whatsapp;

import androidx.appcompat.app.AppCompatActivity;
import androidx.viewpager.widget.ViewPager;

import android.os.Bundle;

import androidx.annotation.NonNull;
import androidx.fragment.app.Fragment;
import com.google.android.material.bottomnavigation.BottomNavigationView;
import android.view.MenuItem;

public class MainActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        androidx.appcompat.widget.Toolbar toolbar = findViewById(R.id.toolbar);
        setSupportActionBar(toolbar);

        com.google.android.material.bottomnavigation.BottomNavigationView bottomNav = findViewById(
                R.id.bottom_navigation);
        bottomNav.setOnNavigationItemSelectedListener(
                new com.google.android.material.bottomnavigation.BottomNavigationView.OnNavigationItemSelectedListener() {
                    @Override
                    public boolean onNavigationItemSelected(@NonNull android.view.MenuItem item) {
                        androidx.fragment.app.Fragment selectedFragment = null;
                        int id = item.getItemId();

                        com.google.android.material.floatingactionbutton.FloatingActionButton fab = findViewById(
                                R.id.fab);
                        androidx.cardview.widget.CardView cardSearch = findViewById(R.id.card_search);
                        android.widget.HorizontalScrollView scrollChips = findViewById(R.id.scroll_chips);
                        androidx.appcompat.app.ActionBar actionBar = getSupportActionBar();

                        if (id == R.id.nav_chats) {
                            selectedFragment = new Chat_frag();
                            fab.show();
                            if (cardSearch != null)
                                cardSearch.setVisibility(android.view.View.VISIBLE);
                            if (scrollChips != null)
                                scrollChips.setVisibility(android.view.View.VISIBLE);
                            if (actionBar != null)
                                actionBar.setTitle("WhatsApp");
                        } else if (id == R.id.nav_updates) {
                            selectedFragment = new Status_frag();
                            fab.hide();
                            if (cardSearch != null)
                                cardSearch.setVisibility(android.view.View.GONE);
                            if (scrollChips != null)
                                scrollChips.setVisibility(android.view.View.GONE);
                            if (actionBar != null)
                                actionBar.setTitle("Updates");
                        } else if (id == R.id.nav_communities) {
                            selectedFragment = new CommunitiesFragment();
                            fab.show();
                            if (cardSearch != null)
                                cardSearch.setVisibility(android.view.View.GONE);
                            if (scrollChips != null)
                                scrollChips.setVisibility(android.view.View.GONE);
                            if (actionBar != null)
                                actionBar.setTitle("Communities");
                        } else if (id == R.id.nav_calls) {
                            selectedFragment = new Call_Frag();
                            fab.show();
                            if (cardSearch != null)
                                cardSearch.setVisibility(android.view.View.GONE);
                            if (scrollChips != null)
                                scrollChips.setVisibility(android.view.View.GONE);
                            if (actionBar != null)
                                actionBar.setTitle("Calls");
                        }

                        if (selectedFragment != null) {
                            getSupportFragmentManager().beginTransaction()
                                    .replace(R.id.fragment_container, selectedFragment).commit();
                        }
                        return true;
                    }
                });

        // Set default selection
        if (savedInstanceState == null) {
            getSupportFragmentManager().beginTransaction().replace(R.id.fragment_container, new Chat_frag()).commit();
        }
    }

    @Override
    public boolean onCreateOptionsMenu(android.view.Menu menu) {
        getMenuInflater().inflate(R.menu.menu_main, menu);
        return true;
    }

    @Override
    public boolean onOptionsItemSelected(@NonNull MenuItem item) {
        int id = item.getItemId();

        if (id == R.id.action_settings) {
            android.content.Intent intent = new android.content.Intent(this, SettingsActivity.class);
            startActivity(intent);
            return true;
        }

        return super.onOptionsItemSelected(item);
    }
}
