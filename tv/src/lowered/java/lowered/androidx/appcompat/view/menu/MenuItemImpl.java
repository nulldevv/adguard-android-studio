package lowered.androidx.appcompat.view.menu;

/** MenuItemImpl.java (androidx.appcompat.view.menu.MenuItemImpl) */
public final class MenuItemImpl {
    public static final int CHECKABLE = 1;
    public static final int CHECKED = 2;
    public static final int ENABLED = 16;
    public static final int EXCLUSIVE = 4;
    public static final int HIDDEN = 8;
    public static final int IS_ACTION = 32;
    public static final int NO_ICON = 0;
    public static final int SHOW_AS_ACTION_MASK = 3;
    public static final String TAG = "MenuItemImpl";
    /** Landroidx/core/view/ActionProvider; */
    public Object mActionProvider;
    /** Landroid/view/View; */
    public Object mActionView;
    public int mCategoryOrder;
    /** Landroid/view/MenuItem$OnMenuItemClickListener; */
    public Object mClickListener;
    /** Ljava/lang/CharSequence; */
    public Object mContentDescription;
    public int mFlags;
    public int mGroup;
    public boolean mHasIconTint;
    public boolean mHasIconTintMode;
    /** Landroid/graphics/drawable/Drawable; */
    public Object mIconDrawable;
    public int mIconResId;
    /** Landroid/content/res/ColorStateList; */
    public Object mIconTintList;
    /** Landroid/graphics/PorterDuff$Mode; */
    public Object mIconTintMode;
    public int mId;
    /** Landroid/content/Intent; */
    public Object mIntent;
    public boolean mIsActionViewExpanded;
    /** Ljava/lang/Runnable; */
    public Object mItemCallback;
    /** Landroidx/appcompat/view/menu/MenuBuilder; */
    public Object mMenu;
    /** Landroid/view/ContextMenu$ContextMenuInfo; */
    public Object mMenuInfo;
    public boolean mNeedToApplyIconTint;
    /** Landroid/view/MenuItem$OnActionExpandListener; */
    public Object mOnActionExpandListener;
    public int mOrdering;
    public char mShortcutAlphabeticChar;
    public int mShortcutAlphabeticModifiers;
    public char mShortcutNumericChar;
    public int mShortcutNumericModifiers;
    public int mShowAsAction;
    /** Landroidx/appcompat/view/menu/SubMenuBuilder; */
    public Object mSubMenu;
    /** Ljava/lang/CharSequence; */
    public Object mTitle;
    /** Ljava/lang/CharSequence; */
    public Object mTitleCondensed;
    /** Ljava/lang/CharSequence; */
    public Object mTooltipText;

    /** <init>(Landroidx/appcompat/view/menu/MenuBuilder;IIIILjava/lang/CharSequence;I)V */
    public static void initialize(Object self, Object arg1, int arg2, int arg3, int arg4, int arg5, Object arg6, int arg7) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0, i1 = 0;
        ((api.java.lang.Object) self).$init();
        i0 = 4096;
        ((api.androidx.appcompat.view.menu.MenuItemImpl) self).mShortcutNumericModifiers = i0;
        ((api.androidx.appcompat.view.menu.MenuItemImpl) self).mShortcutAlphabeticModifiers = i0;
        i0 = 0;
        o0 = null;
        ((api.androidx.appcompat.view.menu.MenuItemImpl) self).mIconResId = i0;
        i1 = 0;
        o1 = null;
        ((api.androidx.appcompat.view.menu.MenuItemImpl) self).mIconTintList = o1;
        ((api.androidx.appcompat.view.menu.MenuItemImpl) self).mIconTintMode = o1;
        ((api.androidx.appcompat.view.menu.MenuItemImpl) self).mHasIconTint = i0;
        ((api.androidx.appcompat.view.menu.MenuItemImpl) self).mHasIconTintMode = i0;
        ((api.androidx.appcompat.view.menu.MenuItemImpl) self).mNeedToApplyIconTint = i0;
        i1 = 16;
        ((api.androidx.appcompat.view.menu.MenuItemImpl) self).mFlags = i1;
        ((api.androidx.appcompat.view.menu.MenuItemImpl) self).mIsActionViewExpanded = i0;
        ((api.androidx.appcompat.view.menu.MenuItemImpl) self).mMenu = arg1;
        ((api.androidx.appcompat.view.menu.MenuItemImpl) self).mId = arg3;
        ((api.androidx.appcompat.view.menu.MenuItemImpl) self).mGroup = arg2;
        ((api.androidx.appcompat.view.menu.MenuItemImpl) self).mCategoryOrder = arg4;
        ((api.androidx.appcompat.view.menu.MenuItemImpl) self).mOrdering = arg5;
        ((api.androidx.appcompat.view.menu.MenuItemImpl) self).mTitle = arg6;
        ((api.androidx.appcompat.view.menu.MenuItemImpl) self).mShowAsAction = arg7;
        return;
    }

    /** appendModifier(Ljava/lang/StringBuilder;IILjava/lang/String;)V */
    public static void appendModifier(Object arg1, int arg2, int arg3, Object arg4) throws Throwable {
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    arg2 = arg2 & arg3;
                    if (arg2 != arg3) { block = 2; continue; }
                case 1:
                    ((api.java.lang.StringBuilder) arg1).append(arg4);
                case 2:
                    return;
            }
        }
    }

    /** applyIconTintIfNecessary(Landroid/graphics/drawable/Drawable;)Landroid/graphics/drawable/Drawable; */
    public static Object applyIconTintIfNecessary(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    if (arg1 == null) { block = 9; continue; }
                case 1:
                    i0 = ((api.androidx.appcompat.view.menu.MenuItemImpl) self).mNeedToApplyIconTint;
                    if (i0 == 0) { block = 9; continue; }
                case 2:
                    i0 = ((api.androidx.appcompat.view.menu.MenuItemImpl) self).mHasIconTint;
                    if (i0 != 0) { block = 4; continue; }
                case 3:
                    i0 = ((api.androidx.appcompat.view.menu.MenuItemImpl) self).mHasIconTintMode;
                    if (i0 == 0) { block = 9; continue; }
                case 4:
                    arg1 = api.androidx.core.graphics.drawable.DrawableCompat.wrap(arg1);
                    arg1 = ((api.android.graphics.drawable.Drawable) arg1).mutate();
                    i0 = ((api.androidx.appcompat.view.menu.MenuItemImpl) self).mHasIconTint;
                    if (i0 == 0) { block = 6; continue; }
                case 5:
                    o0 = ((api.androidx.appcompat.view.menu.MenuItemImpl) self).mIconTintList;
                    api.androidx.core.graphics.drawable.DrawableCompat.setTintList(arg1, o0);
                case 6:
                    i0 = ((api.androidx.appcompat.view.menu.MenuItemImpl) self).mHasIconTintMode;
                    if (i0 == 0) { block = 8; continue; }
                case 7:
                    o0 = ((api.androidx.appcompat.view.menu.MenuItemImpl) self).mIconTintMode;
                    api.androidx.core.graphics.drawable.DrawableCompat.setTintMode(arg1, o0);
                case 8:
                    i0 = 0;
                    o0 = null;
                    ((api.androidx.appcompat.view.menu.MenuItemImpl) self).mNeedToApplyIconTint = i0;
                case 9:
                    return arg1;
            }
        }
    }

    /** actionFormatChanged()V */
    public static void actionFormatChanged(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.androidx.appcompat.view.menu.MenuItemImpl) self).mMenu;
        ((api.androidx.appcompat.view.menu.MenuBuilder) o0).onItemActionRequestChanged(self);
        return;
    }

    /** collapseActionView()Z */
    public static int collapseActionView(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.androidx.appcompat.view.menu.MenuItemImpl) self).mShowAsAction;
                    i0 = i0 & 8;
                    i1 = 0;
                    o1 = null;
                    if (i0 != 0) { block = 2; continue; }
                case 1:
                    return i1;
                case 2:
                    o0 = ((api.androidx.appcompat.view.menu.MenuItemImpl) self).mActionView;
                    if (o0 != null) { block = 4; continue; }
                case 3:
                    i0 = 1;
                    return i0;
                case 4:
                    o0 = ((api.androidx.appcompat.view.menu.MenuItemImpl) self).mOnActionExpandListener;
                    if (o0 == null) { block = 8; continue; }
                case 5:
                    i0 = ((api.android.view.MenuItem$OnActionExpandListener) o0).onMenuItemActionCollapse(self);
                    if (i0 == 0) { block = 7; continue; }
                case 6:
                    block = 8; continue;
                case 7:
                    return i1;
                case 8:
                    o0 = ((api.androidx.appcompat.view.menu.MenuItemImpl) self).mMenu;
                    i0 = ((api.androidx.appcompat.view.menu.MenuBuilder) o0).collapseItemActionView(self);
                    return i0;
            }
        }
    }

    /** expandActionView()Z */
    public static int expandActionView(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.androidx.appcompat.view.menu.MenuItemImpl) self).hasCollapsibleActionView();
                    i1 = 0;
                    o1 = null;
                    if (i0 != 0) { block = 2; continue; }
                case 1:
                    return i1;
                case 2:
                    o0 = ((api.androidx.appcompat.view.menu.MenuItemImpl) self).mOnActionExpandListener;
                    if (o0 == null) { block = 6; continue; }
                case 3:
                    i0 = ((api.android.view.MenuItem$OnActionExpandListener) o0).onMenuItemActionExpand(self);
                    if (i0 == 0) { block = 5; continue; }
                case 4:
                    block = 6; continue;
                case 5:
                    return i1;
                case 6:
                    o0 = ((api.androidx.appcompat.view.menu.MenuItemImpl) self).mMenu;
                    i0 = ((api.androidx.appcompat.view.menu.MenuBuilder) o0).expandItemActionView(self);
                    return i0;
            }
        }
    }

    /** getActionProvider()Landroid/view/ActionProvider; */
    public static Object getActionProvider(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = api.java.lang.UnsupportedOperationException.$allocate();
        o1 = "This is not supported, use MenuItemCompat.getActionProvider()";
        ((api.java.lang.UnsupportedOperationException) o0).$init(o1);
        throw (Throwable) o0;
    }

    /** getActionView()Landroid/view/View; */
    public static Object getActionView(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.appcompat.view.menu.MenuItemImpl) self).mActionView;
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    return o0;
                case 2:
                    o0 = ((api.androidx.appcompat.view.menu.MenuItemImpl) self).mActionProvider;
                    if (o0 == null) { block = 4; continue; }
                case 3:
                    o0 = ((api.androidx.core.view.ActionProvider) o0).onCreateActionView(self);
                    ((api.androidx.appcompat.view.menu.MenuItemImpl) self).mActionView = o0;
                    return o0;
                case 4:
                    i0 = 0;
                    o0 = null;
                    return o0;
            }
        }
    }

    /** getAlphabeticModifiers()I */
    public static int getAlphabeticModifiers(Object self) throws Throwable {
        int i0 = 0;
        i0 = ((api.androidx.appcompat.view.menu.MenuItemImpl) self).mShortcutAlphabeticModifiers;
        return i0;
    }

    /** getAlphabeticShortcut()C */
    public static int getAlphabeticShortcut(Object self) throws Throwable {
        int i0 = 0;
        i0 = ((api.androidx.appcompat.view.menu.MenuItemImpl) self).mShortcutAlphabeticChar;
        return i0;
    }

    /** getCallback()Ljava/lang/Runnable; */
    public static Object getCallback(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.androidx.appcompat.view.menu.MenuItemImpl) self).mItemCallback;
        return o0;
    }

    /** getContentDescription()Ljava/lang/CharSequence; */
    public static Object getContentDescription(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.androidx.appcompat.view.menu.MenuItemImpl) self).mContentDescription;
        return o0;
    }

    /** getGroupId()I */
    public static int getGroupId(Object self) throws Throwable {
        int i0 = 0;
        i0 = ((api.androidx.appcompat.view.menu.MenuItemImpl) self).mGroup;
        return i0;
    }

    /** getIcon()Landroid/graphics/drawable/Drawable; */
    public static Object getIcon(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.appcompat.view.menu.MenuItemImpl) self).mIconDrawable;
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    o0 = ((api.androidx.appcompat.view.menu.MenuItemImpl) self).applyIconTintIfNecessary(o0);
                    return o0;
                case 2:
                    i0 = ((api.androidx.appcompat.view.menu.MenuItemImpl) self).mIconResId;
                    if (i0 == 0) { block = 4; continue; }
                case 3:
                    o0 = ((api.androidx.appcompat.view.menu.MenuItemImpl) self).mMenu;
                    o0 = ((api.androidx.appcompat.view.menu.MenuBuilder) o0).getContext();
                    i1 = ((api.androidx.appcompat.view.menu.MenuItemImpl) self).mIconResId;
                    o0 = api.androidx.appcompat.content.res.AppCompatResources.getDrawable(o0, i1);
                    i1 = 0;
                    o1 = null;
                    ((api.androidx.appcompat.view.menu.MenuItemImpl) self).mIconResId = i1;
                    ((api.androidx.appcompat.view.menu.MenuItemImpl) self).mIconDrawable = o0;
                    o0 = ((api.androidx.appcompat.view.menu.MenuItemImpl) self).applyIconTintIfNecessary(o0);
                    return o0;
                case 4:
                    i0 = 0;
                    o0 = null;
                    return o0;
            }
        }
    }

    /** getIconTintList()Landroid/content/res/ColorStateList; */
    public static Object getIconTintList(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.androidx.appcompat.view.menu.MenuItemImpl) self).mIconTintList;
        return o0;
    }

    /** getIconTintMode()Landroid/graphics/PorterDuff$Mode; */
    public static Object getIconTintMode(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.androidx.appcompat.view.menu.MenuItemImpl) self).mIconTintMode;
        return o0;
    }

    /** getIntent()Landroid/content/Intent; */
    public static Object getIntent(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.androidx.appcompat.view.menu.MenuItemImpl) self).mIntent;
        return o0;
    }

    /** getItemId()I */
    public static int getItemId(Object self) throws Throwable {
        int i0 = 0;
        i0 = ((api.androidx.appcompat.view.menu.MenuItemImpl) self).mId;
        return i0;
    }

    /** getMenuInfo()Landroid/view/ContextMenu$ContextMenuInfo; */
    public static Object getMenuInfo(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.androidx.appcompat.view.menu.MenuItemImpl) self).mMenuInfo;
        return o0;
    }

    /** getNumericModifiers()I */
    public static int getNumericModifiers(Object self) throws Throwable {
        int i0 = 0;
        i0 = ((api.androidx.appcompat.view.menu.MenuItemImpl) self).mShortcutNumericModifiers;
        return i0;
    }

    /** getNumericShortcut()C */
    public static int getNumericShortcut(Object self) throws Throwable {
        int i0 = 0;
        i0 = ((api.androidx.appcompat.view.menu.MenuItemImpl) self).mShortcutNumericChar;
        return i0;
    }

    /** getOrder()I */
    public static int getOrder(Object self) throws Throwable {
        int i0 = 0;
        i0 = ((api.androidx.appcompat.view.menu.MenuItemImpl) self).mCategoryOrder;
        return i0;
    }

    /** getOrdering()I */
    public static int getOrdering(Object self) throws Throwable {
        int i0 = 0;
        i0 = ((api.androidx.appcompat.view.menu.MenuItemImpl) self).mOrdering;
        return i0;
    }

    /** getShortcut()C */
    public static int getShortcut(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.appcompat.view.menu.MenuItemImpl) self).mMenu;
                    i0 = ((api.androidx.appcompat.view.menu.MenuBuilder) o0).isQwertyMode();
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    i0 = ((api.androidx.appcompat.view.menu.MenuItemImpl) self).mShortcutAlphabeticChar;
                    block = 3; continue;
                case 2:
                    i0 = ((api.androidx.appcompat.view.menu.MenuItemImpl) self).mShortcutNumericChar;
                case 3:
                    return i0;
            }
        }
    }

    /** getShortcutLabel()Ljava/lang/String; */
    public static Object getShortcutLabel(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null;
        int i0 = 0, i3 = 0, i4 = 0, i5 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.androidx.appcompat.view.menu.MenuItemImpl) self).getShortcut();
                    if (i0 != 0) { block = 2; continue; }
                case 1:
                    o0 = "";
                    return o0;
                case 2:
                    o1 = ((api.androidx.appcompat.view.menu.MenuItemImpl) self).mMenu;
                    o1 = ((api.androidx.appcompat.view.menu.MenuBuilder) o1).getContext();
                    o1 = ((api.android.content.Context) o1).getResources();
                    o2 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o2).$init();
                    o3 = ((api.androidx.appcompat.view.menu.MenuItemImpl) self).mMenu;
                    o3 = ((api.androidx.appcompat.view.menu.MenuBuilder) o3).getContext();
                    o3 = api.android.view.ViewConfiguration.get(o3);
                    i3 = ((api.android.view.ViewConfiguration) o3).hasPermanentMenuKey();
                    if (i3 == 0) { block = 4; continue; }
                case 3:
                    i3 = api.androidx.appcompat.R$string.abc_prepend_shortcut_label;
                    o3 = ((api.android.content.res.Resources) o1).getString(i3);
                    ((api.java.lang.StringBuilder) o2).append(o3);
                case 4:
                    o3 = ((api.androidx.appcompat.view.menu.MenuItemImpl) self).mMenu;
                    i3 = ((api.androidx.appcompat.view.menu.MenuBuilder) o3).isQwertyMode();
                    if (i3 == 0) { block = 6; continue; }
                case 5:
                    i3 = ((api.androidx.appcompat.view.menu.MenuItemImpl) self).mShortcutAlphabeticModifiers;
                    block = 7; continue;
                case 6:
                    i3 = ((api.androidx.appcompat.view.menu.MenuItemImpl) self).mShortcutNumericModifiers;
                case 7:
                    i4 = api.androidx.appcompat.R$string.abc_menu_meta_shortcut_label;
                    o4 = ((api.android.content.res.Resources) o1).getString(i4);
                    i5 = 0x10000;
                    api.androidx.appcompat.view.menu.MenuItemImpl.appendModifier(o2, i3, i5, o4);
                    i4 = api.androidx.appcompat.R$string.abc_menu_ctrl_shortcut_label;
                    o4 = ((api.android.content.res.Resources) o1).getString(i4);
                    i5 = 4096;
                    api.androidx.appcompat.view.menu.MenuItemImpl.appendModifier(o2, i3, i5, o4);
                    i4 = api.androidx.appcompat.R$string.abc_menu_alt_shortcut_label;
                    o4 = ((api.android.content.res.Resources) o1).getString(i4);
                    i5 = 2;
                    api.androidx.appcompat.view.menu.MenuItemImpl.appendModifier(o2, i3, i5, o4);
                    i4 = api.androidx.appcompat.R$string.abc_menu_shift_shortcut_label;
                    o4 = ((api.android.content.res.Resources) o1).getString(i4);
                    i5 = 1;
                    api.androidx.appcompat.view.menu.MenuItemImpl.appendModifier(o2, i3, i5, o4);
                    i4 = api.androidx.appcompat.R$string.abc_menu_sym_shortcut_label;
                    o4 = ((api.android.content.res.Resources) o1).getString(i4);
                    i5 = 4;
                    api.androidx.appcompat.view.menu.MenuItemImpl.appendModifier(o2, i3, i5, o4);
                    i4 = api.androidx.appcompat.R$string.abc_menu_function_shortcut_label;
                    o4 = ((api.android.content.res.Resources) o1).getString(i4);
                    i5 = 8;
                    api.androidx.appcompat.view.menu.MenuItemImpl.appendModifier(o2, i3, i5, o4);
                    if (i0 == i5) { block = 13; continue; }
                case 8:
                    i3 = 10;
                    if (i0 == i3) { block = 12; continue; }
                case 9:
                    i3 = 32;
                    if (i0 == i3) { block = 11; continue; }
                case 10:
                    ((api.java.lang.StringBuilder) o2).append$2(i0);
                    block = 14; continue;
                case 11:
                    i0 = api.androidx.appcompat.R$string.abc_menu_space_shortcut_label;
                    o0 = ((api.android.content.res.Resources) o1).getString(i0);
                    ((api.java.lang.StringBuilder) o2).append(o0);
                    block = 14; continue;
                case 12:
                    i0 = api.androidx.appcompat.R$string.abc_menu_enter_shortcut_label;
                    o0 = ((api.android.content.res.Resources) o1).getString(i0);
                    ((api.java.lang.StringBuilder) o2).append(o0);
                    block = 14; continue;
                case 13:
                    i0 = api.androidx.appcompat.R$string.abc_menu_delete_shortcut_label;
                    o0 = ((api.android.content.res.Resources) o1).getString(i0);
                    ((api.java.lang.StringBuilder) o2).append(o0);
                case 14:
                    o0 = ((api.java.lang.StringBuilder) o2).$toString();
                    return o0;
            }
        }
    }

    /** getSubMenu()Landroid/view/SubMenu; */
    public static Object getSubMenu(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.androidx.appcompat.view.menu.MenuItemImpl) self).mSubMenu;
        return o0;
    }

    /** getSupportActionProvider()Landroidx/core/view/ActionProvider; */
    public static Object getSupportActionProvider(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.androidx.appcompat.view.menu.MenuItemImpl) self).mActionProvider;
        return o0;
    }

    /** getTitle()Ljava/lang/CharSequence; */
    public static Object getTitle(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.androidx.appcompat.view.menu.MenuItemImpl) self).mTitle;
        return o0;
    }

    /** getTitleCondensed()Ljava/lang/CharSequence; */
    public static Object getTitleCondensed(Object self) throws Throwable {
        Object o0 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.appcompat.view.menu.MenuItemImpl) self).mTitleCondensed;
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    block = 3; continue;
                case 2:
                    o0 = ((api.androidx.appcompat.view.menu.MenuItemImpl) self).mTitle;
                case 3:
                    return o0;
            }
        }
    }

    /** getTitleForItemView(Landroidx/appcompat/view/menu/MenuView$ItemView;)Ljava/lang/CharSequence; */
    public static Object getTitleForItemView(Object self, Object arg1) throws Throwable {
        int iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    if (arg1 == null) { block = 3; continue; }
                case 1:
                    iA1 = ((api.androidx.appcompat.view.menu.MenuView$ItemView) arg1).prefersCondensedTitle();
                    if (iA1 == 0) { block = 3; continue; }
                case 2:
                    arg1 = ((api.androidx.appcompat.view.menu.MenuItemImpl) self).getTitleCondensed();
                    block = 4; continue;
                case 3:
                    arg1 = ((api.androidx.appcompat.view.menu.MenuItemImpl) self).getTitle();
                case 4:
                    return arg1;
            }
        }
    }

    /** getTooltipText()Ljava/lang/CharSequence; */
    public static Object getTooltipText(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.androidx.appcompat.view.menu.MenuItemImpl) self).mTooltipText;
        return o0;
    }

    /** hasCollapsibleActionView()Z */
    public static int hasCollapsibleActionView(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.androidx.appcompat.view.menu.MenuItemImpl) self).mShowAsAction;
                    i0 = i0 & 8;
                    i1 = 0;
                    o1 = null;
                    if (i0 == 0) { block = 6; continue; }
                case 1:
                    o0 = ((api.androidx.appcompat.view.menu.MenuItemImpl) self).mActionView;
                    if (o0 != null) { block = 4; continue; }
                case 2:
                    o0 = ((api.androidx.appcompat.view.menu.MenuItemImpl) self).mActionProvider;
                    if (o0 == null) { block = 4; continue; }
                case 3:
                    o0 = ((api.androidx.core.view.ActionProvider) o0).onCreateActionView(self);
                    ((api.androidx.appcompat.view.menu.MenuItemImpl) self).mActionView = o0;
                case 4:
                    o0 = ((api.androidx.appcompat.view.menu.MenuItemImpl) self).mActionView;
                    if (o0 == null) { block = 6; continue; }
                case 5:
                    i1 = 1;
                case 6:
                    return i1;
            }
        }
    }

    /** hasSubMenu()Z */
    public static int hasSubMenu(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.appcompat.view.menu.MenuItemImpl) self).mSubMenu;
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    i0 = 1;
                    block = 3; continue;
                case 2:
                    i0 = 0;
                    o0 = null;
                case 3:
                    return i0;
            }
        }
    }

    /** invoke()Z */
    public static int invoke(Object self) throws Throwable {
        Object o0 = null, o2 = null, o3 = null;
        int i0 = 0, i1 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.appcompat.view.menu.MenuItemImpl) self).mClickListener;
                    i1 = 1;
                    if (o0 == null) { block = 3; continue; }
                case 1:
                    i0 = ((api.android.view.MenuItem$OnMenuItemClickListener) o0).onMenuItemClick(self);
                    if (i0 == 0) { block = 3; continue; }
                case 2:
                    return i1;
                case 3:
                    o0 = ((api.androidx.appcompat.view.menu.MenuItemImpl) self).mMenu;
                    i0 = ((api.androidx.appcompat.view.menu.MenuBuilder) o0).dispatchMenuItemSelected(o0, self);
                    if (i0 == 0) { block = 5; continue; }
                case 4:
                    return i1;
                case 5:
                    o0 = ((api.androidx.appcompat.view.menu.MenuItemImpl) self).mItemCallback;
                    if (o0 == null) { block = 7; continue; }
                case 6:
                    ((api.java.lang.Runnable) o0).run();
                    return i1;
                case 7:
                    o0 = ((api.androidx.appcompat.view.menu.MenuItemImpl) self).mIntent;
                    if (o0 == null) { block = 11; continue; }
                case 8:
                    try {
                        o0 = ((api.androidx.appcompat.view.menu.MenuItemImpl) self).mMenu;
                        o0 = ((api.androidx.appcompat.view.menu.MenuBuilder) o0).getContext();
                        o2 = ((api.androidx.appcompat.view.menu.MenuItemImpl) self).mIntent;
                        ((api.android.content.Context) o0).startActivity(o2);
                    } catch (caught.api.android.content.ActivityNotFoundException error) {
                        caughtError = error;
                        block = 10; continue;
                    }
                case 9:
                    return i1;
                case 10:
                    o0 = caughtError;
                    o2 = "MenuItemImpl";
                    o3 = "Can\'t find activity to handle intent; ignoring";
                    api.io.sentry.android.core.SentryLogcatAdapter.e(o2, o3, o0);
                case 11:
                    o0 = ((api.androidx.appcompat.view.menu.MenuItemImpl) self).mActionProvider;
                    if (o0 == null) { block = 14; continue; }
                case 12:
                    i0 = ((api.androidx.core.view.ActionProvider) o0).onPerformDefaultAction();
                    if (i0 == 0) { block = 14; continue; }
                case 13:
                    return i1;
                case 14:
                    i0 = 0;
                    o0 = null;
                    return i0;
            }
        }
    }

    /** isActionButton()Z */
    public static int isActionButton(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.androidx.appcompat.view.menu.MenuItemImpl) self).mFlags;
                    i1 = 32;
                    i0 = i0 & i1;
                    if (i0 != i1) { block = 2; continue; }
                case 1:
                    i0 = 1;
                    block = 3; continue;
                case 2:
                    i0 = 0;
                    o0 = null;
                case 3:
                    return i0;
            }
        }
    }

    /** isActionViewExpanded()Z */
    public static int isActionViewExpanded(Object self) throws Throwable {
        int i0 = 0;
        i0 = ((api.androidx.appcompat.view.menu.MenuItemImpl) self).mIsActionViewExpanded;
        return i0;
    }

    /** isCheckable()Z */
    public static int isCheckable(Object self) throws Throwable {
        Object o1 = null;
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.androidx.appcompat.view.menu.MenuItemImpl) self).mFlags;
                    i1 = 1;
                    i0 = i0 & i1;
                    if (i0 != i1) { block = 2; continue; }
                case 1:
                    block = 3; continue;
                case 2:
                    i1 = 0;
                    o1 = null;
                case 3:
                    return i1;
            }
        }
    }

    /** isChecked()Z */
    public static int isChecked(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.androidx.appcompat.view.menu.MenuItemImpl) self).mFlags;
                    i1 = 2;
                    i0 = i0 & i1;
                    if (i0 != i1) { block = 2; continue; }
                case 1:
                    i0 = 1;
                    block = 3; continue;
                case 2:
                    i0 = 0;
                    o0 = null;
                case 3:
                    return i0;
            }
        }
    }

    /** isEnabled()Z */
    public static int isEnabled(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.androidx.appcompat.view.menu.MenuItemImpl) self).mFlags;
                    i0 = i0 & 16;
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    i0 = 1;
                    block = 3; continue;
                case 2:
                    i0 = 0;
                    o0 = null;
                case 3:
                    return i0;
            }
        }
    }

    /** isExclusiveCheckable()Z */
    public static int isExclusiveCheckable(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.androidx.appcompat.view.menu.MenuItemImpl) self).mFlags;
                    i0 = i0 & 4;
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    i0 = 1;
                    block = 3; continue;
                case 2:
                    i0 = 0;
                    o0 = null;
                case 3:
                    return i0;
            }
        }
    }

    /** isVisible()Z */
    public static int isVisible(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0, i1 = 0, i2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.appcompat.view.menu.MenuItemImpl) self).mActionProvider;
                    i1 = 0;
                    o1 = null;
                    i2 = 1;
                    if (o0 == null) { block = 6; continue; }
                case 1:
                    i0 = ((api.androidx.core.view.ActionProvider) o0).overridesItemVisibility();
                    if (i0 == 0) { block = 6; continue; }
                case 2:
                    i0 = ((api.androidx.appcompat.view.menu.MenuItemImpl) self).mFlags;
                    i0 = i0 & 8;
                    if (i0 != 0) { block = 5; continue; }
                case 3:
                    o0 = ((api.androidx.appcompat.view.menu.MenuItemImpl) self).mActionProvider;
                    i0 = ((api.androidx.core.view.ActionProvider) o0).isVisible();
                    if (i0 == 0) { block = 5; continue; }
                case 4:
                    i1 = i2;
                case 5:
                    return i1;
                case 6:
                    i0 = ((api.androidx.appcompat.view.menu.MenuItemImpl) self).mFlags;
                    i0 = i0 & 8;
                    if (i0 != 0) { block = 8; continue; }
                case 7:
                    i1 = i2;
                case 8:
                    return i1;
            }
        }
    }

    /** requestsActionButton()Z */
    public static int requestsActionButton(Object self) throws Throwable {
        Object o1 = null;
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.androidx.appcompat.view.menu.MenuItemImpl) self).mShowAsAction;
                    i1 = 1;
                    i0 = i0 & i1;
                    if (i0 != i1) { block = 2; continue; }
                case 1:
                    block = 3; continue;
                case 2:
                    i1 = 0;
                    o1 = null;
                case 3:
                    return i1;
            }
        }
    }

    /** requiresActionButton()Z */
    public static int requiresActionButton(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.androidx.appcompat.view.menu.MenuItemImpl) self).mShowAsAction;
                    i1 = 2;
                    i0 = i0 & i1;
                    if (i0 != i1) { block = 2; continue; }
                case 1:
                    i0 = 1;
                    block = 3; continue;
                case 2:
                    i0 = 0;
                    o0 = null;
                case 3:
                    return i0;
            }
        }
    }

    /** requiresOverflow()Z */
    public static int requiresOverflow(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.androidx.appcompat.view.menu.MenuItemImpl) self).requiresActionButton();
                    if (i0 != 0) { block = 3; continue; }
                case 1:
                    i0 = ((api.androidx.appcompat.view.menu.MenuItemImpl) self).requestsActionButton();
                    if (i0 != 0) { block = 3; continue; }
                case 2:
                    i0 = 1;
                    block = 4; continue;
                case 3:
                    i0 = 0;
                    o0 = null;
                case 4:
                    return i0;
            }
        }
    }

    /** setActionProvider(Landroid/view/ActionProvider;)Landroid/view/MenuItem; */
    public static Object setActionProvider(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        arg1 = api.java.lang.UnsupportedOperationException.$allocate();
        o0 = "This is not supported, use MenuItemCompat.setActionProvider()";
        ((api.java.lang.UnsupportedOperationException) arg1).$init(o0);
        throw (Throwable) arg1;
    }

    /** setActionView(I)Landroid/view/MenuItem; */
    public static Object setActionView(Object self, int arg1) throws Throwable {
        Object oA1 = null;
        oA1 = ((api.androidx.appcompat.view.menu.MenuItemImpl) self).setActionView(arg1);
        return oA1;
    }

    /** setActionView(Landroid/view/View;)Landroid/view/MenuItem; */
    public static Object setActionView$2(Object self, Object arg1) throws Throwable {
        arg1 = ((api.androidx.appcompat.view.menu.MenuItemImpl) self).setActionView(arg1);
        return arg1;
    }

    /** setActionView(I)Landroidx/core/internal/view/SupportMenuItem; */
    public static Object setActionView$3(Object self, int arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, oA1 = null;
        int i0 = 0;
        o0 = ((api.androidx.appcompat.view.menu.MenuItemImpl) self).mMenu;
        o0 = ((api.androidx.appcompat.view.menu.MenuBuilder) o0).getContext();
        o1 = api.android.view.LayoutInflater.from(o0);
        o2 = api.android.widget.LinearLayout.$allocate();
        ((api.android.widget.LinearLayout) o2).$init(o0);
        i0 = 0;
        o0 = null;
        oA1 = ((api.android.view.LayoutInflater) o1).inflate(arg1, o2, i0);
        ((api.androidx.appcompat.view.menu.MenuItemImpl) self).setActionView(oA1);
        return self;
    }

    /** setActionView(Landroid/view/View;)Landroidx/core/internal/view/SupportMenuItem; */
    public static Object setActionView$4(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    ((api.androidx.appcompat.view.menu.MenuItemImpl) self).mActionView = arg1;
                    i0 = 0;
                    o0 = null;
                    ((api.androidx.appcompat.view.menu.MenuItemImpl) self).mActionProvider = o0;
                    if (arg1 == null) { block = 4; continue; }
                case 1:
                    i0 = ((api.android.view.View) arg1).getId();
                    i1 = -1;
                    if (i0 != i1) { block = 4; continue; }
                case 2:
                    i0 = ((api.androidx.appcompat.view.menu.MenuItemImpl) self).mId;
                    if (i0 <= 0) { block = 4; continue; }
                case 3:
                    ((api.android.view.View) arg1).setId(i0);
                case 4:
                    arg1 = ((api.androidx.appcompat.view.menu.MenuItemImpl) self).mMenu;
                    ((api.androidx.appcompat.view.menu.MenuBuilder) arg1).onItemActionRequestChanged(self);
                    return self;
            }
        }
    }

    /** setActionViewExpanded(Z)V */
    public static void setActionViewExpanded(Object self, int arg1) throws Throwable {
        Object o0 = null, oA1 = null;
        int i0 = 0;
        ((api.androidx.appcompat.view.menu.MenuItemImpl) self).mIsActionViewExpanded = arg1;
        oA1 = ((api.androidx.appcompat.view.menu.MenuItemImpl) self).mMenu;
        i0 = 0;
        o0 = null;
        ((api.androidx.appcompat.view.menu.MenuBuilder) oA1).onItemsChanged(i0);
        return;
    }

    /** setAlphabeticShortcut(C)Landroid/view/MenuItem; */
    public static Object setAlphabeticShortcut(Object self, int arg1) throws Throwable {
        Object o0 = null, oA1 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.androidx.appcompat.view.menu.MenuItemImpl) self).mShortcutAlphabeticChar;
                    if (i0 != arg1) { block = 2; continue; }
                case 1:
                    return self;
                case 2:
                    arg1 = api.java.lang.Character.toLowerCase(arg1);
                    ((api.androidx.appcompat.view.menu.MenuItemImpl) self).mShortcutAlphabeticChar = arg1;
                    oA1 = ((api.androidx.appcompat.view.menu.MenuItemImpl) self).mMenu;
                    i0 = 0;
                    o0 = null;
                    ((api.androidx.appcompat.view.menu.MenuBuilder) oA1).onItemsChanged(i0);
                    return self;
            }
        }
    }

    /** setAlphabeticShortcut(CI)Landroid/view/MenuItem; */
    public static Object setAlphabeticShortcut$2(Object self, int arg1, int arg2) throws Throwable {
        Object oA1 = null, oA2 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.androidx.appcompat.view.menu.MenuItemImpl) self).mShortcutAlphabeticChar;
                    if (i0 != arg1) { block = 3; continue; }
                case 1:
                    i0 = ((api.androidx.appcompat.view.menu.MenuItemImpl) self).mShortcutAlphabeticModifiers;
                    if (i0 != arg2) { block = 3; continue; }
                case 2:
                    return self;
                case 3:
                    arg1 = api.java.lang.Character.toLowerCase(arg1);
                    ((api.androidx.appcompat.view.menu.MenuItemImpl) self).mShortcutAlphabeticChar = arg1;
                    arg1 = api.android.view.KeyEvent.normalizeMetaState(arg2);
                    ((api.androidx.appcompat.view.menu.MenuItemImpl) self).mShortcutAlphabeticModifiers = arg1;
                    oA1 = ((api.androidx.appcompat.view.menu.MenuItemImpl) self).mMenu;
                    arg2 = 0;
                    oA2 = null;
                    ((api.androidx.appcompat.view.menu.MenuBuilder) oA1).onItemsChanged(arg2);
                    return self;
            }
        }
    }

    /** setCallback(Ljava/lang/Runnable;)Landroid/view/MenuItem; */
    public static Object setCallback(Object self, Object arg1) throws Throwable {
        ((api.androidx.appcompat.view.menu.MenuItemImpl) self).mItemCallback = arg1;
        return self;
    }

    /** setCheckable(Z)Landroid/view/MenuItem; */
    public static Object setCheckable(Object self, int arg1) throws Throwable {
        Object o0 = null, oA1 = null;
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.androidx.appcompat.view.menu.MenuItemImpl) self).mFlags;
                    i1 = i0 & -2;
                    arg1 = arg1 | i1;
                    ((api.androidx.appcompat.view.menu.MenuItemImpl) self).mFlags = arg1;
                    if (i0 == arg1) { block = 2; continue; }
                case 1:
                    oA1 = ((api.androidx.appcompat.view.menu.MenuItemImpl) self).mMenu;
                    i0 = 0;
                    o0 = null;
                    ((api.androidx.appcompat.view.menu.MenuBuilder) oA1).onItemsChanged(i0);
                case 2:
                    return self;
            }
        }
    }

    /** setChecked(Z)Landroid/view/MenuItem; */
    public static Object setChecked(Object self, int arg1) throws Throwable {
        Object oA1 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.androidx.appcompat.view.menu.MenuItemImpl) self).mFlags;
                    i0 = i0 & 4;
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    oA1 = ((api.androidx.appcompat.view.menu.MenuItemImpl) self).mMenu;
                    ((api.androidx.appcompat.view.menu.MenuBuilder) oA1).setExclusiveItemChecked(self);
                    block = 3; continue;
                case 2:
                    ((api.androidx.appcompat.view.menu.MenuItemImpl) self).setCheckedInt(arg1);
                case 3:
                    return self;
            }
        }
    }

    /** setCheckedInt(Z)V */
    public static void setCheckedInt(Object self, int arg1) throws Throwable {
        Object o2 = null, oA1 = null;
        int i0 = 0, i1 = 0, i2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.androidx.appcompat.view.menu.MenuItemImpl) self).mFlags;
                    i1 = i0 & -3;
                    i2 = 0;
                    o2 = null;
                    if (arg1 == 0) { block = 2; continue; }
                case 1:
                    arg1 = 2;
                    block = 3; continue;
                case 2:
                    arg1 = i2;
                case 3:
                    arg1 = arg1 | i1;
                    ((api.androidx.appcompat.view.menu.MenuItemImpl) self).mFlags = arg1;
                    if (i0 == arg1) { block = 5; continue; }
                case 4:
                    oA1 = ((api.androidx.appcompat.view.menu.MenuItemImpl) self).mMenu;
                    ((api.androidx.appcompat.view.menu.MenuBuilder) oA1).onItemsChanged(i2);
                case 5:
                    return;
            }
        }
    }

    /** setContentDescription(Ljava/lang/CharSequence;)Landroid/view/MenuItem; */
    public static Object setContentDescription(Object self, Object arg1) throws Throwable {
        arg1 = ((api.androidx.appcompat.view.menu.MenuItemImpl) self).setContentDescription(arg1);
        return arg1;
    }

    /** setContentDescription(Ljava/lang/CharSequence;)Landroidx/core/internal/view/SupportMenuItem; */
    public static Object setContentDescription$2(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        ((api.androidx.appcompat.view.menu.MenuItemImpl) self).mContentDescription = arg1;
        arg1 = ((api.androidx.appcompat.view.menu.MenuItemImpl) self).mMenu;
        i0 = 0;
        o0 = null;
        ((api.androidx.appcompat.view.menu.MenuBuilder) arg1).onItemsChanged(i0);
        return self;
    }

    /** setEnabled(Z)Landroid/view/MenuItem; */
    public static Object setEnabled(Object self, int arg1) throws Throwable {
        Object o0 = null, oA1 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    if (arg1 == 0) { block = 2; continue; }
                case 1:
                    arg1 = ((api.androidx.appcompat.view.menu.MenuItemImpl) self).mFlags;
                    arg1 = arg1 | 16;
                    ((api.androidx.appcompat.view.menu.MenuItemImpl) self).mFlags = arg1;
                    block = 3; continue;
                case 2:
                    arg1 = ((api.androidx.appcompat.view.menu.MenuItemImpl) self).mFlags;
                    arg1 = arg1 & -17;
                    ((api.androidx.appcompat.view.menu.MenuItemImpl) self).mFlags = arg1;
                case 3:
                    oA1 = ((api.androidx.appcompat.view.menu.MenuItemImpl) self).mMenu;
                    i0 = 0;
                    o0 = null;
                    ((api.androidx.appcompat.view.menu.MenuBuilder) oA1).onItemsChanged(i0);
                    return self;
            }
        }
    }

    /** setExclusiveCheckable(Z)V */
    public static void setExclusiveCheckable(Object self, int arg1) throws Throwable {
        Object oA1 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.androidx.appcompat.view.menu.MenuItemImpl) self).mFlags;
                    i0 = i0 & -5;
                    if (arg1 == 0) { block = 2; continue; }
                case 1:
                    arg1 = 4;
                    block = 3; continue;
                case 2:
                    arg1 = 0;
                    oA1 = null;
                case 3:
                    arg1 = arg1 | i0;
                    ((api.androidx.appcompat.view.menu.MenuItemImpl) self).mFlags = arg1;
                    return;
            }
        }
    }

    /** setIcon(I)Landroid/view/MenuItem; */
    public static Object setIcon(Object self, int arg1) throws Throwable {
        Object o0 = null, oA1 = null;
        int i0 = 0;
        i0 = 0;
        o0 = null;
        ((api.androidx.appcompat.view.menu.MenuItemImpl) self).mIconDrawable = o0;
        ((api.androidx.appcompat.view.menu.MenuItemImpl) self).mIconResId = arg1;
        arg1 = 1;
        ((api.androidx.appcompat.view.menu.MenuItemImpl) self).mNeedToApplyIconTint = arg1;
        oA1 = ((api.androidx.appcompat.view.menu.MenuItemImpl) self).mMenu;
        i0 = 0;
        o0 = null;
        ((api.androidx.appcompat.view.menu.MenuBuilder) oA1).onItemsChanged(i0);
        return self;
    }

    /** setIcon(Landroid/graphics/drawable/Drawable;)Landroid/view/MenuItem; */
    public static Object setIcon$2(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int i0 = 0, iA1 = 0;
        i0 = 0;
        o0 = null;
        ((api.androidx.appcompat.view.menu.MenuItemImpl) self).mIconResId = i0;
        ((api.androidx.appcompat.view.menu.MenuItemImpl) self).mIconDrawable = arg1;
        iA1 = 1;
        ((api.androidx.appcompat.view.menu.MenuItemImpl) self).mNeedToApplyIconTint = iA1;
        arg1 = ((api.androidx.appcompat.view.menu.MenuItemImpl) self).mMenu;
        ((api.androidx.appcompat.view.menu.MenuBuilder) arg1).onItemsChanged(i0);
        return self;
    }

    /** setIconTintList(Landroid/content/res/ColorStateList;)Landroid/view/MenuItem; */
    public static Object setIconTintList(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int i0 = 0, iA1 = 0;
        ((api.androidx.appcompat.view.menu.MenuItemImpl) self).mIconTintList = arg1;
        iA1 = 1;
        ((api.androidx.appcompat.view.menu.MenuItemImpl) self).mHasIconTint = iA1;
        ((api.androidx.appcompat.view.menu.MenuItemImpl) self).mNeedToApplyIconTint = iA1;
        arg1 = ((api.androidx.appcompat.view.menu.MenuItemImpl) self).mMenu;
        i0 = 0;
        o0 = null;
        ((api.androidx.appcompat.view.menu.MenuBuilder) arg1).onItemsChanged(i0);
        return self;
    }

    /** setIconTintMode(Landroid/graphics/PorterDuff$Mode;)Landroid/view/MenuItem; */
    public static Object setIconTintMode(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int i0 = 0, iA1 = 0;
        ((api.androidx.appcompat.view.menu.MenuItemImpl) self).mIconTintMode = arg1;
        iA1 = 1;
        ((api.androidx.appcompat.view.menu.MenuItemImpl) self).mHasIconTintMode = iA1;
        ((api.androidx.appcompat.view.menu.MenuItemImpl) self).mNeedToApplyIconTint = iA1;
        arg1 = ((api.androidx.appcompat.view.menu.MenuItemImpl) self).mMenu;
        i0 = 0;
        o0 = null;
        ((api.androidx.appcompat.view.menu.MenuBuilder) arg1).onItemsChanged(i0);
        return self;
    }

    /** setIntent(Landroid/content/Intent;)Landroid/view/MenuItem; */
    public static Object setIntent(Object self, Object arg1) throws Throwable {
        ((api.androidx.appcompat.view.menu.MenuItemImpl) self).mIntent = arg1;
        return self;
    }

    /** setIsActionButton(Z)V */
    public static void setIsActionButton(Object self, int arg1) throws Throwable {
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    if (arg1 == 0) { block = 2; continue; }
                case 1:
                    arg1 = ((api.androidx.appcompat.view.menu.MenuItemImpl) self).mFlags;
                    arg1 = arg1 | 32;
                    ((api.androidx.appcompat.view.menu.MenuItemImpl) self).mFlags = arg1;
                    block = 3; continue;
                case 2:
                    arg1 = ((api.androidx.appcompat.view.menu.MenuItemImpl) self).mFlags;
                    arg1 = arg1 & -33;
                    ((api.androidx.appcompat.view.menu.MenuItemImpl) self).mFlags = arg1;
                case 3:
                    return;
            }
        }
    }

    /** setMenuInfo(Landroid/view/ContextMenu$ContextMenuInfo;)V */
    public static void setMenuInfo(Object self, Object arg1) throws Throwable {
        ((api.androidx.appcompat.view.menu.MenuItemImpl) self).mMenuInfo = arg1;
        return;
    }

    /** setNumericShortcut(C)Landroid/view/MenuItem; */
    public static Object setNumericShortcut(Object self, int arg1) throws Throwable {
        Object o0 = null, oA1 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.androidx.appcompat.view.menu.MenuItemImpl) self).mShortcutNumericChar;
                    if (i0 != arg1) { block = 2; continue; }
                case 1:
                    return self;
                case 2:
                    ((api.androidx.appcompat.view.menu.MenuItemImpl) self).mShortcutNumericChar = arg1;
                    oA1 = ((api.androidx.appcompat.view.menu.MenuItemImpl) self).mMenu;
                    i0 = 0;
                    o0 = null;
                    ((api.androidx.appcompat.view.menu.MenuBuilder) oA1).onItemsChanged(i0);
                    return self;
            }
        }
    }

    /** setNumericShortcut(CI)Landroid/view/MenuItem; */
    public static Object setNumericShortcut$2(Object self, int arg1, int arg2) throws Throwable {
        Object oA1 = null, oA2 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.androidx.appcompat.view.menu.MenuItemImpl) self).mShortcutNumericChar;
                    if (i0 != arg1) { block = 3; continue; }
                case 1:
                    i0 = ((api.androidx.appcompat.view.menu.MenuItemImpl) self).mShortcutNumericModifiers;
                    if (i0 != arg2) { block = 3; continue; }
                case 2:
                    return self;
                case 3:
                    ((api.androidx.appcompat.view.menu.MenuItemImpl) self).mShortcutNumericChar = arg1;
                    arg1 = api.android.view.KeyEvent.normalizeMetaState(arg2);
                    ((api.androidx.appcompat.view.menu.MenuItemImpl) self).mShortcutNumericModifiers = arg1;
                    oA1 = ((api.androidx.appcompat.view.menu.MenuItemImpl) self).mMenu;
                    arg2 = 0;
                    oA2 = null;
                    ((api.androidx.appcompat.view.menu.MenuBuilder) oA1).onItemsChanged(arg2);
                    return self;
            }
        }
    }

    /** setOnActionExpandListener(Landroid/view/MenuItem$OnActionExpandListener;)Landroid/view/MenuItem; */
    public static Object setOnActionExpandListener(Object self, Object arg1) throws Throwable {
        ((api.androidx.appcompat.view.menu.MenuItemImpl) self).mOnActionExpandListener = arg1;
        return self;
    }

    /** setOnMenuItemClickListener(Landroid/view/MenuItem$OnMenuItemClickListener;)Landroid/view/MenuItem; */
    public static Object setOnMenuItemClickListener(Object self, Object arg1) throws Throwable {
        ((api.androidx.appcompat.view.menu.MenuItemImpl) self).mClickListener = arg1;
        return self;
    }

    /** setShortcut(CC)Landroid/view/MenuItem; */
    public static Object setShortcut(Object self, int arg1, int arg2) throws Throwable {
        Object oA1 = null, oA2 = null;
        ((api.androidx.appcompat.view.menu.MenuItemImpl) self).mShortcutNumericChar = arg1;
        arg1 = api.java.lang.Character.toLowerCase(arg2);
        ((api.androidx.appcompat.view.menu.MenuItemImpl) self).mShortcutAlphabeticChar = arg1;
        oA1 = ((api.androidx.appcompat.view.menu.MenuItemImpl) self).mMenu;
        arg2 = 0;
        oA2 = null;
        ((api.androidx.appcompat.view.menu.MenuBuilder) oA1).onItemsChanged(arg2);
        return self;
    }

    /** setShortcut(CCII)Landroid/view/MenuItem; */
    public static Object setShortcut$2(Object self, int arg1, int arg2, int arg3, int arg4) throws Throwable {
        Object oA1 = null, oA2 = null;
        ((api.androidx.appcompat.view.menu.MenuItemImpl) self).mShortcutNumericChar = arg1;
        arg1 = api.android.view.KeyEvent.normalizeMetaState(arg3);
        ((api.androidx.appcompat.view.menu.MenuItemImpl) self).mShortcutNumericModifiers = arg1;
        arg1 = api.java.lang.Character.toLowerCase(arg2);
        ((api.androidx.appcompat.view.menu.MenuItemImpl) self).mShortcutAlphabeticChar = arg1;
        arg1 = api.android.view.KeyEvent.normalizeMetaState(arg4);
        ((api.androidx.appcompat.view.menu.MenuItemImpl) self).mShortcutAlphabeticModifiers = arg1;
        oA1 = ((api.androidx.appcompat.view.menu.MenuItemImpl) self).mMenu;
        arg2 = 0;
        oA2 = null;
        ((api.androidx.appcompat.view.menu.MenuBuilder) oA1).onItemsChanged(arg2);
        return self;
    }

    /** setShowAsAction(I)V */
    public static void setShowAsAction(Object self, int arg1) throws Throwable {
        Object o0 = null, oA1 = null;
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = arg1 & 3;
                    if (i0 == 0) { block = 5; continue; }
                case 1:
                    i1 = 1;
                    if (i0 == i1) { block = 5; continue; }
                case 2:
                    i1 = 2;
                    if (i0 != i1) { block = 4; continue; }
                case 3:
                    block = 5; continue;
                case 4:
                    oA1 = api.java.lang.IllegalArgumentException.$allocate();
                    o0 = "SHOW_AS_ACTION_ALWAYS, SHOW_AS_ACTION_IF_ROOM, and SHOW_AS_ACTION_NEVER are mutually exclusive.";
                    ((api.java.lang.IllegalArgumentException) oA1).$init(o0);
                    throw (Throwable) oA1;
                case 5:
                    ((api.androidx.appcompat.view.menu.MenuItemImpl) self).mShowAsAction = arg1;
                    oA1 = ((api.androidx.appcompat.view.menu.MenuItemImpl) self).mMenu;
                    ((api.androidx.appcompat.view.menu.MenuBuilder) oA1).onItemActionRequestChanged(self);
                    return;
            }
        }
    }

    /** setShowAsActionFlags(I)Landroid/view/MenuItem; */
    public static Object setShowAsActionFlags(Object self, int arg1) throws Throwable {
        Object oA1 = null;
        oA1 = ((api.androidx.appcompat.view.menu.MenuItemImpl) self).setShowAsActionFlags(arg1);
        return oA1;
    }

    /** setShowAsActionFlags(I)Landroidx/core/internal/view/SupportMenuItem; */
    public static Object setShowAsActionFlags$2(Object self, int arg1) throws Throwable {
        ((api.androidx.appcompat.view.menu.MenuItemImpl) self).setShowAsAction(arg1);
        return self;
    }

    /** setSubMenu(Landroidx/appcompat/view/menu/SubMenuBuilder;)V */
    public static void setSubMenu(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        ((api.androidx.appcompat.view.menu.MenuItemImpl) self).mSubMenu = arg1;
        o0 = ((api.androidx.appcompat.view.menu.MenuItemImpl) self).getTitle();
        ((api.androidx.appcompat.view.menu.SubMenuBuilder) arg1).setHeaderTitle(o0);
        return;
    }

    /** setSupportActionProvider(Landroidx/core/view/ActionProvider;)Landroidx/core/internal/view/SupportMenuItem; */
    public static Object setSupportActionProvider(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.appcompat.view.menu.MenuItemImpl) self).mActionProvider;
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    ((api.androidx.core.view.ActionProvider) o0).reset();
                case 2:
                    i0 = 0;
                    o0 = null;
                    ((api.androidx.appcompat.view.menu.MenuItemImpl) self).mActionView = o0;
                    ((api.androidx.appcompat.view.menu.MenuItemImpl) self).mActionProvider = arg1;
                    arg1 = ((api.androidx.appcompat.view.menu.MenuItemImpl) self).mMenu;
                    i0 = 1;
                    ((api.androidx.appcompat.view.menu.MenuBuilder) arg1).onItemsChanged(i0);
                    arg1 = ((api.androidx.appcompat.view.menu.MenuItemImpl) self).mActionProvider;
                    if (arg1 == null) { block = 4; continue; }
                case 3:
                    o0 = api.androidx.appcompat.view.menu.MenuItemImpl$1.$allocate();
                    ((api.androidx.appcompat.view.menu.MenuItemImpl$1) o0).$init(self);
                    ((api.androidx.core.view.ActionProvider) arg1).setVisibilityListener(o0);
                case 4:
                    return self;
            }
        }
    }

    /** setTitle(I)Landroid/view/MenuItem; */
    public static Object setTitle(Object self, int arg1) throws Throwable {
        Object o0 = null, oA1 = null;
        o0 = ((api.androidx.appcompat.view.menu.MenuItemImpl) self).mMenu;
        o0 = ((api.androidx.appcompat.view.menu.MenuBuilder) o0).getContext();
        oA1 = ((api.android.content.Context) o0).getString(arg1);
        oA1 = ((api.androidx.appcompat.view.menu.MenuItemImpl) self).setTitle(oA1);
        return oA1;
    }

    /** setTitle(Ljava/lang/CharSequence;)Landroid/view/MenuItem; */
    public static Object setTitle$2(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        int i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    ((api.androidx.appcompat.view.menu.MenuItemImpl) self).mTitle = arg1;
                    o0 = ((api.androidx.appcompat.view.menu.MenuItemImpl) self).mMenu;
                    i1 = 0;
                    o1 = null;
                    ((api.androidx.appcompat.view.menu.MenuBuilder) o0).onItemsChanged(i1);
                    o0 = ((api.androidx.appcompat.view.menu.MenuItemImpl) self).mSubMenu;
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    ((api.androidx.appcompat.view.menu.SubMenuBuilder) o0).setHeaderTitle(arg1);
                case 2:
                    return self;
            }
        }
    }

    /** setTitleCondensed(Ljava/lang/CharSequence;)Landroid/view/MenuItem; */
    public static Object setTitleCondensed(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        ((api.androidx.appcompat.view.menu.MenuItemImpl) self).mTitleCondensed = arg1;
        arg1 = ((api.androidx.appcompat.view.menu.MenuItemImpl) self).mMenu;
        i0 = 0;
        o0 = null;
        ((api.androidx.appcompat.view.menu.MenuBuilder) arg1).onItemsChanged(i0);
        return self;
    }

    /** setTooltipText(Ljava/lang/CharSequence;)Landroid/view/MenuItem; */
    public static Object setTooltipText(Object self, Object arg1) throws Throwable {
        arg1 = ((api.androidx.appcompat.view.menu.MenuItemImpl) self).setTooltipText(arg1);
        return arg1;
    }

    /** setTooltipText(Ljava/lang/CharSequence;)Landroidx/core/internal/view/SupportMenuItem; */
    public static Object setTooltipText$2(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        ((api.androidx.appcompat.view.menu.MenuItemImpl) self).mTooltipText = arg1;
        arg1 = ((api.androidx.appcompat.view.menu.MenuItemImpl) self).mMenu;
        i0 = 0;
        o0 = null;
        ((api.androidx.appcompat.view.menu.MenuBuilder) arg1).onItemsChanged(i0);
        return self;
    }

    /** setVisible(Z)Landroid/view/MenuItem; */
    public static Object setVisible(Object self, int arg1) throws Throwable {
        Object oA1 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    arg1 = ((api.androidx.appcompat.view.menu.MenuItemImpl) self).setVisibleInt(arg1);
                    if (arg1 == 0) { block = 2; continue; }
                case 1:
                    oA1 = ((api.androidx.appcompat.view.menu.MenuItemImpl) self).mMenu;
                    ((api.androidx.appcompat.view.menu.MenuBuilder) oA1).onItemVisibleChanged(self);
                case 2:
                    return self;
            }
        }
    }

    /** setVisibleInt(Z)Z */
    public static int setVisibleInt(Object self, int arg1) throws Throwable {
        Object o2 = null;
        int i0 = 0, i1 = 0, i2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.androidx.appcompat.view.menu.MenuItemImpl) self).mFlags;
                    i1 = i0 & -9;
                    i2 = 0;
                    o2 = null;
                    if (arg1 == 0) { block = 2; continue; }
                case 1:
                    arg1 = i2;
                    block = 3; continue;
                case 2:
                    arg1 = 8;
                case 3:
                    arg1 = arg1 | i1;
                    ((api.androidx.appcompat.view.menu.MenuItemImpl) self).mFlags = arg1;
                    if (i0 == arg1) { block = 5; continue; }
                case 4:
                    i2 = 1;
                case 5:
                    return i2;
            }
        }
    }

    /** shouldShowIcon()Z */
    public static int shouldShowIcon(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        o0 = ((api.androidx.appcompat.view.menu.MenuItemImpl) self).mMenu;
        i0 = ((api.androidx.appcompat.view.menu.MenuBuilder) o0).getOptionalIconsVisible();
        return i0;
    }

    /** shouldShowShortcut()Z */
    public static int shouldShowShortcut(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.appcompat.view.menu.MenuItemImpl) self).mMenu;
                    i0 = ((api.androidx.appcompat.view.menu.MenuBuilder) o0).isShortcutsVisible();
                    if (i0 == 0) { block = 3; continue; }
                case 1:
                    i0 = ((api.androidx.appcompat.view.menu.MenuItemImpl) self).getShortcut();
                    if (i0 == 0) { block = 3; continue; }
                case 2:
                    i0 = 1;
                    block = 4; continue;
                case 3:
                    i0 = 0;
                    o0 = null;
                case 4:
                    return i0;
            }
        }
    }

    /** showsTextAsAction()Z */
    public static int showsTextAsAction(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.androidx.appcompat.view.menu.MenuItemImpl) self).mShowAsAction;
                    i1 = 4;
                    i0 = i0 & i1;
                    if (i0 != i1) { block = 2; continue; }
                case 1:
                    i0 = 1;
                    block = 3; continue;
                case 2:
                    i0 = 0;
                    o0 = null;
                case 3:
                    return i0;
            }
        }
    }

    /** toString()Ljava/lang/String; */
    public static Object $toString(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.appcompat.view.menu.MenuItemImpl) self).mTitle;
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    o0 = ((api.java.lang.CharSequence) o0).$toString();
                    block = 3; continue;
                case 2:
                    i0 = 0;
                    o0 = null;
                case 3:
                    return o0;
            }
        }
    }
}
