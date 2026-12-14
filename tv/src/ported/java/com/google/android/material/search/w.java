package com.google.android.material.search;

/** R8$$SyntheticClass */
public final class w implements Runnable {
    public final com.google.android.material.search.SearchView e;

    public w(com.google.android.material.search.SearchView searchView) {
        this.e = searchView;
    }

    public final void run() {
        com.google.android.material.search.SearchView searchView = this.e;
        searchView.requestFocusAndShowKeyboardIfNeeded();
    }
}
