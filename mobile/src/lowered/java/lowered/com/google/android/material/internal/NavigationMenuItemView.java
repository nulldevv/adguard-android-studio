package lowered.com.google.android.material.internal;

/** NavigationMenuItemView.java (com.google.android.material.internal.NavigationMenuItemView) */
public final class NavigationMenuItemView {
    /** [I */
    public static int[] CHECKED_STATE_SET;
    /** Landroidx/core/view/AccessibilityDelegateCompat; */
    public Object accessibilityDelegate;
    /** Landroid/widget/FrameLayout; */
    public Object actionArea;
    public boolean checkable;
    /** Landroid/graphics/drawable/Drawable; */
    public Object emptyDrawable;
    public boolean hasIconTintList;
    public int iconSize;
    /** Landroid/content/res/ColorStateList; */
    public Object iconTintList;
    /** Landroidx/appcompat/view/menu/MenuItemImpl; */
    public Object itemData;
    public boolean needsEmptyIcon;
    /** Landroid/widget/CheckedTextView; */
    public Object textView;

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        Object o0 = null;
        int i0 = 0;
        i0 = 0x10100a0;
        o0 = new int[] {i0};
        api.com.google.android.material.internal.NavigationMenuItemView.CHECKED_STATE_SET = o0;
        return;
    }

    /** <init>(Landroid/content/Context;)V */
    public static void initialize(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        i0 = 0;
        o0 = null;
        ((api.com.google.android.material.internal.NavigationMenuItemView) self).$init(arg1, o0);
        return;
    }

    /** <init>(Landroid/content/Context;Landroid/util/AttributeSet;)V */
    public static void initialize$2(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        i0 = 0;
        o0 = null;
        ((api.com.google.android.material.internal.NavigationMenuItemView) self).$init(arg1, arg2, i0);
        return;
    }

    /** <init>(Landroid/content/Context;Landroid/util/AttributeSet;I)V */
    public static void initialize$3(Object self, Object arg1, Object arg2, int arg3) throws Throwable {
        Object oA3 = null;
        int i0 = 0, i1 = 0, iA1 = 0;
        ((api.com.google.android.material.internal.ForegroundLinearLayout) self).$init(arg1, arg2, arg3);
        arg2 = api.com.google.android.material.internal.NavigationMenuItemView$1.$allocate();
        ((api.com.google.android.material.internal.NavigationMenuItemView$1) arg2).$init(self);
        ((api.com.google.android.material.internal.NavigationMenuItemView) self).accessibilityDelegate = arg2;
        arg3 = 0;
        oA3 = null;
        ((api.androidx.appcompat.widget.LinearLayoutCompat) self).setOrientation(arg3);
        oA3 = api.android.view.LayoutInflater.from(arg1);
        i0 = api.com.google.android.material.R$layout.design_navigation_menu_item;
        i1 = 1;
        ((api.android.view.LayoutInflater) oA3).inflate(i0, self, i1);
        arg1 = ((api.android.content.Context) arg1).getResources();
        arg3 = api.com.google.android.material.R$dimen.design_navigation_icon_size;
        iA1 = ((api.android.content.res.Resources) arg1).getDimensionPixelSize(arg3);
        ((api.com.google.android.material.internal.NavigationMenuItemView) self).setIconSize(iA1);
        iA1 = api.com.google.android.material.R$id.design_menu_item_text;
        arg1 = ((api.android.view.View) self).findViewById(iA1);
        arg1 = bridge.Runtime.cast(arg1, api.android.widget.CheckedTextView.class);
        ((api.com.google.android.material.internal.NavigationMenuItemView) self).textView = arg1;
        ((api.android.view.View) arg1).setDuplicateParentStateEnabled(i1);
        api.androidx.core.view.ViewCompat.setAccessibilityDelegate(arg1, arg2);
        return;
    }

    /** adjustAppearance()V */
    public static void adjustAppearance(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.com.google.android.material.internal.NavigationMenuItemView) self).shouldExpandActionArea();
                    if (i0 == 0) { block = 3; continue; }
                case 1:
                    o0 = ((api.com.google.android.material.internal.NavigationMenuItemView) self).textView;
                    i1 = 8;
                    ((api.android.widget.CheckedTextView) o0).setVisibility(i1);
                    o0 = ((api.com.google.android.material.internal.NavigationMenuItemView) self).actionArea;
                    if (o0 == null) { block = 5; continue; }
                case 2:
                    o0 = ((api.android.view.View) o0).getLayoutParams();
                    o0 = bridge.Runtime.cast(o0, api.androidx.appcompat.widget.LinearLayoutCompat$LayoutParams.class);
                    i1 = -1;
                    ((api.android.widget.LinearLayout$LayoutParams) o0).width = i1;
                    o1 = ((api.com.google.android.material.internal.NavigationMenuItemView) self).actionArea;
                    ((api.android.view.View) o1).setLayoutParams(o0);
                    block = 5; continue;
                case 3:
                    o0 = ((api.com.google.android.material.internal.NavigationMenuItemView) self).textView;
                    i1 = 0;
                    o1 = null;
                    ((api.android.widget.CheckedTextView) o0).setVisibility(i1);
                    o0 = ((api.com.google.android.material.internal.NavigationMenuItemView) self).actionArea;
                    if (o0 == null) { block = 5; continue; }
                case 4:
                    o0 = ((api.android.view.View) o0).getLayoutParams();
                    o0 = bridge.Runtime.cast(o0, api.androidx.appcompat.widget.LinearLayoutCompat$LayoutParams.class);
                    i1 = -2;
                    ((api.android.widget.LinearLayout$LayoutParams) o0).width = i1;
                    o1 = ((api.com.google.android.material.internal.NavigationMenuItemView) self).actionArea;
                    ((api.android.view.View) o1).setLayoutParams(o0);
                case 5:
                    return;
            }
        }
    }

    /** createDefaultBackground()Landroid/graphics/drawable/StateListDrawable; */
    public static Object createDefaultBackground(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.android.util.TypedValue.$allocate();
                    ((api.android.util.TypedValue) o0).$init();
                    o1 = ((api.android.view.View) self).getContext();
                    o1 = ((api.android.content.Context) o1).getTheme();
                    i2 = api.androidx.appcompat.R$attr.colorControlHighlight;
                    i3 = 1;
                    i1 = ((api.android.content.res.Resources$Theme) o1).resolveAttribute(i2, o0, i3);
                    if (i1 == 0) { block = 2; continue; }
                case 1:
                    o1 = api.android.graphics.drawable.StateListDrawable.$allocate();
                    ((api.android.graphics.drawable.StateListDrawable) o1).$init();
                    o2 = api.com.google.android.material.internal.NavigationMenuItemView.CHECKED_STATE_SET;
                    o3 = api.android.graphics.drawable.ColorDrawable.$allocate();
                    i0 = ((api.android.util.TypedValue) o0).data;
                    ((api.android.graphics.drawable.ColorDrawable) o3).$init(i0);
                    ((api.android.graphics.drawable.StateListDrawable) o1).addState(o2, o3);
                    o0 = api.android.view.ViewGroup.EMPTY_STATE_SET;
                    o2 = api.android.graphics.drawable.ColorDrawable.$allocate();
                    i3 = 0;
                    o3 = null;
                    ((api.android.graphics.drawable.ColorDrawable) o2).$init(i3);
                    ((api.android.graphics.drawable.StateListDrawable) o1).addState(o0, o2);
                    return o1;
                case 2:
                    i0 = 0;
                    o0 = null;
                    return o0;
            }
        }
    }

    /** setActionView(Landroid/view/View;)V */
    public static void setActionView(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    if (arg1 == null) { block = 4; continue; }
                case 1:
                    o0 = ((api.com.google.android.material.internal.NavigationMenuItemView) self).actionArea;
                    if (o0 != null) { block = 3; continue; }
                case 2:
                    i0 = api.com.google.android.material.R$id.design_menu_item_action_area_stub;
                    o0 = ((api.android.view.View) self).findViewById(i0);
                    o0 = bridge.Runtime.cast(o0, api.android.view.ViewStub.class);
                    o0 = ((api.android.view.ViewStub) o0).inflate();
                    o0 = bridge.Runtime.cast(o0, api.android.widget.FrameLayout.class);
                    ((api.com.google.android.material.internal.NavigationMenuItemView) self).actionArea = o0;
                case 3:
                    o0 = ((api.com.google.android.material.internal.NavigationMenuItemView) self).actionArea;
                    ((api.android.view.ViewGroup) o0).removeAllViews();
                    o0 = ((api.com.google.android.material.internal.NavigationMenuItemView) self).actionArea;
                    ((api.android.view.ViewGroup) o0).addView(arg1);
                case 4:
                    return;
            }
        }
    }

    /** shouldExpandActionArea()Z */
    public static int shouldExpandActionArea(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.google.android.material.internal.NavigationMenuItemView) self).itemData;
                    o0 = ((api.androidx.appcompat.view.menu.MenuItemImpl) o0).getTitle();
                    if (o0 != null) { block = 4; continue; }
                case 1:
                    o0 = ((api.com.google.android.material.internal.NavigationMenuItemView) self).itemData;
                    o0 = ((api.androidx.appcompat.view.menu.MenuItemImpl) o0).getIcon();
                    if (o0 != null) { block = 4; continue; }
                case 2:
                    o0 = ((api.com.google.android.material.internal.NavigationMenuItemView) self).itemData;
                    o0 = ((api.androidx.appcompat.view.menu.MenuItemImpl) o0).getActionView();
                    if (o0 == null) { block = 4; continue; }
                case 3:
                    i0 = 1;
                    block = 5; continue;
                case 4:
                    i0 = 0;
                    o0 = null;
                case 5:
                    return i0;
            }
        }
    }

    /** getItemData()Landroidx/appcompat/view/menu/MenuItemImpl; */
    public static Object getItemData(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.google.android.material.internal.NavigationMenuItemView) self).itemData;
        return o0;
    }

    /** initialize(Landroidx/appcompat/view/menu/MenuItemImpl;I)V */
    public static void initialize$4(Object self, Object arg1, int arg2) throws Throwable {
        Object oA2 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    ((api.com.google.android.material.internal.NavigationMenuItemView) self).itemData = arg1;
                    arg2 = ((api.androidx.appcompat.view.menu.MenuItemImpl) arg1).getItemId();
                    if (arg2 <= 0) { block = 2; continue; }
                case 1:
                    arg2 = ((api.androidx.appcompat.view.menu.MenuItemImpl) arg1).getItemId();
                    ((api.android.view.View) self).setId(arg2);
                case 2:
                    arg2 = ((api.androidx.appcompat.view.menu.MenuItemImpl) arg1).isVisible();
                    if (arg2 == 0) { block = 4; continue; }
                case 3:
                    arg2 = 0;
                    oA2 = null;
                    block = 5; continue;
                case 4:
                    arg2 = 8;
                case 5:
                    ((api.android.view.View) self).setVisibility(arg2);
                    oA2 = ((api.android.view.View) self).getBackground();
                    if (oA2 != null) { block = 7; continue; }
                case 6:
                    oA2 = ((api.com.google.android.material.internal.NavigationMenuItemView) self).createDefaultBackground();
                    api.androidx.core.view.ViewCompat.setBackground(self, oA2);
                case 7:
                    arg2 = ((api.androidx.appcompat.view.menu.MenuItemImpl) arg1).isCheckable();
                    ((api.com.google.android.material.internal.NavigationMenuItemView) self).setCheckable(arg2);
                    arg2 = ((api.androidx.appcompat.view.menu.MenuItemImpl) arg1).isChecked();
                    ((api.com.google.android.material.internal.NavigationMenuItemView) self).setChecked(arg2);
                    arg2 = ((api.androidx.appcompat.view.menu.MenuItemImpl) arg1).isEnabled();
                    ((api.android.view.View) self).setEnabled(arg2);
                    oA2 = ((api.androidx.appcompat.view.menu.MenuItemImpl) arg1).getTitle();
                    ((api.com.google.android.material.internal.NavigationMenuItemView) self).setTitle(oA2);
                    oA2 = ((api.androidx.appcompat.view.menu.MenuItemImpl) arg1).getIcon();
                    ((api.com.google.android.material.internal.NavigationMenuItemView) self).setIcon(oA2);
                    oA2 = ((api.androidx.appcompat.view.menu.MenuItemImpl) arg1).getActionView();
                    ((api.com.google.android.material.internal.NavigationMenuItemView) self).setActionView(oA2);
                    oA2 = ((api.androidx.appcompat.view.menu.MenuItemImpl) arg1).getContentDescription();
                    ((api.android.view.View) self).setContentDescription(oA2);
                    arg1 = ((api.androidx.appcompat.view.menu.MenuItemImpl) arg1).getTooltipText();
                    api.androidx.appcompat.widget.TooltipCompat.setTooltipText(self, arg1);
                    ((api.com.google.android.material.internal.NavigationMenuItemView) self).adjustAppearance();
                    return;
            }
        }
    }

    /** onCreateDrawableState(I)[I */
    public static Object onCreateDrawableState(Object self, int arg1) throws Throwable {
        Object o0 = null, oA1 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    arg1 = arg1 + 1;
                    oA1 = ((api.android.view.View) self).$parent$onCreateDrawableState(arg1);
                    o0 = ((api.com.google.android.material.internal.NavigationMenuItemView) self).itemData;
                    if (o0 == null) { block = 4; continue; }
                case 1:
                    i0 = ((api.androidx.appcompat.view.menu.MenuItemImpl) o0).isCheckable();
                    if (i0 == 0) { block = 4; continue; }
                case 2:
                    o0 = ((api.com.google.android.material.internal.NavigationMenuItemView) self).itemData;
                    i0 = ((api.androidx.appcompat.view.menu.MenuItemImpl) o0).isChecked();
                    if (i0 == 0) { block = 4; continue; }
                case 3:
                    o0 = api.com.google.android.material.internal.NavigationMenuItemView.CHECKED_STATE_SET;
                    api.android.view.View.mergeDrawableStates(oA1, o0);
                case 4:
                    return oA1;
            }
        }
    }

    /** prefersCondensedTitle()Z */
    public static int prefersCondensedTitle(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        i0 = 0;
        o0 = null;
        return i0;
    }

    /** recycle()V */
    public static void recycle(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        int i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.google.android.material.internal.NavigationMenuItemView) self).actionArea;
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    ((api.android.view.ViewGroup) o0).removeAllViews();
                case 2:
                    o0 = ((api.com.google.android.material.internal.NavigationMenuItemView) self).textView;
                    i1 = 0;
                    o1 = null;
                    ((api.android.widget.TextView) o0).setCompoundDrawables(o1, o1, o1, o1);
                    return;
            }
        }
    }

    /** setCheckable(Z)V */
    public static void setCheckable(Object self, int arg1) throws Throwable {
        Object o0 = null, oA1 = null;
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    ((api.android.view.View) self).refreshDrawableState();
                    i0 = ((api.com.google.android.material.internal.NavigationMenuItemView) self).checkable;
                    if (i0 == arg1) { block = 2; continue; }
                case 1:
                    ((api.com.google.android.material.internal.NavigationMenuItemView) self).checkable = arg1;
                    oA1 = ((api.com.google.android.material.internal.NavigationMenuItemView) self).accessibilityDelegate;
                    o0 = ((api.com.google.android.material.internal.NavigationMenuItemView) self).textView;
                    i1 = 2048;
                    ((api.androidx.core.view.AccessibilityDelegateCompat) oA1).sendAccessibilityEvent(o0, i1);
                case 2:
                    return;
            }
        }
    }

    /** setChecked(Z)V */
    public static void setChecked(Object self, int arg1) throws Throwable {
        Object o0 = null, o1 = null;
        ((api.android.view.View) self).refreshDrawableState();
        o0 = ((api.com.google.android.material.internal.NavigationMenuItemView) self).textView;
        ((api.android.widget.CheckedTextView) o0).setChecked(arg1);
        o0 = ((api.com.google.android.material.internal.NavigationMenuItemView) self).textView;
        o1 = ((api.android.widget.TextView) o0).getTypeface();
        ((api.android.widget.TextView) o0).setTypeface(o1, arg1);
        return;
    }

    /** setHorizontalPadding(I)V */
    public static void setHorizontalPadding(Object self, int arg1) throws Throwable {
        int i0 = 0, i1 = 0;
        i0 = ((api.android.view.View) self).getPaddingTop();
        i1 = ((api.android.view.View) self).getPaddingBottom();
        ((api.android.view.View) self).setPadding(arg1, i0, arg1, i1);
        return;
    }

    /** setIcon(Landroid/graphics/drawable/Drawable;)V */
    public static void setIcon(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = 0;
                    o0 = null;
                    if (arg1 == null) { block = 7; continue; }
                case 1:
                    i1 = ((api.com.google.android.material.internal.NavigationMenuItemView) self).hasIconTintList;
                    if (i1 == 0) { block = 6; continue; }
                case 2:
                    o1 = ((api.android.graphics.drawable.Drawable) arg1).getConstantState();
                    if (o1 != null) { block = 4; continue; }
                case 3:
                    block = 5; continue;
                case 4:
                    arg1 = ((api.android.graphics.drawable.Drawable$ConstantState) o1).newDrawable();
                case 5:
                    arg1 = api.androidx.core.graphics.drawable.DrawableCompat.wrap(arg1);
                    arg1 = ((api.android.graphics.drawable.Drawable) arg1).mutate();
                    o1 = ((api.com.google.android.material.internal.NavigationMenuItemView) self).iconTintList;
                    api.androidx.core.graphics.drawable.DrawableCompat.setTintList(arg1, o1);
                case 6:
                    i1 = ((api.com.google.android.material.internal.NavigationMenuItemView) self).iconSize;
                    ((api.android.graphics.drawable.Drawable) arg1).setBounds(i0, i0, i1, i1);
                    block = 12; continue;
                case 7:
                    i1 = ((api.com.google.android.material.internal.NavigationMenuItemView) self).needsEmptyIcon;
                    if (i1 == 0) { block = 12; continue; }
                case 8:
                    arg1 = ((api.com.google.android.material.internal.NavigationMenuItemView) self).emptyDrawable;
                    if (arg1 != null) { block = 11; continue; }
                case 9:
                    arg1 = ((api.android.view.View) self).getResources();
                    i1 = api.com.google.android.material.R$drawable.navigation_empty_icon;
                    o2 = ((api.android.view.View) self).getContext();
                    o2 = ((api.android.content.Context) o2).getTheme();
                    arg1 = api.androidx.core.content.res.ResourcesCompat.getDrawable(arg1, i1, o2);
                    ((api.com.google.android.material.internal.NavigationMenuItemView) self).emptyDrawable = arg1;
                    if (arg1 == null) { block = 11; continue; }
                case 10:
                    i1 = ((api.com.google.android.material.internal.NavigationMenuItemView) self).iconSize;
                    ((api.android.graphics.drawable.Drawable) arg1).setBounds(i0, i0, i1, i1);
                case 11:
                    arg1 = ((api.com.google.android.material.internal.NavigationMenuItemView) self).emptyDrawable;
                case 12:
                    o0 = ((api.com.google.android.material.internal.NavigationMenuItemView) self).textView;
                    i1 = 0;
                    o1 = null;
                    api.androidx.core.widget.TextViewCompat.setCompoundDrawablesRelative(o0, arg1, o1, o1, o1);
                    return;
            }
        }
    }

    /** setIconPadding(I)V */
    public static void setIconPadding(Object self, int arg1) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.google.android.material.internal.NavigationMenuItemView) self).textView;
        ((api.android.widget.TextView) o0).setCompoundDrawablePadding(arg1);
        return;
    }

    /** setIconSize(I)V */
    public static void setIconSize(Object self, int arg1) throws Throwable {
        ((api.com.google.android.material.internal.NavigationMenuItemView) self).iconSize = arg1;
        return;
    }

    /** setIconTintList(Landroid/content/res/ColorStateList;)V */
    public static void setIconTintList(Object self, Object arg1) throws Throwable {
        int iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    ((api.com.google.android.material.internal.NavigationMenuItemView) self).iconTintList = arg1;
                    if (arg1 == null) { block = 2; continue; }
                case 1:
                    iA1 = 1;
                    block = 3; continue;
                case 2:
                    iA1 = 0;
                    arg1 = null;
                case 3:
                    ((api.com.google.android.material.internal.NavigationMenuItemView) self).hasIconTintList = iA1;
                    arg1 = ((api.com.google.android.material.internal.NavigationMenuItemView) self).itemData;
                    if (arg1 == null) { block = 5; continue; }
                case 4:
                    arg1 = ((api.androidx.appcompat.view.menu.MenuItemImpl) arg1).getIcon();
                    ((api.com.google.android.material.internal.NavigationMenuItemView) self).setIcon(arg1);
                case 5:
                    return;
            }
        }
    }

    /** setMaxLines(I)V */
    public static void setMaxLines(Object self, int arg1) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.google.android.material.internal.NavigationMenuItemView) self).textView;
        ((api.android.widget.TextView) o0).setMaxLines(arg1);
        return;
    }

    /** setNeedsEmptyIcon(Z)V */
    public static void setNeedsEmptyIcon(Object self, int arg1) throws Throwable {
        ((api.com.google.android.material.internal.NavigationMenuItemView) self).needsEmptyIcon = arg1;
        return;
    }

    /** setShortcut(ZC)V */
    public static void setShortcut(Object self, int arg1, int arg2) throws Throwable {
        return;
    }

    /** setTextAppearance(I)V */
    public static void setTextAppearance(Object self, int arg1) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.google.android.material.internal.NavigationMenuItemView) self).textView;
        api.androidx.core.widget.TextViewCompat.setTextAppearance(o0, arg1);
        return;
    }

    /** setTextColor(Landroid/content/res/ColorStateList;)V */
    public static void setTextColor(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.google.android.material.internal.NavigationMenuItemView) self).textView;
        ((api.android.widget.TextView) o0).setTextColor(arg1);
        return;
    }

    /** setTitle(Ljava/lang/CharSequence;)V */
    public static void setTitle(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.google.android.material.internal.NavigationMenuItemView) self).textView;
        ((api.android.widget.TextView) o0).setText(arg1);
        return;
    }

    /** showsIcon()Z */
    public static int showsIcon(Object self) throws Throwable {
        int i0 = 0;
        i0 = 1;
        return i0;
    }
}
