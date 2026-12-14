package androidx.appcompat.widget;

/** SearchView.java */
class SearchView$8 implements android.widget.AdapterView.OnItemClickListener {
    final androidx.appcompat.widget.SearchView this$0;

    public SearchView$8(androidx.appcompat.widget.SearchView searchView) {
        this.this$0 = searchView;
    }

    public void onItemClick(android.widget.AdapterView adapterView, android.view.View view, int value, long value2) {
        androidx.appcompat.widget.SearchView searchView = this.this$0;
        searchView.onItemClicked(value, 0, (String) null);
    }
}
