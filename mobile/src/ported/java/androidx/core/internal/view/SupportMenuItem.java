package androidx.core.internal.view;

/** SupportMenuItem.java */
public interface SupportMenuItem extends android.view.MenuItem {
    public static final int SHOW_AS_ACTION_ALWAYS = 2;
    public static final int SHOW_AS_ACTION_COLLAPSE_ACTION_VIEW = 8;
    public static final int SHOW_AS_ACTION_IF_ROOM = 1;
    public static final int SHOW_AS_ACTION_NEVER = 0;
    public static final int SHOW_AS_ACTION_WITH_TEXT = 4;

    boolean collapseActionView();

    boolean expandActionView();

    android.view.View getActionView();

    int getAlphabeticModifiers();

    CharSequence getContentDescription();

    android.content.res.ColorStateList getIconTintList();

    android.graphics.PorterDuff.Mode getIconTintMode();

    int getNumericModifiers();

    androidx.core.view.ActionProvider getSupportActionProvider();

    CharSequence getTooltipText();

    boolean isActionViewExpanded();

    boolean requiresActionButton();

    boolean requiresOverflow();

    android.view.MenuItem setActionView(int value);

    android.view.MenuItem setActionView(android.view.View view);

    android.view.MenuItem setAlphabeticShortcut(char value, int value2);

    default android.view.MenuItem setContentDescription(CharSequence charSequence) {
        androidx.core.internal.view.SupportMenuItem supportMenuItem = this.setContentDescriptionTyped(charSequence);
        return supportMenuItem;
    }

    androidx.core.internal.view.SupportMenuItem setContentDescriptionTyped(CharSequence charSequence);

    android.view.MenuItem setIconTintList(android.content.res.ColorStateList colorStateList);

    android.view.MenuItem setIconTintMode(android.graphics.PorterDuff.Mode mode);

    android.view.MenuItem setNumericShortcut(char value, int value2);

    android.view.MenuItem setShortcut(char value, char value2, int value3, int value4);

    void setShowAsAction(int value);

    android.view.MenuItem setShowAsActionFlags(int value);

    androidx.core.internal.view.SupportMenuItem setSupportActionProvider(androidx.core.view.ActionProvider actionProvider);

    default android.view.MenuItem setTooltipText(CharSequence charSequence) {
        androidx.core.internal.view.SupportMenuItem supportMenuItem = this.setTooltipTextTyped(charSequence);
        return supportMenuItem;
    }

    androidx.core.internal.view.SupportMenuItem setTooltipTextTyped(CharSequence charSequence);
}
