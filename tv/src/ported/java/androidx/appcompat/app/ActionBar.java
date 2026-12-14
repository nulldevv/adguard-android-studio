package androidx.appcompat.app;

/** ActionBar.java */
public abstract class ActionBar {
    public static final int DISPLAY_HOME_AS_UP = 4;
    public static final int DISPLAY_SHOW_CUSTOM = 16;
    public static final int DISPLAY_SHOW_HOME = 2;
    public static final int DISPLAY_SHOW_TITLE = 8;
    public static final int DISPLAY_USE_LOGO = 1;
    public static final int NAVIGATION_MODE_LIST = 1;
    public static final int NAVIGATION_MODE_STANDARD = 0;
    public static final int NAVIGATION_MODE_TABS = 2;

    public ActionBar() {}

    public abstract void addOnMenuVisibilityListener(androidx.appcompat.app.ActionBar$OnMenuVisibilityListener onMenuVisibilityListener);

    public abstract void addTab(androidx.appcompat.app.ActionBar$Tab tab);

    public abstract void addTab(androidx.appcompat.app.ActionBar$Tab tab, int value);

    public abstract void addTab(androidx.appcompat.app.ActionBar$Tab tab, int value, boolean flag);

    public abstract void addTab(androidx.appcompat.app.ActionBar$Tab tab, boolean flag);

    public boolean closeOptionsMenu() {
        return false;
    }

    public boolean collapseActionView() {
        return false;
    }

    public void dispatchMenuVisibilityChanged(boolean flag) {

    }

    public abstract android.view.View getCustomView();

    public abstract int getDisplayOptions();

    public float getElevation() {
        return 0.0f;
    }

    public abstract int getHeight();

    public int getHideOffset() {
        return 0;
    }

    public abstract int getNavigationItemCount();

    public abstract int getNavigationMode();

    public abstract int getSelectedNavigationIndex();

    public abstract androidx.appcompat.app.ActionBar$Tab getSelectedTab();

    public abstract CharSequence getSubtitle();

    public abstract androidx.appcompat.app.ActionBar$Tab getTabAt(int value);

    public abstract int getTabCount();

    public android.content.Context getThemedContext() {
        return null;
    }

    public abstract CharSequence getTitle();

    public abstract void hide();

    public boolean invalidateOptionsMenu() {
        return false;
    }

    public boolean isHideOnContentScrollEnabled() {
        return false;
    }

    public abstract boolean isShowing();

    public boolean isTitleTruncated() {
        return false;
    }

    public abstract androidx.appcompat.app.ActionBar$Tab newTab();

    public void onConfigurationChanged(android.content.res.Configuration configuration) {

    }

    public void onDestroy() {

    }

    public boolean onKeyShortcut(int value, android.view.KeyEvent keyEvent) {
        return false;
    }

    public boolean onMenuKeyEvent(android.view.KeyEvent keyEvent) {
        return false;
    }

    public boolean openOptionsMenu() {
        return false;
    }

    public abstract void removeAllTabs();

    public abstract void removeOnMenuVisibilityListener(androidx.appcompat.app.ActionBar$OnMenuVisibilityListener onMenuVisibilityListener);

    public abstract void removeTab(androidx.appcompat.app.ActionBar$Tab tab);

    public abstract void removeTabAt(int value);

    public boolean requestFocus() {
        return false;
    }

    public abstract void selectTab(androidx.appcompat.app.ActionBar$Tab tab);

    public abstract void setBackgroundDrawable(android.graphics.drawable.Drawable drawable);

    public abstract void setCustomView(int value);

    public abstract void setCustomView(android.view.View view);

    public abstract void setCustomView(android.view.View view, androidx.appcompat.app.ActionBar$LayoutParams layoutParams);

    public void setDefaultDisplayHomeAsUpEnabled(boolean flag) {

    }

    public abstract void setDisplayHomeAsUpEnabled(boolean flag);

    public abstract void setDisplayOptions(int value);

    public abstract void setDisplayOptions(int value, int value2);

    public abstract void setDisplayShowCustomEnabled(boolean flag);

    public abstract void setDisplayShowHomeEnabled(boolean flag);

    public abstract void setDisplayShowTitleEnabled(boolean flag);

    public abstract void setDisplayUseLogoEnabled(boolean flag);

    public void setElevation(float value) {
        int value2 = (value == 0.0f ? 0 : value > 0.0f ? 1 : -1);
        if (value2 != 0) {
            UnsupportedOperationException unsupportedOperationException = new UnsupportedOperationException("Setting a non-zero elevation is not supported in this action bar configuration.");
            throw unsupportedOperationException;
        }
    }

    public void setHideOffset(int value) {
        if (value != 0) {
            UnsupportedOperationException unsupportedOperationException = new UnsupportedOperationException("Setting an explicit action bar hide offset is not supported in this action bar configuration.");
            throw unsupportedOperationException;
        }
    }

    public void setHideOnContentScrollEnabled(boolean flag) {
        if (flag) {
            UnsupportedOperationException unsupportedOperationException = new UnsupportedOperationException("Hide on content scroll is not supported in this action bar configuration.");
            throw unsupportedOperationException;
        }
    }

    public void setHomeActionContentDescription(int value) {

    }

    public void setHomeActionContentDescription(CharSequence charSequence) {

    }

    public void setHomeAsUpIndicator(int value) {

    }

    public void setHomeAsUpIndicator(android.graphics.drawable.Drawable drawable) {

    }

    public void setHomeButtonEnabled(boolean flag) {

    }

    public abstract void setIcon(int value);

    public abstract void setIcon(android.graphics.drawable.Drawable drawable);

    public abstract void setListNavigationCallbacks(android.widget.SpinnerAdapter spinnerAdapter, androidx.appcompat.app.ActionBar$OnNavigationListener onNavigationListener);

    public abstract void setLogo(int value);

    public abstract void setLogo(android.graphics.drawable.Drawable drawable);

    public abstract void setNavigationMode(int value);

    public abstract void setSelectedNavigationItem(int value);

    public void setShowHideAnimationEnabled(boolean flag) {

    }

    public void setSplitBackgroundDrawable(android.graphics.drawable.Drawable drawable) {

    }

    public void setStackedBackgroundDrawable(android.graphics.drawable.Drawable drawable) {

    }

    public abstract void setSubtitle(int value);

    public abstract void setSubtitle(CharSequence charSequence);

    public abstract void setTitle(int value);

    public abstract void setTitle(CharSequence charSequence);

    public void setWindowTitle(CharSequence charSequence) {

    }

    public abstract void show();

    public androidx.appcompat.view.ActionMode startActionMode(androidx.appcompat.view.ActionMode$Callback callback) {
        return null;
    }
}
