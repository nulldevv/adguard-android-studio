package lowered.androidx.appcompat.widget;

/** androidx.appcompat.widget.ScrollingTabContainerView$TabView */
public final class ScrollingTabContainerView$TabView {
    public static final String ACCESSIBILITY_CLASS_NAME = "androidx.appcompat.app.ActionBar$Tab";
    /** [I */
    public int[] BG_ATTRS;
    /** Landroid/view/View; */
    public Object mCustomView;
    /** Landroid/widget/ImageView; */
    public Object mIconView;
    /** Landroidx/appcompat/app/ActionBar$Tab; */
    public Object mTab;
    /** Landroid/widget/TextView; */
    public Object mTextView;
    /** Landroidx/appcompat/widget/ScrollingTabContainerView; */
    public Object this$0;

    /** <init>(Landroidx/appcompat/widget/ScrollingTabContainerView;Landroid/content/Context;Landroidx/appcompat/app/ActionBar$Tab;Z)V */
    public static void initialize(Object self, Object arg1, Object arg2, Object arg3, int arg4) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0, i1 = 0, iA1 = 0, iA2 = 0, iA3 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    ((api.androidx.appcompat.widget.ScrollingTabContainerView$TabView) self).this$0 = arg1;
                    iA1 = api.androidx.appcompat.R$attr.actionBarTabStyle;
                    i0 = 0;
                    o0 = null;
                    ((api.android.widget.LinearLayout) self).$init(arg2, o0, iA1);
                    iA1 = 0x10100d4;
                    arg1 = new int[] {iA1};
                    ((api.androidx.appcompat.widget.ScrollingTabContainerView$TabView) self).BG_ATTRS = arg1;
                    ((api.androidx.appcompat.widget.ScrollingTabContainerView$TabView) self).mTab = arg3;
                    iA3 = api.androidx.appcompat.R$attr.actionBarTabStyle;
                    i1 = 0;
                    o1 = null;
                    arg1 = api.androidx.appcompat.widget.TintTypedArray.obtainStyledAttributes(arg2, o0, arg1, iA3, i1);
                    iA2 = ((api.androidx.appcompat.widget.TintTypedArray) arg1).hasValue(i1);
                    if (iA2 == 0) { block = 2; continue; }
                case 1:
                    arg2 = ((api.androidx.appcompat.widget.TintTypedArray) arg1).getDrawable(i1);
                    ((api.android.view.View) self).setBackgroundDrawable(arg2);
                case 2:
                    ((api.androidx.appcompat.widget.TintTypedArray) arg1).recycle();
                    if (arg4 == 0) { block = 4; continue; }
                case 3:
                    iA1 = 0x800013;
                    ((api.android.widget.LinearLayout) self).setGravity(iA1);
                case 4:
                    ((api.androidx.appcompat.widget.ScrollingTabContainerView$TabView) self).update();
                    return;
            }
        }
    }

    /** bindTab(Landroidx/appcompat/app/ActionBar$Tab;)V */
    public static void bindTab(Object self, Object arg1) throws Throwable {
        ((api.androidx.appcompat.widget.ScrollingTabContainerView$TabView) self).mTab = arg1;
        ((api.androidx.appcompat.widget.ScrollingTabContainerView$TabView) self).update();
        return;
    }

    /** getTab()Landroidx/appcompat/app/ActionBar$Tab; */
    public static Object getTab(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.androidx.appcompat.widget.ScrollingTabContainerView$TabView) self).mTab;
        return o0;
    }

    /** onInitializeAccessibilityEvent(Landroid/view/accessibility/AccessibilityEvent;)V */
    public static void onInitializeAccessibilityEvent(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        ((api.android.view.View) self).$parent$onInitializeAccessibilityEvent(arg1);
        o0 = "androidx.appcompat.app.ActionBar$Tab";
        ((api.android.view.accessibility.AccessibilityRecord) arg1).setClassName(o0);
        return;
    }

    /** onInitializeAccessibilityNodeInfo(Landroid/view/accessibility/AccessibilityNodeInfo;)V */
    public static void onInitializeAccessibilityNodeInfo(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        ((api.android.view.View) self).$parent$onInitializeAccessibilityNodeInfo(arg1);
        o0 = "androidx.appcompat.app.ActionBar$Tab";
        ((api.android.view.accessibility.AccessibilityNodeInfo) arg1).setClassName(o0);
        return;
    }

    /** onMeasure(II)V */
    public static void onMeasure(Object self, int arg1, int arg2) throws Throwable {
        Object o0 = null, oA1 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    ((api.android.widget.LinearLayout) self).$parent$onMeasure(arg1, arg2);
                    oA1 = ((api.androidx.appcompat.widget.ScrollingTabContainerView$TabView) self).this$0;
                    arg1 = ((api.androidx.appcompat.widget.ScrollingTabContainerView) oA1).mMaxTabWidth;
                    if (arg1 <= 0) { block = 3; continue; }
                case 1:
                    arg1 = ((api.android.view.View) self).getMeasuredWidth();
                    o0 = ((api.androidx.appcompat.widget.ScrollingTabContainerView$TabView) self).this$0;
                    i0 = ((api.androidx.appcompat.widget.ScrollingTabContainerView) o0).mMaxTabWidth;
                    if (arg1 <= i0) { block = 3; continue; }
                case 2:
                    arg1 = 0x40000000;
                    arg1 = api.android.view.View$MeasureSpec.makeMeasureSpec(i0, arg1);
                    ((api.android.widget.LinearLayout) self).$parent$onMeasure(arg1, arg2);
                case 3:
                    return;
            }
        }
    }

    /** setSelected(Z)V */
    public static void setSelected(Object self, int arg1) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.android.view.View) self).isSelected();
                    if (i0 == arg1) { block = 2; continue; }
                case 1:
                    i0 = 1;
                    block = 3; continue;
                case 2:
                    i0 = 0;
                    o0 = null;
                case 3:
                    ((api.android.view.View) self).$parent$setSelected(arg1);
                    if (i0 == 0) { block = 6; continue; }
                case 4:
                    if (arg1 == 0) { block = 6; continue; }
                case 5:
                    arg1 = 4;
                    ((api.android.view.View) self).sendAccessibilityEvent(arg1);
                case 6:
                    return;
            }
        }
    }

    /** update()V */
    public static void update(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o6 = null, o8 = null, o9 = null;
        int i1 = 0, i2 = 0, i3 = 0, i5 = 0, i6 = 0, i7 = 0, i9 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.appcompat.widget.ScrollingTabContainerView$TabView) self).mTab;
                    o1 = ((api.androidx.appcompat.app.ActionBar$Tab) o0).getCustomView();
                    i2 = 8;
                    i3 = 0;
                    o3 = null;
                    if (o1 == null) { block = 9; continue; }
                case 1:
                    o0 = ((api.android.view.View) o1).getParent();
                    if (o0 == self) { block = 5; continue; }
                case 2:
                    if (o0 == null) { block = 4; continue; }
                case 3:
                    o0 = bridge.Runtime.cast(o0, api.android.view.ViewGroup.class);
                    ((api.android.view.ViewGroup) o0).removeView(o1);
                case 4:
                    ((api.android.view.ViewGroup) self).addView(o1);
                case 5:
                    ((api.androidx.appcompat.widget.ScrollingTabContainerView$TabView) self).mCustomView = o1;
                    o0 = ((api.androidx.appcompat.widget.ScrollingTabContainerView$TabView) self).mTextView;
                    if (o0 == null) { block = 7; continue; }
                case 6:
                    ((api.android.view.View) o0).setVisibility(i2);
                case 7:
                    o0 = ((api.androidx.appcompat.widget.ScrollingTabContainerView$TabView) self).mIconView;
                    if (o0 == null) { block = 29; continue; }
                case 8:
                    ((api.android.widget.ImageView) o0).setVisibility(i2);
                    o0 = ((api.androidx.appcompat.widget.ScrollingTabContainerView$TabView) self).mIconView;
                    ((api.android.widget.ImageView) o0).setImageDrawable(o3);
                    block = 29; continue;
                case 9:
                    o1 = ((api.androidx.appcompat.widget.ScrollingTabContainerView$TabView) self).mCustomView;
                    if (o1 == null) { block = 11; continue; }
                case 10:
                    ((api.android.view.ViewGroup) self).removeView(o1);
                    ((api.androidx.appcompat.widget.ScrollingTabContainerView$TabView) self).mCustomView = o3;
                case 11:
                    o1 = ((api.androidx.appcompat.app.ActionBar$Tab) o0).getIcon();
                    o4 = ((api.androidx.appcompat.app.ActionBar$Tab) o0).getText();
                    i5 = 16;
                    i6 = 0;
                    o6 = null;
                    i7 = -2;
                    if (o1 == null) { block = 15; continue; }
                case 12:
                    o8 = ((api.androidx.appcompat.widget.ScrollingTabContainerView$TabView) self).mIconView;
                    if (o8 != null) { block = 14; continue; }
                case 13:
                    o8 = api.androidx.appcompat.widget.AppCompatImageView.$allocate();
                    o9 = ((api.android.view.View) self).getContext();
                    ((api.androidx.appcompat.widget.AppCompatImageView) o8).$init(o9);
                    o9 = api.android.widget.LinearLayout$LayoutParams.$allocate();
                    ((api.android.widget.LinearLayout$LayoutParams) o9).$init(i7, i7);
                    ((api.android.widget.LinearLayout$LayoutParams) o9).gravity = i5;
                    ((api.android.view.View) o8).setLayoutParams(o9);
                    ((api.android.view.ViewGroup) self).addView(o8, i6);
                    ((api.androidx.appcompat.widget.ScrollingTabContainerView$TabView) self).mIconView = o8;
                case 14:
                    o8 = ((api.androidx.appcompat.widget.ScrollingTabContainerView$TabView) self).mIconView;
                    ((api.android.widget.ImageView) o8).setImageDrawable(o1);
                    o1 = ((api.androidx.appcompat.widget.ScrollingTabContainerView$TabView) self).mIconView;
                    ((api.android.widget.ImageView) o1).setVisibility(i6);
                    block = 17; continue;
                case 15:
                    o1 = ((api.androidx.appcompat.widget.ScrollingTabContainerView$TabView) self).mIconView;
                    if (o1 == null) { block = 17; continue; }
                case 16:
                    ((api.android.widget.ImageView) o1).setVisibility(i2);
                    o1 = ((api.androidx.appcompat.widget.ScrollingTabContainerView$TabView) self).mIconView;
                    ((api.android.widget.ImageView) o1).setImageDrawable(o3);
                case 17:
                    i1 = api.android.text.TextUtils.isEmpty(o4);
                    i1 = i1 ^ 1;
                    if (i1 == 0) { block = 21; continue; }
                case 18:
                    o2 = ((api.androidx.appcompat.widget.ScrollingTabContainerView$TabView) self).mTextView;
                    if (o2 != null) { block = 20; continue; }
                case 19:
                    o2 = api.androidx.appcompat.widget.AppCompatTextView.$allocate();
                    o8 = ((api.android.view.View) self).getContext();
                    i9 = api.androidx.appcompat.R$attr.actionBarTabTextStyle;
                    ((api.androidx.appcompat.widget.AppCompatTextView) o2).$init(o8, o3, i9);
                    o8 = api.android.text.TextUtils$TruncateAt.END;
                    ((api.android.widget.TextView) o2).setEllipsize(o8);
                    o8 = api.android.widget.LinearLayout$LayoutParams.$allocate();
                    ((api.android.widget.LinearLayout$LayoutParams) o8).$init(i7, i7);
                    ((api.android.widget.LinearLayout$LayoutParams) o8).gravity = i5;
                    ((api.android.view.View) o2).setLayoutParams(o8);
                    ((api.android.view.ViewGroup) self).addView(o2);
                    ((api.androidx.appcompat.widget.ScrollingTabContainerView$TabView) self).mTextView = o2;
                case 20:
                    o2 = ((api.androidx.appcompat.widget.ScrollingTabContainerView$TabView) self).mTextView;
                    ((api.android.widget.TextView) o2).setText(o4);
                    o2 = ((api.androidx.appcompat.widget.ScrollingTabContainerView$TabView) self).mTextView;
                    ((api.android.view.View) o2).setVisibility(i6);
                    block = 23; continue;
                case 21:
                    o4 = ((api.androidx.appcompat.widget.ScrollingTabContainerView$TabView) self).mTextView;
                    if (o4 == null) { block = 23; continue; }
                case 22:
                    ((api.android.view.View) o4).setVisibility(i2);
                    o2 = ((api.androidx.appcompat.widget.ScrollingTabContainerView$TabView) self).mTextView;
                    ((api.android.widget.TextView) o2).setText(o3);
                case 23:
                    o2 = ((api.androidx.appcompat.widget.ScrollingTabContainerView$TabView) self).mIconView;
                    if (o2 == null) { block = 25; continue; }
                case 24:
                    o4 = ((api.androidx.appcompat.app.ActionBar$Tab) o0).getContentDescription();
                    ((api.android.view.View) o2).setContentDescription(o4);
                case 25:
                    if (i1 == 0) { block = 27; continue; }
                case 26:
                    block = 28; continue;
                case 27:
                    o3 = ((api.androidx.appcompat.app.ActionBar$Tab) o0).getContentDescription();
                case 28:
                    api.androidx.appcompat.widget.TooltipCompat.setTooltipText(self, o3);
                case 29:
                    return;
            }
        }
    }
}
