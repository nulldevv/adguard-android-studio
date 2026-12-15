package lowered.androidx.appcompat.widget;

/** ButtonBarLayout.java (androidx.appcompat.widget.ButtonBarLayout) */
public final class ButtonBarLayout {
    public static final int PEEK_BUTTON_DP = 16;
    public boolean mAllowStacking;
    public int mLastWidthSize;
    public boolean mStacked;

    /** <init>(Landroid/content/Context;Landroid/util/AttributeSet;)V */
    public static void initialize(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null, o7 = null;
        int i0 = 0, i6 = 0, i7 = 0, iA1 = 0, iA2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    ((api.android.widget.LinearLayout) self).$init(arg1, arg2);
                    i0 = -1;
                    ((api.androidx.appcompat.widget.ButtonBarLayout) self).mLastWidthSize = i0;
                    o0 = api.androidx.appcompat.R$styleable.ButtonBarLayout;
                    o0 = ((api.android.content.Context) arg1).obtainStyledAttributes(arg2, o0);
                    o3 = api.androidx.appcompat.R$styleable.ButtonBarLayout;
                    i6 = 0;
                    o6 = null;
                    i7 = 0;
                    o7 = null;
                    o1 = self;
                    o2 = arg1;
                    o4 = arg2;
                    o5 = o0;
                    api.androidx.core.view.ViewCompat.saveAttributeDataForStyleable(o1, o2, o3, o4, o5, i6, i7);
                    iA1 = api.androidx.appcompat.R$styleable.ButtonBarLayout_allowStacking;
                    iA2 = 1;
                    iA1 = ((api.android.content.res.TypedArray) o0).getBoolean(iA1, iA2);
                    ((api.androidx.appcompat.widget.ButtonBarLayout) self).mAllowStacking = iA1;
                    ((api.android.content.res.TypedArray) o0).recycle();
                    iA1 = ((api.android.widget.LinearLayout) self).getOrientation();
                    if (iA1 != iA2) { block = 2; continue; }
                case 1:
                    iA1 = ((api.androidx.appcompat.widget.ButtonBarLayout) self).mAllowStacking;
                    ((api.androidx.appcompat.widget.ButtonBarLayout) self).setStacked(iA1);
                case 2:
                    return;
            }
        }
    }

    /** getNextVisibleChildIndex(I)I */
    public static int getNextVisibleChildIndex(Object self, int arg1) throws Throwable {
        Object o1 = null;
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.android.view.ViewGroup) self).getChildCount();
                case 1:
                    if (arg1 >= i0) { block = 5; continue; }
                case 2:
                    o1 = ((api.android.view.ViewGroup) self).getChildAt(arg1);
                    i1 = ((api.android.view.View) o1).getVisibility();
                    if (i1 != 0) { block = 4; continue; }
                case 3:
                    return arg1;
                case 4:
                    arg1 = arg1 + 1;
                    block = 1; continue;
                case 5:
                    arg1 = -1;
                    return arg1;
            }
        }
    }

    /** isStacked()Z */
    public static int isStacked(Object self) throws Throwable {
        int i0 = 0;
        i0 = ((api.androidx.appcompat.widget.ButtonBarLayout) self).mStacked;
        return i0;
    }

    /** setStacked(Z)V */
    public static void setStacked(Object self, int arg1) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.androidx.appcompat.widget.ButtonBarLayout) self).mStacked;
                    if (i0 == arg1) { block = 14; continue; }
                case 1:
                    if (arg1 == 0) { block = 3; continue; }
                case 2:
                    i0 = ((api.androidx.appcompat.widget.ButtonBarLayout) self).mAllowStacking;
                    if (i0 == 0) { block = 14; continue; }
                case 3:
                    ((api.androidx.appcompat.widget.ButtonBarLayout) self).mStacked = arg1;
                    ((api.android.widget.LinearLayout) self).setOrientation(arg1);
                    if (arg1 == 0) { block = 5; continue; }
                case 4:
                    i0 = 0x800005;
                    block = 6; continue;
                case 5:
                    i0 = 80;
                case 6:
                    ((api.android.widget.LinearLayout) self).setGravity(i0);
                    i0 = api.androidx.appcompat.R$id.spacer;
                    o0 = ((api.android.view.View) self).findViewById(i0);
                    if (o0 == null) { block = 11; continue; }
                case 7:
                    if (arg1 == 0) { block = 9; continue; }
                case 8:
                    arg1 = 8;
                    block = 10; continue;
                case 9:
                    arg1 = 4;
                case 10:
                    ((api.android.view.View) o0).setVisibility(arg1);
                case 11:
                    arg1 = ((api.android.view.ViewGroup) self).getChildCount();
                    arg1 = arg1 + -2;
                case 12:
                    if (arg1 < 0) { block = 14; continue; }
                case 13:
                    o0 = ((api.android.view.ViewGroup) self).getChildAt(arg1);
                    ((api.android.view.ViewGroup) self).bringChildToFront(o0);
                    arg1 = arg1 + -1;
                    block = 12; continue;
                case 14:
                    return;
            }
        }
    }

    /** onMeasure(II)V */
    public static void onMeasure(Object self, int arg1, int arg2) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, i4 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = api.android.view.View$MeasureSpec.getSize(arg1);
                    i1 = ((api.androidx.appcompat.widget.ButtonBarLayout) self).mAllowStacking;
                    i2 = 0;
                    o2 = null;
                    if (i1 == 0) { block = 5; continue; }
                case 1:
                    i1 = ((api.androidx.appcompat.widget.ButtonBarLayout) self).mLastWidthSize;
                    if (i0 <= i1) { block = 4; continue; }
                case 2:
                    i1 = ((api.androidx.appcompat.widget.ButtonBarLayout) self).isStacked();
                    if (i1 == 0) { block = 4; continue; }
                case 3:
                    ((api.androidx.appcompat.widget.ButtonBarLayout) self).setStacked(i2);
                case 4:
                    ((api.androidx.appcompat.widget.ButtonBarLayout) self).mLastWidthSize = i0;
                case 5:
                    i1 = ((api.androidx.appcompat.widget.ButtonBarLayout) self).isStacked();
                    i3 = 1;
                    if (i1 != 0) { block = 8; continue; }
                case 6:
                    i1 = api.android.view.View$MeasureSpec.getMode(arg1);
                    i4 = 0x40000000;
                    if (i1 != i4) { block = 8; continue; }
                case 7:
                    i1 = -2147483648;
                    i0 = api.android.view.View$MeasureSpec.makeMeasureSpec(i0, i1);
                    i1 = i3;
                    block = 9; continue;
                case 8:
                    i0 = arg1;
                    i1 = i2;
                case 9:
                    ((api.android.widget.LinearLayout) self).$parent$onMeasure(i0, arg2);
                    i0 = ((api.androidx.appcompat.widget.ButtonBarLayout) self).mAllowStacking;
                    if (i0 == 0) { block = 13; continue; }
                case 10:
                    i0 = ((api.androidx.appcompat.widget.ButtonBarLayout) self).isStacked();
                    if (i0 != 0) { block = 13; continue; }
                case 11:
                    i0 = ((api.android.view.View) self).getMeasuredWidthAndState();
                    i4 = -16777216;
                    i0 = i0 & i4;
                    i4 = 0x1000000;
                    if (i0 != i4) { block = 13; continue; }
                case 12:
                    ((api.androidx.appcompat.widget.ButtonBarLayout) self).setStacked(i3);
                    block = 14; continue;
                case 13:
                    if (i1 == 0) { block = 15; continue; }
                case 14:
                    ((api.android.widget.LinearLayout) self).$parent$onMeasure(arg1, arg2);
                case 15:
                    i0 = ((api.androidx.appcompat.widget.ButtonBarLayout) self).getNextVisibleChildIndex(i2);
                    if (i0 < 0) { block = 21; continue; }
                case 16:
                    o1 = ((api.android.view.ViewGroup) self).getChildAt(i0);
                    o2 = ((api.android.view.View) o1).getLayoutParams();
                    o2 = bridge.Runtime.cast(o2, api.android.widget.LinearLayout$LayoutParams.class);
                    i4 = ((api.android.view.View) self).getPaddingTop();
                    i1 = ((api.android.view.View) o1).getMeasuredHeight();
                    i4 = i4 + i1;
                    i1 = ((api.android.widget.LinearLayout$LayoutParams) o2).topMargin;
                    i4 = i4 + i1;
                    i1 = ((api.android.widget.LinearLayout$LayoutParams) o2).bottomMargin;
                    i4 = i4 + i1;
                    i1 = ((api.androidx.appcompat.widget.ButtonBarLayout) self).isStacked();
                    if (i1 == 0) { block = 20; continue; }
                case 17:
                    i0 = i0 + i3;
                    i0 = ((api.androidx.appcompat.widget.ButtonBarLayout) self).getNextVisibleChildIndex(i0);
                    if (i0 < 0) { block = 19; continue; }
                case 18:
                    o0 = ((api.android.view.ViewGroup) self).getChildAt(i0);
                    i0 = ((api.android.view.View) o0).getPaddingTop();
                    o1 = ((api.android.view.View) self).getResources();
                    o1 = ((api.android.content.res.Resources) o1).getDisplayMetrics();
                    i1 = Float.floatToRawIntBits(((api.android.util.DisplayMetrics) o1).density);
                    i2 = 0x41800000;
                    i1 = Float.floatToRawIntBits(Float.intBitsToFloat(i1) * Float.intBitsToFloat(i2));
                    i1 = (int) Float.intBitsToFloat(i1);
                    i0 = i0 + i1;
                    i4 = i4 + i0;
                case 19:
                    i2 = i4;
                    block = 21; continue;
                case 20:
                    i0 = ((api.android.view.View) self).getPaddingBottom();
                    i2 = i4 + i0;
                case 21:
                    i0 = api.androidx.core.view.ViewCompat.getMinimumHeight(self);
                    if (i0 == i2) { block = 24; continue; }
                case 22:
                    ((api.android.view.View) self).setMinimumHeight(i2);
                    if (arg2 != 0) { block = 24; continue; }
                case 23:
                    ((api.android.widget.LinearLayout) self).$parent$onMeasure(arg1, arg2);
                case 24:
                    return;
            }
        }
    }

    /** setAllowStacking(Z)V */
    public static void setAllowStacking(Object self, int arg1) throws Throwable {
        Object oA1 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.androidx.appcompat.widget.ButtonBarLayout) self).mAllowStacking;
                    if (i0 == arg1) { block = 5; continue; }
                case 1:
                    ((api.androidx.appcompat.widget.ButtonBarLayout) self).mAllowStacking = arg1;
                    if (arg1 != 0) { block = 4; continue; }
                case 2:
                    arg1 = ((api.androidx.appcompat.widget.ButtonBarLayout) self).isStacked();
                    if (arg1 == 0) { block = 4; continue; }
                case 3:
                    arg1 = 0;
                    oA1 = null;
                    ((api.androidx.appcompat.widget.ButtonBarLayout) self).setStacked(arg1);
                case 4:
                    ((api.android.view.View) self).requestLayout();
                case 5:
                    return;
            }
        }
    }
}
