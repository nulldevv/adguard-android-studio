package com.google.android.material.search;

/** R8$$SyntheticClass */
public final class b implements androidx.core.view.accessibility.AccessibilityManagerCompat$TouchExplorationStateChangeListener {
    public final com.google.android.material.search.SearchBar a;

    public b(com.google.android.material.search.SearchBar searchBar) {
        this.a = searchBar;
    }

    public final void onTouchExplorationStateChanged(boolean flag) {
        com.google.android.material.search.SearchBar searchBar = this.a;
        com.google.android.material.search.SearchBar.a(searchBar, flag);
    }
}
