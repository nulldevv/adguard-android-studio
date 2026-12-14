package androidx.appcompat.widget;

/** SearchView.java */
class SearchView$3 implements android.view.View.OnFocusChangeListener {
    final androidx.appcompat.widget.SearchView this$0;

    public SearchView$3(androidx.appcompat.widget.SearchView searchView) {
        this.this$0 = searchView;
    }

    public void onFocusChange(android.view.View view, boolean flag) {
        androidx.appcompat.widget.SearchView searchView = this.this$0;
        android.view.View.OnFocusChangeListener onFocusChangeListener = searchView.mOnQueryTextFocusChangeListener;
        if (onFocusChangeListener == null) {
            return;
        }
        onFocusChangeListener.onFocusChange((android.view.View) searchView, flag);
    }
}
