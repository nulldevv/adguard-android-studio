package com.google.android.material.search;

/** R8$$SyntheticClass */
public final class f implements Runnable {
    public final com.google.android.material.search.SearchBarAnimationHelper e;
    public final com.google.android.material.search.SearchBar i;
    public final android.view.View j;
    public final com.google.android.material.appbar.AppBarLayout k;
    public final boolean l;

    public f(com.google.android.material.search.SearchBarAnimationHelper searchBarAnimationHelper, com.google.android.material.search.SearchBar searchBar, android.view.View view, com.google.android.material.appbar.AppBarLayout appBarLayout, boolean flag) {
        this.e = searchBarAnimationHelper;
        this.i = searchBar;
        this.j = view;
        this.k = appBarLayout;
        this.l = flag;
    }

    public final void run() {
        com.google.android.material.search.SearchBarAnimationHelper searchBarAnimationHelper = this.e;
        com.google.android.material.search.SearchBar searchBar = this.i;
        android.view.View view = this.j;
        com.google.android.material.appbar.AppBarLayout appBarLayout = this.k;
        boolean flag = this.l;
        com.google.android.material.search.SearchBarAnimationHelper.b(searchBarAnimationHelper, searchBar, view, appBarLayout, flag);
    }
}
