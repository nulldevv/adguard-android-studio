package com.google.android.material.navigation;

/** NavigationBarItemView.java */
class NavigationBarItemView$1 implements android.view.View.OnLayoutChangeListener {
    final com.google.android.material.navigation.NavigationBarItemView this$0;

    public NavigationBarItemView$1(com.google.android.material.navigation.NavigationBarItemView navigationBarItemView) {
        this.this$0 = navigationBarItemView;
    }

    public void onLayoutChange(android.view.View view, int value, int value2, int value3, int value4, int value5, int value6, int value7, int value8) {
        com.google.android.material.navigation.NavigationBarItemView navigationBarItemView = this.this$0;
        android.widget.ImageView imageView = com.google.android.material.navigation.NavigationBarItemView.access$200(navigationBarItemView);
        int value9 = ((android.view.View) imageView).getVisibility();
        if (value9 != 0) {
            return;
        }
        com.google.android.material.navigation.NavigationBarItemView navigationBarItemView2 = this.this$0;
        android.widget.ImageView imageView2 = com.google.android.material.navigation.NavigationBarItemView.access$200(navigationBarItemView2);
        com.google.android.material.navigation.NavigationBarItemView.access$300(navigationBarItemView2, (android.view.View) imageView2);
    }
}
