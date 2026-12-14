package androidx.appcompat.widget;

/** SearchView.java */
class SearchView$5 implements android.view.View.OnClickListener {
    final androidx.appcompat.widget.SearchView this$0;

    public SearchView$5(androidx.appcompat.widget.SearchView searchView) {
        this.this$0 = searchView;
    }

    public void onClick(android.view.View view) {
        androidx.appcompat.widget.SearchView searchView = this.this$0;
        android.widget.ImageView imageView = searchView.mSearchButton;
        if (view != imageView) {
            android.widget.ImageView imageView2 = searchView.mCloseButton;
            if (view != imageView2) {
                android.widget.ImageView imageView3 = searchView.mGoButton;
                if (view != imageView3) {
                    android.widget.ImageView imageView4 = searchView.mVoiceButton;
                    if (view != imageView4) {
                        androidx.appcompat.widget.SearchView$SearchAutoComplete searchAutoComplete = searchView.mSearchSrcTextView;
                        if (view != searchAutoComplete) {
                            return;
                        }
                        searchView.forceSuggestionQuery();
                        return;
                    }
                    searchView.onVoiceClicked();
                    return;
                }
                searchView.onSubmitQuery();
                return;
            }
            searchView.onCloseClicked();
            return;
        }
        searchView.onSearchClicked();
    }
}
