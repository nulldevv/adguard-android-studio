package androidx.appcompat.widget;

/** SearchView.java */
class SearchView$Api29Impl {
    private SearchView$Api29Impl() {}

    public static void refreshAutoCompleteResults(android.widget.AutoCompleteTextView autoCompleteTextView) {
        autoCompleteTextView.refreshAutoCompleteResults();
    }

    public static void setInputMethodMode(androidx.appcompat.widget.SearchView$SearchAutoComplete searchAutoComplete, int value) {
        ((android.widget.AutoCompleteTextView) searchAutoComplete).setInputMethodMode(value);
    }
}
