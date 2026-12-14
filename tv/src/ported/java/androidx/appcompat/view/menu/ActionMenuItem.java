package androidx.appcompat.view.menu;

/** ActionMenuItem.java */
public class ActionMenuItem implements androidx.core.internal.view.SupportMenuItem {
    private static final int CHECKABLE = 1;
    private static final int CHECKED = 2;
    private static final int ENABLED = 16;
    private static final int EXCLUSIVE = 4;
    private static final int HIDDEN = 8;
    private android.view.MenuItem.OnMenuItemClickListener mClickListener;
    private CharSequence mContentDescription;
    private android.content.Context mContext;
    private int mFlags;
    private final int mGroup;
    private boolean mHasIconTint;
    private boolean mHasIconTintMode;
    private android.graphics.drawable.Drawable mIconDrawable;
    private android.content.res.ColorStateList mIconTintList;
    private android.graphics.PorterDuff.Mode mIconTintMode;
    private final int mId;
    private android.content.Intent mIntent;
    private final int mOrdering;
    private char mShortcutAlphabeticChar;
    private int mShortcutAlphabeticModifiers;
    private char mShortcutNumericChar;
    private int mShortcutNumericModifiers;
    private CharSequence mTitle;
    private CharSequence mTitleCondensed;
    private CharSequence mTooltipText;

    public ActionMenuItem(android.content.Context context, int value, int value2, int value3, int value4, CharSequence charSequence) {
        this.mShortcutNumericModifiers = 4096;
        this.mShortcutAlphabeticModifiers = 4096;
        this.mIconTintList = null;
        this.mIconTintMode = null;
        this.mHasIconTint = false;
        this.mHasIconTintMode = false;
        this.mFlags = 16;
        this.mContext = context;
        this.mId = value2;
        this.mGroup = value;
        this.mOrdering = value4;
        this.mTitle = charSequence;
    }

    private void applyIconTint() {
        android.graphics.drawable.Drawable drawable = this.mIconDrawable;
        if (drawable == null) {
            return;
        }
        boolean flag = this.mHasIconTint;
        if (flag) {
            android.graphics.drawable.Drawable drawable2 = androidx.core.graphics.drawable.DrawableCompat.wrap(drawable);
            this.mIconDrawable = drawable2;
            android.graphics.drawable.Drawable drawable3 = drawable2.mutate();
            this.mIconDrawable = drawable3;
            boolean flag2 = this.mHasIconTint;
            if (!flag2) {
                boolean flag3 = this.mHasIconTintMode;
                if (!flag3) {
                    return;
                }
                android.graphics.drawable.Drawable drawable4 = this.mIconDrawable;
                android.graphics.PorterDuff.Mode mode = this.mIconTintMode;
                androidx.core.graphics.drawable.DrawableCompat.setTintMode(drawable4, mode);
                return;
            }
            android.content.res.ColorStateList colorStateList = this.mIconTintList;
            androidx.core.graphics.drawable.DrawableCompat.setTintList(drawable3, colorStateList);
            boolean flag4 = this.mHasIconTintMode;
            if (!flag4) {
                return;
            }
            android.graphics.drawable.Drawable drawable5 = this.mIconDrawable;
            android.graphics.PorterDuff.Mode mode2 = this.mIconTintMode;
            androidx.core.graphics.drawable.DrawableCompat.setTintMode(drawable5, mode2);
            return;
        }
        boolean flag5 = this.mHasIconTintMode;
        if (!flag5) {
            return;
        }
        android.graphics.drawable.Drawable drawable6 = androidx.core.graphics.drawable.DrawableCompat.wrap(drawable);
        this.mIconDrawable = drawable6;
        android.graphics.drawable.Drawable drawable7 = drawable6.mutate();
        this.mIconDrawable = drawable7;
        boolean flag6 = this.mHasIconTint;
        if (!flag6) {
            boolean flag7 = this.mHasIconTintMode;
            if (!flag7) {
                return;
            }
            android.graphics.drawable.Drawable drawable8 = this.mIconDrawable;
            android.graphics.PorterDuff.Mode mode3 = this.mIconTintMode;
            androidx.core.graphics.drawable.DrawableCompat.setTintMode(drawable8, mode3);
            return;
        }
        android.content.res.ColorStateList colorStateList2 = this.mIconTintList;
        androidx.core.graphics.drawable.DrawableCompat.setTintList(drawable7, colorStateList2);
        boolean flag8 = this.mHasIconTintMode;
        if (!flag8) {
            return;
        }
        android.graphics.drawable.Drawable drawable9 = this.mIconDrawable;
        android.graphics.PorterDuff.Mode mode4 = this.mIconTintMode;
        androidx.core.graphics.drawable.DrawableCompat.setTintMode(drawable9, mode4);
    }

    public boolean collapseActionView() {
        return false;
    }

    public boolean expandActionView() {
        return false;
    }

    public android.view.ActionProvider getActionProvider() {
        UnsupportedOperationException unsupportedOperationException = new UnsupportedOperationException();
        throw unsupportedOperationException;
    }

    public android.view.View getActionView() {
        return null;
    }

    public int getAlphabeticModifiers() {
        return this.mShortcutAlphabeticModifiers;
    }

    public char getAlphabeticShortcut() {
        return this.mShortcutAlphabeticChar;
    }

    public CharSequence getContentDescription() {
        return this.mContentDescription;
    }

    public int getGroupId() {
        return this.mGroup;
    }

    public android.graphics.drawable.Drawable getIcon() {
        return this.mIconDrawable;
    }

    public android.content.res.ColorStateList getIconTintList() {
        return this.mIconTintList;
    }

    public android.graphics.PorterDuff.Mode getIconTintMode() {
        return this.mIconTintMode;
    }

    public android.content.Intent getIntent() {
        return this.mIntent;
    }

    public int getItemId() {
        return this.mId;
    }

    public android.view.ContextMenu.ContextMenuInfo getMenuInfo() {
        return null;
    }

    public int getNumericModifiers() {
        return this.mShortcutNumericModifiers;
    }

    public char getNumericShortcut() {
        return this.mShortcutNumericChar;
    }

    public int getOrder() {
        return this.mOrdering;
    }

    public android.view.SubMenu getSubMenu() {
        return null;
    }

    public androidx.core.view.ActionProvider getSupportActionProvider() {
        return null;
    }

    public CharSequence getTitle() {
        return this.mTitle;
    }

    public CharSequence getTitleCondensed() {
        CharSequence charSequence = this.mTitleCondensed;
        if (charSequence == null) {
            return this.mTitle;
        }
        return charSequence;
    }

    public CharSequence getTooltipText() {
        return this.mTooltipText;
    }

    public boolean hasSubMenu() {
        return false;
    }

    public boolean invoke() {
        android.view.MenuItem.OnMenuItemClickListener onMenuItemClickListener = this.mClickListener;
        if (onMenuItemClickListener == null) {
            android.content.Intent intent = this.mIntent;
            if (intent == null) {
                return false;
            }
            android.content.Context context = this.mContext;
            context.startActivity(intent);
            return true;
        }
        boolean flag = onMenuItemClickListener.onMenuItemClick((android.view.MenuItem) this);
        if (!flag) {
            android.content.Intent intent2 = this.mIntent;
            if (intent2 == null) {
                return false;
            }
            android.content.Context context2 = this.mContext;
            context2.startActivity(intent2);
            return true;
        }
        return true;
    }

    public boolean isActionViewExpanded() {
        return false;
    }

    public boolean isCheckable() {
        int value = this.mFlags;
        int value2 = (value & 1);
        if (value2 == 0) {
            return false;
        }
        return true;
    }

    public boolean isChecked() {
        int value = this.mFlags;
        int value2 = (value & 2);
        if (value2 == 0) {
            return false;
        }
        return true;
    }

    public boolean isEnabled() {
        int value = this.mFlags;
        int value2 = (value & 16);
        if (value2 == 0) {
            return false;
        }
        return true;
    }

    public boolean isVisible() {
        int value = this.mFlags;
        int value2 = (value & 8);
        if (value2 != 0) {
            return false;
        }
        return true;
    }

    public boolean requiresActionButton() {
        return true;
    }

    public boolean requiresOverflow() {
        return false;
    }

    public android.view.MenuItem setActionProvider(android.view.ActionProvider actionProvider) {
        UnsupportedOperationException unsupportedOperationException = new UnsupportedOperationException();
        throw unsupportedOperationException;
    }

    public android.view.MenuItem setActionView(int value) {
        androidx.core.internal.view.SupportMenuItem supportMenuItem = this.setActionViewTyped(value);
        return supportMenuItem;
    }

    public android.view.MenuItem setActionView(android.view.View view) {
        androidx.core.internal.view.SupportMenuItem supportMenuItem = this.setActionViewTyped(view);
        return supportMenuItem;
    }

    public androidx.core.internal.view.SupportMenuItem setActionViewTyped(int value) {
        UnsupportedOperationException unsupportedOperationException = new UnsupportedOperationException();
        throw unsupportedOperationException;
    }

    public androidx.core.internal.view.SupportMenuItem setActionViewTyped(android.view.View view) {
        UnsupportedOperationException unsupportedOperationException = new UnsupportedOperationException();
        throw unsupportedOperationException;
    }

    public android.view.MenuItem setAlphabeticShortcut(char value) {
        char value2 = Character.toLowerCase(value);
        this.mShortcutAlphabeticChar = value2;
        return this;
    }

    public android.view.MenuItem setAlphabeticShortcut(char value, int value2) {
        char value3 = Character.toLowerCase(value);
        this.mShortcutAlphabeticChar = value3;
        int value4 = android.view.KeyEvent.normalizeMetaState(value2);
        this.mShortcutAlphabeticModifiers = value4;
        return this;
    }

    public android.view.MenuItem setCheckable(boolean flag) {
        int value = this.mFlags;
        int value2 = (value & -2);
        boolean flag2 = (flag | (value2 != 0));
        this.mFlags = (flag2 ? 1 : 0);
        return this;
    }

    public android.view.MenuItem setChecked(boolean flag) {
        int value = this.mFlags;
        int value2 = (value & -3);
        if (!flag) {
            int value3 = (0 | value2);
            this.mFlags = value3;
            return this;
        }
        int value4 = (2 | value2);
        this.mFlags = value4;
        return this;
    }

    public android.view.MenuItem setContentDescription(CharSequence charSequence) {
        androidx.core.internal.view.SupportMenuItem supportMenuItem = this.setContentDescriptionTyped(charSequence);
        return supportMenuItem;
    }

    public androidx.core.internal.view.SupportMenuItem setContentDescriptionTyped(CharSequence charSequence) {
        this.mContentDescription = charSequence;
        return this;
    }

    public android.view.MenuItem setEnabled(boolean flag) {
        int value = this.mFlags;
        int value2 = (value & -17);
        if (!flag) {
            int value3 = (0 | value2);
            this.mFlags = value3;
            return this;
        }
        int value4 = (16 | value2);
        this.mFlags = value4;
        return this;
    }

    public androidx.appcompat.view.menu.ActionMenuItem setExclusiveCheckable(boolean flag) {
        int value = this.mFlags;
        int value2 = (value & -5);
        if (!flag) {
            int value3 = (0 | value2);
            this.mFlags = value3;
            return this;
        }
        int value4 = (4 | value2);
        this.mFlags = value4;
        return this;
    }

    public android.view.MenuItem setIcon(int value) {
        android.content.Context context = this.mContext;
        android.graphics.drawable.Drawable drawable = androidx.core.content.ContextCompat.getDrawable(context, value);
        this.mIconDrawable = drawable;
        this.applyIconTint();
        return this;
    }

    public android.view.MenuItem setIcon(android.graphics.drawable.Drawable drawable) {
        this.mIconDrawable = drawable;
        this.applyIconTint();
        return this;
    }

    public android.view.MenuItem setIconTintList(android.content.res.ColorStateList colorStateList) {
        this.mIconTintList = colorStateList;
        this.mHasIconTint = true;
        this.applyIconTint();
        return this;
    }

    public android.view.MenuItem setIconTintMode(android.graphics.PorterDuff.Mode mode) {
        this.mIconTintMode = mode;
        this.mHasIconTintMode = true;
        this.applyIconTint();
        return this;
    }

    public android.view.MenuItem setIntent(android.content.Intent intent) {
        this.mIntent = intent;
        return this;
    }

    public android.view.MenuItem setNumericShortcut(char value) {
        this.mShortcutNumericChar = value;
        return this;
    }

    public android.view.MenuItem setNumericShortcut(char value, int value2) {
        this.mShortcutNumericChar = value;
        int value3 = android.view.KeyEvent.normalizeMetaState(value2);
        this.mShortcutNumericModifiers = value3;
        return this;
    }

    public android.view.MenuItem setOnActionExpandListener(android.view.MenuItem.OnActionExpandListener onActionExpandListener) {
        UnsupportedOperationException unsupportedOperationException = new UnsupportedOperationException();
        throw unsupportedOperationException;
    }

    public android.view.MenuItem setOnMenuItemClickListener(android.view.MenuItem.OnMenuItemClickListener onMenuItemClickListener) {
        this.mClickListener = onMenuItemClickListener;
        return this;
    }

    public android.view.MenuItem setShortcut(char value, char value2) {
        this.mShortcutNumericChar = value;
        char value3 = Character.toLowerCase(value2);
        this.mShortcutAlphabeticChar = value3;
        return this;
    }

    public android.view.MenuItem setShortcut(char value, char value2, int value3, int value4) {
        this.mShortcutNumericChar = value;
        int value5 = android.view.KeyEvent.normalizeMetaState(value3);
        this.mShortcutNumericModifiers = value5;
        char value6 = Character.toLowerCase(value2);
        this.mShortcutAlphabeticChar = value6;
        int value7 = android.view.KeyEvent.normalizeMetaState(value4);
        this.mShortcutAlphabeticModifiers = value7;
        return this;
    }

    public void setShowAsAction(int value) {

    }

    public android.view.MenuItem setShowAsActionFlags(int value) {
        androidx.core.internal.view.SupportMenuItem supportMenuItem = this.setShowAsActionFlagsTyped(value);
        return supportMenuItem;
    }

    public androidx.core.internal.view.SupportMenuItem setShowAsActionFlagsTyped(int value) {
        this.setShowAsAction(value);
        return this;
    }

    public androidx.core.internal.view.SupportMenuItem setSupportActionProvider(androidx.core.view.ActionProvider actionProvider) {
        UnsupportedOperationException unsupportedOperationException = new UnsupportedOperationException();
        throw unsupportedOperationException;
    }

    public android.view.MenuItem setTitle(int value) {
        android.content.Context context = this.mContext;
        android.content.res.Resources resources = context.getResources();
        String text = resources.getString(value);
        this.mTitle = text;
        return this;
    }

    public android.view.MenuItem setTitle(CharSequence charSequence) {
        this.mTitle = charSequence;
        return this;
    }

    public android.view.MenuItem setTitleCondensed(CharSequence charSequence) {
        this.mTitleCondensed = charSequence;
        return this;
    }

    public android.view.MenuItem setTooltipText(CharSequence charSequence) {
        androidx.core.internal.view.SupportMenuItem supportMenuItem = this.setTooltipTextTyped(charSequence);
        return supportMenuItem;
    }

    public androidx.core.internal.view.SupportMenuItem setTooltipTextTyped(CharSequence charSequence) {
        this.mTooltipText = charSequence;
        return this;
    }

    public android.view.MenuItem setVisible(boolean flag) {
        int value = this.mFlags;
        int value2 = (value & 8);
        if (!flag) {
            int value3 = (value2 | 8);
            this.mFlags = value3;
            return this;
        }
        int value4 = (value2 | 0);
        this.mFlags = value4;
        return this;
    }
}
