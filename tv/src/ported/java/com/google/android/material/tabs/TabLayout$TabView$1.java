package com.google.android.material.tabs;

/** TabLayout.java */
class TabLayout$TabView$1 implements android.view.View.OnLayoutChangeListener {
    final com.google.android.material.tabs.TabLayout$TabView this$1;
    final android.view.View val$view;

    public TabLayout$TabView$1(com.google.android.material.tabs.TabLayout$TabView tabView, android.view.View view) {
        this.this$1 = tabView;
        this.val$view = view;
    }

    public void onLayoutChange(android.view.View view, int value, int value2, int value3, int value4, int value5, int value6, int value7, int value8) {
        android.view.View view2 = this.val$view;
        int value9 = view2.getVisibility();
        if (value9 != 0) {
            return;
        }
        com.google.android.material.tabs.TabLayout$TabView tabView = this.this$1;
        android.view.View view3 = this.val$view;
        com.google.android.material.tabs.TabLayout$TabView.access$1400(tabView, view3);
    }
}
