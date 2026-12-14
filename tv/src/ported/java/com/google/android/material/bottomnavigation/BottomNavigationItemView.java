package com.google.android.material.bottomnavigation;

/** BottomNavigationItemView.java */
public class BottomNavigationItemView extends com.google.android.material.navigation.NavigationBarItemView {
    public BottomNavigationItemView(android.content.Context context) {
        super(context);
    }

    public int getItemDefaultMarginResId() {
        return com.google.android.material.R.dimen.design_bottom_navigation_margin;
    }

    public int getItemLayoutResId() {
        return com.google.android.material.R.layout.design_bottom_navigation_item;
    }
}
