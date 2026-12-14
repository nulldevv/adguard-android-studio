package com.google.android.material.search;

/** SearchView.java */
public class SearchView$Behavior extends androidx.coordinatorlayout.widget.CoordinatorLayout$Behavior {
    public SearchView$Behavior() {
        super();
    }

    public SearchView$Behavior(android.content.Context context, android.util.AttributeSet attributeSet) {
        super(context, attributeSet);
    }

    public boolean onDependentViewChanged(androidx.coordinatorlayout.widget.CoordinatorLayout coordinatorLayout, android.view.View view, android.view.View view2) {
        com.google.android.material.search.SearchView searchView = (com.google.android.material.search.SearchView) view;
        return this.onDependentViewChanged(coordinatorLayout, searchView, view2);
    }

    public boolean onDependentViewChanged(androidx.coordinatorlayout.widget.CoordinatorLayout coordinatorLayout, com.google.android.material.search.SearchView searchView, android.view.View view) {
        boolean flag = searchView.isSetupWithSearchBar();
        if (flag) {
            return false;
        }
        boolean flag2 = view instanceof com.google.android.material.search.SearchBar;
        if (!flag2) {
            return false;
        }
        com.google.android.material.search.SearchBar searchBar = (com.google.android.material.search.SearchBar) view;
        searchView.setupWithSearchBar(searchBar);
        return false;
    }
}
