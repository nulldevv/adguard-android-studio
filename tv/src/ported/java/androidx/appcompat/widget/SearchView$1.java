package androidx.appcompat.widget;

/** SearchView.java */
class SearchView$1 implements Runnable {
    final androidx.appcompat.widget.SearchView this$0;

    public SearchView$1(androidx.appcompat.widget.SearchView searchView) {
        this.this$0 = searchView;
    }

    public void run() {
        androidx.appcompat.widget.SearchView searchView = this.this$0;
        searchView.updateFocusedState();
    }
}
