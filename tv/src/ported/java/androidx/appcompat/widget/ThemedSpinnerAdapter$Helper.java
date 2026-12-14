package androidx.appcompat.widget;

/** ThemedSpinnerAdapter.java */
public final class ThemedSpinnerAdapter$Helper {
    private final android.content.Context mContext;
    private android.view.LayoutInflater mDropDownInflater;
    private final android.view.LayoutInflater mInflater;

    public ThemedSpinnerAdapter$Helper(android.content.Context context) {
        this.mContext = context;
        android.view.LayoutInflater layoutInflater = android.view.LayoutInflater.from(context);
        this.mInflater = layoutInflater;
    }

    public android.view.LayoutInflater getDropDownViewInflater() {
        android.view.LayoutInflater layoutInflater = this.mDropDownInflater;
        if (layoutInflater == null) {
            return this.mInflater;
        }
        return layoutInflater;
    }

    public android.content.res.Resources.Theme getDropDownViewTheme() {
        android.view.LayoutInflater layoutInflater = this.mDropDownInflater;
        if (layoutInflater != null) {
            android.content.Context context = layoutInflater.getContext();
            return context.getTheme();
        }
        return null;
    }

    public void setDropDownViewTheme(android.content.res.Resources.Theme theme) {
        if (theme != null) {
            android.content.Context context = this.mContext;
            android.content.res.Resources.Theme theme2 = context.getTheme();
            boolean flag = theme.equals((Object) theme2);
            if (!flag) {
                android.content.Context context2 = this.mContext;
                androidx.appcompat.view.ContextThemeWrapper contextThemeWrapper = new androidx.appcompat.view.ContextThemeWrapper(context2, theme);
                android.view.LayoutInflater layoutInflater = android.view.LayoutInflater.from((android.content.Context) contextThemeWrapper);
                this.mDropDownInflater = layoutInflater;
                return;
            }
            android.view.LayoutInflater layoutInflater2 = this.mInflater;
            this.mDropDownInflater = layoutInflater2;
            return;
        }
        this.mDropDownInflater = null;
    }
}
