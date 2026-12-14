package androidx.appcompat.widget;

/** SearchView.java */
class SearchView$2 implements Runnable {
    final androidx.appcompat.widget.SearchView this$0;

    public SearchView$2(androidx.appcompat.widget.SearchView searchView) {
        this.this$0 = searchView;
    }

    public void run() {
        androidx.appcompat.widget.SearchView searchView = this.this$0;
        androidx.cursoradapter.widget.CursorAdapter cursorAdapter = searchView.mSuggestionsAdapter;
        boolean flag = cursorAdapter instanceof androidx.appcompat.widget.SuggestionsAdapter;
        if (!flag) {
            return;
        }
        cursorAdapter.changeCursor((android.database.Cursor) null);
    }
}
