package androidx.appcompat.app;

/** ActionBarDrawerToggle.java */
class ActionBarDrawerToggle$FrameworkActionBarDelegate implements androidx.appcompat.app.ActionBarDrawerToggle$Delegate {
    private final android.app.Activity mActivity;

    public ActionBarDrawerToggle$FrameworkActionBarDelegate(android.app.Activity activity) {
        this.mActivity = activity;
    }

    public android.content.Context getActionBarThemedContext() {
        android.app.Activity activity = this.mActivity;
        android.app.ActionBar actionBar = activity.getActionBar();
        if (actionBar == null) {
            android.app.Activity activity2 = this.mActivity;
            return activity2;
        }
        return actionBar.getThemedContext();
    }

    public android.graphics.drawable.Drawable getThemeUpIndicator() {
        android.content.Context context = this.getActionBarThemedContext();
        int[] array = new int[] {0x101030b};
        android.content.res.TypedArray typedArray = context.obtainStyledAttributes((android.util.AttributeSet) null, array, 0x10102ce, 0);
        android.graphics.drawable.Drawable drawable = typedArray.getDrawable(0);
        typedArray.recycle();
        return drawable;
    }

    public boolean isNavigationVisible() {
        android.app.Activity activity = this.mActivity;
        android.app.ActionBar actionBar = activity.getActionBar();
        if (actionBar == null) {
            return false;
        }
        int value = actionBar.getDisplayOptions();
        int value2 = (value & 4);
        if (value2 == 0) {
            return false;
        }
        return true;
    }

    public void setActionBarDescription(int value) {
        android.app.Activity activity = this.mActivity;
        android.app.ActionBar actionBar = activity.getActionBar();
        if (actionBar == null) {
            return;
        }
        actionBar.setHomeActionContentDescription(value);
    }

    public void setActionBarUpIndicator(android.graphics.drawable.Drawable drawable, int value) {
        android.app.Activity activity = this.mActivity;
        android.app.ActionBar actionBar = activity.getActionBar();
        if (actionBar == null) {
            return;
        }
        actionBar.setHomeAsUpIndicator(drawable);
        actionBar.setHomeActionContentDescription(value);
    }
}
