package androidx.appcompat.widget;

/** AppCompatSpinner.java */
final class AppCompatSpinner$Api23Impl {
    private AppCompatSpinner$Api23Impl() {}

    public static void setDropDownViewTheme(android.widget.ThemedSpinnerAdapter themedSpinnerAdapter, android.content.res.Resources.Theme theme) {
        android.content.res.Resources.Theme theme2 = themedSpinnerAdapter.getDropDownViewTheme();
        boolean flag = androidx.core.util.ObjectsCompat.equals((Object) theme2, (Object) theme);
        if (flag) {
            return;
        }
        themedSpinnerAdapter.setDropDownViewTheme(theme);
    }
}
