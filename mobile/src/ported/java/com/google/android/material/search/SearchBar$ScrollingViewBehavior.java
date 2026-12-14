package com.google.android.material.search;

/** SearchBar.java */
public class SearchBar$ScrollingViewBehavior extends com.google.android.material.appbar.AppBarLayout$ScrollingViewBehavior {
    private boolean initialized;

    public SearchBar$ScrollingViewBehavior() {
        super();
        this.initialized = false;
    }

    public SearchBar$ScrollingViewBehavior(android.content.Context context, android.util.AttributeSet attributeSet) {
        super(context, attributeSet);
        this.initialized = false;
    }

    private void setAppBarLayoutTransparent(com.google.android.material.appbar.AppBarLayout appBarLayout) {
        ((android.view.View) appBarLayout).setBackgroundColor(0);
        appBarLayout.setTargetElevation(0.0f);
    }

    public boolean onDependentViewChanged(androidx.coordinatorlayout.widget.CoordinatorLayout coordinatorLayout, android.view.View view, android.view.View view2) {
        boolean flag = super.onDependentViewChanged(coordinatorLayout, view, view2);
        boolean flag2 = this.initialized;
        if (flag2) {
            return flag;
        }
        boolean flag3 = view2 instanceof com.google.android.material.appbar.AppBarLayout;
        if (!flag3) {
            return flag;
        }
        this.initialized = true;
        com.google.android.material.appbar.AppBarLayout appBarLayout = (com.google.android.material.appbar.AppBarLayout) view2;
        this.setAppBarLayoutTransparent(appBarLayout);
        return flag;
    }

    public boolean shouldHeaderOverlapScrollingChild() {
        return true;
    }
}
