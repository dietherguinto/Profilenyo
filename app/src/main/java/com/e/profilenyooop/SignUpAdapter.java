package com.e.profilenyooop;

import android.content.Context;

import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentManager;
import androidx.fragment.app.FragmentStatePagerAdapter;

import java.util.ArrayList;
import java.util.List;

public class SignUpAdapter extends FragmentStatePagerAdapter {

    private final List<Fragment> fragmentlist = new ArrayList<>();

    public SignUpAdapter(FragmentManager fm){
        super(fm);
    }
    @Override
    public int getCount(){
        return fragmentlist.size();
    }
    public Fragment getItem(int position){
        return fragmentlist.get(position);
    }
    public void addFragment(Fragment fragment){
        fragmentlist.add(fragment);
    }
}
