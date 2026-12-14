package com.google.android.material.search;

/** R8$$SyntheticClass */
public final class l implements androidx.core.view.OnApplyWindowInsetsListener {
    public final com.google.android.material.search.SearchView a;

    public l(com.google.android.material.search.SearchView searchView) {
        this.a = searchView;
    }

    public final androidx.core.view.WindowInsetsCompat onApplyWindowInsets(android.view.View view, androidx.core.view.WindowInsetsCompat windowInsetsCompat) {
        com.google.android.material.search.SearchView searchView = this.a;
        return com.google.android.material.search.SearchView.h(searchView, view, windowInsetsCompat);
    }
}
