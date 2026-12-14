package androidx.appcompat.widget;

/** SearchView.java */
class SearchView$7 implements android.widget.TextView.OnEditorActionListener {
    final androidx.appcompat.widget.SearchView this$0;

    public SearchView$7(androidx.appcompat.widget.SearchView searchView) {
        this.this$0 = searchView;
    }

    public boolean onEditorAction(android.widget.TextView textView, int value, android.view.KeyEvent keyEvent) {
        androidx.appcompat.widget.SearchView searchView = this.this$0;
        searchView.onSubmitQuery();
        return true;
    }
}
