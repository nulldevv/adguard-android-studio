package lowered.androidx.appcompat.view;

/** SupportMenuInflater.java (androidx.appcompat.view.SupportMenuInflater$MenuState) */
public final class SupportMenuInflater$MenuState {
    public static final int defaultGroupId = 0;
    public static final int defaultItemCategory = 0;
    public static final int defaultItemCheckable = 0;
    public static final boolean defaultItemChecked = false;
    public static final boolean defaultItemEnabled = true;
    public static final int defaultItemId = 0;
    public static final int defaultItemOrder = 0;
    public static final boolean defaultItemVisible = true;
    public int groupCategory;
    public int groupCheckable;
    public boolean groupEnabled;
    public int groupId;
    public int groupOrder;
    public boolean groupVisible;
    /** Landroidx/core/view/ActionProvider; */
    public Object itemActionProvider;
    public String itemActionProviderClassName;
    public String itemActionViewClassName;
    public int itemActionViewLayout;
    public boolean itemAdded;
    public int itemAlphabeticModifiers;
    public char itemAlphabeticShortcut;
    public int itemCategoryOrder;
    public int itemCheckable;
    public boolean itemChecked;
    /** Ljava/lang/CharSequence; */
    public Object itemContentDescription;
    public boolean itemEnabled;
    public int itemIconResId;
    /** Landroid/content/res/ColorStateList; */
    public Object itemIconTintList;
    /** Landroid/graphics/PorterDuff$Mode; */
    public Object itemIconTintMode;
    public int itemId;
    public String itemListenerMethodName;
    public int itemNumericModifiers;
    public char itemNumericShortcut;
    public int itemShowAsAction;
    /** Ljava/lang/CharSequence; */
    public Object itemTitle;
    /** Ljava/lang/CharSequence; */
    public Object itemTitleCondensed;
    /** Ljava/lang/CharSequence; */
    public Object itemTooltipText;
    public boolean itemVisible;
    /** Landroid/view/Menu; */
    public Object menu;
    /** Landroidx/appcompat/view/SupportMenuInflater; */
    public Object this$0;

    /** <init>(Landroidx/appcompat/view/SupportMenuInflater;Landroid/view/Menu;)V */
    public static void initialize(Object self, Object arg1, Object arg2) throws Throwable {
        int iA1 = 0;
        ((api.androidx.appcompat.view.SupportMenuInflater$MenuState) self).this$0 = arg1;
        ((api.java.lang.Object) self).$init();
        iA1 = 0;
        arg1 = null;
        ((api.androidx.appcompat.view.SupportMenuInflater$MenuState) self).itemIconTintList = arg1;
        ((api.androidx.appcompat.view.SupportMenuInflater$MenuState) self).itemIconTintMode = arg1;
        ((api.androidx.appcompat.view.SupportMenuInflater$MenuState) self).menu = arg2;
        ((api.androidx.appcompat.view.SupportMenuInflater$MenuState) self).resetGroup();
        return;
    }

    /** getShortcut(Ljava/lang/String;)C */
    public static int getShortcut(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int i0 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = 0;
                    o0 = null;
                    if (arg1 != null) { block = 2; continue; }
                case 1:
                    return i0;
                case 2:
                    iA1 = ((api.java.lang.String) arg1).charAt(i0);
                    return iA1;
            }
        }
    }

    /** newInstance(Ljava/lang/String;[Ljava/lang/Class;[Ljava/lang/Object;)Ljava/lang/Object; */
    public static Object newInstance(Object self, Object arg1, Object arg2, Object arg3) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0, i1 = 0, iA1 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    try {
                        o0 = ((api.androidx.appcompat.view.SupportMenuInflater$MenuState) self).this$0;
                        o0 = ((api.androidx.appcompat.view.SupportMenuInflater) o0).mContext;
                        o0 = ((api.android.content.Context) o0).getClassLoader();
                        i1 = 0;
                        o1 = null;
                        o0 = api.java.lang.Class.forName(arg1, i1, o0);
                        arg2 = ((api.java.lang.Class) o0).getConstructor(arg2);
                        i0 = 1;
                        ((api.java.lang.reflect.AccessibleObject) arg2).setAccessible(i0);
                        arg1 = ((api.java.lang.reflect.Constructor) arg2).newInstance(arg3);
                    } catch (caught.api.java.lang.Exception error) {
                        caughtError = error;
                        block = 2; continue;
                    }
                case 1:
                    return arg1;
                case 2:
                    arg2 = caughtError;
                    arg3 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) arg3).$init();
                    o0 = "Cannot instantiate class: ";
                    ((api.java.lang.StringBuilder) arg3).append(o0);
                    ((api.java.lang.StringBuilder) arg3).append(arg1);
                    arg1 = ((api.java.lang.StringBuilder) arg3).$toString();
                    arg3 = "SupportMenuInflater";
                    api.io.sentry.android.core.SentryLogcatAdapter.g(arg3, arg1, arg2);
                    iA1 = 0;
                    arg1 = null;
                    return arg1;
            }
        }
    }

    /** setItem(Landroid/view/MenuItem;)V */
    public static void setItem(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o4 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.androidx.appcompat.view.SupportMenuInflater$MenuState) self).itemChecked;
                    o0 = ((api.android.view.MenuItem) arg1).setChecked(i0);
                    i1 = ((api.androidx.appcompat.view.SupportMenuInflater$MenuState) self).itemVisible;
                    o0 = ((api.android.view.MenuItem) o0).setVisible(i1);
                    i1 = ((api.androidx.appcompat.view.SupportMenuInflater$MenuState) self).itemEnabled;
                    o0 = ((api.android.view.MenuItem) o0).setEnabled(i1);
                    i1 = ((api.androidx.appcompat.view.SupportMenuInflater$MenuState) self).itemCheckable;
                    i2 = 0;
                    o2 = null;
                    i3 = 1;
                    if (i1 < i3) { block = 2; continue; }
                case 1:
                    i1 = i3;
                    block = 3; continue;
                case 2:
                    i1 = i2;
                case 3:
                    o0 = ((api.android.view.MenuItem) o0).setCheckable(i1);
                    o1 = ((api.androidx.appcompat.view.SupportMenuInflater$MenuState) self).itemTitleCondensed;
                    o0 = ((api.android.view.MenuItem) o0).setTitleCondensed(o1);
                    i1 = ((api.androidx.appcompat.view.SupportMenuInflater$MenuState) self).itemIconResId;
                    ((api.android.view.MenuItem) o0).setIcon(i1);
                    i0 = ((api.androidx.appcompat.view.SupportMenuInflater$MenuState) self).itemShowAsAction;
                    if (i0 < 0) { block = 5; continue; }
                case 4:
                    ((api.android.view.MenuItem) arg1).setShowAsAction(i0);
                case 5:
                    o0 = ((api.androidx.appcompat.view.SupportMenuInflater$MenuState) self).itemListenerMethodName;
                    if (o0 == null) { block = 9; continue; }
                case 6:
                    o0 = ((api.androidx.appcompat.view.SupportMenuInflater$MenuState) self).this$0;
                    o0 = ((api.androidx.appcompat.view.SupportMenuInflater) o0).mContext;
                    i0 = ((api.android.content.Context) o0).isRestricted();
                    if (i0 != 0) { block = 8; continue; }
                case 7:
                    o0 = api.androidx.appcompat.view.SupportMenuInflater$InflatedOnMenuItemClickListener.$allocate();
                    o1 = ((api.androidx.appcompat.view.SupportMenuInflater$MenuState) self).this$0;
                    o1 = ((api.androidx.appcompat.view.SupportMenuInflater) o1).getRealOwner();
                    o4 = ((api.androidx.appcompat.view.SupportMenuInflater$MenuState) self).itemListenerMethodName;
                    ((api.androidx.appcompat.view.SupportMenuInflater$InflatedOnMenuItemClickListener) o0).$init(o1, o4);
                    ((api.android.view.MenuItem) arg1).setOnMenuItemClickListener(o0);
                    block = 9; continue;
                case 8:
                    arg1 = api.java.lang.IllegalStateException.$allocate();
                    o0 = "The android:onClick attribute cannot be used within a restricted context";
                    ((api.java.lang.IllegalStateException) arg1).$init(o0);
                    throw (Throwable) arg1;
                case 9:
                    i0 = ((api.androidx.appcompat.view.SupportMenuInflater$MenuState) self).itemCheckable;
                    i1 = 2;
                    if (i0 < i1) { block = 14; continue; }
                case 10:
                    i0 = (arg1 instanceof api.androidx.appcompat.view.menu.MenuItemImpl ? 1 : 0);
                    if (i0 == 0) { block = 12; continue; }
                case 11:
                    o0 = arg1;
                    o0 = bridge.Runtime.cast(o0, api.androidx.appcompat.view.menu.MenuItemImpl.class);
                    ((api.androidx.appcompat.view.menu.MenuItemImpl) o0).setExclusiveCheckable(i3);
                    block = 14; continue;
                case 12:
                    i0 = (arg1 instanceof api.androidx.appcompat.view.menu.MenuItemWrapperICS ? 1 : 0);
                    if (i0 == 0) { block = 14; continue; }
                case 13:
                    o0 = arg1;
                    o0 = bridge.Runtime.cast(o0, api.androidx.appcompat.view.menu.MenuItemWrapperICS.class);
                    ((api.androidx.appcompat.view.menu.MenuItemWrapperICS) o0).setExclusiveCheckable(i3);
                case 14:
                    o0 = ((api.androidx.appcompat.view.SupportMenuInflater$MenuState) self).itemActionViewClassName;
                    if (o0 == null) { block = 16; continue; }
                case 15:
                    o1 = api.androidx.appcompat.view.SupportMenuInflater.ACTION_VIEW_CONSTRUCTOR_SIGNATURE;
                    o2 = ((api.androidx.appcompat.view.SupportMenuInflater$MenuState) self).this$0;
                    o2 = ((api.androidx.appcompat.view.SupportMenuInflater) o2).mActionViewConstructorArguments;
                    o0 = ((api.androidx.appcompat.view.SupportMenuInflater$MenuState) self).newInstance(o0, o1, o2);
                    o0 = bridge.Runtime.cast(o0, api.android.view.View.class);
                    ((api.android.view.MenuItem) arg1).setActionView(o0);
                    i2 = i3;
                case 16:
                    i0 = ((api.androidx.appcompat.view.SupportMenuInflater$MenuState) self).itemActionViewLayout;
                    if (i0 <= 0) { block = 20; continue; }
                case 17:
                    if (i2 != 0) { block = 19; continue; }
                case 18:
                    ((api.android.view.MenuItem) arg1).setActionView(i0);
                    block = 20; continue;
                case 19:
                    o0 = "SupportMenuInflater";
                    o1 = "Ignoring attribute \'itemActionViewLayout\'. Action view already specified.";
                    api.io.sentry.android.core.SentryLogcatAdapter.f(o0, o1);
                case 20:
                    o0 = ((api.androidx.appcompat.view.SupportMenuInflater$MenuState) self).itemActionProvider;
                    if (o0 == null) { block = 22; continue; }
                case 21:
                    api.androidx.core.view.MenuItemCompat.setActionProvider(arg1, o0);
                case 22:
                    o0 = ((api.androidx.appcompat.view.SupportMenuInflater$MenuState) self).itemContentDescription;
                    api.androidx.core.view.MenuItemCompat.setContentDescription(arg1, o0);
                    o0 = ((api.androidx.appcompat.view.SupportMenuInflater$MenuState) self).itemTooltipText;
                    api.androidx.core.view.MenuItemCompat.setTooltipText(arg1, o0);
                    i0 = ((api.androidx.appcompat.view.SupportMenuInflater$MenuState) self).itemAlphabeticShortcut;
                    i1 = ((api.androidx.appcompat.view.SupportMenuInflater$MenuState) self).itemAlphabeticModifiers;
                    api.androidx.core.view.MenuItemCompat.setAlphabeticShortcut(arg1, i0, i1);
                    i0 = ((api.androidx.appcompat.view.SupportMenuInflater$MenuState) self).itemNumericShortcut;
                    i1 = ((api.androidx.appcompat.view.SupportMenuInflater$MenuState) self).itemNumericModifiers;
                    api.androidx.core.view.MenuItemCompat.setNumericShortcut(arg1, i0, i1);
                    o0 = ((api.androidx.appcompat.view.SupportMenuInflater$MenuState) self).itemIconTintMode;
                    if (o0 == null) { block = 24; continue; }
                case 23:
                    api.androidx.core.view.MenuItemCompat.setIconTintMode(arg1, o0);
                case 24:
                    o0 = ((api.androidx.appcompat.view.SupportMenuInflater$MenuState) self).itemIconTintList;
                    if (o0 == null) { block = 26; continue; }
                case 25:
                    api.androidx.core.view.MenuItemCompat.setIconTintList(arg1, o0);
                case 26:
                    return;
            }
        }
    }

    /** addItem()V */
    public static void addItem(Object self) throws Throwable {
        Object o0 = null, o4 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0;
        i0 = 1;
        ((api.androidx.appcompat.view.SupportMenuInflater$MenuState) self).itemAdded = i0;
        o0 = ((api.androidx.appcompat.view.SupportMenuInflater$MenuState) self).menu;
        i1 = ((api.androidx.appcompat.view.SupportMenuInflater$MenuState) self).groupId;
        i2 = ((api.androidx.appcompat.view.SupportMenuInflater$MenuState) self).itemId;
        i3 = ((api.androidx.appcompat.view.SupportMenuInflater$MenuState) self).itemCategoryOrder;
        o4 = ((api.androidx.appcompat.view.SupportMenuInflater$MenuState) self).itemTitle;
        o0 = ((api.android.view.Menu) o0).add(i1, i2, i3, o4);
        ((api.androidx.appcompat.view.SupportMenuInflater$MenuState) self).setItem(o0);
        return;
    }

    /** addSubMenuItem()Landroid/view/SubMenu; */
    public static Object addSubMenuItem(Object self) throws Throwable {
        Object o0 = null, o1 = null, o4 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0;
        i0 = 1;
        ((api.androidx.appcompat.view.SupportMenuInflater$MenuState) self).itemAdded = i0;
        o0 = ((api.androidx.appcompat.view.SupportMenuInflater$MenuState) self).menu;
        i1 = ((api.androidx.appcompat.view.SupportMenuInflater$MenuState) self).groupId;
        i2 = ((api.androidx.appcompat.view.SupportMenuInflater$MenuState) self).itemId;
        i3 = ((api.androidx.appcompat.view.SupportMenuInflater$MenuState) self).itemCategoryOrder;
        o4 = ((api.androidx.appcompat.view.SupportMenuInflater$MenuState) self).itemTitle;
        o0 = ((api.android.view.Menu) o0).addSubMenu(i1, i2, i3, o4);
        o1 = ((api.android.view.SubMenu) o0).getItem();
        ((api.androidx.appcompat.view.SupportMenuInflater$MenuState) self).setItem(o1);
        return o0;
    }

    /** hasAddedItem()Z */
    public static int hasAddedItem(Object self) throws Throwable {
        int i0 = 0;
        i0 = ((api.androidx.appcompat.view.SupportMenuInflater$MenuState) self).itemAdded;
        return i0;
    }

    /** readGroup(Landroid/util/AttributeSet;)V */
    public static void readGroup(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0, i1 = 0;
        o0 = ((api.androidx.appcompat.view.SupportMenuInflater$MenuState) self).this$0;
        o0 = ((api.androidx.appcompat.view.SupportMenuInflater) o0).mContext;
        o1 = api.androidx.appcompat.R$styleable.MenuGroup;
        arg1 = ((api.android.content.Context) o0).obtainStyledAttributes(arg1, o1);
        i0 = api.androidx.appcompat.R$styleable.MenuGroup_android_id;
        i1 = 0;
        o1 = null;
        i0 = ((api.android.content.res.TypedArray) arg1).getResourceId(i0, i1);
        ((api.androidx.appcompat.view.SupportMenuInflater$MenuState) self).groupId = i0;
        i0 = api.androidx.appcompat.R$styleable.MenuGroup_android_menuCategory;
        i0 = ((api.android.content.res.TypedArray) arg1).getInt(i0, i1);
        ((api.androidx.appcompat.view.SupportMenuInflater$MenuState) self).groupCategory = i0;
        i0 = api.androidx.appcompat.R$styleable.MenuGroup_android_orderInCategory;
        i0 = ((api.android.content.res.TypedArray) arg1).getInt(i0, i1);
        ((api.androidx.appcompat.view.SupportMenuInflater$MenuState) self).groupOrder = i0;
        i0 = api.androidx.appcompat.R$styleable.MenuGroup_android_checkableBehavior;
        i0 = ((api.android.content.res.TypedArray) arg1).getInt(i0, i1);
        ((api.androidx.appcompat.view.SupportMenuInflater$MenuState) self).groupCheckable = i0;
        i0 = api.androidx.appcompat.R$styleable.MenuGroup_android_visible;
        i1 = 1;
        i0 = ((api.android.content.res.TypedArray) arg1).getBoolean(i0, i1);
        ((api.androidx.appcompat.view.SupportMenuInflater$MenuState) self).groupVisible = i0;
        i0 = api.androidx.appcompat.R$styleable.MenuGroup_android_enabled;
        i0 = ((api.android.content.res.TypedArray) arg1).getBoolean(i0, i1);
        ((api.androidx.appcompat.view.SupportMenuInflater$MenuState) self).groupEnabled = i0;
        ((api.android.content.res.TypedArray) arg1).recycle();
        return;
    }

    /** readItem(Landroid/util/AttributeSet;)V */
    public static void readItem(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, i4 = 0, i5 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.appcompat.view.SupportMenuInflater$MenuState) self).this$0;
                    o0 = ((api.androidx.appcompat.view.SupportMenuInflater) o0).mContext;
                    o1 = api.androidx.appcompat.R$styleable.MenuItem;
                    arg1 = api.androidx.appcompat.widget.TintTypedArray.obtainStyledAttributes(o0, arg1, o1);
                    i0 = api.androidx.appcompat.R$styleable.MenuItem_android_id;
                    i1 = 0;
                    o1 = null;
                    i0 = ((api.androidx.appcompat.widget.TintTypedArray) arg1).getResourceId(i0, i1);
                    ((api.androidx.appcompat.view.SupportMenuInflater$MenuState) self).itemId = i0;
                    i0 = api.androidx.appcompat.R$styleable.MenuItem_android_menuCategory;
                    i2 = ((api.androidx.appcompat.view.SupportMenuInflater$MenuState) self).groupCategory;
                    i0 = ((api.androidx.appcompat.widget.TintTypedArray) arg1).getInt(i0, i2);
                    i2 = api.androidx.appcompat.R$styleable.MenuItem_android_orderInCategory;
                    i3 = ((api.androidx.appcompat.view.SupportMenuInflater$MenuState) self).groupOrder;
                    i2 = ((api.androidx.appcompat.widget.TintTypedArray) arg1).getInt(i2, i3);
                    i3 = -65536;
                    i0 = i0 & i3;
                    i3 = 65535;
                    i2 = i2 & i3;
                    i0 = i0 | i2;
                    ((api.androidx.appcompat.view.SupportMenuInflater$MenuState) self).itemCategoryOrder = i0;
                    i0 = api.androidx.appcompat.R$styleable.MenuItem_android_title;
                    o0 = ((api.androidx.appcompat.widget.TintTypedArray) arg1).getText(i0);
                    ((api.androidx.appcompat.view.SupportMenuInflater$MenuState) self).itemTitle = o0;
                    i0 = api.androidx.appcompat.R$styleable.MenuItem_android_titleCondensed;
                    o0 = ((api.androidx.appcompat.widget.TintTypedArray) arg1).getText(i0);
                    ((api.androidx.appcompat.view.SupportMenuInflater$MenuState) self).itemTitleCondensed = o0;
                    i0 = api.androidx.appcompat.R$styleable.MenuItem_android_icon;
                    i0 = ((api.androidx.appcompat.widget.TintTypedArray) arg1).getResourceId(i0, i1);
                    ((api.androidx.appcompat.view.SupportMenuInflater$MenuState) self).itemIconResId = i0;
                    i0 = api.androidx.appcompat.R$styleable.MenuItem_android_alphabeticShortcut;
                    o0 = ((api.androidx.appcompat.widget.TintTypedArray) arg1).getString(i0);
                    i0 = ((api.androidx.appcompat.view.SupportMenuInflater$MenuState) self).getShortcut(o0);
                    ((api.androidx.appcompat.view.SupportMenuInflater$MenuState) self).itemAlphabeticShortcut = i0;
                    i0 = api.androidx.appcompat.R$styleable.MenuItem_alphabeticModifiers;
                    i2 = 4096;
                    i0 = ((api.androidx.appcompat.widget.TintTypedArray) arg1).getInt(i0, i2);
                    ((api.androidx.appcompat.view.SupportMenuInflater$MenuState) self).itemAlphabeticModifiers = i0;
                    i0 = api.androidx.appcompat.R$styleable.MenuItem_android_numericShortcut;
                    o0 = ((api.androidx.appcompat.widget.TintTypedArray) arg1).getString(i0);
                    i0 = ((api.androidx.appcompat.view.SupportMenuInflater$MenuState) self).getShortcut(o0);
                    ((api.androidx.appcompat.view.SupportMenuInflater$MenuState) self).itemNumericShortcut = i0;
                    i0 = api.androidx.appcompat.R$styleable.MenuItem_numericModifiers;
                    i0 = ((api.androidx.appcompat.widget.TintTypedArray) arg1).getInt(i0, i2);
                    ((api.androidx.appcompat.view.SupportMenuInflater$MenuState) self).itemNumericModifiers = i0;
                    i0 = api.androidx.appcompat.R$styleable.MenuItem_android_checkable;
                    i0 = ((api.androidx.appcompat.widget.TintTypedArray) arg1).hasValue(i0);
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    i0 = api.androidx.appcompat.R$styleable.MenuItem_android_checkable;
                    i0 = ((api.androidx.appcompat.widget.TintTypedArray) arg1).getBoolean(i0, i1);
                    ((api.androidx.appcompat.view.SupportMenuInflater$MenuState) self).itemCheckable = i0;
                    block = 3; continue;
                case 2:
                    i0 = ((api.androidx.appcompat.view.SupportMenuInflater$MenuState) self).groupCheckable;
                    ((api.androidx.appcompat.view.SupportMenuInflater$MenuState) self).itemCheckable = i0;
                case 3:
                    i0 = api.androidx.appcompat.R$styleable.MenuItem_android_checked;
                    i0 = ((api.androidx.appcompat.widget.TintTypedArray) arg1).getBoolean(i0, i1);
                    ((api.androidx.appcompat.view.SupportMenuInflater$MenuState) self).itemChecked = i0;
                    i0 = api.androidx.appcompat.R$styleable.MenuItem_android_visible;
                    i2 = ((api.androidx.appcompat.view.SupportMenuInflater$MenuState) self).groupVisible;
                    i0 = ((api.androidx.appcompat.widget.TintTypedArray) arg1).getBoolean(i0, i2);
                    ((api.androidx.appcompat.view.SupportMenuInflater$MenuState) self).itemVisible = i0;
                    i0 = api.androidx.appcompat.R$styleable.MenuItem_android_enabled;
                    i2 = ((api.androidx.appcompat.view.SupportMenuInflater$MenuState) self).groupEnabled;
                    i0 = ((api.androidx.appcompat.widget.TintTypedArray) arg1).getBoolean(i0, i2);
                    ((api.androidx.appcompat.view.SupportMenuInflater$MenuState) self).itemEnabled = i0;
                    i0 = api.androidx.appcompat.R$styleable.MenuItem_showAsAction;
                    i2 = -1;
                    i0 = ((api.androidx.appcompat.widget.TintTypedArray) arg1).getInt(i0, i2);
                    ((api.androidx.appcompat.view.SupportMenuInflater$MenuState) self).itemShowAsAction = i0;
                    i0 = api.androidx.appcompat.R$styleable.MenuItem_android_onClick;
                    o0 = ((api.androidx.appcompat.widget.TintTypedArray) arg1).getString(i0);
                    ((api.androidx.appcompat.view.SupportMenuInflater$MenuState) self).itemListenerMethodName = o0;
                    i0 = api.androidx.appcompat.R$styleable.MenuItem_actionLayout;
                    i0 = ((api.androidx.appcompat.widget.TintTypedArray) arg1).getResourceId(i0, i1);
                    ((api.androidx.appcompat.view.SupportMenuInflater$MenuState) self).itemActionViewLayout = i0;
                    i0 = api.androidx.appcompat.R$styleable.MenuItem_actionViewClass;
                    o0 = ((api.androidx.appcompat.widget.TintTypedArray) arg1).getString(i0);
                    ((api.androidx.appcompat.view.SupportMenuInflater$MenuState) self).itemActionViewClassName = o0;
                    i0 = api.androidx.appcompat.R$styleable.MenuItem_actionProviderClass;
                    o0 = ((api.androidx.appcompat.widget.TintTypedArray) arg1).getString(i0);
                    ((api.androidx.appcompat.view.SupportMenuInflater$MenuState) self).itemActionProviderClassName = o0;
                    if (o0 == null) { block = 5; continue; }
                case 4:
                    i3 = 1;
                    block = 6; continue;
                case 5:
                    i3 = i1;
                case 6:
                    i4 = 0;
                    o4 = null;
                    if (i3 == 0) { block = 10; continue; }
                case 7:
                    i5 = ((api.androidx.appcompat.view.SupportMenuInflater$MenuState) self).itemActionViewLayout;
                    if (i5 != 0) { block = 10; continue; }
                case 8:
                    o5 = ((api.androidx.appcompat.view.SupportMenuInflater$MenuState) self).itemActionViewClassName;
                    if (o5 != null) { block = 10; continue; }
                case 9:
                    o3 = api.androidx.appcompat.view.SupportMenuInflater.ACTION_PROVIDER_CONSTRUCTOR_SIGNATURE;
                    o5 = ((api.androidx.appcompat.view.SupportMenuInflater$MenuState) self).this$0;
                    o5 = ((api.androidx.appcompat.view.SupportMenuInflater) o5).mActionProviderConstructorArguments;
                    o0 = ((api.androidx.appcompat.view.SupportMenuInflater$MenuState) self).newInstance(o0, o3, o5);
                    o0 = bridge.Runtime.cast(o0, api.androidx.core.view.ActionProvider.class);
                    ((api.androidx.appcompat.view.SupportMenuInflater$MenuState) self).itemActionProvider = o0;
                    block = 13; continue;
                case 10:
                    if (i3 == 0) { block = 12; continue; }
                case 11:
                    o0 = "SupportMenuInflater";
                    o3 = "Ignoring attribute \'actionProviderClass\'. Action view already specified.";
                    api.io.sentry.android.core.SentryLogcatAdapter.f(o0, o3);
                case 12:
                    ((api.androidx.appcompat.view.SupportMenuInflater$MenuState) self).itemActionProvider = o4;
                case 13:
                    i0 = api.androidx.appcompat.R$styleable.MenuItem_contentDescription;
                    o0 = ((api.androidx.appcompat.widget.TintTypedArray) arg1).getText(i0);
                    ((api.androidx.appcompat.view.SupportMenuInflater$MenuState) self).itemContentDescription = o0;
                    i0 = api.androidx.appcompat.R$styleable.MenuItem_tooltipText;
                    o0 = ((api.androidx.appcompat.widget.TintTypedArray) arg1).getText(i0);
                    ((api.androidx.appcompat.view.SupportMenuInflater$MenuState) self).itemTooltipText = o0;
                    i0 = api.androidx.appcompat.R$styleable.MenuItem_iconTintMode;
                    i0 = ((api.androidx.appcompat.widget.TintTypedArray) arg1).hasValue(i0);
                    if (i0 == 0) { block = 15; continue; }
                case 14:
                    i0 = api.androidx.appcompat.R$styleable.MenuItem_iconTintMode;
                    i0 = ((api.androidx.appcompat.widget.TintTypedArray) arg1).getInt(i0, i2);
                    o2 = ((api.androidx.appcompat.view.SupportMenuInflater$MenuState) self).itemIconTintMode;
                    o0 = api.androidx.appcompat.widget.DrawableUtils.parseTintMode(i0, o2);
                    ((api.androidx.appcompat.view.SupportMenuInflater$MenuState) self).itemIconTintMode = o0;
                    block = 16; continue;
                case 15:
                    ((api.androidx.appcompat.view.SupportMenuInflater$MenuState) self).itemIconTintMode = o4;
                case 16:
                    i0 = api.androidx.appcompat.R$styleable.MenuItem_iconTint;
                    i0 = ((api.androidx.appcompat.widget.TintTypedArray) arg1).hasValue(i0);
                    if (i0 == 0) { block = 18; continue; }
                case 17:
                    i0 = api.androidx.appcompat.R$styleable.MenuItem_iconTint;
                    o0 = ((api.androidx.appcompat.widget.TintTypedArray) arg1).getColorStateList(i0);
                    ((api.androidx.appcompat.view.SupportMenuInflater$MenuState) self).itemIconTintList = o0;
                    block = 19; continue;
                case 18:
                    ((api.androidx.appcompat.view.SupportMenuInflater$MenuState) self).itemIconTintList = o4;
                case 19:
                    ((api.androidx.appcompat.widget.TintTypedArray) arg1).recycle();
                    ((api.androidx.appcompat.view.SupportMenuInflater$MenuState) self).itemAdded = i1;
                    return;
            }
        }
    }

    /** resetGroup()V */
    public static void resetGroup(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        i0 = 0;
        o0 = null;
        ((api.androidx.appcompat.view.SupportMenuInflater$MenuState) self).groupId = i0;
        ((api.androidx.appcompat.view.SupportMenuInflater$MenuState) self).groupCategory = i0;
        ((api.androidx.appcompat.view.SupportMenuInflater$MenuState) self).groupOrder = i0;
        ((api.androidx.appcompat.view.SupportMenuInflater$MenuState) self).groupCheckable = i0;
        i0 = 1;
        ((api.androidx.appcompat.view.SupportMenuInflater$MenuState) self).groupVisible = i0;
        ((api.androidx.appcompat.view.SupportMenuInflater$MenuState) self).groupEnabled = i0;
        return;
    }
}
