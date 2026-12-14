package com.google.android.material.search;

/** SearchView.java */
class SearchView$1 implements android.text.TextWatcher {
    final com.google.android.material.search.SearchView this$0;

    public SearchView$1(com.google.android.material.search.SearchView searchView) {
        this.this$0 = searchView;
    }

    public void afterTextChanged(android.text.Editable editable) {

    }

    public void beforeTextChanged(CharSequence charSequence, int value, int value2, int value3) {

    }

    public void onTextChanged(CharSequence charSequence, int value, int value2, int value3) {
        com.google.android.material.search.SearchView searchView = this.this$0;
        android.widget.ImageButton imageButton = searchView.clearButton;
        int value4 = charSequence.length();
        if (value4 <= 0) {
            ((android.view.View) imageButton).setVisibility(8);
            return;
        }
        ((android.view.View) imageButton).setVisibility(0);
    }
}
