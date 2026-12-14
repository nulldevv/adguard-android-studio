package androidx.appcompat.widget;

/** SearchView.java */
class SearchView$6 implements android.view.View.OnKeyListener {
    final androidx.appcompat.widget.SearchView this$0;

    public SearchView$6(androidx.appcompat.widget.SearchView searchView) {
        this.this$0 = searchView;
    }

    public boolean onKey(android.view.View view, int value, android.view.KeyEvent keyEvent) {
        androidx.appcompat.widget.SearchView searchView = this.this$0;
        android.app.SearchableInfo searchableInfo = searchView.mSearchable;
        if (searchableInfo != null) {
            androidx.appcompat.widget.SearchView$SearchAutoComplete searchAutoComplete = searchView.mSearchSrcTextView;
            boolean flag = ((android.widget.AutoCompleteTextView) searchAutoComplete).isPopupShowing();
            if (!flag) {
                androidx.appcompat.widget.SearchView searchView2 = this.this$0;
                androidx.appcompat.widget.SearchView$SearchAutoComplete searchAutoComplete2 = searchView2.mSearchSrcTextView;
                boolean flag2 = searchAutoComplete2.isEmpty();
                if (flag2) {
                    return false;
                }
                boolean flag3 = keyEvent.hasNoModifiers();
                if (!flag3) {
                    return false;
                }
                int value2 = keyEvent.getAction();
                if (value2 != 1) {
                    return false;
                }
                if (value != 66) {
                    return false;
                }
                view.cancelLongPress();
                androidx.appcompat.widget.SearchView searchView3 = this.this$0;
                androidx.appcompat.widget.SearchView$SearchAutoComplete searchAutoComplete3 = searchView3.mSearchSrcTextView;
                android.text.Editable editable = ((android.widget.EditText) searchAutoComplete3).getText();
                String text = editable.toString();
                searchView3.launchQuerySearch(0, (String) null, text);
                return true;
            }
            androidx.appcompat.widget.SearchView searchView4 = this.this$0;
            androidx.appcompat.widget.SearchView$SearchAutoComplete searchAutoComplete4 = searchView4.mSearchSrcTextView;
            int value3 = ((android.widget.AutoCompleteTextView) searchAutoComplete4).getListSelection();
            if (value3 == -1) {
                androidx.appcompat.widget.SearchView searchView5 = this.this$0;
                androidx.appcompat.widget.SearchView$SearchAutoComplete searchAutoComplete5 = searchView5.mSearchSrcTextView;
                boolean flag4 = searchAutoComplete5.isEmpty();
                if (flag4) {
                    return false;
                }
                boolean flag5 = keyEvent.hasNoModifiers();
                if (!flag5) {
                    return false;
                }
                int value4 = keyEvent.getAction();
                if (value4 != 1) {
                    return false;
                }
                if (value != 66) {
                    return false;
                }
                view.cancelLongPress();
                androidx.appcompat.widget.SearchView searchView6 = this.this$0;
                androidx.appcompat.widget.SearchView$SearchAutoComplete searchAutoComplete6 = searchView6.mSearchSrcTextView;
                android.text.Editable editable2 = ((android.widget.EditText) searchAutoComplete6).getText();
                String text2 = editable2.toString();
                searchView6.launchQuerySearch(0, (String) null, text2);
                return true;
            }
            androidx.appcompat.widget.SearchView searchView7 = this.this$0;
            return searchView7.onSuggestionsKey(view, value, keyEvent);
        }
        return false;
    }
}
