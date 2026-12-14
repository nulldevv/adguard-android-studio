package com.google.android.material.internal;

/** NavigationMenuView.java */
public class NavigationMenuView extends androidx.recyclerview.widget.RecyclerView implements androidx.appcompat.view.menu.MenuView {
    public NavigationMenuView(android.content.Context context) {
        this(context, (android.util.AttributeSet) null);
    }

    public NavigationMenuView(android.content.Context context, android.util.AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public NavigationMenuView(android.content.Context context, android.util.AttributeSet attributeSet, int value) {
        super(context, attributeSet, value);
        androidx.recyclerview.widget.LinearLayoutManager linearLayoutManager = new androidx.recyclerview.widget.LinearLayoutManager(context, 1, false);
        this.setLayoutManager((androidx.recyclerview.widget.RecyclerView$LayoutManager) linearLayoutManager);
    }

    public int getWindowAnimations() {
        return 0;
    }

    public void initialize(androidx.appcompat.view.menu.MenuBuilder menuBuilder) {

    }
}
