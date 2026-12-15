package lowered.androidx.appcompat.widget;

/** LinearLayoutCompat.java (androidx.appcompat.widget.LinearLayoutCompat) */
public final class LinearLayoutCompat {
    public static final String ACCESSIBILITY_CLASS_NAME = "androidx.appcompat.widget.LinearLayoutCompat";
    public static final int HORIZONTAL = 0;
    public static final int INDEX_BOTTOM = 2;
    public static final int INDEX_CENTER_VERTICAL = 0;
    public static final int INDEX_FILL = 3;
    public static final int INDEX_TOP = 1;
    public static final int SHOW_DIVIDER_BEGINNING = 1;
    public static final int SHOW_DIVIDER_END = 4;
    public static final int SHOW_DIVIDER_MIDDLE = 2;
    public static final int SHOW_DIVIDER_NONE = 0;
    public static final int VERTICAL = 1;
    public static final int VERTICAL_GRAVITY_COUNT = 4;
    public boolean mBaselineAligned;
    public int mBaselineAlignedChildIndex;
    public int mBaselineChildTop;
    /** Landroid/graphics/drawable/Drawable; */
    public Object mDivider;
    public int mDividerHeight;
    public int mDividerPadding;
    public int mDividerWidth;
    public int mGravity;
    /** [I */
    public int[] mMaxAscent;
    /** [I */
    public int[] mMaxDescent;
    public int mOrientation;
    public int mShowDividers;
    public int mTotalLength;
    public boolean mUseLargestChild;
    public float mWeightSum;

    /** <init>(Landroid/content/Context;)V */
    public static void initialize(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        i0 = 0;
        o0 = null;
        ((api.androidx.appcompat.widget.LinearLayoutCompat) self).$init(arg1, o0);
        return;
    }

    /** <init>(Landroid/content/Context;Landroid/util/AttributeSet;)V */
    public static void initialize$2(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        i0 = 0;
        o0 = null;
        ((api.androidx.appcompat.widget.LinearLayoutCompat) self).$init(arg1, arg2, i0);
        return;
    }

    /** <init>(Landroid/content/Context;Landroid/util/AttributeSet;I)V */
    public static void initialize$3(Object self, Object arg1, Object arg2, int arg3) throws Throwable {
        Object o2 = null, o3 = null, o4 = null, o5 = null, o6 = null, o7 = null, o8 = null, o10 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, i9 = 0, i10 = 0, iA1 = 0, iA2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    ((api.android.view.ViewGroup) self).$init(arg1, arg2, arg3);
                    i0 = 1;
                    ((api.androidx.appcompat.widget.LinearLayoutCompat) self).mBaselineAligned = i0;
                    i1 = -1;
                    ((api.androidx.appcompat.widget.LinearLayoutCompat) self).mBaselineAlignedChildIndex = i1;
                    i2 = 0;
                    o2 = null;
                    ((api.androidx.appcompat.widget.LinearLayoutCompat) self).mBaselineChildTop = i2;
                    i3 = 0x800033;
                    ((api.androidx.appcompat.widget.LinearLayoutCompat) self).mGravity = i3;
                    o3 = api.androidx.appcompat.R$styleable.LinearLayoutCompat;
                    o3 = api.androidx.appcompat.widget.TintTypedArray.obtainStyledAttributes(arg1, arg2, o3, arg3, i2);
                    o6 = api.androidx.appcompat.R$styleable.LinearLayoutCompat;
                    o8 = ((api.androidx.appcompat.widget.TintTypedArray) o3).getWrappedTypeArray();
                    i10 = 0;
                    o10 = null;
                    o4 = self;
                    o5 = arg1;
                    o7 = arg2;
                    i9 = arg3;
                    api.androidx.core.view.ViewCompat.saveAttributeDataForStyleable(o4, o5, o6, o7, o8, i9, i10);
                    iA1 = api.androidx.appcompat.R$styleable.LinearLayoutCompat_android_orientation;
                    iA1 = ((api.androidx.appcompat.widget.TintTypedArray) o3).getInt(iA1, i1);
                    if (iA1 < 0) { block = 2; continue; }
                case 1:
                    ((api.androidx.appcompat.widget.LinearLayoutCompat) self).setOrientation(iA1);
                case 2:
                    iA1 = api.androidx.appcompat.R$styleable.LinearLayoutCompat_android_gravity;
                    iA1 = ((api.androidx.appcompat.widget.TintTypedArray) o3).getInt(iA1, i1);
                    if (iA1 < 0) { block = 4; continue; }
                case 3:
                    ((api.androidx.appcompat.widget.LinearLayoutCompat) self).setGravity(iA1);
                case 4:
                    iA1 = api.androidx.appcompat.R$styleable.LinearLayoutCompat_android_baselineAligned;
                    iA1 = ((api.androidx.appcompat.widget.TintTypedArray) o3).getBoolean(iA1, i0);
                    if (iA1 != 0) { block = 6; continue; }
                case 5:
                    ((api.androidx.appcompat.widget.LinearLayoutCompat) self).setBaselineAligned(iA1);
                case 6:
                    iA1 = api.androidx.appcompat.R$styleable.LinearLayoutCompat_android_weightSum;
                    iA2 = -1082130432;
                    iA1 = Float.floatToRawIntBits(((api.androidx.appcompat.widget.TintTypedArray) o3).getFloat(iA1, Float.intBitsToFloat(iA2)));
                    ((api.androidx.appcompat.widget.LinearLayoutCompat) self).mWeightSum = Float.intBitsToFloat(iA1);
                    iA1 = api.androidx.appcompat.R$styleable.LinearLayoutCompat_android_baselineAlignedChildIndex;
                    iA1 = ((api.androidx.appcompat.widget.TintTypedArray) o3).getInt(iA1, i1);
                    ((api.androidx.appcompat.widget.LinearLayoutCompat) self).mBaselineAlignedChildIndex = iA1;
                    iA1 = api.androidx.appcompat.R$styleable.LinearLayoutCompat_measureWithLargestChild;
                    iA1 = ((api.androidx.appcompat.widget.TintTypedArray) o3).getBoolean(iA1, i2);
                    ((api.androidx.appcompat.widget.LinearLayoutCompat) self).mUseLargestChild = iA1;
                    iA1 = api.androidx.appcompat.R$styleable.LinearLayoutCompat_divider;
                    arg1 = ((api.androidx.appcompat.widget.TintTypedArray) o3).getDrawable(iA1);
                    ((api.androidx.appcompat.widget.LinearLayoutCompat) self).setDividerDrawable(arg1);
                    iA1 = api.androidx.appcompat.R$styleable.LinearLayoutCompat_showDividers;
                    iA1 = ((api.androidx.appcompat.widget.TintTypedArray) o3).getInt(iA1, i2);
                    ((api.androidx.appcompat.widget.LinearLayoutCompat) self).mShowDividers = iA1;
                    iA1 = api.androidx.appcompat.R$styleable.LinearLayoutCompat_dividerPadding;
                    iA1 = ((api.androidx.appcompat.widget.TintTypedArray) o3).getDimensionPixelSize(iA1, i2);
                    ((api.androidx.appcompat.widget.LinearLayoutCompat) self).mDividerPadding = iA1;
                    ((api.androidx.appcompat.widget.TintTypedArray) o3).recycle();
                    return;
            }
        }
    }

    /** forceUniformHeight(II)V */
    public static void forceUniformHeight(Object self, int arg1, int arg2) throws Throwable {
        Object o1 = null, o2 = null, o3 = null, o5 = null, o7 = null, o8 = null;
        int i0 = 0, i1 = 0, i2 = 0, i4 = 0, i5 = 0, i6 = 0, i7 = 0, i9 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.android.view.View) self).getMeasuredHeight();
                    i1 = 0x40000000;
                    i0 = api.android.view.View$MeasureSpec.makeMeasureSpec(i0, i1);
                    i1 = 0;
                    o1 = null;
                case 1:
                    if (i1 >= arg1) { block = 6; continue; }
                case 2:
                    o3 = ((api.androidx.appcompat.widget.LinearLayoutCompat) self).getVirtualChildAt(i1);
                    i2 = ((api.android.view.View) o3).getVisibility();
                    i4 = 8;
                    if (i2 == i4) { block = 5; continue; }
                case 3:
                    o2 = ((api.android.view.View) o3).getLayoutParams();
                    o8 = o2;
                    o8 = bridge.Runtime.cast(o8, api.androidx.appcompat.widget.LinearLayoutCompat$LayoutParams.class);
                    i2 = ((api.android.widget.LinearLayout$LayoutParams) o8).height;
                    i4 = -1;
                    if (i2 != i4) { block = 5; continue; }
                case 4:
                    i9 = ((api.android.widget.LinearLayout$LayoutParams) o8).width;
                    i2 = ((api.android.view.View) o3).getMeasuredWidth();
                    ((api.android.widget.LinearLayout$LayoutParams) o8).width = i2;
                    i5 = 0;
                    o5 = null;
                    i7 = 0;
                    o7 = null;
                    o2 = self;
                    i4 = arg2;
                    i6 = i0;
                    ((api.android.view.ViewGroup) o2).measureChildWithMargins(o3, i4, i5, i6, i7);
                    ((api.android.widget.LinearLayout$LayoutParams) o8).width = i9;
                case 5:
                    i1 = i1 + 1;
                    block = 1; continue;
                case 6:
                    return;
            }
        }
    }

    /** forceUniformWidth(II)V */
    public static void forceUniformWidth(Object self, int arg1, int arg2) throws Throwable {
        Object o1 = null, o2 = null, o3 = null, o5 = null, o7 = null, o8 = null;
        int i0 = 0, i1 = 0, i2 = 0, i4 = 0, i5 = 0, i6 = 0, i7 = 0, i9 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.android.view.View) self).getMeasuredWidth();
                    i1 = 0x40000000;
                    i0 = api.android.view.View$MeasureSpec.makeMeasureSpec(i0, i1);
                    i1 = 0;
                    o1 = null;
                case 1:
                    if (i1 >= arg1) { block = 6; continue; }
                case 2:
                    o3 = ((api.androidx.appcompat.widget.LinearLayoutCompat) self).getVirtualChildAt(i1);
                    i2 = ((api.android.view.View) o3).getVisibility();
                    i4 = 8;
                    if (i2 == i4) { block = 5; continue; }
                case 3:
                    o2 = ((api.android.view.View) o3).getLayoutParams();
                    o8 = o2;
                    o8 = bridge.Runtime.cast(o8, api.androidx.appcompat.widget.LinearLayoutCompat$LayoutParams.class);
                    i2 = ((api.android.widget.LinearLayout$LayoutParams) o8).width;
                    i4 = -1;
                    if (i2 != i4) { block = 5; continue; }
                case 4:
                    i9 = ((api.android.widget.LinearLayout$LayoutParams) o8).height;
                    i2 = ((api.android.view.View) o3).getMeasuredHeight();
                    ((api.android.widget.LinearLayout$LayoutParams) o8).height = i2;
                    i5 = 0;
                    o5 = null;
                    i7 = 0;
                    o7 = null;
                    o2 = self;
                    i4 = i0;
                    i6 = arg2;
                    ((api.android.view.ViewGroup) o2).measureChildWithMargins(o3, i4, i5, i6, i7);
                    ((api.android.widget.LinearLayout$LayoutParams) o8).height = i9;
                case 5:
                    i1 = i1 + 1;
                    block = 1; continue;
                case 6:
                    return;
            }
        }
    }

    /** setChildFrame(Landroid/view/View;IIII)V */
    public static void setChildFrame(Object self, Object arg1, int arg2, int arg3, int arg4, int arg5) throws Throwable {
        arg4 = arg4 + arg2;
        arg5 = arg5 + arg3;
        ((api.android.view.View) arg1).layout(arg2, arg3, arg4, arg5);
        return;
    }

    /** checkLayoutParams(Landroid/view/ViewGroup$LayoutParams;)Z */
    public static int checkLayoutParams(Object self, Object arg1) throws Throwable {
        int iA1 = 0;
        iA1 = (arg1 instanceof api.androidx.appcompat.widget.LinearLayoutCompat$LayoutParams ? 1 : 0);
        return iA1;
    }

    /** drawDividersHorizontal(Landroid/graphics/Canvas;)V */
    public static void drawDividersHorizontal(Object self, Object arg1) throws Throwable {
        Object o0 = null, o2 = null, o3 = null, o4 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, i4 = 0, i5 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.androidx.appcompat.widget.LinearLayoutCompat) self).getVirtualChildCount();
                    i1 = api.androidx.appcompat.widget.ViewUtils.isLayoutRtl(self);
                    i2 = 0;
                    o2 = null;
                case 1:
                    if (i2 >= i0) { block = 10; continue; }
                case 2:
                    o3 = ((api.androidx.appcompat.widget.LinearLayoutCompat) self).getVirtualChildAt(i2);
                    if (o3 == null) { block = 9; continue; }
                case 3:
                    i4 = ((api.android.view.View) o3).getVisibility();
                    i5 = 8;
                    if (i4 == i5) { block = 9; continue; }
                case 4:
                    i4 = ((api.androidx.appcompat.widget.LinearLayoutCompat) self).hasDividerBeforeChildAt(i2);
                    if (i4 == 0) { block = 9; continue; }
                case 5:
                    o4 = ((api.android.view.View) o3).getLayoutParams();
                    o4 = bridge.Runtime.cast(o4, api.androidx.appcompat.widget.LinearLayoutCompat$LayoutParams.class);
                    if (i1 == 0) { block = 7; continue; }
                case 6:
                    i3 = ((api.android.view.View) o3).getRight();
                    i4 = ((api.android.widget.LinearLayout$LayoutParams) o4).rightMargin;
                    i3 = i3 + i4;
                    block = 8; continue;
                case 7:
                    i3 = ((api.android.view.View) o3).getLeft();
                    i4 = ((api.android.widget.LinearLayout$LayoutParams) o4).leftMargin;
                    i3 = i3 - i4;
                    i4 = ((api.androidx.appcompat.widget.LinearLayoutCompat) self).mDividerWidth;
                    i3 = i3 - i4;
                case 8:
                    ((api.androidx.appcompat.widget.LinearLayoutCompat) self).drawVerticalDivider(arg1, i3);
                case 9:
                    i2 = i2 + 1;
                    block = 1; continue;
                case 10:
                    i2 = ((api.androidx.appcompat.widget.LinearLayoutCompat) self).hasDividerBeforeChildAt(i0);
                    if (i2 == 0) { block = 20; continue; }
                case 11:
                    i0 = i0 + -1;
                    o0 = ((api.androidx.appcompat.widget.LinearLayoutCompat) self).getVirtualChildAt(i0);
                    if (o0 != null) { block = 16; continue; }
                case 12:
                    if (i1 == 0) { block = 14; continue; }
                case 13:
                    i0 = ((api.android.view.View) self).getPaddingLeft();
                    block = 19; continue;
                case 14:
                    i0 = ((api.android.view.View) self).getWidth();
                    i1 = ((api.android.view.View) self).getPaddingRight();
                    i0 = i0 - i1;
                    i1 = ((api.androidx.appcompat.widget.LinearLayoutCompat) self).mDividerWidth;
                case 15:
                    i0 = i0 - i1;
                    block = 19; continue;
                case 16:
                    o2 = ((api.android.view.View) o0).getLayoutParams();
                    o2 = bridge.Runtime.cast(o2, api.androidx.appcompat.widget.LinearLayoutCompat$LayoutParams.class);
                    if (i1 == 0) { block = 18; continue; }
                case 17:
                    i0 = ((api.android.view.View) o0).getLeft();
                    i1 = ((api.android.widget.LinearLayout$LayoutParams) o2).leftMargin;
                    i0 = i0 - i1;
                    i1 = ((api.androidx.appcompat.widget.LinearLayoutCompat) self).mDividerWidth;
                    block = 15; continue;
                case 18:
                    i0 = ((api.android.view.View) o0).getRight();
                    i1 = ((api.android.widget.LinearLayout$LayoutParams) o2).rightMargin;
                    i0 = i0 + i1;
                case 19:
                    ((api.androidx.appcompat.widget.LinearLayoutCompat) self).drawVerticalDivider(arg1, i0);
                case 20:
                    return;
            }
        }
    }

    /** drawDividersVertical(Landroid/graphics/Canvas;)V */
    public static void drawDividersVertical(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, i4 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.androidx.appcompat.widget.LinearLayoutCompat) self).getVirtualChildCount();
                    i1 = 0;
                    o1 = null;
                case 1:
                    if (i1 >= i0) { block = 7; continue; }
                case 2:
                    o2 = ((api.androidx.appcompat.widget.LinearLayoutCompat) self).getVirtualChildAt(i1);
                    if (o2 == null) { block = 6; continue; }
                case 3:
                    i3 = ((api.android.view.View) o2).getVisibility();
                    i4 = 8;
                    if (i3 == i4) { block = 6; continue; }
                case 4:
                    i3 = ((api.androidx.appcompat.widget.LinearLayoutCompat) self).hasDividerBeforeChildAt(i1);
                    if (i3 == 0) { block = 6; continue; }
                case 5:
                    o3 = ((api.android.view.View) o2).getLayoutParams();
                    o3 = bridge.Runtime.cast(o3, api.androidx.appcompat.widget.LinearLayoutCompat$LayoutParams.class);
                    i2 = ((api.android.view.View) o2).getTop();
                    i3 = ((api.android.widget.LinearLayout$LayoutParams) o3).topMargin;
                    i2 = i2 - i3;
                    i3 = ((api.androidx.appcompat.widget.LinearLayoutCompat) self).mDividerHeight;
                    i2 = i2 - i3;
                    ((api.androidx.appcompat.widget.LinearLayoutCompat) self).drawHorizontalDivider(arg1, i2);
                case 6:
                    i1 = i1 + 1;
                    block = 1; continue;
                case 7:
                    i1 = ((api.androidx.appcompat.widget.LinearLayoutCompat) self).hasDividerBeforeChildAt(i0);
                    if (i1 == 0) { block = 12; continue; }
                case 8:
                    i0 = i0 + -1;
                    o0 = ((api.androidx.appcompat.widget.LinearLayoutCompat) self).getVirtualChildAt(i0);
                    if (o0 != null) { block = 10; continue; }
                case 9:
                    i0 = ((api.android.view.View) self).getHeight();
                    i1 = ((api.android.view.View) self).getPaddingBottom();
                    i0 = i0 - i1;
                    i1 = ((api.androidx.appcompat.widget.LinearLayoutCompat) self).mDividerHeight;
                    i0 = i0 - i1;
                    block = 11; continue;
                case 10:
                    o1 = ((api.android.view.View) o0).getLayoutParams();
                    o1 = bridge.Runtime.cast(o1, api.androidx.appcompat.widget.LinearLayoutCompat$LayoutParams.class);
                    i0 = ((api.android.view.View) o0).getBottom();
                    i1 = ((api.android.widget.LinearLayout$LayoutParams) o1).bottomMargin;
                    i0 = i0 + i1;
                case 11:
                    ((api.androidx.appcompat.widget.LinearLayoutCompat) self).drawHorizontalDivider(arg1, i0);
                case 12:
                    return;
            }
        }
    }

    /** drawHorizontalDivider(Landroid/graphics/Canvas;I)V */
    public static void drawHorizontalDivider(Object self, Object arg1, int arg2) throws Throwable {
        Object o0 = null, oA2 = null;
        int i1 = 0, i2 = 0, i3 = 0;
        o0 = ((api.androidx.appcompat.widget.LinearLayoutCompat) self).mDivider;
        i1 = ((api.android.view.View) self).getPaddingLeft();
        i2 = ((api.androidx.appcompat.widget.LinearLayoutCompat) self).mDividerPadding;
        i1 = i1 + i2;
        i2 = ((api.android.view.View) self).getWidth();
        i3 = ((api.android.view.View) self).getPaddingRight();
        i2 = i2 - i3;
        i3 = ((api.androidx.appcompat.widget.LinearLayoutCompat) self).mDividerPadding;
        i2 = i2 - i3;
        i3 = ((api.androidx.appcompat.widget.LinearLayoutCompat) self).mDividerHeight;
        i3 = i3 + arg2;
        ((api.android.graphics.drawable.Drawable) o0).setBounds(i1, arg2, i2, i3);
        oA2 = ((api.androidx.appcompat.widget.LinearLayoutCompat) self).mDivider;
        ((api.android.graphics.drawable.Drawable) oA2).draw(arg1);
        return;
    }

    /** drawVerticalDivider(Landroid/graphics/Canvas;I)V */
    public static void drawVerticalDivider(Object self, Object arg1, int arg2) throws Throwable {
        Object o0 = null, oA2 = null;
        int i1 = 0, i2 = 0, i3 = 0, i4 = 0;
        o0 = ((api.androidx.appcompat.widget.LinearLayoutCompat) self).mDivider;
        i1 = ((api.android.view.View) self).getPaddingTop();
        i2 = ((api.androidx.appcompat.widget.LinearLayoutCompat) self).mDividerPadding;
        i1 = i1 + i2;
        i2 = ((api.androidx.appcompat.widget.LinearLayoutCompat) self).mDividerWidth;
        i2 = i2 + arg2;
        i3 = ((api.android.view.View) self).getHeight();
        i4 = ((api.android.view.View) self).getPaddingBottom();
        i3 = i3 - i4;
        i4 = ((api.androidx.appcompat.widget.LinearLayoutCompat) self).mDividerPadding;
        i3 = i3 - i4;
        ((api.android.graphics.drawable.Drawable) o0).setBounds(arg2, i1, i2, i3);
        oA2 = ((api.androidx.appcompat.widget.LinearLayoutCompat) self).mDivider;
        ((api.android.graphics.drawable.Drawable) oA2).draw(arg1);
        return;
    }

    /** generateDefaultLayoutParams()Landroid/view/ViewGroup$LayoutParams; */
    public static Object generateDefaultLayoutParams(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.androidx.appcompat.widget.LinearLayoutCompat) self).generateDefaultLayoutParams();
        return o0;
    }

    /** generateDefaultLayoutParams()Landroidx/appcompat/widget/LinearLayoutCompat$LayoutParams; */
    public static Object generateDefaultLayoutParams$2(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0, i1 = 0, i2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.androidx.appcompat.widget.LinearLayoutCompat) self).mOrientation;
                    i1 = -2;
                    if (i0 != 0) { block = 2; continue; }
                case 1:
                    o0 = api.androidx.appcompat.widget.LinearLayoutCompat$LayoutParams.$allocate();
                    ((api.androidx.appcompat.widget.LinearLayoutCompat$LayoutParams) o0).$init(i1, i1);
                    return o0;
                case 2:
                    i2 = 1;
                    if (i0 != i2) { block = 4; continue; }
                case 3:
                    o0 = api.androidx.appcompat.widget.LinearLayoutCompat$LayoutParams.$allocate();
                    i2 = -1;
                    ((api.androidx.appcompat.widget.LinearLayoutCompat$LayoutParams) o0).$init(i2, i1);
                    return o0;
                case 4:
                    i0 = 0;
                    o0 = null;
                    return o0;
            }
        }
    }

    /** generateLayoutParams(Landroid/util/AttributeSet;)Landroid/view/ViewGroup$LayoutParams; */
    public static Object generateLayoutParams(Object self, Object arg1) throws Throwable {
        arg1 = ((api.androidx.appcompat.widget.LinearLayoutCompat) self).generateLayoutParams(arg1);
        return arg1;
    }

    /** generateLayoutParams(Landroid/view/ViewGroup$LayoutParams;)Landroid/view/ViewGroup$LayoutParams; */
    public static Object generateLayoutParams$2(Object self, Object arg1) throws Throwable {
        arg1 = ((api.androidx.appcompat.widget.LinearLayoutCompat) self).generateLayoutParams$2(arg1);
        return arg1;
    }

    /** generateLayoutParams(Landroid/util/AttributeSet;)Landroidx/appcompat/widget/LinearLayoutCompat$LayoutParams; */
    public static Object generateLayoutParams$3(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = api.androidx.appcompat.widget.LinearLayoutCompat$LayoutParams.$allocate();
        o1 = ((api.android.view.View) self).getContext();
        ((api.androidx.appcompat.widget.LinearLayoutCompat$LayoutParams) o0).$init(o1, arg1);
        return o0;
    }

    /** generateLayoutParams(Landroid/view/ViewGroup$LayoutParams;)Landroidx/appcompat/widget/LinearLayoutCompat$LayoutParams; */
    public static Object generateLayoutParams$4(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = (arg1 instanceof api.androidx.appcompat.widget.LinearLayoutCompat$LayoutParams ? 1 : 0);
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    o0 = api.androidx.appcompat.widget.LinearLayoutCompat$LayoutParams.$allocate();
                    arg1 = bridge.Runtime.cast(arg1, api.androidx.appcompat.widget.LinearLayoutCompat$LayoutParams.class);
                    ((api.androidx.appcompat.widget.LinearLayoutCompat$LayoutParams) o0).$init$2(arg1);
                    return o0;
                case 2:
                    i0 = (arg1 instanceof api.android.view.ViewGroup$MarginLayoutParams ? 1 : 0);
                    if (i0 == 0) { block = 4; continue; }
                case 3:
                    o0 = api.androidx.appcompat.widget.LinearLayoutCompat$LayoutParams.$allocate();
                    arg1 = bridge.Runtime.cast(arg1, api.android.view.ViewGroup$MarginLayoutParams.class);
                    ((api.androidx.appcompat.widget.LinearLayoutCompat$LayoutParams) o0).$init$2(arg1);
                    return o0;
                case 4:
                    o0 = api.androidx.appcompat.widget.LinearLayoutCompat$LayoutParams.$allocate();
                    ((api.androidx.appcompat.widget.LinearLayoutCompat$LayoutParams) o0).$init(arg1);
                    return o0;
            }
        }
    }

    /** getBaseline()I */
    public static int getBaseline(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, i4 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.androidx.appcompat.widget.LinearLayoutCompat) self).mBaselineAlignedChildIndex;
                    if (i0 >= 0) { block = 2; continue; }
                case 1:
                    i0 = ((api.android.view.View) self).$parent$getBaseline();
                    return i0;
                case 2:
                    i0 = ((api.android.view.ViewGroup) self).getChildCount();
                    i1 = ((api.androidx.appcompat.widget.LinearLayoutCompat) self).mBaselineAlignedChildIndex;
                    if (i0 <= i1) { block = 15; continue; }
                case 3:
                    o0 = ((api.android.view.ViewGroup) self).getChildAt(i1);
                    i1 = ((api.android.view.View) o0).getBaseline();
                    i2 = -1;
                    if (i1 != i2) { block = 7; continue; }
                case 4:
                    i0 = ((api.androidx.appcompat.widget.LinearLayoutCompat) self).mBaselineAlignedChildIndex;
                    if (i0 != 0) { block = 6; continue; }
                case 5:
                    return i2;
                case 6:
                    o0 = api.java.lang.RuntimeException.$allocate();
                    o1 = "mBaselineAlignedChildIndex of LinearLayout points to a View that doesn\'t know how to get its baseline.";
                    ((api.java.lang.RuntimeException) o0).$init(o1);
                    throw (Throwable) o0;
                case 7:
                    i2 = ((api.androidx.appcompat.widget.LinearLayoutCompat) self).mBaselineChildTop;
                    i3 = ((api.androidx.appcompat.widget.LinearLayoutCompat) self).mOrientation;
                    i4 = 1;
                    if (i3 != i4) { block = 14; continue; }
                case 8:
                    i3 = ((api.androidx.appcompat.widget.LinearLayoutCompat) self).mGravity;
                    i3 = i3 & 112;
                    i4 = 48;
                    if (i3 == i4) { block = 14; continue; }
                case 9:
                    i4 = 16;
                    if (i3 == i4) { block = 13; continue; }
                case 10:
                    i4 = 80;
                    if (i3 == i4) { block = 12; continue; }
                case 11:
                    block = 14; continue;
                case 12:
                    i2 = ((api.android.view.View) self).getBottom();
                    i3 = ((api.android.view.View) self).getTop();
                    i2 = i2 - i3;
                    i3 = ((api.android.view.View) self).getPaddingBottom();
                    i2 = i2 - i3;
                    i3 = ((api.androidx.appcompat.widget.LinearLayoutCompat) self).mTotalLength;
                    i2 = i2 - i3;
                    block = 14; continue;
                case 13:
                    i3 = ((api.android.view.View) self).getBottom();
                    i4 = ((api.android.view.View) self).getTop();
                    i3 = i3 - i4;
                    i4 = ((api.android.view.View) self).getPaddingTop();
                    i3 = i3 - i4;
                    i4 = ((api.android.view.View) self).getPaddingBottom();
                    i3 = i3 - i4;
                    i4 = ((api.androidx.appcompat.widget.LinearLayoutCompat) self).mTotalLength;
                    i3 = i3 - i4;
                    i3 = i3 / 2;
                    i2 = i2 + i3;
                case 14:
                    o0 = ((api.android.view.View) o0).getLayoutParams();
                    o0 = bridge.Runtime.cast(o0, api.androidx.appcompat.widget.LinearLayoutCompat$LayoutParams.class);
                    i0 = ((api.android.widget.LinearLayout$LayoutParams) o0).topMargin;
                    i2 = i2 + i0;
                    i2 = i2 + i1;
                    return i2;
                case 15:
                    o0 = api.java.lang.RuntimeException.$allocate();
                    o1 = "mBaselineAlignedChildIndex of LinearLayout set to an index that is out of bounds.";
                    ((api.java.lang.RuntimeException) o0).$init(o1);
                    throw (Throwable) o0;
            }
        }
    }

    /** getBaselineAlignedChildIndex()I */
    public static int getBaselineAlignedChildIndex(Object self) throws Throwable {
        int i0 = 0;
        i0 = ((api.androidx.appcompat.widget.LinearLayoutCompat) self).mBaselineAlignedChildIndex;
        return i0;
    }

    /** getChildrenSkipCount(Landroid/view/View;I)I */
    public static int getChildrenSkipCount(Object self, Object arg1, int arg2) throws Throwable {
        int iA1 = 0;
        iA1 = 0;
        arg1 = null;
        return iA1;
    }

    /** getDividerDrawable()Landroid/graphics/drawable/Drawable; */
    public static Object getDividerDrawable(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.androidx.appcompat.widget.LinearLayoutCompat) self).mDivider;
        return o0;
    }

    /** getDividerPadding()I */
    public static int getDividerPadding(Object self) throws Throwable {
        int i0 = 0;
        i0 = ((api.androidx.appcompat.widget.LinearLayoutCompat) self).mDividerPadding;
        return i0;
    }

    /** getDividerWidth()I */
    public static int getDividerWidth(Object self) throws Throwable {
        int i0 = 0;
        i0 = ((api.androidx.appcompat.widget.LinearLayoutCompat) self).mDividerWidth;
        return i0;
    }

    /** getGravity()I */
    public static int getGravity(Object self) throws Throwable {
        int i0 = 0;
        i0 = ((api.androidx.appcompat.widget.LinearLayoutCompat) self).mGravity;
        return i0;
    }

    /** getLocationOffset(Landroid/view/View;)I */
    public static int getLocationOffset(Object self, Object arg1) throws Throwable {
        int iA1 = 0;
        iA1 = 0;
        arg1 = null;
        return iA1;
    }

    /** getNextLocationOffset(Landroid/view/View;)I */
    public static int getNextLocationOffset(Object self, Object arg1) throws Throwable {
        int iA1 = 0;
        iA1 = 0;
        arg1 = null;
        return iA1;
    }

    /** getOrientation()I */
    public static int getOrientation(Object self) throws Throwable {
        int i0 = 0;
        i0 = ((api.androidx.appcompat.widget.LinearLayoutCompat) self).mOrientation;
        return i0;
    }

    /** getShowDividers()I */
    public static int getShowDividers(Object self) throws Throwable {
        int i0 = 0;
        i0 = ((api.androidx.appcompat.widget.LinearLayoutCompat) self).mShowDividers;
        return i0;
    }

    /** getVirtualChildAt(I)Landroid/view/View; */
    public static Object getVirtualChildAt(Object self, int arg1) throws Throwable {
        Object oA1 = null;
        oA1 = ((api.android.view.ViewGroup) self).getChildAt(arg1);
        return oA1;
    }

    /** getVirtualChildCount()I */
    public static int getVirtualChildCount(Object self) throws Throwable {
        int i0 = 0;
        i0 = ((api.android.view.ViewGroup) self).getChildCount();
        return i0;
    }

    /** getWeightSum()F */
    public static float getWeightSum(Object self) throws Throwable {
        int i0 = 0;
        i0 = Float.floatToRawIntBits(((api.androidx.appcompat.widget.LinearLayoutCompat) self).mWeightSum);
        return Float.intBitsToFloat(i0);
    }

    /** hasDividerBeforeChildAt(I)Z */
    public static int hasDividerBeforeChildAt(Object self, int arg1) throws Throwable {
        Object o0 = null, o2 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = 0;
                    o0 = null;
                    i1 = 1;
                    if (arg1 != 0) { block = 4; continue; }
                case 1:
                    arg1 = ((api.androidx.appcompat.widget.LinearLayoutCompat) self).mShowDividers;
                    arg1 = arg1 & i1;
                    if (arg1 == 0) { block = 3; continue; }
                case 2:
                    i0 = i1;
                case 3:
                    return i0;
                case 4:
                    i2 = ((api.android.view.ViewGroup) self).getChildCount();
                    if (arg1 != i2) { block = 8; continue; }
                case 5:
                    arg1 = ((api.androidx.appcompat.widget.LinearLayoutCompat) self).mShowDividers;
                    arg1 = arg1 & 4;
                    if (arg1 == 0) { block = 7; continue; }
                case 6:
                    i0 = i1;
                case 7:
                    return i0;
                case 8:
                    i2 = ((api.androidx.appcompat.widget.LinearLayoutCompat) self).mShowDividers;
                    i2 = i2 & 2;
                    if (i2 == 0) { block = 14; continue; }
                case 9:
                    arg1 = arg1 - i1;
                case 10:
                    if (arg1 < 0) { block = 14; continue; }
                case 11:
                    o2 = ((api.android.view.ViewGroup) self).getChildAt(arg1);
                    i2 = ((api.android.view.View) o2).getVisibility();
                    i3 = 8;
                    if (i2 == i3) { block = 13; continue; }
                case 12:
                    i0 = i1;
                    block = 14; continue;
                case 13:
                    arg1 = arg1 + -1;
                    block = 10; continue;
                case 14:
                    return i0;
            }
        }
    }

    /** isBaselineAligned()Z */
    public static int isBaselineAligned(Object self) throws Throwable {
        int i0 = 0;
        i0 = ((api.androidx.appcompat.widget.LinearLayoutCompat) self).mBaselineAligned;
        return i0;
    }

    /** isMeasureWithLargestChildEnabled()Z */
    public static int isMeasureWithLargestChildEnabled(Object self) throws Throwable {
        int i0 = 0;
        i0 = ((api.androidx.appcompat.widget.LinearLayoutCompat) self).mUseLargestChild;
        return i0;
    }

    /** layoutHorizontal(IIII)V */
    public static void layoutHorizontal(Object self, int arg1, int arg2, int arg3, int arg4) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o4 = null, o6 = null, o7 = null, o13 = null, o14 = null, o18 = null, oA1 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, i4 = 0, i5 = 0, i7 = 0, i8 = 0, i9 = 0, i10 = 0, i11 = 0, i12 = 0, i15 = 0, i16 = 0, i17 = 0, i18 = 0, i19 = 0, i20 = 0, i21 = 0, i22 = 0, i23 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o6 = self;
                    i0 = api.androidx.appcompat.widget.ViewUtils.isLayoutRtl(self);
                    i7 = ((api.android.view.View) self).getPaddingTop();
                    i1 = arg4 - arg2;
                    i2 = ((api.android.view.View) self).getPaddingBottom();
                    i8 = i1 - i2;
                    i1 = i1 - i7;
                    i2 = ((api.android.view.View) self).getPaddingBottom();
                    i9 = i1 - i2;
                    i10 = ((api.androidx.appcompat.widget.LinearLayoutCompat) self).getVirtualChildCount();
                    i1 = ((api.androidx.appcompat.widget.LinearLayoutCompat) o6).mGravity;
                    i2 = 0x800007;
                    i2 = i2 & i1;
                    i11 = i1 & 112;
                    i12 = ((api.androidx.appcompat.widget.LinearLayoutCompat) o6).mBaselineAligned;
                    o13 = ((api.androidx.appcompat.widget.LinearLayoutCompat) o6).mMaxAscent;
                    o14 = ((api.androidx.appcompat.widget.LinearLayoutCompat) o6).mMaxDescent;
                    i1 = ((api.android.view.View) self).getLayoutDirection();
                    i1 = api.androidx.core.view.GravityCompat.getAbsoluteGravity(i2, i1);
                    i15 = 2;
                    i5 = 1;
                    if (i1 == i5) { block = 4; continue; }
                case 1:
                    i2 = 5;
                    if (i1 == i2) { block = 3; continue; }
                case 2:
                    i1 = ((api.android.view.View) self).getPaddingLeft();
                    block = 5; continue;
                case 3:
                    i1 = ((api.android.view.View) self).getPaddingLeft();
                    i1 = i1 + arg3;
                    i1 = i1 - arg1;
                    i2 = ((api.androidx.appcompat.widget.LinearLayoutCompat) o6).mTotalLength;
                    i1 = i1 - i2;
                    block = 5; continue;
                case 4:
                    i1 = ((api.android.view.View) self).getPaddingLeft();
                    i2 = arg3 - arg1;
                    i3 = ((api.androidx.appcompat.widget.LinearLayoutCompat) o6).mTotalLength;
                    i2 = i2 - i3;
                    i2 = i2 / i15;
                    i1 = i1 + i2;
                case 5:
                    i2 = 0;
                    o2 = null;
                    if (i0 == 0) { block = 7; continue; }
                case 6:
                    i0 = i10 + -1;
                    i16 = i0;
                    i17 = -1;
                    block = 8; continue;
                case 7:
                    i16 = i2;
                    i17 = i5;
                case 8:
                    i3 = i2;
                case 9:
                    if (i3 >= i10) { block = 36; continue; }
                case 10:
                    i0 = i17 * i3;
                    i2 = i16 + i0;
                    o0 = ((api.androidx.appcompat.widget.LinearLayoutCompat) o6).getVirtualChildAt(i2);
                    if (o0 != null) { block = 13; continue; }
                case 11:
                    i0 = ((api.androidx.appcompat.widget.LinearLayoutCompat) o6).measureNullChild(i2);
                    i1 = i1 + i0;
                    i21 = i5;
                    i23 = i7;
                    i19 = i10;
                    i20 = i11;
                case 12:
                    i22 = -1;
                    block = 35; continue;
                case 13:
                    i5 = ((api.android.view.View) o0).getVisibility();
                    i15 = 8;
                    if (i5 == i15) { block = 34; continue; }
                case 14:
                    i15 = ((api.android.view.View) o0).getMeasuredWidth();
                    i5 = ((api.android.view.View) o0).getMeasuredHeight();
                    o18 = ((api.android.view.View) o0).getLayoutParams();
                    o4 = o18;
                    o4 = bridge.Runtime.cast(o4, api.androidx.appcompat.widget.LinearLayoutCompat$LayoutParams.class);
                    i18 = i3;
                    if (i12 == 0) { block = 17; continue; }
                case 15:
                    i3 = ((api.android.widget.LinearLayout$LayoutParams) o4).height;
                    i19 = i10;
                    i10 = -1;
                    if (i3 == i10) { block = 18; continue; }
                case 16:
                    i10 = ((api.android.view.View) o0).getBaseline();
                    block = 19; continue;
                case 17:
                    i19 = i10;
                case 18:
                    i10 = -1;
                case 19:
                    i3 = ((api.android.widget.LinearLayout$LayoutParams) o4).gravity;
                    if (i3 >= 0) { block = 21; continue; }
                case 20:
                    i3 = i11;
                case 21:
                    i3 = i3 & 112;
                    i20 = i11;
                    i11 = 16;
                    if (i3 == i11) { block = 30; continue; }
                case 22:
                    i11 = 48;
                    if (i3 == i11) { block = 28; continue; }
                case 23:
                    i11 = 80;
                    if (i3 == i11) { block = 26; continue; }
                case 24:
                    i3 = i7;
                    i11 = -1;
                case 25:
                    i21 = 1;
                    block = 31; continue;
                case 26:
                    i3 = i8 - i5;
                    i11 = ((api.android.widget.LinearLayout$LayoutParams) o4).bottomMargin;
                    i3 = i3 - i11;
                    i11 = -1;
                    if (i10 == i11) { block = 25; continue; }
                case 27:
                    i21 = ((api.android.view.View) o0).getMeasuredHeight();
                    i21 = i21 - i10;
                    i10 = 2;
                    i22 = ((int[]) o14)[i10];
                    i22 = i22 - i21;
                    i3 = i3 - i22;
                    block = 25; continue;
                case 28:
                    i11 = -1;
                    i3 = ((api.android.widget.LinearLayout$LayoutParams) o4).topMargin;
                    i3 = i3 + i7;
                    if (i10 == i11) { block = 25; continue; }
                case 29:
                    i21 = 1;
                    i22 = ((int[]) o13)[i21];
                    i22 = i22 - i10;
                    i3 = i3 + i22;
                    block = 31; continue;
                case 30:
                    i11 = -1;
                    i21 = 1;
                    i3 = i9 - i5;
                    i10 = 2;
                    i3 = i3 / i10;
                    i3 = i3 + i7;
                    i10 = ((api.android.widget.LinearLayout$LayoutParams) o4).topMargin;
                    i3 = i3 + i10;
                    i10 = ((api.android.widget.LinearLayout$LayoutParams) o4).bottomMargin;
                    i3 = i3 - i10;
                case 31:
                    i10 = ((api.androidx.appcompat.widget.LinearLayoutCompat) o6).hasDividerBeforeChildAt(i2);
                    if (i10 == 0) { block = 33; continue; }
                case 32:
                    i10 = ((api.androidx.appcompat.widget.LinearLayoutCompat) o6).mDividerWidth;
                    i1 = i1 + i10;
                case 33:
                    i10 = ((api.android.widget.LinearLayout$LayoutParams) o4).leftMargin;
                    i10 = i10 + i1;
                    i1 = ((api.androidx.appcompat.widget.LinearLayoutCompat) o6).getLocationOffset(o0);
                    i22 = i10 + i1;
                    oA1 = o0;
                    o0 = self;
                    o1 = oA1;
                    i11 = i2;
                    i2 = i22;
                    i23 = i7;
                    i22 = -1;
                    o7 = o4;
                    i4 = i15;
                    ((api.androidx.appcompat.widget.LinearLayoutCompat) o0).setChildFrame(o1, i2, i3, i4, i5);
                    i0 = ((api.android.widget.LinearLayout$LayoutParams) o7).rightMargin;
                    i15 = i15 + i0;
                    o0 = oA1;
                    i1 = ((api.androidx.appcompat.widget.LinearLayoutCompat) o6).getNextLocationOffset(o0);
                    i15 = i15 + i1;
                    i10 = i10 + i15;
                    i0 = ((api.androidx.appcompat.widget.LinearLayoutCompat) o6).getChildrenSkipCount(o0, i11);
                    i3 = i18 + i0;
                    i1 = i10;
                    block = 35; continue;
                case 34:
                    i18 = i3;
                    i23 = i7;
                    i19 = i10;
                    i20 = i11;
                    i21 = 1;
                    block = 12; continue;
                case 35:
                    i3 = i3 + 1;
                    i10 = i19;
                    i11 = i20;
                    i5 = i21;
                    i7 = i23;
                    i15 = 2;
                    block = 9; continue;
                case 36:
                    return;
            }
        }
    }

    /** layoutVertical(IIII)V */
    public static void layoutVertical(Object self, int arg1, int arg2, int arg3, int arg4) throws Throwable {
        Object o0 = null, o1 = null, o5 = null, o6 = null, o13 = null, o14 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, i4 = 0, i5 = 0, i7 = 0, i8 = 0, i9 = 0, i10 = 0, i11 = 0, i12 = 0, i14 = 0, i15 = 0, i16 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o6 = self;
                    i7 = ((api.android.view.View) self).getPaddingLeft();
                    i0 = arg3 - arg1;
                    i1 = ((api.android.view.View) self).getPaddingRight();
                    i8 = i0 - i1;
                    i0 = i0 - i7;
                    i1 = ((api.android.view.View) self).getPaddingRight();
                    i9 = i0 - i1;
                    i10 = ((api.androidx.appcompat.widget.LinearLayoutCompat) self).getVirtualChildCount();
                    i0 = ((api.androidx.appcompat.widget.LinearLayoutCompat) o6).mGravity;
                    i1 = i0 & 112;
                    i2 = 0x800007;
                    i11 = i0 & i2;
                    i0 = 16;
                    if (i1 == i0) { block = 4; continue; }
                case 1:
                    i0 = 80;
                    if (i1 == i0) { block = 3; continue; }
                case 2:
                    i0 = ((api.android.view.View) self).getPaddingTop();
                    block = 5; continue;
                case 3:
                    i0 = ((api.android.view.View) self).getPaddingTop();
                    i0 = i0 + arg4;
                    i0 = i0 - arg2;
                    i1 = ((api.androidx.appcompat.widget.LinearLayoutCompat) o6).mTotalLength;
                    i0 = i0 - i1;
                    block = 5; continue;
                case 4:
                    i0 = ((api.android.view.View) self).getPaddingTop();
                    i1 = arg4 - arg2;
                    i2 = ((api.androidx.appcompat.widget.LinearLayoutCompat) o6).mTotalLength;
                    i1 = i1 - i2;
                    i1 = i1 / 2;
                    i0 = i0 + i1;
                case 5:
                    i1 = 0;
                    o1 = null;
                    i12 = i1;
                case 6:
                    if (i12 >= i10) { block = 24; continue; }
                case 7:
                    o13 = ((api.androidx.appcompat.widget.LinearLayoutCompat) o6).getVirtualChildAt(i12);
                    i14 = 1;
                    if (o13 != null) { block = 10; continue; }
                case 8:
                    i1 = ((api.androidx.appcompat.widget.LinearLayoutCompat) o6).measureNullChild(i12);
                    i0 = i0 + i1;
                case 9:
                    i1 = i14;
                    block = 23; continue;
                case 10:
                    i1 = ((api.android.view.View) o13).getVisibility();
                    i2 = 8;
                    if (i1 == i2) { block = 9; continue; }
                case 11:
                    i4 = ((api.android.view.View) o13).getMeasuredWidth();
                    i15 = ((api.android.view.View) o13).getMeasuredHeight();
                    o1 = ((api.android.view.View) o13).getLayoutParams();
                    o5 = o1;
                    o5 = bridge.Runtime.cast(o5, api.androidx.appcompat.widget.LinearLayoutCompat$LayoutParams.class);
                    i1 = ((api.android.widget.LinearLayout$LayoutParams) o5).gravity;
                    if (i1 >= 0) { block = 13; continue; }
                case 12:
                    i1 = i11;
                case 13:
                    i2 = ((api.android.view.View) self).getLayoutDirection();
                    i1 = api.androidx.core.view.GravityCompat.getAbsoluteGravity(i1, i2);
                    i1 = i1 & 7;
                    if (i1 == i14) { block = 19; continue; }
                case 14:
                    i2 = 5;
                    if (i1 == i2) { block = 17; continue; }
                case 15:
                    i1 = ((api.android.widget.LinearLayout$LayoutParams) o5).leftMargin;
                    i1 = i1 + i7;
                case 16:
                    i2 = i1;
                    block = 20; continue;
                case 17:
                    i1 = i8 - i4;
                    i2 = ((api.android.widget.LinearLayout$LayoutParams) o5).rightMargin;
                case 18:
                    i1 = i1 - i2;
                    block = 16; continue;
                case 19:
                    i1 = i9 - i4;
                    i1 = i1 / 2;
                    i1 = i1 + i7;
                    i2 = ((api.android.widget.LinearLayout$LayoutParams) o5).leftMargin;
                    i1 = i1 + i2;
                    i2 = ((api.android.widget.LinearLayout$LayoutParams) o5).rightMargin;
                    block = 18; continue;
                case 20:
                    i1 = ((api.androidx.appcompat.widget.LinearLayoutCompat) o6).hasDividerBeforeChildAt(i12);
                    if (i1 == 0) { block = 22; continue; }
                case 21:
                    i1 = ((api.androidx.appcompat.widget.LinearLayoutCompat) o6).mDividerHeight;
                    i0 = i0 + i1;
                case 22:
                    i1 = ((api.android.widget.LinearLayout$LayoutParams) o5).topMargin;
                    i16 = i0 + i1;
                    i0 = ((api.androidx.appcompat.widget.LinearLayoutCompat) o6).getLocationOffset(o13);
                    i3 = i16 + i0;
                    o0 = self;
                    o1 = o13;
                    o14 = o5;
                    i5 = i15;
                    ((api.androidx.appcompat.widget.LinearLayoutCompat) o0).setChildFrame(o1, i2, i3, i4, i5);
                    i0 = ((api.android.widget.LinearLayout$LayoutParams) o14).bottomMargin;
                    i15 = i15 + i0;
                    i0 = ((api.androidx.appcompat.widget.LinearLayoutCompat) o6).getNextLocationOffset(o13);
                    i15 = i15 + i0;
                    i16 = i16 + i15;
                    i0 = ((api.androidx.appcompat.widget.LinearLayoutCompat) o6).getChildrenSkipCount(o13, i12);
                    i12 = i12 + i0;
                    i0 = i16;
                    i1 = 1;
                case 23:
                    i12 = i12 + i1;
                    block = 6; continue;
                case 24:
                    return;
            }
        }
    }

    /** measureChildBeforeLayout(Landroid/view/View;IIIII)V */
    public static void measureChildBeforeLayout(Object self, Object arg1, int arg2, int arg3, int arg4, int arg5, int arg6) throws Throwable {
        Object o0 = null, o1 = null;
        int i2 = 0, i3 = 0, i4 = 0, i5 = 0;
        o0 = self;
        o1 = arg1;
        i2 = arg3;
        i3 = arg4;
        i4 = arg5;
        i5 = arg6;
        ((api.android.view.ViewGroup) o0).measureChildWithMargins(o1, i2, i3, i4, i5);
        return;
    }

    /** measureHorizontal(II)V */
    public static void measureHorizontal(Object self, int arg1, int arg2) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null, o7 = null, o8 = null, o10 = null, o14 = null, o15 = null, o20 = null, o21 = null, o26 = null, o28 = null, o29 = null, o31 = null, o34 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, i4 = 0, i5 = 0, i6 = 0, i8 = 0, i9 = 0, i10 = 0, i11 = 0, i12 = 0, i13 = 0, i14 = 0, i16 = 0, i17 = 0, i18 = 0, i19 = 0, i20 = 0, i21 = 0, i22 = 0, i23 = 0, i24 = 0, i25 = 0, i26 = 0, i27 = 0, i29 = 0, i30 = 0, i32 = 0, i33 = 0, i34 = 0, i35 = 0, i36 = 0, i37 = 0, i38 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o7 = self;
                    i8 = arg1;
                    i9 = arg2;
                    i10 = 0;
                    o10 = null;
                    ((api.androidx.appcompat.widget.LinearLayoutCompat) o7).mTotalLength = i10;
                    i11 = ((api.androidx.appcompat.widget.LinearLayoutCompat) self).getVirtualChildCount();
                    i12 = api.android.view.View$MeasureSpec.getMode(arg1);
                    i13 = api.android.view.View$MeasureSpec.getMode(arg2);
                    o0 = ((api.androidx.appcompat.widget.LinearLayoutCompat) o7).mMaxAscent;
                    i14 = 4;
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    o0 = ((api.androidx.appcompat.widget.LinearLayoutCompat) o7).mMaxDescent;
                    if (o0 != null) { block = 3; continue; }
                case 2:
                    o0 = new int[i14];
                    ((api.androidx.appcompat.widget.LinearLayoutCompat) o7).mMaxAscent = o0;
                    o0 = new int[i14];
                    ((api.androidx.appcompat.widget.LinearLayoutCompat) o7).mMaxDescent = o0;
                case 3:
                    o15 = ((api.androidx.appcompat.widget.LinearLayoutCompat) o7).mMaxAscent;
                    o6 = ((api.androidx.appcompat.widget.LinearLayoutCompat) o7).mMaxDescent;
                    i16 = 3;
                    i5 = -1;
                    ((int[]) o15)[i16] = i5;
                    i17 = 2;
                    ((int[]) o15)[i17] = i5;
                    i18 = 1;
                    ((int[]) o15)[i18] = i5;
                    ((int[]) o15)[i10] = i5;
                    ((int[]) o6)[i16] = i5;
                    ((int[]) o6)[i17] = i5;
                    ((int[]) o6)[i18] = i5;
                    ((int[]) o6)[i10] = i5;
                    i4 = ((api.androidx.appcompat.widget.LinearLayoutCompat) o7).mBaselineAligned;
                    i3 = ((api.androidx.appcompat.widget.LinearLayoutCompat) o7).mUseLargestChild;
                    i2 = 0x40000000;
                    if (i12 != i2) { block = 5; continue; }
                case 4:
                    i19 = i18;
                    block = 6; continue;
                case 5:
                    i19 = i10;
                case 6:
                    i20 = 0;
                    o20 = null;
                    i1 = i10;
                    i14 = i1;
                    i21 = i14;
                    i22 = i21;
                    i23 = i22;
                    i24 = i23;
                    i25 = i24;
                    i27 = i25;
                    i26 = i18;
                    i0 = i20;
                case 7:
                    o28 = o6;
                    i5 = 8;
                    if (i1 >= i11) { block = 64; continue; }
                case 8:
                    o6 = ((api.androidx.appcompat.widget.LinearLayoutCompat) o7).getVirtualChildAt(i1);
                    if (o6 != null) { block = 11; continue; }
                case 9:
                    i5 = ((api.androidx.appcompat.widget.LinearLayoutCompat) o7).mTotalLength;
                    i6 = ((api.androidx.appcompat.widget.LinearLayoutCompat) o7).measureNullChild(i1);
                    i5 = i5 + i6;
                    ((api.androidx.appcompat.widget.LinearLayoutCompat) o7).mTotalLength = i5;
                case 10:
                    i33 = i3;
                    i37 = i4;
                    i38 = i2;
                    i2 = i1;
                    i1 = i38;
                    block = 63; continue;
                case 11:
                    i10 = ((api.android.view.View) o6).getVisibility();
                    if (i10 != i5) { block = 13; continue; }
                case 12:
                    i5 = ((api.androidx.appcompat.widget.LinearLayoutCompat) o7).getChildrenSkipCount(o6, i1);
                    i1 = i1 + i5;
                    block = 10; continue;
                case 13:
                    i5 = ((api.androidx.appcompat.widget.LinearLayoutCompat) o7).hasDividerBeforeChildAt(i1);
                    if (i5 == 0) { block = 15; continue; }
                case 14:
                    i5 = ((api.androidx.appcompat.widget.LinearLayoutCompat) o7).mTotalLength;
                    i10 = ((api.androidx.appcompat.widget.LinearLayoutCompat) o7).mDividerWidth;
                    i5 = i5 + i10;
                    ((api.androidx.appcompat.widget.LinearLayoutCompat) o7).mTotalLength = i5;
                case 15:
                    o5 = ((api.android.view.View) o6).getLayoutParams();
                    o10 = o5;
                    o10 = bridge.Runtime.cast(o10, api.androidx.appcompat.widget.LinearLayoutCompat$LayoutParams.class);
                    i5 = Float.floatToRawIntBits(((api.android.widget.LinearLayout$LayoutParams) o10).weight);
                    i32 = Float.floatToRawIntBits(Float.intBitsToFloat(i0) + Float.intBitsToFloat(i5));
                    if (i12 != i2) { block = 24; continue; }
                case 16:
                    i0 = ((api.android.widget.LinearLayout$LayoutParams) o10).width;
                    if (i0 != 0) { block = 24; continue; }
                case 17:
                    i0 = bridge.Runtime.cmpl(Float.intBitsToFloat(i5), Float.intBitsToFloat(i20));
                    if (i0 <= 0) { block = 24; continue; }
                case 18:
                    if (i19 == 0) { block = 20; continue; }
                case 19:
                    i0 = ((api.androidx.appcompat.widget.LinearLayoutCompat) o7).mTotalLength;
                    i5 = ((api.android.widget.LinearLayout$LayoutParams) o10).leftMargin;
                    i2 = ((api.android.widget.LinearLayout$LayoutParams) o10).rightMargin;
                    i5 = i5 + i2;
                    i0 = i0 + i5;
                    ((api.androidx.appcompat.widget.LinearLayoutCompat) o7).mTotalLength = i0;
                    block = 21; continue;
                case 20:
                    i0 = ((api.androidx.appcompat.widget.LinearLayoutCompat) o7).mTotalLength;
                    i2 = ((api.android.widget.LinearLayout$LayoutParams) o10).leftMargin;
                    i2 = i2 + i0;
                    i5 = ((api.android.widget.LinearLayout$LayoutParams) o10).rightMargin;
                    i2 = i2 + i5;
                    i0 = api.java.lang.Math.max(i0, i2);
                    ((api.androidx.appcompat.widget.LinearLayoutCompat) o7).mTotalLength = i0;
                case 21:
                    if (i4 == 0) { block = 23; continue; }
                case 22:
                    i0 = 0;
                    o0 = null;
                    i2 = api.android.view.View$MeasureSpec.makeMeasureSpec(i0, i0);
                    ((api.android.view.View) o6).measure(i2, i2);
                    i35 = i1;
                    i33 = i3;
                    i37 = i4;
                    o3 = o6;
                    i29 = -2;
                    block = 38; continue;
                case 23:
                    i35 = i1;
                    i33 = i3;
                    i37 = i4;
                    o3 = o6;
                    i24 = i18;
                    i1 = 0x40000000;
                    i29 = -2;
                    block = 39; continue;
                case 24:
                    i0 = ((api.android.widget.LinearLayout$LayoutParams) o10).width;
                    if (i0 != 0) { block = 27; continue; }
                case 25:
                    i0 = bridge.Runtime.cmpl(Float.intBitsToFloat(i5), Float.intBitsToFloat(i20));
                    if (i0 <= 0) { block = 27; continue; }
                case 26:
                    i5 = -2;
                    ((api.android.widget.LinearLayout$LayoutParams) o10).width = i5;
                    i2 = 0;
                    o2 = null;
                    block = 28; continue;
                case 27:
                    i5 = -2;
                    i2 = -2147483648;
                case 28:
                    i0 = bridge.Runtime.cmpl(Float.intBitsToFloat(i32), Float.intBitsToFloat(i20));
                    if (i0 != 0) { block = 30; continue; }
                case 29:
                    i0 = ((api.androidx.appcompat.widget.LinearLayoutCompat) o7).mTotalLength;
                    i29 = i0;
                    block = 31; continue;
                case 30:
                    i29 = 0;
                    o29 = null;
                case 31:
                    i34 = 0;
                    o34 = null;
                    o0 = self;
                    i35 = i1;
                    o1 = o6;
                    i36 = i2;
                    i2 = i35;
                    i33 = i3;
                    i3 = arg1;
                    i37 = i4;
                    i4 = i29;
                    i29 = i5;
                    i9 = -1;
                    i5 = arg2;
                    o31 = o6;
                    i9 = -2147483648;
                    i6 = i34;
                    ((api.androidx.appcompat.widget.LinearLayoutCompat) o0).measureChildBeforeLayout(o1, i2, i3, i4, i5, i6);
                    i0 = i36;
                    if (i0 == i9) { block = 33; continue; }
                case 32:
                    ((api.android.widget.LinearLayout$LayoutParams) o10).width = i0;
                case 33:
                    i0 = ((api.android.view.View) o31).getMeasuredWidth();
                    if (i19 == 0) { block = 35; continue; }
                case 34:
                    i1 = ((api.androidx.appcompat.widget.LinearLayoutCompat) o7).mTotalLength;
                    i2 = ((api.android.widget.LinearLayout$LayoutParams) o10).leftMargin;
                    i2 = i2 + i0;
                    i3 = ((api.android.widget.LinearLayout$LayoutParams) o10).rightMargin;
                    i2 = i2 + i3;
                    o3 = o31;
                    i4 = ((api.androidx.appcompat.widget.LinearLayoutCompat) o7).getNextLocationOffset(o3);
                    i2 = i2 + i4;
                    i1 = i1 + i2;
                    ((api.androidx.appcompat.widget.LinearLayoutCompat) o7).mTotalLength = i1;
                    block = 36; continue;
                case 35:
                    o3 = o31;
                    i1 = ((api.androidx.appcompat.widget.LinearLayoutCompat) o7).mTotalLength;
                    i2 = i1 + i0;
                    i4 = ((api.android.widget.LinearLayout$LayoutParams) o10).leftMargin;
                    i2 = i2 + i4;
                    i4 = ((api.android.widget.LinearLayout$LayoutParams) o10).rightMargin;
                    i2 = i2 + i4;
                    i4 = ((api.androidx.appcompat.widget.LinearLayoutCompat) o7).getNextLocationOffset(o3);
                    i2 = i2 + i4;
                    i1 = api.java.lang.Math.max(i1, i2);
                    ((api.androidx.appcompat.widget.LinearLayoutCompat) o7).mTotalLength = i1;
                case 36:
                    if (i33 == 0) { block = 38; continue; }
                case 37:
                    i14 = api.java.lang.Math.max(i0, i14);
                case 38:
                    i1 = 0x40000000;
                case 39:
                    if (i13 == i1) { block = 42; continue; }
                case 40:
                    i0 = ((api.android.widget.LinearLayout$LayoutParams) o10).height;
                    i2 = -1;
                    if (i0 != i2) { block = 42; continue; }
                case 41:
                    i0 = i18;
                    i27 = i0;
                    block = 43; continue;
                case 42:
                    i0 = 0;
                    o0 = null;
                case 43:
                    i2 = ((api.android.widget.LinearLayout$LayoutParams) o10).topMargin;
                    i4 = ((api.android.widget.LinearLayout$LayoutParams) o10).bottomMargin;
                    i2 = i2 + i4;
                    i4 = ((api.android.view.View) o3).getMeasuredHeight();
                    i4 = i4 + i2;
                    i5 = ((api.android.view.View) o3).getMeasuredState();
                    i6 = i25;
                    i25 = api.android.view.View.combineMeasuredStates(i6, i5);
                    if (i37 == 0) { block = 48; continue; }
                case 44:
                    i5 = ((api.android.view.View) o3).getBaseline();
                    i6 = -1;
                    if (i5 == i6) { block = 48; continue; }
                case 45:
                    i6 = ((api.android.widget.LinearLayout$LayoutParams) o10).gravity;
                    if (i6 >= 0) { block = 47; continue; }
                case 46:
                    i6 = ((api.androidx.appcompat.widget.LinearLayoutCompat) o7).mGravity;
                case 47:
                    i6 = i6 & 112;
                    i9 = 4;
                    i6 = i6 >> i9;
                    i6 = i6 & -2;
                    i6 = i6 >> 1;
                    i9 = ((int[]) o15)[i6];
                    i9 = api.java.lang.Math.max(i9, i5);
                    ((int[]) o15)[i6] = i9;
                    i9 = ((int[]) o28)[i6];
                    i5 = i4 - i5;
                    i5 = api.java.lang.Math.max(i9, i5);
                    ((int[]) o28)[i6] = i5;
                case 48:
                    i5 = i21;
                    i21 = api.java.lang.Math.max(i5, i4);
                    if (i26 == 0) { block = 51; continue; }
                case 49:
                    i5 = ((api.android.widget.LinearLayout$LayoutParams) o10).height;
                    i6 = -1;
                    if (i5 != i6) { block = 51; continue; }
                case 50:
                    i26 = i18;
                    block = 52; continue;
                case 51:
                    i26 = 0;
                    o26 = null;
                case 52:
                    i5 = Float.floatToRawIntBits(((api.android.widget.LinearLayout$LayoutParams) o10).weight);
                    i5 = bridge.Runtime.cmpl(Float.intBitsToFloat(i5), Float.intBitsToFloat(i20));
                    if (i5 <= 0) { block = 58; continue; }
                case 53:
                    if (i0 == 0) { block = 55; continue; }
                case 54:
                    i10 = i23;
                    block = 56; continue;
                case 55:
                    i2 = i4;
                    block = 54; continue;
                case 56:
                    i23 = api.java.lang.Math.max(i10, i2);
                case 57:
                    i10 = i35;
                    block = 62; continue;
                case 58:
                    i10 = i23;
                    if (i0 == 0) { block = 60; continue; }
                case 59:
                    i4 = i22;
                    block = 61; continue;
                case 60:
                    i2 = i4;
                    block = 59; continue;
                case 61:
                    i22 = api.java.lang.Math.max(i4, i2);
                    i23 = i10;
                    block = 57; continue;
                case 62:
                    i0 = ((api.androidx.appcompat.widget.LinearLayoutCompat) o7).getChildrenSkipCount(o3, i10);
                    i0 = i0 + i10;
                    i2 = i0;
                    i0 = i32;
                case 63:
                    i2 = i2 + 1;
                    i9 = arg2;
                    o6 = o28;
                    i3 = i33;
                    i4 = i37;
                    i5 = -1;
                    i10 = 0;
                    o10 = null;
                    i38 = i2;
                    i2 = i1;
                    i1 = i38;
                    block = 7; continue;
                case 64:
                    i1 = i2;
                    i33 = i3;
                    i37 = i4;
                    i2 = i21;
                    i4 = i22;
                    i10 = i23;
                    i6 = i25;
                    i9 = -2147483648;
                    i29 = -2;
                    i3 = ((api.androidx.appcompat.widget.LinearLayoutCompat) o7).mTotalLength;
                    if (i3 <= 0) { block = 67; continue; }
                case 65:
                    i3 = ((api.androidx.appcompat.widget.LinearLayoutCompat) o7).hasDividerBeforeChildAt(i11);
                    if (i3 == 0) { block = 67; continue; }
                case 66:
                    i3 = ((api.androidx.appcompat.widget.LinearLayoutCompat) o7).mTotalLength;
                    i1 = ((api.androidx.appcompat.widget.LinearLayoutCompat) o7).mDividerWidth;
                    i3 = i3 + i1;
                    ((api.androidx.appcompat.widget.LinearLayoutCompat) o7).mTotalLength = i3;
                case 67:
                    i1 = ((int[]) o15)[i18];
                    i3 = -1;
                    if (i1 != i3) { block = 73; continue; }
                case 68:
                    i21 = 0;
                    o21 = null;
                    i5 = ((int[]) o15)[i21];
                    if (i5 != i3) { block = 73; continue; }
                case 69:
                    i5 = ((int[]) o15)[i17];
                    if (i5 != i3) { block = 73; continue; }
                case 70:
                    i5 = ((int[]) o15)[i16];
                    if (i5 == i3) { block = 72; continue; }
                case 71:
                    block = 73; continue;
                case 72:
                    i1 = i2;
                    i21 = i6;
                    block = 74; continue;
                case 73:
                    i3 = ((int[]) o15)[i16];
                    i5 = 0;
                    o5 = null;
                    i9 = ((int[]) o15)[i5];
                    i5 = ((int[]) o15)[i17];
                    i1 = api.java.lang.Math.max(i1, i5);
                    i1 = api.java.lang.Math.max(i9, i1);
                    i1 = api.java.lang.Math.max(i3, i1);
                    i3 = ((int[]) o28)[i16];
                    i5 = 0;
                    o5 = null;
                    i9 = ((int[]) o28)[i5];
                    i5 = ((int[]) o28)[i18];
                    i21 = i6;
                    i6 = ((int[]) o28)[i17];
                    i5 = api.java.lang.Math.max(i5, i6);
                    i5 = api.java.lang.Math.max(i9, i5);
                    i3 = api.java.lang.Math.max(i3, i5);
                    i1 = i1 + i3;
                    i1 = api.java.lang.Math.max(i2, i1);
                case 74:
                    if (i33 == 0) { block = 78; continue; }
                case 75:
                    i2 = -2147483648;
                    if (i12 == i2) { block = 77; continue; }
                case 76:
                    if (i12 != 0) { block = 78; continue; }
                case 77:
                    i2 = 0;
                    o2 = null;
                    block = 79; continue;
                case 78:
                    i23 = i1;
                    block = 90; continue;
                case 79:
                    ((api.androidx.appcompat.widget.LinearLayoutCompat) o7).mTotalLength = i2;
                    i2 = 0;
                    o2 = null;
                case 80:
                    if (i2 >= i11) { block = 78; continue; }
                case 81:
                    o3 = ((api.androidx.appcompat.widget.LinearLayoutCompat) o7).getVirtualChildAt(i2);
                    if (o3 != null) { block = 83; continue; }
                case 82:
                    i3 = ((api.androidx.appcompat.widget.LinearLayoutCompat) o7).mTotalLength;
                    i5 = ((api.androidx.appcompat.widget.LinearLayoutCompat) o7).measureNullChild(i2);
                    i3 = i3 + i5;
                    ((api.androidx.appcompat.widget.LinearLayoutCompat) o7).mTotalLength = i3;
                    block = 85; continue;
                case 83:
                    i5 = ((api.android.view.View) o3).getVisibility();
                    i6 = 8;
                    if (i5 != i6) { block = 86; continue; }
                case 84:
                    i3 = ((api.androidx.appcompat.widget.LinearLayoutCompat) o7).getChildrenSkipCount(o3, i2);
                    i2 = i2 + i3;
                case 85:
                    i23 = i1;
                    block = 89; continue;
                case 86:
                    o5 = ((api.android.view.View) o3).getLayoutParams();
                    o5 = bridge.Runtime.cast(o5, api.androidx.appcompat.widget.LinearLayoutCompat$LayoutParams.class);
                    if (i19 == 0) { block = 88; continue; }
                case 87:
                    i6 = ((api.androidx.appcompat.widget.LinearLayoutCompat) o7).mTotalLength;
                    i9 = ((api.android.widget.LinearLayout$LayoutParams) o5).leftMargin;
                    i9 = i9 + i14;
                    i5 = ((api.android.widget.LinearLayout$LayoutParams) o5).rightMargin;
                    i9 = i9 + i5;
                    i3 = ((api.androidx.appcompat.widget.LinearLayoutCompat) o7).getNextLocationOffset(o3);
                    i9 = i9 + i3;
                    i6 = i6 + i9;
                    ((api.androidx.appcompat.widget.LinearLayoutCompat) o7).mTotalLength = i6;
                    block = 85; continue;
                case 88:
                    i6 = ((api.androidx.appcompat.widget.LinearLayoutCompat) o7).mTotalLength;
                    i9 = i6 + i14;
                    i23 = i1;
                    i1 = ((api.android.widget.LinearLayout$LayoutParams) o5).leftMargin;
                    i9 = i9 + i1;
                    i1 = ((api.android.widget.LinearLayout$LayoutParams) o5).rightMargin;
                    i9 = i9 + i1;
                    i1 = ((api.androidx.appcompat.widget.LinearLayoutCompat) o7).getNextLocationOffset(o3);
                    i9 = i9 + i1;
                    i1 = api.java.lang.Math.max(i6, i9);
                    ((api.androidx.appcompat.widget.LinearLayoutCompat) o7).mTotalLength = i1;
                case 89:
                    i2 = i2 + 1;
                    i1 = i23;
                    block = 80; continue;
                case 90:
                    i1 = ((api.androidx.appcompat.widget.LinearLayoutCompat) o7).mTotalLength;
                    i2 = ((api.android.view.View) self).getPaddingLeft();
                    i3 = ((api.android.view.View) self).getPaddingRight();
                    i2 = i2 + i3;
                    i1 = i1 + i2;
                    ((api.androidx.appcompat.widget.LinearLayoutCompat) o7).mTotalLength = i1;
                    i2 = ((api.android.view.View) self).getSuggestedMinimumWidth();
                    i1 = api.java.lang.Math.max(i1, i2);
                    i2 = 0;
                    o2 = null;
                    i1 = api.android.view.View.resolveSizeAndState(i1, i8, i2);
                    i2 = 0xffffff;
                    i2 = i2 & i1;
                    i3 = ((api.androidx.appcompat.widget.LinearLayoutCompat) o7).mTotalLength;
                    i2 = i2 - i3;
                    if (i24 != 0) { block = 105; continue; }
                case 91:
                    if (i2 == 0) { block = 94; continue; }
                case 92:
                    i5 = bridge.Runtime.cmpl(Float.intBitsToFloat(i0), Float.intBitsToFloat(i20));
                    if (i5 <= 0) { block = 94; continue; }
                case 93:
                    block = 105; continue;
                case 94:
                    i0 = api.java.lang.Math.max(i4, i10);
                    if (i33 == 0) { block = 104; continue; }
                case 95:
                    i2 = 0x40000000;
                    if (i12 == i2) { block = 104; continue; }
                case 96:
                    i10 = 0;
                    o10 = null;
                case 97:
                    if (i10 >= i11) { block = 104; continue; }
                case 98:
                    o2 = ((api.androidx.appcompat.widget.LinearLayoutCompat) o7).getVirtualChildAt(i10);
                    if (o2 == null) { block = 103; continue; }
                case 99:
                    i4 = ((api.android.view.View) o2).getVisibility();
                    i5 = 8;
                    if (i4 != i5) { block = 101; continue; }
                case 100:
                    block = 103; continue;
                case 101:
                    o4 = ((api.android.view.View) o2).getLayoutParams();
                    o4 = bridge.Runtime.cast(o4, api.androidx.appcompat.widget.LinearLayoutCompat$LayoutParams.class);
                    i4 = Float.floatToRawIntBits(((api.android.widget.LinearLayout$LayoutParams) o4).weight);
                    i4 = bridge.Runtime.cmpl(Float.intBitsToFloat(i4), Float.intBitsToFloat(i20));
                    if (i4 <= 0) { block = 103; continue; }
                case 102:
                    i4 = 0x40000000;
                    i5 = api.android.view.View$MeasureSpec.makeMeasureSpec(i14, i4);
                    i6 = ((api.android.view.View) o2).getMeasuredHeight();
                    i6 = api.android.view.View$MeasureSpec.makeMeasureSpec(i6, i4);
                    ((api.android.view.View) o2).measure(i5, i6);
                case 103:
                    i10 = i10 + 1;
                    block = 97; continue;
                case 104:
                    i2 = arg2;
                    i25 = i11;
                    i9 = i21;
                    block = 157; continue;
                case 105:
                    i5 = Float.floatToRawIntBits(((api.androidx.appcompat.widget.LinearLayoutCompat) o7).mWeightSum);
                    i6 = bridge.Runtime.cmpl(Float.intBitsToFloat(i5), Float.intBitsToFloat(i20));
                    if (i6 <= 0) { block = 107; continue; }
                case 106:
                    i0 = i5;
                case 107:
                    i5 = -1;
                    ((int[]) o15)[i16] = i5;
                    ((int[]) o15)[i17] = i5;
                    ((int[]) o15)[i18] = i5;
                    i6 = 0;
                    o6 = null;
                    ((int[]) o15)[i6] = i5;
                    ((int[]) o28)[i16] = i5;
                    ((int[]) o28)[i17] = i5;
                    ((int[]) o28)[i18] = i5;
                    ((int[]) o28)[i6] = i5;
                    ((api.androidx.appcompat.widget.LinearLayoutCompat) o7).mTotalLength = i6;
                    i6 = i4;
                    i4 = i5;
                    i9 = i21;
                    i10 = 0;
                    o10 = null;
                case 108:
                    if (i10 >= i11) { block = 149; continue; }
                case 109:
                    o14 = ((api.androidx.appcompat.widget.LinearLayoutCompat) o7).getVirtualChildAt(i10);
                    if (o14 == null) { block = 111; continue; }
                case 110:
                    i5 = ((api.android.view.View) o14).getVisibility();
                    i3 = 8;
                    if (i5 != i3) { block = 112; continue; }
                case 111:
                    i3 = i2;
                    i25 = i11;
                    i2 = arg2;
                    block = 148; continue;
                case 112:
                    o5 = ((api.android.view.View) o14).getLayoutParams();
                    o5 = bridge.Runtime.cast(o5, api.androidx.appcompat.widget.LinearLayoutCompat$LayoutParams.class);
                    i3 = Float.floatToRawIntBits(((api.android.widget.LinearLayout$LayoutParams) o5).weight);
                    i23 = bridge.Runtime.cmpl(Float.intBitsToFloat(i3), Float.intBitsToFloat(i20));
                    if (i23 <= 0) { block = 125; continue; }
                case 113:
                    i8 = Float.floatToRawIntBits((float) i2);
                    i8 = Float.floatToRawIntBits(Float.intBitsToFloat(i8) * Float.intBitsToFloat(i3));
                    i8 = Float.floatToRawIntBits(Float.intBitsToFloat(i8) / Float.intBitsToFloat(i0));
                    i8 = (int) Float.intBitsToFloat(i8);
                    i0 = Float.floatToRawIntBits(Float.intBitsToFloat(i0) - Float.intBitsToFloat(i3));
                    i2 = i2 - i8;
                    i3 = ((api.android.view.View) self).getPaddingTop();
                    i23 = ((api.android.view.View) self).getPaddingBottom();
                    i3 = i3 + i23;
                    i23 = i0;
                    i0 = ((api.android.widget.LinearLayout$LayoutParams) o5).topMargin;
                    i3 = i3 + i0;
                    i0 = ((api.android.widget.LinearLayout$LayoutParams) o5).bottomMargin;
                    i3 = i3 + i0;
                    i0 = ((api.android.widget.LinearLayout$LayoutParams) o5).height;
                    i24 = i2;
                    i25 = i11;
                    i11 = -1;
                    i2 = arg2;
                    i0 = api.android.view.ViewGroup.getChildMeasureSpec(i2, i3, i0);
                    i3 = ((api.android.widget.LinearLayout$LayoutParams) o5).width;
                    if (i3 != 0) { block = 120; continue; }
                case 114:
                    i3 = 0x40000000;
                    if (i12 == i3) { block = 116; continue; }
                case 115:
                    block = 121; continue;
                case 116:
                    if (i8 <= 0) { block = 118; continue; }
                case 117:
                    block = 119; continue;
                case 118:
                    i8 = 0;
                    o8 = null;
                case 119:
                    i8 = api.android.view.View$MeasureSpec.makeMeasureSpec(i8, i3);
                    ((api.android.view.View) o14).measure(i8, i0);
                    block = 124; continue;
                case 120:
                    i3 = 0x40000000;
                case 121:
                    i30 = ((api.android.view.View) o14).getMeasuredWidth();
                    i8 = i30 + i8;
                    if (i8 >= 0) { block = 123; continue; }
                case 122:
                    i8 = 0;
                    o8 = null;
                case 123:
                    i8 = api.android.view.View$MeasureSpec.makeMeasureSpec(i8, i3);
                    ((api.android.view.View) o14).measure(i8, i0);
                case 124:
                    i0 = ((api.android.view.View) o14).getMeasuredState();
                    i3 = -16777216;
                    i0 = i0 & i3;
                    i9 = api.android.view.View.combineMeasuredStates(i9, i0);
                    i0 = i23;
                    i3 = i24;
                    block = 126; continue;
                case 125:
                    i3 = i2;
                    i25 = i11;
                    i11 = -1;
                    i2 = arg2;
                case 126:
                    if (i19 == 0) { block = 129; continue; }
                case 127:
                    i8 = ((api.androidx.appcompat.widget.LinearLayoutCompat) o7).mTotalLength;
                    i23 = ((api.android.view.View) o14).getMeasuredWidth();
                    i11 = ((api.android.widget.LinearLayout$LayoutParams) o5).leftMargin;
                    i23 = i23 + i11;
                    i11 = ((api.android.widget.LinearLayout$LayoutParams) o5).rightMargin;
                    i23 = i23 + i11;
                    i11 = ((api.androidx.appcompat.widget.LinearLayoutCompat) o7).getNextLocationOffset(o14);
                    i23 = i23 + i11;
                    i8 = i8 + i23;
                    ((api.androidx.appcompat.widget.LinearLayoutCompat) o7).mTotalLength = i8;
                    i23 = i0;
                case 128:
                    i0 = 0x40000000;
                    block = 130; continue;
                case 129:
                    i8 = ((api.androidx.appcompat.widget.LinearLayoutCompat) o7).mTotalLength;
                    i11 = ((api.android.view.View) o14).getMeasuredWidth();
                    i11 = i11 + i8;
                    i23 = i0;
                    i0 = ((api.android.widget.LinearLayout$LayoutParams) o5).leftMargin;
                    i11 = i11 + i0;
                    i0 = ((api.android.widget.LinearLayout$LayoutParams) o5).rightMargin;
                    i11 = i11 + i0;
                    i0 = ((api.androidx.appcompat.widget.LinearLayoutCompat) o7).getNextLocationOffset(o14);
                    i11 = i11 + i0;
                    i0 = api.java.lang.Math.max(i8, i11);
                    ((api.androidx.appcompat.widget.LinearLayoutCompat) o7).mTotalLength = i0;
                    block = 128; continue;
                case 130:
                    if (i13 == i0) { block = 133; continue; }
                case 131:
                    i0 = ((api.android.widget.LinearLayout$LayoutParams) o5).height;
                    i8 = -1;
                    if (i0 != i8) { block = 133; continue; }
                case 132:
                    i0 = i18;
                    block = 134; continue;
                case 133:
                    i0 = 0;
                    o0 = null;
                case 134:
                    i8 = ((api.android.widget.LinearLayout$LayoutParams) o5).topMargin;
                    i11 = ((api.android.widget.LinearLayout$LayoutParams) o5).bottomMargin;
                    i8 = i8 + i11;
                    i11 = ((api.android.view.View) o14).getMeasuredHeight();
                    i11 = i11 + i8;
                    i4 = api.java.lang.Math.max(i4, i11);
                    if (i0 == 0) { block = 136; continue; }
                case 135:
                    block = 137; continue;
                case 136:
                    i8 = i11;
                case 137:
                    i0 = api.java.lang.Math.max(i6, i8);
                    if (i26 == 0) { block = 140; continue; }
                case 138:
                    i6 = ((api.android.widget.LinearLayout$LayoutParams) o5).height;
                    i8 = -1;
                    if (i6 != i8) { block = 141; continue; }
                case 139:
                    i6 = i18;
                    block = 142; continue;
                case 140:
                    i8 = -1;
                case 141:
                    i6 = 0;
                    o6 = null;
                case 142:
                    if (i37 == 0) { block = 147; continue; }
                case 143:
                    i14 = ((api.android.view.View) o14).getBaseline();
                    if (i14 == i8) { block = 147; continue; }
                case 144:
                    i5 = ((api.android.widget.LinearLayout$LayoutParams) o5).gravity;
                    if (i5 >= 0) { block = 146; continue; }
                case 145:
                    i5 = ((api.androidx.appcompat.widget.LinearLayoutCompat) o7).mGravity;
                case 146:
                    i5 = i5 & 112;
                    i8 = 4;
                    i5 = i5 >> i8;
                    i5 = i5 & -2;
                    i5 = i5 >> 1;
                    i8 = ((int[]) o15)[i5];
                    i8 = api.java.lang.Math.max(i8, i14);
                    ((int[]) o15)[i5] = i8;
                    i8 = ((int[]) o28)[i5];
                    i11 = i11 - i14;
                    i8 = api.java.lang.Math.max(i8, i11);
                    ((int[]) o28)[i5] = i8;
                case 147:
                    i26 = i6;
                    i6 = i0;
                    i0 = i23;
                case 148:
                    i10 = i10 + 1;
                    i8 = arg1;
                    i2 = i3;
                    i11 = i25;
                    i5 = -1;
                    block = 108; continue;
                case 149:
                    i2 = arg2;
                    i25 = i11;
                    i0 = ((api.androidx.appcompat.widget.LinearLayoutCompat) o7).mTotalLength;
                    i3 = ((api.android.view.View) self).getPaddingLeft();
                    i5 = ((api.android.view.View) self).getPaddingRight();
                    i3 = i3 + i5;
                    i0 = i0 + i3;
                    ((api.androidx.appcompat.widget.LinearLayoutCompat) o7).mTotalLength = i0;
                    i0 = ((int[]) o15)[i18];
                    i3 = -1;
                    if (i0 != i3) { block = 155; continue; }
                case 150:
                    i5 = 0;
                    o5 = null;
                    i8 = ((int[]) o15)[i5];
                    if (i8 != i3) { block = 155; continue; }
                case 151:
                    i5 = ((int[]) o15)[i17];
                    if (i5 != i3) { block = 155; continue; }
                case 152:
                    i5 = ((int[]) o15)[i16];
                    if (i5 == i3) { block = 154; continue; }
                case 153:
                    block = 155; continue;
                case 154:
                    i0 = i4;
                    block = 156; continue;
                case 155:
                    i3 = ((int[]) o15)[i16];
                    i5 = 0;
                    o5 = null;
                    i8 = ((int[]) o15)[i5];
                    i10 = ((int[]) o15)[i17];
                    i0 = api.java.lang.Math.max(i0, i10);
                    i0 = api.java.lang.Math.max(i8, i0);
                    i0 = api.java.lang.Math.max(i3, i0);
                    i3 = ((int[]) o28)[i16];
                    i5 = ((int[]) o28)[i5];
                    i8 = ((int[]) o28)[i18];
                    i10 = ((int[]) o28)[i17];
                    i8 = api.java.lang.Math.max(i8, i10);
                    i5 = api.java.lang.Math.max(i5, i8);
                    i3 = api.java.lang.Math.max(i3, i5);
                    i0 = i0 + i3;
                    i0 = api.java.lang.Math.max(i4, i0);
                case 156:
                    i23 = i0;
                    i0 = i6;
                case 157:
                    if (i26 != 0) { block = 160; continue; }
                case 158:
                    i3 = 0x40000000;
                    if (i13 == i3) { block = 160; continue; }
                case 159:
                    block = 161; continue;
                case 160:
                    i0 = i23;
                case 161:
                    i3 = ((api.android.view.View) self).getPaddingTop();
                    i4 = ((api.android.view.View) self).getPaddingBottom();
                    i3 = i3 + i4;
                    i0 = i0 + i3;
                    i3 = ((api.android.view.View) self).getSuggestedMinimumHeight();
                    i0 = api.java.lang.Math.max(i0, i3);
                    i3 = -16777216;
                    i3 = i3 & i9;
                    i1 = i1 | i3;
                    i3 = i9 << 16;
                    i0 = api.android.view.View.resolveSizeAndState(i0, i2, i3);
                    ((api.android.view.View) o7).setMeasuredDimension(i1, i0);
                    if (i27 == 0) { block = 163; continue; }
                case 162:
                    i0 = arg1;
                    i1 = i25;
                    ((api.androidx.appcompat.widget.LinearLayoutCompat) o7).forceUniformHeight(i1, i0);
                case 163:
                    return;
            }
        }
    }

    /** measureNullChild(I)I */
    public static int measureNullChild(Object self, int arg1) throws Throwable {
        Object oA1 = null;
        arg1 = 0;
        oA1 = null;
        return arg1;
    }

    /** measureVertical(II)V */
    public static void measureVertical(Object self, int arg1, int arg2) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o6 = null, o7 = null, o9 = null, o10 = null, o11 = null, o13 = null, o14 = null, o15 = null, o17 = null, o19 = null, o23 = null, o27 = null, o28 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, i4 = 0, i5 = 0, i6 = 0, i8 = 0, i9 = 0, i10 = 0, i11 = 0, i12 = 0, i13 = 0, i14 = 0, i15 = 0, i16 = 0, i17 = 0, i18 = 0, i19 = 0, i20 = 0, i21 = 0, i22 = 0, i23 = 0, i24 = 0, i25 = 0, i26 = 0, i27 = 0, i28 = 0, i29 = 0, i30 = 0, i31 = 0, i32 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o7 = self;
                    i8 = arg1;
                    i9 = arg2;
                    i10 = 0;
                    o10 = null;
                    ((api.androidx.appcompat.widget.LinearLayoutCompat) o7).mTotalLength = i10;
                    i11 = ((api.androidx.appcompat.widget.LinearLayoutCompat) self).getVirtualChildCount();
                    i12 = api.android.view.View$MeasureSpec.getMode(arg1);
                    i13 = api.android.view.View$MeasureSpec.getMode(arg2);
                    i14 = ((api.androidx.appcompat.widget.LinearLayoutCompat) o7).mBaselineAlignedChildIndex;
                    i15 = ((api.androidx.appcompat.widget.LinearLayoutCompat) o7).mUseLargestChild;
                    i16 = 1;
                    i17 = 0;
                    o17 = null;
                    i1 = i10;
                    i2 = i1;
                    i3 = i2;
                    i4 = i3;
                    i5 = i4;
                    i6 = i5;
                    i18 = i6;
                    i20 = i18;
                    i19 = i16;
                    i0 = i17;
                case 1:
                    i10 = 8;
                    i22 = i4;
                    if (i6 >= i11) { block = 50; continue; }
                case 2:
                    o4 = ((api.androidx.appcompat.widget.LinearLayoutCompat) o7).getVirtualChildAt(i6);
                    if (o4 != null) { block = 4; continue; }
                case 3:
                    i4 = ((api.androidx.appcompat.widget.LinearLayoutCompat) o7).mTotalLength;
                    i10 = ((api.androidx.appcompat.widget.LinearLayoutCompat) o7).measureNullChild(i6);
                    i4 = i4 + i10;
                    ((api.androidx.appcompat.widget.LinearLayoutCompat) o7).mTotalLength = i4;
                    i24 = i13;
                    i4 = i22;
                    i22 = i11;
                    block = 49; continue;
                case 4:
                    i24 = i1;
                    i1 = ((api.android.view.View) o4).getVisibility();
                    if (i1 != i10) { block = 6; continue; }
                case 5:
                    i1 = ((api.androidx.appcompat.widget.LinearLayoutCompat) o7).getChildrenSkipCount(o4, i6);
                    i6 = i6 + i1;
                    i4 = i22;
                    i1 = i24;
                    i22 = i11;
                    i24 = i13;
                    block = 49; continue;
                case 6:
                    i1 = ((api.androidx.appcompat.widget.LinearLayoutCompat) o7).hasDividerBeforeChildAt(i6);
                    if (i1 == 0) { block = 8; continue; }
                case 7:
                    i1 = ((api.androidx.appcompat.widget.LinearLayoutCompat) o7).mTotalLength;
                    i10 = ((api.androidx.appcompat.widget.LinearLayoutCompat) o7).mDividerHeight;
                    i1 = i1 + i10;
                    ((api.androidx.appcompat.widget.LinearLayoutCompat) o7).mTotalLength = i1;
                case 8:
                    o1 = ((api.android.view.View) o4).getLayoutParams();
                    o10 = o1;
                    o10 = bridge.Runtime.cast(o10, api.androidx.appcompat.widget.LinearLayoutCompat$LayoutParams.class);
                    i1 = Float.floatToRawIntBits(((api.android.widget.LinearLayout$LayoutParams) o10).weight);
                    i25 = Float.floatToRawIntBits(Float.intBitsToFloat(i0) + Float.intBitsToFloat(i1));
                    i0 = 0x40000000;
                    if (i13 != i0) { block = 12; continue; }
                case 9:
                    i0 = ((api.android.widget.LinearLayout$LayoutParams) o10).height;
                    if (i0 != 0) { block = 12; continue; }
                case 10:
                    i0 = bridge.Runtime.cmpl(Float.intBitsToFloat(i1), Float.intBitsToFloat(i17));
                    if (i0 <= 0) { block = 12; continue; }
                case 11:
                    i0 = ((api.androidx.appcompat.widget.LinearLayoutCompat) o7).mTotalLength;
                    i1 = ((api.android.widget.LinearLayout$LayoutParams) o10).topMargin;
                    i1 = i1 + i0;
                    i26 = i2;
                    i2 = ((api.android.widget.LinearLayout$LayoutParams) o10).bottomMargin;
                    i1 = i1 + i2;
                    i0 = api.java.lang.Math.max(i0, i1);
                    ((api.androidx.appcompat.widget.LinearLayoutCompat) o7).mTotalLength = i0;
                    i0 = i3;
                    o3 = o4;
                    i31 = i5;
                    i18 = i16;
                    i8 = i24;
                    i29 = i26;
                    i24 = i13;
                    i13 = i22;
                    i22 = i11;
                    i11 = i6;
                    block = 24; continue;
                case 12:
                    i26 = i2;
                    i0 = ((api.android.widget.LinearLayout$LayoutParams) o10).height;
                    if (i0 != 0) { block = 15; continue; }
                case 13:
                    i0 = bridge.Runtime.cmpl(Float.intBitsToFloat(i1), Float.intBitsToFloat(i17));
                    if (i0 <= 0) { block = 15; continue; }
                case 14:
                    i0 = -2;
                    ((api.android.widget.LinearLayout$LayoutParams) o10).height = i0;
                    i2 = 0;
                    o2 = null;
                    block = 16; continue;
                case 15:
                    i2 = -2147483648;
                case 16:
                    i0 = bridge.Runtime.cmpl(Float.intBitsToFloat(i25), Float.intBitsToFloat(i17));
                    if (i0 != 0) { block = 18; continue; }
                case 17:
                    i0 = ((api.androidx.appcompat.widget.LinearLayoutCompat) o7).mTotalLength;
                    i27 = i0;
                    block = 19; continue;
                case 18:
                    i27 = 0;
                    o27 = null;
                case 19:
                    i28 = 0;
                    o28 = null;
                    i23 = 0x40000000;
                    o0 = self;
                    i8 = i24;
                    o1 = o4;
                    i30 = i2;
                    i29 = i26;
                    i2 = i6;
                    i9 = i3;
                    i3 = arg1;
                    i24 = i13;
                    i13 = i22;
                    i22 = i11;
                    i11 = i23;
                    o23 = o4;
                    i4 = i28;
                    i31 = i5;
                    i5 = arg2;
                    i11 = i6;
                    i6 = i27;
                    ((api.androidx.appcompat.widget.LinearLayoutCompat) o0).measureChildBeforeLayout(o1, i2, i3, i4, i5, i6);
                    i1 = i30;
                    i0 = -2147483648;
                    if (i1 == i0) { block = 21; continue; }
                case 20:
                    ((api.android.widget.LinearLayout$LayoutParams) o10).height = i1;
                case 21:
                    i0 = ((api.android.view.View) o23).getMeasuredHeight();
                    i1 = ((api.androidx.appcompat.widget.LinearLayoutCompat) o7).mTotalLength;
                    i2 = i1 + i0;
                    i3 = ((api.android.widget.LinearLayout$LayoutParams) o10).topMargin;
                    i2 = i2 + i3;
                    i3 = ((api.android.widget.LinearLayout$LayoutParams) o10).bottomMargin;
                    i2 = i2 + i3;
                    o3 = o23;
                    i4 = ((api.androidx.appcompat.widget.LinearLayoutCompat) o7).getNextLocationOffset(o3);
                    i2 = i2 + i4;
                    i1 = api.java.lang.Math.max(i1, i2);
                    ((api.androidx.appcompat.widget.LinearLayoutCompat) o7).mTotalLength = i1;
                    if (i15 == 0) { block = 23; continue; }
                case 22:
                    i0 = api.java.lang.Math.max(i0, i9);
                    block = 24; continue;
                case 23:
                    i0 = i9;
                case 24:
                    if (i14 < 0) { block = 27; continue; }
                case 25:
                    i6 = i11 + 1;
                    if (i14 != i6) { block = 27; continue; }
                case 26:
                    i1 = ((api.androidx.appcompat.widget.LinearLayoutCompat) o7).mTotalLength;
                    ((api.androidx.appcompat.widget.LinearLayoutCompat) o7).mBaselineChildTop = i1;
                case 27:
                    if (i11 >= i14) { block = 29; continue; }
                case 28:
                    i1 = Float.floatToRawIntBits(((api.android.widget.LinearLayout$LayoutParams) o10).weight);
                    i1 = bridge.Runtime.cmpl(Float.intBitsToFloat(i1), Float.intBitsToFloat(i17));
                    if (i1 > 0) { block = 30; continue; }
                case 29:
                    i1 = 0x40000000;
                    block = 31; continue;
                case 30:
                    o0 = api.java.lang.RuntimeException.$allocate();
                    o1 = "A child of LinearLayout with index less than mBaselineAlignedChildIndex has weight > 0, which won\'t work.  Either remove the weight, or don\'t set mBaselineAlignedChildIndex.";
                    ((api.java.lang.RuntimeException) o0).$init(o1);
                    throw (Throwable) o0;
                case 31:
                    if (i12 == i1) { block = 34; continue; }
                case 32:
                    i1 = ((api.android.widget.LinearLayout$LayoutParams) o10).width;
                    i2 = -1;
                    if (i1 != i2) { block = 34; continue; }
                case 33:
                    i1 = i16;
                    i20 = i1;
                    block = 35; continue;
                case 34:
                    i1 = 0;
                    o1 = null;
                case 35:
                    i2 = ((api.android.widget.LinearLayout$LayoutParams) o10).leftMargin;
                    i4 = ((api.android.widget.LinearLayout$LayoutParams) o10).rightMargin;
                    i2 = i2 + i4;
                    i4 = ((api.android.view.View) o3).getMeasuredWidth();
                    i4 = i4 + i2;
                    i5 = i29;
                    i5 = api.java.lang.Math.max(i5, i4);
                    i6 = ((api.android.view.View) o3).getMeasuredState();
                    i6 = api.android.view.View.combineMeasuredStates(i8, i6);
                    if (i19 == 0) { block = 38; continue; }
                case 36:
                    i8 = ((api.android.widget.LinearLayout$LayoutParams) o10).width;
                    i9 = -1;
                    if (i8 != i9) { block = 38; continue; }
                case 37:
                    i19 = i16;
                    block = 39; continue;
                case 38:
                    i19 = 0;
                    o19 = null;
                case 39:
                    i8 = Float.floatToRawIntBits(((api.android.widget.LinearLayout$LayoutParams) o10).weight);
                    i8 = bridge.Runtime.cmpl(Float.intBitsToFloat(i8), Float.intBitsToFloat(i17));
                    if (i8 <= 0) { block = 44; continue; }
                case 40:
                    if (i1 == 0) { block = 42; continue; }
                case 41:
                    block = 43; continue;
                case 42:
                    i2 = i4;
                case 43:
                    i4 = api.java.lang.Math.max(i13, i2);
                    block = 48; continue;
                case 44:
                    if (i1 == 0) { block = 46; continue; }
                case 45:
                    i1 = i31;
                    block = 47; continue;
                case 46:
                    i2 = i4;
                    block = 45; continue;
                case 47:
                    i1 = api.java.lang.Math.max(i1, i2);
                    i31 = i1;
                    i4 = i13;
                case 48:
                    i1 = ((api.androidx.appcompat.widget.LinearLayoutCompat) o7).getChildrenSkipCount(o3, i11);
                    i1 = i1 + i11;
                    i3 = i0;
                    i2 = i5;
                    i0 = i25;
                    i5 = i31;
                    i32 = i6;
                    i6 = i1;
                    i1 = i32;
                case 49:
                    i6 = i6 + 1;
                    i8 = arg1;
                    i9 = arg2;
                    i11 = i22;
                    i13 = i24;
                    block = 1; continue;
                case 50:
                    i8 = i1;
                    i9 = i3;
                    i1 = i5;
                    i24 = i13;
                    i13 = i22;
                    i5 = i2;
                    i22 = i11;
                    i2 = ((api.androidx.appcompat.widget.LinearLayoutCompat) o7).mTotalLength;
                    if (i2 <= 0) { block = 53; continue; }
                case 51:
                    i2 = i22;
                    i3 = ((api.androidx.appcompat.widget.LinearLayoutCompat) o7).hasDividerBeforeChildAt(i2);
                    if (i3 == 0) { block = 54; continue; }
                case 52:
                    i3 = ((api.androidx.appcompat.widget.LinearLayoutCompat) o7).mTotalLength;
                    i4 = ((api.androidx.appcompat.widget.LinearLayoutCompat) o7).mDividerHeight;
                    i3 = i3 + i4;
                    ((api.androidx.appcompat.widget.LinearLayoutCompat) o7).mTotalLength = i3;
                    block = 54; continue;
                case 53:
                    i2 = i22;
                case 54:
                    i3 = i24;
                    if (i15 == 0) { block = 65; continue; }
                case 55:
                    i4 = -2147483648;
                    if (i3 == i4) { block = 57; continue; }
                case 56:
                    if (i3 != 0) { block = 65; continue; }
                case 57:
                    i4 = 0;
                    o4 = null;
                    ((api.androidx.appcompat.widget.LinearLayoutCompat) o7).mTotalLength = i4;
                    i4 = 0;
                    o4 = null;
                case 58:
                    if (i4 >= i2) { block = 65; continue; }
                case 59:
                    o6 = ((api.androidx.appcompat.widget.LinearLayoutCompat) o7).getVirtualChildAt(i4);
                    if (o6 != null) { block = 61; continue; }
                case 60:
                    i6 = ((api.androidx.appcompat.widget.LinearLayoutCompat) o7).mTotalLength;
                    i11 = ((api.androidx.appcompat.widget.LinearLayoutCompat) o7).measureNullChild(i4);
                    i6 = i6 + i11;
                    ((api.androidx.appcompat.widget.LinearLayoutCompat) o7).mTotalLength = i6;
                    block = 64; continue;
                case 61:
                    i11 = ((api.android.view.View) o6).getVisibility();
                    if (i11 != i10) { block = 63; continue; }
                case 62:
                    i6 = ((api.androidx.appcompat.widget.LinearLayoutCompat) o7).getChildrenSkipCount(o6, i4);
                    i4 = i4 + i6;
                    block = 64; continue;
                case 63:
                    o11 = ((api.android.view.View) o6).getLayoutParams();
                    o11 = bridge.Runtime.cast(o11, api.androidx.appcompat.widget.LinearLayoutCompat$LayoutParams.class);
                    i14 = ((api.androidx.appcompat.widget.LinearLayoutCompat) o7).mTotalLength;
                    i21 = i14 + i9;
                    i10 = ((api.android.widget.LinearLayout$LayoutParams) o11).topMargin;
                    i21 = i21 + i10;
                    i10 = ((api.android.widget.LinearLayout$LayoutParams) o11).bottomMargin;
                    i21 = i21 + i10;
                    i6 = ((api.androidx.appcompat.widget.LinearLayoutCompat) o7).getNextLocationOffset(o6);
                    i6 = i21 + i6;
                    i6 = api.java.lang.Math.max(i14, i6);
                    ((api.androidx.appcompat.widget.LinearLayoutCompat) o7).mTotalLength = i6;
                case 64:
                    i4 = i4 + 1;
                    i10 = 8;
                    block = 58; continue;
                case 65:
                    i4 = ((api.androidx.appcompat.widget.LinearLayoutCompat) o7).mTotalLength;
                    i6 = ((api.android.view.View) self).getPaddingTop();
                    i10 = ((api.android.view.View) self).getPaddingBottom();
                    i6 = i6 + i10;
                    i4 = i4 + i6;
                    ((api.androidx.appcompat.widget.LinearLayoutCompat) o7).mTotalLength = i4;
                    i6 = ((api.android.view.View) self).getSuggestedMinimumHeight();
                    i4 = api.java.lang.Math.max(i4, i6);
                    i6 = arg2;
                    i10 = i9;
                    i9 = 0;
                    o9 = null;
                    i4 = api.android.view.View.resolveSizeAndState(i4, i6, i9);
                    i9 = 0xffffff;
                    i9 = i9 & i4;
                    i11 = ((api.androidx.appcompat.widget.LinearLayoutCompat) o7).mTotalLength;
                    i9 = i9 - i11;
                    if (i18 != 0) { block = 80; continue; }
                case 66:
                    if (i9 == 0) { block = 69; continue; }
                case 67:
                    i11 = bridge.Runtime.cmpl(Float.intBitsToFloat(i0), Float.intBitsToFloat(i17));
                    if (i11 <= 0) { block = 69; continue; }
                case 68:
                    block = 80; continue;
                case 69:
                    i0 = api.java.lang.Math.max(i1, i13);
                    if (i15 == 0) { block = 79; continue; }
                case 70:
                    i1 = 0x40000000;
                    if (i3 == i1) { block = 79; continue; }
                case 71:
                    i1 = 0;
                    o1 = null;
                case 72:
                    if (i1 >= i2) { block = 79; continue; }
                case 73:
                    o3 = ((api.androidx.appcompat.widget.LinearLayoutCompat) o7).getVirtualChildAt(i1);
                    if (o3 == null) { block = 78; continue; }
                case 74:
                    i9 = ((api.android.view.View) o3).getVisibility();
                    i11 = 8;
                    if (i9 != i11) { block = 76; continue; }
                case 75:
                    block = 78; continue;
                case 76:
                    o9 = ((api.android.view.View) o3).getLayoutParams();
                    o9 = bridge.Runtime.cast(o9, api.androidx.appcompat.widget.LinearLayoutCompat$LayoutParams.class);
                    i9 = Float.floatToRawIntBits(((api.android.widget.LinearLayout$LayoutParams) o9).weight);
                    i9 = bridge.Runtime.cmpl(Float.intBitsToFloat(i9), Float.intBitsToFloat(i17));
                    if (i9 <= 0) { block = 78; continue; }
                case 77:
                    i9 = ((api.android.view.View) o3).getMeasuredWidth();
                    i11 = 0x40000000;
                    i9 = api.android.view.View$MeasureSpec.makeMeasureSpec(i9, i11);
                    i13 = api.android.view.View$MeasureSpec.makeMeasureSpec(i10, i11);
                    ((api.android.view.View) o3).measure(i9, i13);
                case 78:
                    i1 = i1 + 1;
                    block = 72; continue;
                case 79:
                    i11 = arg1;
                    i1 = i8;
                    block = 112; continue;
                case 80:
                    i10 = Float.floatToRawIntBits(((api.androidx.appcompat.widget.LinearLayoutCompat) o7).mWeightSum);
                    i11 = bridge.Runtime.cmpl(Float.intBitsToFloat(i10), Float.intBitsToFloat(i17));
                    if (i11 <= 0) { block = 82; continue; }
                case 81:
                    i0 = i10;
                case 82:
                    i10 = 0;
                    o10 = null;
                    ((api.androidx.appcompat.widget.LinearLayoutCompat) o7).mTotalLength = i10;
                    i11 = i9;
                    i9 = i1;
                    i1 = i8;
                    i8 = i10;
                case 83:
                    if (i8 >= i2) { block = 111; continue; }
                case 84:
                    o13 = ((api.androidx.appcompat.widget.LinearLayoutCompat) o7).getVirtualChildAt(i8);
                    i14 = ((api.android.view.View) o13).getVisibility();
                    i15 = 8;
                    if (i14 != i15) { block = 86; continue; }
                case 85:
                    i21 = i11;
                    i11 = arg1;
                    block = 110; continue;
                case 86:
                    o14 = ((api.android.view.View) o13).getLayoutParams();
                    o14 = bridge.Runtime.cast(o14, api.androidx.appcompat.widget.LinearLayoutCompat$LayoutParams.class);
                    i10 = Float.floatToRawIntBits(((api.android.widget.LinearLayout$LayoutParams) o14).weight);
                    i18 = bridge.Runtime.cmpl(Float.intBitsToFloat(i10), Float.intBitsToFloat(i17));
                    if (i18 <= 0) { block = 99; continue; }
                case 87:
                    i15 = Float.floatToRawIntBits((float) i11);
                    i15 = Float.floatToRawIntBits(Float.intBitsToFloat(i15) * Float.intBitsToFloat(i10));
                    i15 = Float.floatToRawIntBits(Float.intBitsToFloat(i15) / Float.intBitsToFloat(i0));
                    i15 = (int) Float.intBitsToFloat(i15);
                    i0 = Float.floatToRawIntBits(Float.intBitsToFloat(i0) - Float.intBitsToFloat(i10));
                    i11 = i11 - i15;
                    i10 = ((api.android.view.View) self).getPaddingLeft();
                    i18 = ((api.android.view.View) self).getPaddingRight();
                    i10 = i10 + i18;
                    i18 = i0;
                    i0 = ((api.android.widget.LinearLayout$LayoutParams) o14).leftMargin;
                    i10 = i10 + i0;
                    i0 = ((api.android.widget.LinearLayout$LayoutParams) o14).rightMargin;
                    i10 = i10 + i0;
                    i0 = ((api.android.widget.LinearLayout$LayoutParams) o14).width;
                    i21 = i11;
                    i11 = arg1;
                    i0 = api.android.view.ViewGroup.getChildMeasureSpec(i11, i10, i0);
                    i10 = ((api.android.widget.LinearLayout$LayoutParams) o14).height;
                    if (i10 != 0) { block = 94; continue; }
                case 88:
                    i10 = 0x40000000;
                    if (i3 == i10) { block = 90; continue; }
                case 89:
                    block = 95; continue;
                case 90:
                    if (i15 <= 0) { block = 92; continue; }
                case 91:
                    block = 93; continue;
                case 92:
                    i15 = 0;
                    o15 = null;
                case 93:
                    i15 = api.android.view.View$MeasureSpec.makeMeasureSpec(i15, i10);
                    ((api.android.view.View) o13).measure(i0, i15);
                    block = 98; continue;
                case 94:
                    i10 = 0x40000000;
                case 95:
                    i23 = ((api.android.view.View) o13).getMeasuredHeight();
                    i15 = i23 + i15;
                    if (i15 >= 0) { block = 97; continue; }
                case 96:
                    i15 = 0;
                    o15 = null;
                case 97:
                    i15 = api.android.view.View$MeasureSpec.makeMeasureSpec(i15, i10);
                    ((api.android.view.View) o13).measure(i0, i15);
                case 98:
                    i0 = ((api.android.view.View) o13).getMeasuredState();
                    i0 = i0 & -256;
                    i1 = api.android.view.View.combineMeasuredStates(i1, i0);
                    i0 = i18;
                    block = 100; continue;
                case 99:
                    i10 = i11;
                    i11 = arg1;
                    i21 = i10;
                case 100:
                    i10 = ((api.android.widget.LinearLayout$LayoutParams) o14).leftMargin;
                    i15 = ((api.android.widget.LinearLayout$LayoutParams) o14).rightMargin;
                    i10 = i10 + i15;
                    i15 = ((api.android.view.View) o13).getMeasuredWidth();
                    i15 = i15 + i10;
                    i5 = api.java.lang.Math.max(i5, i15);
                    i18 = i0;
                    i0 = 0x40000000;
                    if (i12 == i0) { block = 103; continue; }
                case 101:
                    i0 = ((api.android.widget.LinearLayout$LayoutParams) o14).width;
                    i23 = i1;
                    i1 = -1;
                    if (i0 != i1) { block = 104; continue; }
                case 102:
                    block = 105; continue;
                case 103:
                    i23 = i1;
                    i1 = -1;
                case 104:
                    i10 = i15;
                case 105:
                    i0 = api.java.lang.Math.max(i9, i10);
                    if (i19 == 0) { block = 108; continue; }
                case 106:
                    i9 = ((api.android.widget.LinearLayout$LayoutParams) o14).width;
                    if (i9 != i1) { block = 108; continue; }
                case 107:
                    i9 = i16;
                    block = 109; continue;
                case 108:
                    i9 = 0;
                    o9 = null;
                case 109:
                    i10 = ((api.androidx.appcompat.widget.LinearLayoutCompat) o7).mTotalLength;
                    i15 = ((api.android.view.View) o13).getMeasuredHeight();
                    i15 = i15 + i10;
                    i1 = ((api.android.widget.LinearLayout$LayoutParams) o14).topMargin;
                    i15 = i15 + i1;
                    i1 = ((api.android.widget.LinearLayout$LayoutParams) o14).bottomMargin;
                    i15 = i15 + i1;
                    i1 = ((api.androidx.appcompat.widget.LinearLayoutCompat) o7).getNextLocationOffset(o13);
                    i15 = i15 + i1;
                    i1 = api.java.lang.Math.max(i10, i15);
                    ((api.androidx.appcompat.widget.LinearLayoutCompat) o7).mTotalLength = i1;
                    i19 = i9;
                    i1 = i23;
                    i9 = i0;
                    i0 = i18;
                case 110:
                    i8 = i8 + 1;
                    i11 = i21;
                    i10 = 0;
                    o10 = null;
                    block = 83; continue;
                case 111:
                    i11 = arg1;
                    i0 = ((api.androidx.appcompat.widget.LinearLayoutCompat) o7).mTotalLength;
                    i3 = ((api.android.view.View) self).getPaddingTop();
                    i8 = ((api.android.view.View) self).getPaddingBottom();
                    i3 = i3 + i8;
                    i0 = i0 + i3;
                    ((api.androidx.appcompat.widget.LinearLayoutCompat) o7).mTotalLength = i0;
                    i0 = i9;
                case 112:
                    if (i19 != 0) { block = 115; continue; }
                case 113:
                    i3 = 0x40000000;
                    if (i12 == i3) { block = 115; continue; }
                case 114:
                    block = 116; continue;
                case 115:
                    i0 = i5;
                case 116:
                    i3 = ((api.android.view.View) self).getPaddingLeft();
                    i5 = ((api.android.view.View) self).getPaddingRight();
                    i3 = i3 + i5;
                    i0 = i0 + i3;
                    i3 = ((api.android.view.View) self).getSuggestedMinimumWidth();
                    i0 = api.java.lang.Math.max(i0, i3);
                    i0 = api.android.view.View.resolveSizeAndState(i0, i11, i1);
                    ((api.android.view.View) o7).setMeasuredDimension(i0, i4);
                    if (i20 == 0) { block = 118; continue; }
                case 117:
                    ((api.androidx.appcompat.widget.LinearLayoutCompat) o7).forceUniformWidth(i2, i6);
                case 118:
                    return;
            }
        }
    }

    /** onDraw(Landroid/graphics/Canvas;)V */
    public static void onDraw(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.appcompat.widget.LinearLayoutCompat) self).mDivider;
                    if (o0 != null) { block = 2; continue; }
                case 1:
                    return;
                case 2:
                    i0 = ((api.androidx.appcompat.widget.LinearLayoutCompat) self).mOrientation;
                    i1 = 1;
                    if (i0 != i1) { block = 4; continue; }
                case 3:
                    ((api.androidx.appcompat.widget.LinearLayoutCompat) self).drawDividersVertical(arg1);
                    block = 5; continue;
                case 4:
                    ((api.androidx.appcompat.widget.LinearLayoutCompat) self).drawDividersHorizontal(arg1);
                case 5:
                    return;
            }
        }
    }

    /** onInitializeAccessibilityEvent(Landroid/view/accessibility/AccessibilityEvent;)V */
    public static void onInitializeAccessibilityEvent(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        ((api.android.view.View) self).$parent$onInitializeAccessibilityEvent(arg1);
        o0 = "androidx.appcompat.widget.LinearLayoutCompat";
        ((api.android.view.accessibility.AccessibilityRecord) arg1).setClassName(o0);
        return;
    }

    /** onInitializeAccessibilityNodeInfo(Landroid/view/accessibility/AccessibilityNodeInfo;)V */
    public static void onInitializeAccessibilityNodeInfo(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        ((api.android.view.View) self).$parent$onInitializeAccessibilityNodeInfo(arg1);
        o0 = "androidx.appcompat.widget.LinearLayoutCompat";
        ((api.android.view.accessibility.AccessibilityNodeInfo) arg1).setClassName(o0);
        return;
    }

    /** onLayout(ZIIII)V */
    public static void onLayout(Object self, int arg1, int arg2, int arg3, int arg4, int arg5) throws Throwable {
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    arg1 = ((api.androidx.appcompat.widget.LinearLayoutCompat) self).mOrientation;
                    i0 = 1;
                    if (arg1 != i0) { block = 2; continue; }
                case 1:
                    ((api.androidx.appcompat.widget.LinearLayoutCompat) self).layoutVertical(arg2, arg3, arg4, arg5);
                    block = 3; continue;
                case 2:
                    ((api.androidx.appcompat.widget.LinearLayoutCompat) self).layoutHorizontal(arg2, arg3, arg4, arg5);
                case 3:
                    return;
            }
        }
    }

    /** onMeasure(II)V */
    public static void onMeasure(Object self, int arg1, int arg2) throws Throwable {
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.androidx.appcompat.widget.LinearLayoutCompat) self).mOrientation;
                    i1 = 1;
                    if (i0 != i1) { block = 2; continue; }
                case 1:
                    ((api.androidx.appcompat.widget.LinearLayoutCompat) self).measureVertical(arg1, arg2);
                    block = 3; continue;
                case 2:
                    ((api.androidx.appcompat.widget.LinearLayoutCompat) self).measureHorizontal(arg1, arg2);
                case 3:
                    return;
            }
        }
    }

    /** setBaselineAligned(Z)V */
    public static void setBaselineAligned(Object self, int arg1) throws Throwable {
        ((api.androidx.appcompat.widget.LinearLayoutCompat) self).mBaselineAligned = arg1;
        return;
    }

    /** setBaselineAlignedChildIndex(I)V */
    public static void setBaselineAlignedChildIndex(Object self, int arg1) throws Throwable {
        Object o0 = null, o1 = null, oA1 = null;
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    if (arg1 < 0) { block = 3; continue; }
                case 1:
                    i0 = ((api.android.view.ViewGroup) self).getChildCount();
                    if (arg1 >= i0) { block = 3; continue; }
                case 2:
                    ((api.androidx.appcompat.widget.LinearLayoutCompat) self).mBaselineAlignedChildIndex = arg1;
                    return;
                case 3:
                    oA1 = api.java.lang.IllegalArgumentException.$allocate();
                    o0 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o0).$init();
                    o1 = "base aligned child index out of range (0, ";
                    ((api.java.lang.StringBuilder) o0).append(o1);
                    i1 = ((api.android.view.ViewGroup) self).getChildCount();
                    ((api.java.lang.StringBuilder) o0).append(i1);
                    o1 = ")";
                    ((api.java.lang.StringBuilder) o0).append(o1);
                    o0 = ((api.java.lang.StringBuilder) o0).$toString();
                    ((api.java.lang.IllegalArgumentException) oA1).$init(o0);
                    throw (Throwable) oA1;
            }
        }
    }

    /** setDividerDrawable(Landroid/graphics/drawable/Drawable;)V */
    public static void setDividerDrawable(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.appcompat.widget.LinearLayoutCompat) self).mDivider;
                    if (arg1 != o0) { block = 2; continue; }
                case 1:
                    return;
                case 2:
                    ((api.androidx.appcompat.widget.LinearLayoutCompat) self).mDivider = arg1;
                    i0 = 0;
                    o0 = null;
                    if (arg1 == null) { block = 4; continue; }
                case 3:
                    i1 = ((api.android.graphics.drawable.Drawable) arg1).getIntrinsicWidth();
                    ((api.androidx.appcompat.widget.LinearLayoutCompat) self).mDividerWidth = i1;
                    i1 = ((api.android.graphics.drawable.Drawable) arg1).getIntrinsicHeight();
                    ((api.androidx.appcompat.widget.LinearLayoutCompat) self).mDividerHeight = i1;
                    block = 5; continue;
                case 4:
                    ((api.androidx.appcompat.widget.LinearLayoutCompat) self).mDividerWidth = i0;
                    ((api.androidx.appcompat.widget.LinearLayoutCompat) self).mDividerHeight = i0;
                case 5:
                    if (arg1 != null) { block = 7; continue; }
                case 6:
                    i0 = 1;
                case 7:
                    ((api.android.view.View) self).setWillNotDraw(i0);
                    ((api.android.view.View) self).requestLayout();
                    return;
            }
        }
    }

    /** setDividerPadding(I)V */
    public static void setDividerPadding(Object self, int arg1) throws Throwable {
        ((api.androidx.appcompat.widget.LinearLayoutCompat) self).mDividerPadding = arg1;
        return;
    }

    /** setGravity(I)V */
    public static void setGravity(Object self, int arg1) throws Throwable {
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.androidx.appcompat.widget.LinearLayoutCompat) self).mGravity;
                    if (i0 == arg1) { block = 6; continue; }
                case 1:
                    i0 = 0x800007;
                    i0 = i0 & arg1;
                    if (i0 != 0) { block = 3; continue; }
                case 2:
                    i0 = 0x800003;
                    arg1 = arg1 | i0;
                case 3:
                    i0 = arg1 & 112;
                    if (i0 != 0) { block = 5; continue; }
                case 4:
                    arg1 = arg1 | 48;
                case 5:
                    ((api.androidx.appcompat.widget.LinearLayoutCompat) self).mGravity = arg1;
                    ((api.android.view.View) self).requestLayout();
                case 6:
                    return;
            }
        }
    }

    /** setHorizontalGravity(I)V */
    public static void setHorizontalGravity(Object self, int arg1) throws Throwable {
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = 0x800007;
                    arg1 = arg1 & i0;
                    i1 = ((api.androidx.appcompat.widget.LinearLayoutCompat) self).mGravity;
                    i0 = i0 & i1;
                    if (i0 == arg1) { block = 2; continue; }
                case 1:
                    i0 = -8388616;
                    i0 = i0 & i1;
                    arg1 = arg1 | i0;
                    ((api.androidx.appcompat.widget.LinearLayoutCompat) self).mGravity = arg1;
                    ((api.android.view.View) self).requestLayout();
                case 2:
                    return;
            }
        }
    }

    /** setMeasureWithLargestChildEnabled(Z)V */
    public static void setMeasureWithLargestChildEnabled(Object self, int arg1) throws Throwable {
        ((api.androidx.appcompat.widget.LinearLayoutCompat) self).mUseLargestChild = arg1;
        return;
    }

    /** setOrientation(I)V */
    public static void setOrientation(Object self, int arg1) throws Throwable {
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.androidx.appcompat.widget.LinearLayoutCompat) self).mOrientation;
                    if (i0 == arg1) { block = 2; continue; }
                case 1:
                    ((api.androidx.appcompat.widget.LinearLayoutCompat) self).mOrientation = arg1;
                    ((api.android.view.View) self).requestLayout();
                case 2:
                    return;
            }
        }
    }

    /** setShowDividers(I)V */
    public static void setShowDividers(Object self, int arg1) throws Throwable {
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.androidx.appcompat.widget.LinearLayoutCompat) self).mShowDividers;
                    if (arg1 == i0) { block = 2; continue; }
                case 1:
                    ((api.android.view.View) self).requestLayout();
                case 2:
                    ((api.androidx.appcompat.widget.LinearLayoutCompat) self).mShowDividers = arg1;
                    return;
            }
        }
    }

    /** setVerticalGravity(I)V */
    public static void setVerticalGravity(Object self, int arg1) throws Throwable {
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    arg1 = arg1 & 112;
                    i0 = ((api.androidx.appcompat.widget.LinearLayoutCompat) self).mGravity;
                    i1 = i0 & 112;
                    if (i1 == arg1) { block = 2; continue; }
                case 1:
                    i0 = i0 & -113;
                    arg1 = arg1 | i0;
                    ((api.androidx.appcompat.widget.LinearLayoutCompat) self).mGravity = arg1;
                    ((api.android.view.View) self).requestLayout();
                case 2:
                    return;
            }
        }
    }

    /** setWeightSum(F)V */
    public static void setWeightSum(Object self, float arg1) throws Throwable {
        int bits1 = Float.floatToRawIntBits(arg1);
        Object o0 = null;
        int i0 = 0;
        i0 = 0;
        o0 = null;
        bits1 = Float.floatToRawIntBits(api.java.lang.Math.max(Float.intBitsToFloat(i0), Float.intBitsToFloat(bits1)));
        ((api.androidx.appcompat.widget.LinearLayoutCompat) self).mWeightSum = Float.intBitsToFloat(bits1);
        return;
    }

    /** shouldDelayChildPressedState()Z */
    public static int shouldDelayChildPressedState(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        i0 = 0;
        o0 = null;
        return i0;
    }
}
