package androidx.core.view;

/** ViewCompat.java */
class ViewCompat$Api26Impl {
    private ViewCompat$Api26Impl() {}

    public static void addKeyboardNavigationClusters(android.view.View view, java.util.Collection collection, int value) {
        view.addKeyboardNavigationClusters(collection, value);
    }

    public static android.view.autofill.AutofillId getAutofillId(android.view.View view) {
        return view.getAutofillId();
    }

    public static int getImportantForAutofill(android.view.View view) {
        return view.getImportantForAutofill();
    }

    public static int getNextClusterForwardId(android.view.View view) {
        return view.getNextClusterForwardId();
    }

    public static boolean hasExplicitFocusable(android.view.View view) {
        return view.hasExplicitFocusable();
    }

    public static boolean isFocusedByDefault(android.view.View view) {
        return view.isFocusedByDefault();
    }

    public static boolean isImportantForAutofill(android.view.View view) {
        return view.isImportantForAutofill();
    }

    public static boolean isKeyboardNavigationCluster(android.view.View view) {
        return view.isKeyboardNavigationCluster();
    }

    public static android.view.View keyboardNavigationClusterSearch(android.view.View view, android.view.View view2, int value) {
        return view.keyboardNavigationClusterSearch(view2, value);
    }

    public static boolean restoreDefaultFocus(android.view.View view) {
        return view.restoreDefaultFocus();
    }

    public static void setAutofillHints(android.view.View view, String[] array) {
        view.setAutofillHints(array);
    }

    public static void setFocusedByDefault(android.view.View view, boolean flag) {
        view.setFocusedByDefault(flag);
    }

    public static void setImportantForAutofill(android.view.View view, int value) {
        view.setImportantForAutofill(value);
    }

    public static void setKeyboardNavigationCluster(android.view.View view, boolean flag) {
        view.setKeyboardNavigationCluster(flag);
    }

    public static void setNextClusterForwardId(android.view.View view, int value) {
        view.setNextClusterForwardId(value);
    }

    public static void setTooltipText(android.view.View view, CharSequence charSequence) {
        view.setTooltipText(charSequence);
    }
}
