package androidx.core.view.inputmethod;

/** EditorInfoCompat.java */
class EditorInfoCompat$Api30Impl {
    private EditorInfoCompat$Api30Impl() {}

    public static CharSequence getInitialSelectedText(android.view.inputmethod.EditorInfo editorInfo, int value) {
        return editorInfo.getInitialSelectedText(value);
    }

    public static CharSequence getInitialTextAfterCursor(android.view.inputmethod.EditorInfo editorInfo, int value, int value2) {
        return editorInfo.getInitialTextAfterCursor(value, value2);
    }

    public static CharSequence getInitialTextBeforeCursor(android.view.inputmethod.EditorInfo editorInfo, int value, int value2) {
        return editorInfo.getInitialTextBeforeCursor(value, value2);
    }

    public static void setInitialSurroundingSubText(android.view.inputmethod.EditorInfo editorInfo, CharSequence charSequence, int value) {
        editorInfo.setInitialSurroundingSubText(charSequence, value);
    }
}
