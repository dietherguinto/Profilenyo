package com.e.profilenyooop;

import androidx.appcompat.app.AppCompatActivity;
import androidx.fragment.app.FragmentPagerAdapter;
import androidx.viewpager.widget.ViewPager;

import android.app.Activity;
import android.graphics.pdf.PdfDocument;
import android.os.Bundle;
import android.util.Log;
import android.widget.Toast;

import com.google.android.material.tabs.TabLayout;

public class MainScreenTab extends AppCompatActivity {

    SettingsFragment settingsFragment;
    MainScreenFragment mainScreenFragment;
    ScannerFragment scannerFragment;

    TabLayout tabLayout;
    ViewPager viewPager;

    public static Activity mainScreenTab;

    private int[] tabIcons = {
            R.drawable.ic_baseline_qr_code_scanner_24,
            R.drawable.ic_baseline_person_outline_24,
            R.drawable.ic_baseline_settings_24
    };

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main_screen_tab);
        getSupportActionBar().hide();

        tabLayout = findViewById(R.id.tabLayout);
        viewPager = findViewById(R.id.viewPager);
        mainScreenTab = this;


        MainScreenAdapter mainScreenAdapter = new MainScreenAdapter(getSupportFragmentManager(),
                FragmentPagerAdapter.BEHAVIOR_RESUME_ONLY_CURRENT_FRAGMENT);
        mainScreenAdapter.addFragment(new ScannerFragment());
        mainScreenAdapter.addFragment(new MainScreenFragment());
        mainScreenAdapter.addFragment(new SettingsFragment());
        viewPager.setAdapter(mainScreenAdapter);

        tabLayout.setupWithViewPager(viewPager);
        tabLayout.getTabAt(0).setIcon(tabIcons[0]);
        tabLayout.getTabAt(1).setIcon(tabIcons[1]);
        tabLayout.getTabAt(2).setIcon(tabIcons[2]);

        viewPager.setCurrentItem(1);
        viewPager.setOffscreenPageLimit(2);

        viewPager.addOnPageChangeListener(new ViewPager.OnPageChangeListener() {
            @Override
            public void onPageScrolled(int position, float positionOffset, int positionOffsetPixels) {
                PageChange(position);
            }

            @Override
            public void onPageSelected(int position) {

            }

            @Override
            public void onPageScrollStateChanged(int state) {

            }
        });
    }

    void PageChange(int position){
        int i = viewPager.getCurrentItem();
        if(i==position)
        switch (i){
            case 0:
                scannerFragment.codeScanner.startPreview();
                break;
            case 1:
            case 2:
                scannerFragment.codeScanner.stopPreview();
                break;

        }
    }
}