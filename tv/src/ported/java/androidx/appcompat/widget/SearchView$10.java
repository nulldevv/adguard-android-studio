package androidx.appcompat.widget;

/** SearchView.java */
class SearchView$10 implements android.text.TextWatcher {
    final androidx.appcompat.widget.SearchView this$0;

    public SearchView$10(androidx.appcompat.widget.SearchView searchView) {
        this.this$0 = searchView;
    }

    public void afterTextChanged(android.text.Editable editable) {

    }

    public void beforeTextChanged(CharSequence charSequence, int value, int value2, int value3) {

    }

    public void onTextChanged(CharSequence charSequence, int value, int value2, int value3) {
        androidx.appcompat.widget.SearchView searchView = this.this$0;
        searchView.onTextChanged(charSequence);
    }
}
