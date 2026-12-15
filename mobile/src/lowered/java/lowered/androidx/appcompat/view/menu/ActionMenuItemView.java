package lowered.androidx.appcompat.view.menu;

/** ActionMenuItemView.java (androidx.appcompat.view.menu.ActionMenuItemView) */
public final class ActionMenuItemView {
    public static final int MAX_ICON_SIZE = 32;
    public static final String TAG = "ActionMenuItemView";
    public boolean mAllowTextWithIcon;
    public boolean mExpandedFormat;
    /** Landroidx/appcompat/widget/ForwardingListener; */
    public Object mForwardingListener;
    /** Landroid/graphics/drawable/Drawable; */
    public Object mIcon;
    /** Landroidx/appcompat/view/menu/MenuItemImpl; */
    public Object mItemData;
    /** Landroidx/appcompat/view/menu/MenuBuilder$ItemInvoker; */
    public Object mItemInvoker;
    public int mMaxIconSize;
    public int mMinWidth;
    /** Landroidx/appcompat/view/menu/ActionMenuItemView$PopupCallback; */
    public Object mPopupCallback;
    public int mSavedPaddingLeft;
    /** Ljava/lang/CharSequence; */
    public Object mTitle;

    /** <init>(Landroid/content/Context;)V */
    public static void initialize(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        i0 = 0;
        o0 = null;
        ((api.androidx.appcompat.view.menu.ActionMenuItemView) self).$init(arg1, o0);
        return;
    }

    /** <init>(Landroid/content/Context;Landroid/util/AttributeSet;)V */
    public static void initialize$2(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        i0 = 0;
        o0 = null;
        ((api.androidx.appcompat.view.menu.ActionMenuItemView) self).$init(arg1, arg2, i0);
        return;
    }

    /** <init>(Landroid/content/Context;Landroid/util/AttributeSet;I)V */
    public static void initialize$3(Object self, Object arg1, Object arg2, int arg3) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i1 = 0, i2 = 0, iA1 = 0, iA2 = 0;
        ((api.androidx.appcompat.widget.AppCompatTextView) self).$init(arg1, arg2, arg3);
        o0 = ((api.android.content.Context) arg1).getResources();
        i1 = ((api.androidx.appcompat.view.menu.ActionMenuItemView) self).shouldAllowTextWithIcon();
        ((api.androidx.appcompat.view.menu.ActionMenuItemView) self).mAllowTextWithIcon = i1;
        o1 = api.androidx.appcompat.R$styleable.ActionMenuItemView;
        i2 = 0;
        o2 = null;
        arg1 = ((api.android.content.Context) arg1).obtainStyledAttributes(arg2, o1, arg3, i2);
        iA2 = api.androidx.appcompat.R$styleable.ActionMenuItemView_android_minWidth;
        iA2 = ((api.android.content.res.TypedArray) arg1).getDimensionPixelSize(iA2, i2);
        ((api.androidx.appcompat.view.menu.ActionMenuItemView) self).mMinWidth = iA2;
        ((api.android.content.res.TypedArray) arg1).recycle();
        arg1 = ((api.android.content.res.Resources) o0).getDisplayMetrics();
        iA1 = Float.floatToRawIntBits(((api.android.util.DisplayMetrics) arg1).density);
        iA2 = 0x42000000;
        iA1 = Float.floatToRawIntBits(Float.intBitsToFloat(iA1) * Float.intBitsToFloat(iA2));
        iA2 = 0x3f000000;
        iA1 = Float.floatToRawIntBits(Float.intBitsToFloat(iA1) + Float.intBitsToFloat(iA2));
        iA1 = (int) Float.intBitsToFloat(iA1);
        ((api.androidx.appcompat.view.menu.ActionMenuItemView) self).mMaxIconSize = iA1;
        ((api.android.view.View) self).setOnClickListener(self);
        iA1 = -1;
        ((api.androidx.appcompat.view.menu.ActionMenuItemView) self).mSavedPaddingLeft = iA1;
        ((api.android.view.View) self).setSaveEnabled(i2);
        return;
    }

    /** shouldAllowTextWithIcon()Z */
    public static int shouldAllowTextWithIcon(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, i4 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.android.view.View) self).getContext();
                    o0 = ((api.android.content.Context) o0).getResources();
                    o0 = ((api.android.content.res.Resources) o0).getConfiguration();
                    i1 = ((api.android.content.res.Configuration) o0).screenWidthDp;
                    i2 = ((api.android.content.res.Configuration) o0).screenHeightDp;
                    i3 = 480;
                    if (i1 >= i3) { block = 6; continue; }
                case 1:
                    i4 = 640;
                    if (i1 < i4) { block = 3; continue; }
                case 2:
                    if (i2 >= i3) { block = 6; continue; }
                case 3:
                    i0 = ((api.android.content.res.Configuration) o0).orientation;
                    i1 = 2;
                    if (i0 != i1) { block = 5; continue; }
                case 4:
                    block = 6; continue;
                case 5:
                    i0 = 0;
                    o0 = null;
                    block = 7; continue;
                case 6:
                    i0 = 1;
                case 7:
                    return i0;
            }
        }
    }

    /** updateTextButtonVisibility()V */
    public static void updateTextButtonVisibility(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.appcompat.view.menu.ActionMenuItemView) self).mTitle;
                    i0 = api.android.text.TextUtils.isEmpty(o0);
                    i1 = 1;
                    i0 = i0 ^ i1;
                    o2 = ((api.androidx.appcompat.view.menu.ActionMenuItemView) self).mIcon;
                    if (o2 == null) { block = 6; continue; }
                case 1:
                    o2 = ((api.androidx.appcompat.view.menu.ActionMenuItemView) self).mItemData;
                    i2 = ((api.androidx.appcompat.view.menu.MenuItemImpl) o2).showsTextAsAction();
                    if (i2 == 0) { block = 5; continue; }
                case 2:
                    i2 = ((api.androidx.appcompat.view.menu.ActionMenuItemView) self).mAllowTextWithIcon;
                    if (i2 != 0) { block = 6; continue; }
                case 3:
                    i2 = ((api.androidx.appcompat.view.menu.ActionMenuItemView) self).mExpandedFormat;
                    if (i2 == 0) { block = 5; continue; }
                case 4:
                    block = 6; continue;
                case 5:
                    i1 = 0;
                    o1 = null;
                case 6:
                    i0 = i0 & i1;
                    i1 = 0;
                    o1 = null;
                    if (i0 == 0) { block = 8; continue; }
                case 7:
                    o2 = ((api.androidx.appcompat.view.menu.ActionMenuItemView) self).mTitle;
                    block = 9; continue;
                case 8:
                    o2 = o1;
                case 9:
                    ((api.android.widget.TextView) self).setText(o2);
                    o2 = ((api.androidx.appcompat.view.menu.ActionMenuItemView) self).mItemData;
                    o2 = ((api.androidx.appcompat.view.menu.MenuItemImpl) o2).getContentDescription();
                    i3 = api.android.text.TextUtils.isEmpty(o2);
                    if (i3 == 0) { block = 14; continue; }
                case 10:
                    if (i0 == 0) { block = 12; continue; }
                case 11:
                    o2 = o1;
                    block = 13; continue;
                case 12:
                    o2 = ((api.androidx.appcompat.view.menu.ActionMenuItemView) self).mItemData;
                    o2 = ((api.androidx.appcompat.view.menu.MenuItemImpl) o2).getTitle();
                case 13:
                    ((api.android.view.View) self).setContentDescription(o2);
                    block = 15; continue;
                case 14:
                    ((api.android.view.View) self).setContentDescription(o2);
                case 15:
                    o2 = ((api.androidx.appcompat.view.menu.ActionMenuItemView) self).mItemData;
                    o2 = ((api.androidx.appcompat.view.menu.MenuItemImpl) o2).getTooltipText();
                    i3 = api.android.text.TextUtils.isEmpty(o2);
                    if (i3 == 0) { block = 20; continue; }
                case 16:
                    if (i0 == 0) { block = 18; continue; }
                case 17:
                    block = 19; continue;
                case 18:
                    o0 = ((api.androidx.appcompat.view.menu.ActionMenuItemView) self).mItemData;
                    o1 = ((api.androidx.appcompat.view.menu.MenuItemImpl) o0).getTitle();
                case 19:
                    api.androidx.appcompat.widget.TooltipCompat.setTooltipText(self, o1);
                    block = 21; continue;
                case 20:
                    api.androidx.appcompat.widget.TooltipCompat.setTooltipText(self, o2);
                case 21:
                    return;
            }
        }
    }

    /** getAccessibilityClassName()Ljava/lang/CharSequence; */
    public static Object getAccessibilityClassName(Object self) throws Throwable {
        Object o0 = null;
        o0 = api.android.widget.Button.class;
        o0 = ((api.java.lang.Class) o0).getName();
        return o0;
    }

    /** getItemData()Landroidx/appcompat/view/menu/MenuItemImpl; */
    public static Object getItemData(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.androidx.appcompat.view.menu.ActionMenuItemView) self).mItemData;
        return o0;
    }

    /** hasText()Z */
    public static int hasText(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        o0 = ((api.androidx.appcompat.widget.AppCompatTextView) self).getText();
        i0 = api.android.text.TextUtils.isEmpty(o0);
        i0 = i0 ^ 1;
        return i0;
    }

    /** initialize(Landroidx/appcompat/view/menu/MenuItemImpl;I)V */
    public static void initialize$4(Object self, Object arg1, int arg2) throws Throwable {
        Object oA2 = null;
        int iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    ((api.androidx.appcompat.view.menu.ActionMenuItemView) self).mItemData = arg1;
                    oA2 = ((api.androidx.appcompat.view.menu.MenuItemImpl) arg1).getIcon();
                    ((api.androidx.appcompat.view.menu.ActionMenuItemView) self).setIcon(oA2);
                    oA2 = ((api.androidx.appcompat.view.menu.MenuItemImpl) arg1).getTitleForItemView(self);
                    ((api.androidx.appcompat.view.menu.ActionMenuItemView) self).setTitle(oA2);
                    arg2 = ((api.androidx.appcompat.view.menu.MenuItemImpl) arg1).getItemId();
                    ((api.android.view.View) self).setId(arg2);
                    arg2 = ((api.androidx.appcompat.view.menu.MenuItemImpl) arg1).isVisible();
                    if (arg2 == 0) { block = 2; continue; }
                case 1:
                    arg2 = 0;
                    oA2 = null;
                    block = 3; continue;
                case 2:
                    arg2 = 8;
                case 3:
                    ((api.android.view.View) self).setVisibility(arg2);
                    arg2 = ((api.androidx.appcompat.view.menu.MenuItemImpl) arg1).isEnabled();
                    ((api.android.view.View) self).setEnabled(arg2);
                    iA1 = ((api.androidx.appcompat.view.menu.MenuItemImpl) arg1).hasSubMenu();
                    if (iA1 == 0) { block = 6; continue; }
                case 4:
                    arg1 = ((api.androidx.appcompat.view.menu.ActionMenuItemView) self).mForwardingListener;
                    if (arg1 != null) { block = 6; continue; }
                case 5:
                    arg1 = api.androidx.appcompat.view.menu.ActionMenuItemView$ActionMenuItemForwardingListener.$allocate();
                    ((api.androidx.appcompat.view.menu.ActionMenuItemView$ActionMenuItemForwardingListener) arg1).$init(self);
                    ((api.androidx.appcompat.view.menu.ActionMenuItemView) self).mForwardingListener = arg1;
                case 6:
                    return;
            }
        }
    }

    /** needsDividerAfter()Z */
    public static int needsDividerAfter(Object self) throws Throwable {
        int i0 = 0;
        i0 = ((api.androidx.appcompat.view.menu.ActionMenuItemView) self).hasText();
        return i0;
    }

    /** needsDividerBefore()Z */
    public static int needsDividerBefore(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.androidx.appcompat.view.menu.ActionMenuItemView) self).hasText();
                    if (i0 == 0) { block = 3; continue; }
                case 1:
                    o0 = ((api.androidx.appcompat.view.menu.ActionMenuItemView) self).mItemData;
                    o0 = ((api.androidx.appcompat.view.menu.MenuItemImpl) o0).getIcon();
                    if (o0 != null) { block = 3; continue; }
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

    /** onClick(Landroid/view/View;)V */
    public static void onClick(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    arg1 = ((api.androidx.appcompat.view.menu.ActionMenuItemView) self).mItemInvoker;
                    if (arg1 == null) { block = 2; continue; }
                case 1:
                    o0 = ((api.androidx.appcompat.view.menu.ActionMenuItemView) self).mItemData;
                    ((api.androidx.appcompat.view.menu.MenuBuilder$ItemInvoker) arg1).invokeItem(o0);
                case 2:
                    return;
            }
        }
    }

    /** onConfigurationChanged(Landroid/content/res/Configuration;)V */
    public static void onConfigurationChanged(Object self, Object arg1) throws Throwable {
        int iA1 = 0;
        ((api.android.view.View) self).$parent$onConfigurationChanged(arg1);
        iA1 = ((api.androidx.appcompat.view.menu.ActionMenuItemView) self).shouldAllowTextWithIcon();
        ((api.androidx.appcompat.view.menu.ActionMenuItemView) self).mAllowTextWithIcon = iA1;
        ((api.androidx.appcompat.view.menu.ActionMenuItemView) self).updateTextButtonVisibility();
        return;
    }

    /** onMeasure(II)V */
    public static void onMeasure(Object self, int arg1, int arg2) throws Throwable {
        Object oA1 = null, oA2 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, i4 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.androidx.appcompat.view.menu.ActionMenuItemView) self).hasText();
                    if (i0 == 0) { block = 3; continue; }
                case 1:
                    i1 = ((api.androidx.appcompat.view.menu.ActionMenuItemView) self).mSavedPaddingLeft;
                    if (i1 < 0) { block = 3; continue; }
                case 2:
                    i2 = ((api.android.view.View) self).getPaddingTop();
                    i3 = ((api.android.view.View) self).getPaddingRight();
                    i4 = ((api.android.view.View) self).getPaddingBottom();
                    ((api.android.view.View) self).$parent$setPadding(i1, i2, i3, i4);
                case 3:
                    ((api.androidx.appcompat.widget.AppCompatTextView) self).$parent$onMeasure(arg1, arg2);
                    i1 = api.android.view.View$MeasureSpec.getMode(arg1);
                    arg1 = api.android.view.View$MeasureSpec.getSize(arg1);
                    i2 = ((api.android.view.View) self).getMeasuredWidth();
                    i3 = -2147483648;
                    if (i1 != i3) { block = 5; continue; }
                case 4:
                    i3 = ((api.androidx.appcompat.view.menu.ActionMenuItemView) self).mMinWidth;
                    arg1 = api.java.lang.Math.min(arg1, i3);
                    block = 6; continue;
                case 5:
                    arg1 = ((api.androidx.appcompat.view.menu.ActionMenuItemView) self).mMinWidth;
                case 6:
                    i3 = 0x40000000;
                    if (i1 == i3) { block = 10; continue; }
                case 7:
                    i1 = ((api.androidx.appcompat.view.menu.ActionMenuItemView) self).mMinWidth;
                    if (i1 <= 0) { block = 10; continue; }
                case 8:
                    if (i2 >= arg1) { block = 10; continue; }
                case 9:
                    arg1 = api.android.view.View$MeasureSpec.makeMeasureSpec(arg1, i3);
                    ((api.androidx.appcompat.widget.AppCompatTextView) self).$parent$onMeasure(arg1, arg2);
                case 10:
                    if (i0 != 0) { block = 13; continue; }
                case 11:
                    oA1 = ((api.androidx.appcompat.view.menu.ActionMenuItemView) self).mIcon;
                    if (oA1 == null) { block = 13; continue; }
                case 12:
                    arg1 = ((api.android.view.View) self).getMeasuredWidth();
                    oA2 = ((api.androidx.appcompat.view.menu.ActionMenuItemView) self).mIcon;
                    oA2 = ((api.android.graphics.drawable.Drawable) oA2).getBounds();
                    arg2 = ((api.android.graphics.Rect) oA2).width();
                    arg1 = arg1 - arg2;
                    arg1 = arg1 / 2;
                    arg2 = ((api.android.view.View) self).getPaddingTop();
                    i0 = ((api.android.view.View) self).getPaddingRight();
                    i1 = ((api.android.view.View) self).getPaddingBottom();
                    ((api.android.view.View) self).$parent$setPadding(arg1, arg2, i0, i1);
                case 13:
                    return;
            }
        }
    }

    /** onRestoreInstanceState(Landroid/os/Parcelable;)V */
    public static void onRestoreInstanceState(Object self, Object arg1) throws Throwable {
        int iA1 = 0;
        iA1 = 0;
        arg1 = null;
        ((api.android.view.View) self).$parent$onRestoreInstanceState(arg1);
        return;
    }

    /** onTouchEvent(Landroid/view/MotionEvent;)Z */
    public static int onTouchEvent(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int i0 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.appcompat.view.menu.ActionMenuItemView) self).mItemData;
                    i0 = ((api.androidx.appcompat.view.menu.MenuItemImpl) o0).hasSubMenu();
                    if (i0 == 0) { block = 4; continue; }
                case 1:
                    o0 = ((api.androidx.appcompat.view.menu.ActionMenuItemView) self).mForwardingListener;
                    if (o0 == null) { block = 4; continue; }
                case 2:
                    i0 = ((api.androidx.appcompat.widget.ForwardingListener) o0).onTouch(self, arg1);
                    if (i0 == 0) { block = 4; continue; }
                case 3:
                    iA1 = 1;
                    return iA1;
                case 4:
                    iA1 = ((api.android.view.View) self).$parent$onTouchEvent(arg1);
                    return iA1;
            }
        }
    }

    /** prefersCondensedTitle()Z */
    public static int prefersCondensedTitle(Object self) throws Throwable {
        int i0 = 0;
        i0 = 1;
        return i0;
    }

    /** setCheckable(Z)V */
    public static void setCheckable(Object self, int arg1) throws Throwable {
        return;
    }

    /** setChecked(Z)V */
    public static void setChecked(Object self, int arg1) throws Throwable {
        return;
    }

    /** setExpandedFormat(Z)V */
    public static void setExpandedFormat(Object self, int arg1) throws Throwable {
        Object oA1 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.androidx.appcompat.view.menu.ActionMenuItemView) self).mExpandedFormat;
                    if (i0 == arg1) { block = 3; continue; }
                case 1:
                    ((api.androidx.appcompat.view.menu.ActionMenuItemView) self).mExpandedFormat = arg1;
                    oA1 = ((api.androidx.appcompat.view.menu.ActionMenuItemView) self).mItemData;
                    if (oA1 == null) { block = 3; continue; }
                case 2:
                    ((api.androidx.appcompat.view.menu.MenuItemImpl) oA1).actionFormatChanged();
                case 3:
                    return;
            }
        }
    }

    /** setIcon(Landroid/graphics/drawable/Drawable;)V */
    public static void setIcon(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    ((api.androidx.appcompat.view.menu.ActionMenuItemView) self).mIcon = arg1;
                    if (arg1 == null) { block = 7; continue; }
                case 1:
                    i0 = ((api.android.graphics.drawable.Drawable) arg1).getIntrinsicWidth();
                    i1 = ((api.android.graphics.drawable.Drawable) arg1).getIntrinsicHeight();
                    i2 = ((api.androidx.appcompat.view.menu.ActionMenuItemView) self).mMaxIconSize;
                    if (i0 <= i2) { block = 3; continue; }
                case 2:
                    i3 = Float.floatToRawIntBits((float) i2);
                    i0 = Float.floatToRawIntBits((float) i0);
                    i3 = Float.floatToRawIntBits(Float.intBitsToFloat(i3) / Float.intBitsToFloat(i0));
                    i0 = Float.floatToRawIntBits((float) i1);
                    i0 = Float.floatToRawIntBits(Float.intBitsToFloat(i0) * Float.intBitsToFloat(i3));
                    i1 = (int) Float.intBitsToFloat(i0);
                    i0 = i2;
                case 3:
                    if (i1 <= i2) { block = 5; continue; }
                case 4:
                    i3 = Float.floatToRawIntBits((float) i2);
                    i1 = Float.floatToRawIntBits((float) i1);
                    i3 = Float.floatToRawIntBits(Float.intBitsToFloat(i3) / Float.intBitsToFloat(i1));
                    i0 = Float.floatToRawIntBits((float) i0);
                    i0 = Float.floatToRawIntBits(Float.intBitsToFloat(i0) * Float.intBitsToFloat(i3));
                    i0 = (int) Float.intBitsToFloat(i0);
                    block = 6; continue;
                case 5:
                    i2 = i1;
                case 6:
                    i1 = 0;
                    o1 = null;
                    ((api.android.graphics.drawable.Drawable) arg1).setBounds(i1, i1, i0, i2);
                case 7:
                    i0 = 0;
                    o0 = null;
                    ((api.androidx.appcompat.widget.AppCompatTextView) self).setCompoundDrawables(arg1, o0, o0, o0);
                    ((api.androidx.appcompat.view.menu.ActionMenuItemView) self).updateTextButtonVisibility();
                    return;
            }
        }
    }

    /** setItemInvoker(Landroidx/appcompat/view/menu/MenuBuilder$ItemInvoker;)V */
    public static void setItemInvoker(Object self, Object arg1) throws Throwable {
        ((api.androidx.appcompat.view.menu.ActionMenuItemView) self).mItemInvoker = arg1;
        return;
    }

    /** setPadding(IIII)V */
    public static void setPadding(Object self, int arg1, int arg2, int arg3, int arg4) throws Throwable {
        ((api.androidx.appcompat.view.menu.ActionMenuItemView) self).mSavedPaddingLeft = arg1;
        ((api.android.view.View) self).$parent$setPadding(arg1, arg2, arg3, arg4);
        return;
    }

    /** setPopupCallback(Landroidx/appcompat/view/menu/ActionMenuItemView$PopupCallback;)V */
    public static void setPopupCallback(Object self, Object arg1) throws Throwable {
        ((api.androidx.appcompat.view.menu.ActionMenuItemView) self).mPopupCallback = arg1;
        return;
    }

    /** setShortcut(ZC)V */
    public static void setShortcut(Object self, int arg1, int arg2) throws Throwable {
        return;
    }

    /** setTitle(Ljava/lang/CharSequence;)V */
    public static void setTitle(Object self, Object arg1) throws Throwable {
        ((api.androidx.appcompat.view.menu.ActionMenuItemView) self).mTitle = arg1;
        ((api.androidx.appcompat.view.menu.ActionMenuItemView) self).updateTextButtonVisibility();
        return;
    }

    /** showsIcon()Z */
    public static int showsIcon(Object self) throws Throwable {
        int i0 = 0;
        i0 = 1;
        return i0;
    }
}
