package lowered.androidx.appcompat.view;

/** androidx.appcompat.view.ActionBarPolicy */
public final class ActionBarPolicy {
    /** Landroid/content/Context; */
    public Object mContext;

    /** <init>(Landroid/content/Context;)V */
    public static void initialize(Object self, Object arg1) throws Throwable {
        ((api.java.lang.Object) self).$init();
        ((api.androidx.appcompat.view.ActionBarPolicy) self).mContext = arg1;
        return;
    }

    /** get(Landroid/content/Context;)Landroidx/appcompat/view/ActionBarPolicy; */
    public static Object get(Object arg1) throws Throwable {
        Object o0 = null;
        o0 = api.androidx.appcompat.view.ActionBarPolicy.$allocate();
        ((api.androidx.appcompat.view.ActionBarPolicy) o0).$init(arg1);
        return o0;
    }

    /** enableHomeButtonByDefault()Z */
    public static int enableHomeButtonByDefault(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.appcompat.view.ActionBarPolicy) self).mContext;
                    o0 = ((api.android.content.Context) o0).getApplicationInfo();
                    i0 = ((api.android.content.pm.ApplicationInfo) o0).targetSdkVersion;
                    i1 = 14;
                    if (i0 >= i1) { block = 2; continue; }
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

    /** getEmbeddedMenuWidthLimit()I */
    public static int getEmbeddedMenuWidthLimit(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        o0 = ((api.androidx.appcompat.view.ActionBarPolicy) self).mContext;
        o0 = ((api.android.content.Context) o0).getResources();
        o0 = ((api.android.content.res.Resources) o0).getDisplayMetrics();
        i0 = ((api.android.util.DisplayMetrics) o0).widthPixels;
        i0 = i0 / 2;
        return i0;
    }

    /** getMaxActionButtons()I */
    public static int getMaxActionButtons(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.appcompat.view.ActionBarPolicy) self).mContext;
                    o0 = ((api.android.content.Context) o0).getResources();
                    o0 = ((api.android.content.res.Resources) o0).getConfiguration();
                    i1 = ((api.android.content.res.Configuration) o0).screenWidthDp;
                    i2 = ((api.android.content.res.Configuration) o0).screenHeightDp;
                    i0 = ((api.android.content.res.Configuration) o0).smallestScreenWidthDp;
                    i3 = 600;
                    if (i0 > i3) { block = 17; continue; }
                case 1:
                    if (i1 > i3) { block = 17; continue; }
                case 2:
                    i0 = 720;
                    i3 = 960;
                    if (i1 <= i3) { block = 4; continue; }
                case 3:
                    if (i2 > i0) { block = 17; continue; }
                case 4:
                    if (i1 <= i0) { block = 7; continue; }
                case 5:
                    if (i2 <= i3) { block = 7; continue; }
                case 6:
                    block = 17; continue;
                case 7:
                    i0 = 500;
                    if (i1 >= i0) { block = 16; continue; }
                case 8:
                    i0 = 480;
                    i3 = 640;
                    if (i1 <= i3) { block = 10; continue; }
                case 9:
                    if (i2 > i0) { block = 16; continue; }
                case 10:
                    if (i1 <= i0) { block = 13; continue; }
                case 11:
                    if (i2 <= i3) { block = 13; continue; }
                case 12:
                    block = 16; continue;
                case 13:
                    i0 = 360;
                    if (i1 < i0) { block = 15; continue; }
                case 14:
                    i0 = 3;
                    return i0;
                case 15:
                    i0 = 2;
                    return i0;
                case 16:
                    i0 = 4;
                    return i0;
                case 17:
                    i0 = 5;
                    return i0;
            }
        }
    }

    /** getStackedTabMaxWidth()I */
    public static int getStackedTabMaxWidth(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0, i1 = 0;
        o0 = ((api.androidx.appcompat.view.ActionBarPolicy) self).mContext;
        o0 = ((api.android.content.Context) o0).getResources();
        i1 = api.androidx.appcompat.R$dimen.abc_action_bar_stacked_tab_max_width;
        i0 = ((api.android.content.res.Resources) o0).getDimensionPixelSize(i1);
        return i0;
    }

    /** getTabContainerHeight()I */
    public static int getTabContainerHeight(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null;
        int i1 = 0, i2 = 0, i3 = 0, i4 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.appcompat.view.ActionBarPolicy) self).mContext;
                    o1 = api.androidx.appcompat.R$styleable.ActionBar;
                    i2 = api.androidx.appcompat.R$attr.actionBarStyle;
                    i3 = 0;
                    o3 = null;
                    i4 = 0;
                    o4 = null;
                    o0 = ((api.android.content.Context) o0).obtainStyledAttributes(o3, o1, i2, i4);
                    i1 = api.androidx.appcompat.R$styleable.ActionBar_height;
                    i1 = ((api.android.content.res.TypedArray) o0).getLayoutDimension(i1, i4);
                    o2 = ((api.androidx.appcompat.view.ActionBarPolicy) self).mContext;
                    o2 = ((api.android.content.Context) o2).getResources();
                    i3 = ((api.androidx.appcompat.view.ActionBarPolicy) self).hasEmbeddedTabs();
                    if (i3 != 0) { block = 2; continue; }
                case 1:
                    i3 = api.androidx.appcompat.R$dimen.abc_action_bar_stacked_max_height;
                    i2 = ((api.android.content.res.Resources) o2).getDimensionPixelSize(i3);
                    i1 = api.java.lang.Math.min(i1, i2);
                case 2:
                    ((api.android.content.res.TypedArray) o0).recycle();
                    return i1;
            }
        }
    }

    /** hasEmbeddedTabs()Z */
    public static int hasEmbeddedTabs(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0, i1 = 0;
        o0 = ((api.androidx.appcompat.view.ActionBarPolicy) self).mContext;
        o0 = ((api.android.content.Context) o0).getResources();
        i1 = api.androidx.appcompat.R$bool.abc_action_bar_embed_tabs;
        i0 = ((api.android.content.res.Resources) o0).getBoolean(i1);
        return i0;
    }

    /** showsOverflowMenuButton()Z */
    public static int showsOverflowMenuButton(Object self) throws Throwable {
        int i0 = 0;
        i0 = 1;
        return i0;
    }
}
