package androidx.appcompat.widget;

/** ThemedSpinnerAdapter.java */
public interface ThemedSpinnerAdapter extends android.widget.SpinnerAdapter {
    android.content.res.Resources.Theme getDropDownViewTheme();

    void setDropDownViewTheme(android.content.res.Resources.Theme theme);
}
