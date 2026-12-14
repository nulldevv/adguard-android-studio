package com.google.android.material.search;

/** R8$$SyntheticClass */
public final class i implements androidx.core.view.OnApplyWindowInsetsListener {
    public final android.view.ViewGroup.MarginLayoutParams a;
    public final int b;
    public final int c;

    public i(android.view.ViewGroup.MarginLayoutParams marginLayoutParams, int value, int value2) {
        this.a = marginLayoutParams;
        this.b = value;
        this.c = value2;
    }

    public final androidx.core.view.WindowInsetsCompat onApplyWindowInsets(android.view.View view, androidx.core.view.WindowInsetsCompat windowInsetsCompat) {
        android.view.ViewGroup.MarginLayoutParams marginLayoutParams = this.a;
        int value = this.b;
        int value2 = this.c;
        return com.google.android.material.search.SearchView.b(marginLayoutParams, value, value2, view, windowInsetsCompat);
    }
}
