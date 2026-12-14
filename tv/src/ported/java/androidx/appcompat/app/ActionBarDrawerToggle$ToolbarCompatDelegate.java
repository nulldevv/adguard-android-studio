package androidx.appcompat.app;

/** ActionBarDrawerToggle.java */
class ActionBarDrawerToggle$ToolbarCompatDelegate implements androidx.appcompat.app.ActionBarDrawerToggle$Delegate {
    final CharSequence mDefaultContentDescription;
    final android.graphics.drawable.Drawable mDefaultUpIndicator;
    final androidx.appcompat.widget.Toolbar mToolbar;

    public ActionBarDrawerToggle$ToolbarCompatDelegate(androidx.appcompat.widget.Toolbar toolbar) {
        this.mToolbar = toolbar;
        android.graphics.drawable.Drawable drawable = toolbar.getNavigationIcon();
        this.mDefaultUpIndicator = drawable;
        CharSequence charSequence = toolbar.getNavigationContentDescription();
        this.mDefaultContentDescription = charSequence;
    }

    public android.content.Context getActionBarThemedContext() {
        androidx.appcompat.widget.Toolbar toolbar = this.mToolbar;
        return ((android.view.View) toolbar).getContext();
    }

    public android.graphics.drawable.Drawable getThemeUpIndicator() {
        return this.mDefaultUpIndicator;
    }

    public boolean isNavigationVisible() {
        return true;
    }

    public void setActionBarDescription(int value) {
        if (value != 0) {
            androidx.appcompat.widget.Toolbar toolbar = this.mToolbar;
            toolbar.setNavigationContentDescription(value);
            return;
        }
        androidx.appcompat.widget.Toolbar toolbar2 = this.mToolbar;
        CharSequence charSequence = this.mDefaultContentDescription;
        toolbar2.setNavigationContentDescription(charSequence);
    }

    public void setActionBarUpIndicator(android.graphics.drawable.Drawable drawable, int value) {
        androidx.appcompat.widget.Toolbar toolbar = this.mToolbar;
        toolbar.setNavigationIcon(drawable);
        this.setActionBarDescription(value);
    }
}
