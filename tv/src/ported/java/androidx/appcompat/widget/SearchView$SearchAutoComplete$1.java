package androidx.appcompat.widget;

/** SearchView.java */
class SearchView$SearchAutoComplete$1 implements Runnable {
    final androidx.appcompat.widget.SearchView$SearchAutoComplete this$0;

    public SearchView$SearchAutoComplete$1(androidx.appcompat.widget.SearchView$SearchAutoComplete searchAutoComplete) {
        this.this$0 = searchAutoComplete;
    }

    public void run() {
        androidx.appcompat.widget.SearchView$SearchAutoComplete searchAutoComplete = this.this$0;
        searchAutoComplete.showSoftInputIfNecessary();
    }
}
