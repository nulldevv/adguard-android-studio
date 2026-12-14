package androidx.appcompat.widget;

/** SearchView.java */
class SearchView$9 implements android.widget.AdapterView.OnItemSelectedListener {
    final androidx.appcompat.widget.SearchView this$0;

    public SearchView$9(androidx.appcompat.widget.SearchView searchView) {
        this.this$0 = searchView;
    }

    public void onItemSelected(android.widget.AdapterView adapterView, android.view.View view, int value, long value2) {
        androidx.appcompat.widget.SearchView searchView = this.this$0;
        searchView.onItemSelected(value);
    }

    public void onNothingSelected(android.widget.AdapterView adapterView) {

    }
}
