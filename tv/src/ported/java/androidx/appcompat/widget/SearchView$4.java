package androidx.appcompat.widget;

/** SearchView.java */
class SearchView$4 implements android.view.View.OnLayoutChangeListener {
    final androidx.appcompat.widget.SearchView this$0;

    public SearchView$4(androidx.appcompat.widget.SearchView searchView) {
        this.this$0 = searchView;
    }

    public void onLayoutChange(android.view.View view, int value, int value2, int value3, int value4, int value5, int value6, int value7, int value8) {
        androidx.appcompat.widget.SearchView searchView = this.this$0;
        searchView.adjustDropDownSizeAndPosition();
    }
}
