package com.google.android.material.navigation;

/** NavigationBarItemView.java */
class NavigationBarItemView$2 implements Runnable {
    final com.google.android.material.navigation.NavigationBarItemView this$0;
    final int val$width;

    public NavigationBarItemView$2(com.google.android.material.navigation.NavigationBarItemView navigationBarItemView, int value) {
        this.this$0 = navigationBarItemView;
        this.val$width = value;
    }

    public void run() {
        com.google.android.material.navigation.NavigationBarItemView navigationBarItemView = this.this$0;
        int value = this.val$width;
        com.google.android.material.navigation.NavigationBarItemView.access$400(navigationBarItemView, value);
    }
}
