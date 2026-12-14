package com.google.android.material.search;

/** R8$$SyntheticClass */
public final class k implements com.google.android.material.internal.ViewUtils$OnApplyWindowInsetsListener {
    public final com.google.android.material.search.SearchView a;

    public k(com.google.android.material.search.SearchView searchView) {
        this.a = searchView;
    }

    public final androidx.core.view.WindowInsetsCompat onApplyWindowInsets(android.view.View view, androidx.core.view.WindowInsetsCompat windowInsetsCompat, com.google.android.material.internal.ViewUtils$RelativePadding relativePadding) {
        com.google.android.material.search.SearchView searchView = this.a;
        return com.google.android.material.search.SearchView.g(searchView, view, windowInsetsCompat, relativePadding);
    }
}
