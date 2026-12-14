package com.google.android.material.search;

/** R8$$SyntheticClass */
public final class o implements android.view.View.OnTouchListener {
    public final com.google.android.material.search.SearchView e;

    public o(com.google.android.material.search.SearchView searchView) {
        this.e = searchView;
    }

    public final boolean onTouch(android.view.View view, android.view.MotionEvent motionEvent) {
        com.google.android.material.search.SearchView searchView = this.e;
        return com.google.android.material.search.SearchView.c(searchView, view, motionEvent);
    }
}
