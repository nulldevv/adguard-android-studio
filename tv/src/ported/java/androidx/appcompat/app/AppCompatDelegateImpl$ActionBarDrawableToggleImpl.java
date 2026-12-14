package androidx.appcompat.app;

/** AppCompatDelegateImpl.java */
class AppCompatDelegateImpl$ActionBarDrawableToggleImpl implements androidx.appcompat.app.ActionBarDrawerToggle$Delegate {
    final androidx.appcompat.app.AppCompatDelegateImpl this$0;

    public AppCompatDelegateImpl$ActionBarDrawableToggleImpl(androidx.appcompat.app.AppCompatDelegateImpl appCompatDelegateImpl) {
        this.this$0 = appCompatDelegateImpl;
    }

    public android.content.Context getActionBarThemedContext() {
        androidx.appcompat.app.AppCompatDelegateImpl appCompatDelegateImpl = this.this$0;
        return appCompatDelegateImpl.getActionBarThemedContext();
    }

    public android.graphics.drawable.Drawable getThemeUpIndicator() {
        android.content.Context context = this.getActionBarThemedContext();
        int value = androidx.appcompat.R.attr.homeAsUpIndicator;
        int[] array = new int[] {value};
        androidx.appcompat.widget.TintTypedArray tintTypedArray = androidx.appcompat.widget.TintTypedArray.obtainStyledAttributes(context, (android.util.AttributeSet) null, array);
        android.graphics.drawable.Drawable drawable = tintTypedArray.getDrawable(0);
        tintTypedArray.recycle();
        return drawable;
    }

    public boolean isNavigationVisible() {
        androidx.appcompat.app.AppCompatDelegateImpl appCompatDelegateImpl = this.this$0;
        androidx.appcompat.app.ActionBar actionBar = appCompatDelegateImpl.getSupportActionBar();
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
        androidx.appcompat.app.AppCompatDelegateImpl appCompatDelegateImpl = this.this$0;
        androidx.appcompat.app.ActionBar actionBar = appCompatDelegateImpl.getSupportActionBar();
        if (actionBar == null) {
            return;
        }
        actionBar.setHomeActionContentDescription(value);
    }

    public void setActionBarUpIndicator(android.graphics.drawable.Drawable drawable, int value) {
        androidx.appcompat.app.AppCompatDelegateImpl appCompatDelegateImpl = this.this$0;
        androidx.appcompat.app.ActionBar actionBar = appCompatDelegateImpl.getSupportActionBar();
        if (actionBar == null) {
            return;
        }
        actionBar.setHomeAsUpIndicator(drawable);
        actionBar.setHomeActionContentDescription(value);
    }
}
