package lowered.com.google.android.material.internal;

/** com.google.android.material.internal.FlowLayout */
public final class FlowLayout {
    public int itemSpacing;
    public int lineSpacing;
    public int rowCount;
    public boolean singleLine;

    /** <init>(Landroid/content/Context;)V */
    public static void initialize(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        i0 = 0;
        o0 = null;
        ((api.com.google.android.material.internal.FlowLayout) self).$init(arg1, o0);
        return;
    }

    /** <init>(Landroid/content/Context;Landroid/util/AttributeSet;)V */
    public static void initialize$2(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        i0 = 0;
        o0 = null;
        ((api.com.google.android.material.internal.FlowLayout) self).$init(arg1, arg2, i0);
        return;
    }

    /** <init>(Landroid/content/Context;Landroid/util/AttributeSet;I)V */
    public static void initialize$3(Object self, Object arg1, Object arg2, int arg3) throws Throwable {
        Object oA3 = null;
        ((api.android.view.ViewGroup) self).$init(arg1, arg2, arg3);
        arg3 = 0;
        oA3 = null;
        ((api.com.google.android.material.internal.FlowLayout) self).singleLine = arg3;
        ((api.com.google.android.material.internal.FlowLayout) self).loadFromAttributes(arg1, arg2);
        return;
    }

    /** <init>(Landroid/content/Context;Landroid/util/AttributeSet;II)V */
    public static void initialize$4(Object self, Object arg1, Object arg2, int arg3, int arg4) throws Throwable {
        Object oA3 = null;
        ((api.android.view.ViewGroup) self).$init(arg1, arg2, arg3, arg4);
        arg3 = 0;
        oA3 = null;
        ((api.com.google.android.material.internal.FlowLayout) self).singleLine = arg3;
        ((api.com.google.android.material.internal.FlowLayout) self).loadFromAttributes(arg1, arg2);
        return;
    }

    /** getMeasuredDimension(III)I */
    public static int getMeasuredDimension(int arg1, int arg2, int arg3) throws Throwable {
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = -2147483648;
                    if (arg2 == i0) { block = 4; continue; }
                case 1:
                    i0 = 0x40000000;
                    if (arg2 == i0) { block = 3; continue; }
                case 2:
                    return arg3;
                case 3:
                    return arg1;
                case 4:
                    arg1 = api.java.lang.Math.min(arg3, arg1);
                    return arg1;
            }
        }
    }

    /** loadFromAttributes(Landroid/content/Context;Landroid/util/AttributeSet;)V */
    public static void loadFromAttributes(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null;
        int i1 = 0, iA2 = 0;
        arg1 = ((api.android.content.Context) arg1).getTheme();
        o0 = api.com.google.android.material.R$styleable.FlowLayout;
        i1 = 0;
        o1 = null;
        arg1 = ((api.android.content.res.Resources$Theme) arg1).obtainStyledAttributes(arg2, o0, i1, i1);
        iA2 = api.com.google.android.material.R$styleable.FlowLayout_lineSpacing;
        iA2 = ((api.android.content.res.TypedArray) arg1).getDimensionPixelSize(iA2, i1);
        ((api.com.google.android.material.internal.FlowLayout) self).lineSpacing = iA2;
        iA2 = api.com.google.android.material.R$styleable.FlowLayout_itemSpacing;
        iA2 = ((api.android.content.res.TypedArray) arg1).getDimensionPixelSize(iA2, i1);
        ((api.com.google.android.material.internal.FlowLayout) self).itemSpacing = iA2;
        ((api.android.content.res.TypedArray) arg1).recycle();
        return;
    }

    /** getItemSpacing()I */
    public static int getItemSpacing(Object self) throws Throwable {
        int i0 = 0;
        i0 = ((api.com.google.android.material.internal.FlowLayout) self).itemSpacing;
        return i0;
    }

    /** getLineSpacing()I */
    public static int getLineSpacing(Object self) throws Throwable {
        int i0 = 0;
        i0 = ((api.com.google.android.material.internal.FlowLayout) self).lineSpacing;
        return i0;
    }

    /** getRowCount()I */
    public static int getRowCount(Object self) throws Throwable {
        int i0 = 0;
        i0 = ((api.com.google.android.material.internal.FlowLayout) self).rowCount;
        return i0;
    }

    /** getRowIndex(Landroid/view/View;)I */
    public static int getRowIndex(Object self, Object arg1) throws Throwable {
        int i0 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = api.com.google.android.material.R$id.row_index_key;
                    arg1 = ((api.android.view.View) arg1).getTag(i0);
                    i0 = (arg1 instanceof api.java.lang.Integer ? 1 : 0);
                    if (i0 != 0) { block = 2; continue; }
                case 1:
                    iA1 = -1;
                    return iA1;
                case 2:
                    arg1 = bridge.Runtime.cast(arg1, api.java.lang.Integer.class);
                    iA1 = ((api.java.lang.Integer) arg1).intValue();
                    return iA1;
            }
        }
    }

    /** isSingleLine()Z */
    public static int isSingleLine(Object self) throws Throwable {
        int i0 = 0;
        i0 = ((api.com.google.android.material.internal.FlowLayout) self).singleLine;
        return i0;
    }

    /** onLayout(ZIIII)V */
    public static void onLayout(Object self, int arg1, int arg2, int arg3, int arg4, int arg5) throws Throwable {
        Object o4 = null, o5 = null, o6 = null, o7 = null, oA3 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, i4 = 0, i5 = 0, i6 = 0, i7 = 0, i8 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    arg1 = ((api.android.view.ViewGroup) self).getChildCount();
                    arg3 = 0;
                    oA3 = null;
                    if (arg1 != 0) { block = 2; continue; }
                case 1:
                    ((api.com.google.android.material.internal.FlowLayout) self).rowCount = arg3;
                    return;
                case 2:
                    arg1 = 1;
                    ((api.com.google.android.material.internal.FlowLayout) self).rowCount = arg1;
                    arg5 = api.androidx.core.view.ViewCompat.getLayoutDirection(self);
                    if (arg5 != arg1) { block = 4; continue; }
                case 3:
                    arg5 = arg1;
                    block = 5; continue;
                case 4:
                    arg5 = arg3;
                case 5:
                    if (arg5 == 0) { block = 7; continue; }
                case 6:
                    i0 = ((api.android.view.View) self).getPaddingRight();
                    block = 8; continue;
                case 7:
                    i0 = ((api.android.view.View) self).getPaddingLeft();
                case 8:
                    if (arg5 == 0) { block = 10; continue; }
                case 9:
                    i1 = ((api.android.view.View) self).getPaddingLeft();
                    block = 11; continue;
                case 10:
                    i1 = ((api.android.view.View) self).getPaddingRight();
                case 11:
                    i2 = ((api.android.view.View) self).getPaddingTop();
                    arg4 = arg4 - arg2;
                    arg4 = arg4 - i1;
                    i1 = arg3;
                    i3 = i0;
                    arg2 = i2;
                case 12:
                    i4 = ((api.android.view.ViewGroup) self).getChildCount();
                    if (i1 >= i4) { block = 26; continue; }
                case 13:
                    o4 = ((api.android.view.ViewGroup) self).getChildAt(i1);
                    i5 = ((api.android.view.View) o4).getVisibility();
                    i6 = 8;
                    if (i5 != i6) { block = 15; continue; }
                case 14:
                    i5 = api.com.google.android.material.R$id.row_index_key;
                    i6 = -1;
                    o6 = api.java.lang.Integer.valueOf(i6);
                    ((api.android.view.View) o4).setTag(i5, o6);
                    block = 25; continue;
                case 15:
                    o5 = ((api.android.view.View) o4).getLayoutParams();
                    i6 = (o5 instanceof api.android.view.ViewGroup$MarginLayoutParams ? 1 : 0);
                    if (i6 == 0) { block = 17; continue; }
                case 16:
                    o5 = bridge.Runtime.cast(o5, api.android.view.ViewGroup$MarginLayoutParams.class);
                    i6 = api.androidx.core.view.MarginLayoutParamsCompat.getMarginStart(o5);
                    i5 = api.androidx.core.view.MarginLayoutParamsCompat.getMarginEnd(o5);
                    block = 18; continue;
                case 17:
                    i5 = arg3;
                    i6 = i5;
                case 18:
                    i7 = i3 + i6;
                    i8 = ((api.android.view.View) o4).getMeasuredWidth();
                    i7 = i7 + i8;
                    i8 = ((api.com.google.android.material.internal.FlowLayout) self).singleLine;
                    if (i8 != 0) { block = 21; continue; }
                case 19:
                    if (i7 <= arg4) { block = 21; continue; }
                case 20:
                    arg2 = ((api.com.google.android.material.internal.FlowLayout) self).lineSpacing;
                    arg2 = arg2 + i2;
                    i2 = ((api.com.google.android.material.internal.FlowLayout) self).rowCount;
                    i2 = i2 + arg1;
                    ((api.com.google.android.material.internal.FlowLayout) self).rowCount = i2;
                    i3 = i0;
                case 21:
                    i2 = api.com.google.android.material.R$id.row_index_key;
                    i7 = ((api.com.google.android.material.internal.FlowLayout) self).rowCount;
                    i7 = i7 - arg1;
                    o7 = api.java.lang.Integer.valueOf(i7);
                    ((api.android.view.View) o4).setTag(i2, o7);
                    i2 = i3 + i6;
                    i7 = ((api.android.view.View) o4).getMeasuredWidth();
                    i7 = i7 + i2;
                    i8 = ((api.android.view.View) o4).getMeasuredHeight();
                    i8 = i8 + arg2;
                    if (arg5 == 0) { block = 23; continue; }
                case 22:
                    i2 = arg4 - i7;
                    i7 = arg4 - i3;
                    i7 = i7 - i6;
                    ((api.android.view.View) o4).layout(i2, arg2, i7, i8);
                    block = 24; continue;
                case 23:
                    ((api.android.view.View) o4).layout(i2, arg2, i7, i8);
                case 24:
                    i6 = i6 + i5;
                    i2 = ((api.android.view.View) o4).getMeasuredWidth();
                    i6 = i6 + i2;
                    i2 = ((api.com.google.android.material.internal.FlowLayout) self).itemSpacing;
                    i6 = i6 + i2;
                    i3 = i3 + i6;
                    i2 = i8;
                case 25:
                    i1 = i1 + 1;
                    block = 12; continue;
                case 26:
                    return;
            }
        }
    }

    /** onMeasure(II)V */
    public static void onMeasure(Object self, int arg1, int arg2) throws Throwable {
        Object o0 = null, o8 = null, o10 = null, o11 = null, o12 = null, o15 = null;
        int i1 = 0, i2 = 0, i3 = 0, i4 = 0, i5 = 0, i6 = 0, i7 = 0, i8 = 0, i9 = 0, i10 = 0, i11 = 0, i12 = 0, i13 = 0, i14 = 0, i15 = 0, i16 = 0, i17 = 0, i18 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = self;
                    i1 = api.android.view.View$MeasureSpec.getSize(arg1);
                    i2 = api.android.view.View$MeasureSpec.getMode(arg1);
                    i3 = api.android.view.View$MeasureSpec.getSize(arg2);
                    i4 = api.android.view.View$MeasureSpec.getMode(arg2);
                    i5 = -2147483648;
                    if (i2 == i5) { block = 4; continue; }
                case 1:
                    i5 = 0x40000000;
                    if (i2 != i5) { block = 3; continue; }
                case 2:
                    block = 4; continue;
                case 3:
                    i5 = 0x7fffffff;
                    block = 5; continue;
                case 4:
                    i5 = i1;
                case 5:
                    i6 = ((api.android.view.View) self).getPaddingLeft();
                    i7 = ((api.android.view.View) self).getPaddingTop();
                    i8 = ((api.android.view.View) self).getPaddingRight();
                    i5 = i5 - i8;
                    i9 = i7;
                    i10 = 0;
                    o10 = null;
                    i11 = 0;
                    o11 = null;
                case 6:
                    i12 = ((api.android.view.ViewGroup) self).getChildCount();
                    if (i10 >= i12) { block = 22; continue; }
                case 7:
                    o12 = ((api.android.view.ViewGroup) o0).getChildAt(i10);
                    i13 = ((api.android.view.View) o12).getVisibility();
                    i14 = 8;
                    if (i13 != i14) { block = 9; continue; }
                case 8:
                    i13 = arg1;
                    i14 = arg2;
                    block = 21; continue;
                case 9:
                    i13 = arg1;
                    i14 = arg2;
                    ((api.android.view.ViewGroup) o0).measureChild(o12, i13, i14);
                    o15 = ((api.android.view.View) o12).getLayoutParams();
                    i8 = (o15 instanceof api.android.view.ViewGroup$MarginLayoutParams ? 1 : 0);
                    if (i8 == 0) { block = 11; continue; }
                case 10:
                    o15 = bridge.Runtime.cast(o15, api.android.view.ViewGroup$MarginLayoutParams.class);
                    i8 = ((api.android.view.ViewGroup$MarginLayoutParams) o15).leftMargin;
                    i15 = ((api.android.view.ViewGroup$MarginLayoutParams) o15).rightMargin;
                    block = 12; continue;
                case 11:
                    i8 = 0;
                    o8 = null;
                    i15 = 0;
                    o15 = null;
                case 12:
                    i16 = i6 + i8;
                    i17 = ((api.android.view.View) o12).getMeasuredWidth();
                    i18 = i6;
                    i6 = i16 + i17;
                    if (i6 <= i5) { block = 15; continue; }
                case 13:
                    i6 = ((api.com.google.android.material.internal.FlowLayout) self).isSingleLine();
                    if (i6 != 0) { block = 15; continue; }
                case 14:
                    i6 = ((api.android.view.View) self).getPaddingLeft();
                    i9 = ((api.com.google.android.material.internal.FlowLayout) o0).lineSpacing;
                    i9 = i9 + i7;
                    block = 16; continue;
                case 15:
                    i6 = i18;
                case 16:
                    i7 = i6 + i8;
                    i16 = ((api.android.view.View) o12).getMeasuredWidth();
                    i7 = i7 + i16;
                    i16 = ((api.android.view.View) o12).getMeasuredHeight();
                    i16 = i9 + i16;
                    if (i7 <= i11) { block = 18; continue; }
                case 17:
                    i11 = i7;
                case 18:
                    i8 = i8 + i15;
                    i7 = ((api.android.view.View) o12).getMeasuredWidth();
                    i8 = i8 + i7;
                    i7 = ((api.com.google.android.material.internal.FlowLayout) o0).itemSpacing;
                    i8 = i8 + i7;
                    i6 = i6 + i8;
                    i7 = ((api.android.view.ViewGroup) self).getChildCount();
                    i7 = i7 + -1;
                    if (i10 != i7) { block = 20; continue; }
                case 19:
                    i11 = i11 + i15;
                case 20:
                    i7 = i16;
                case 21:
                    i10 = i10 + 1;
                    block = 6; continue;
                case 22:
                    i5 = ((api.android.view.View) self).getPaddingRight();
                    i11 = i11 + i5;
                    i5 = ((api.android.view.View) self).getPaddingBottom();
                    i7 = i7 + i5;
                    i1 = api.com.google.android.material.internal.FlowLayout.getMeasuredDimension(i1, i2, i11);
                    i2 = api.com.google.android.material.internal.FlowLayout.getMeasuredDimension(i3, i4, i7);
                    ((api.android.view.View) o0).setMeasuredDimension(i1, i2);
                    return;
            }
        }
    }

    /** setItemSpacing(I)V */
    public static void setItemSpacing(Object self, int arg1) throws Throwable {
        ((api.com.google.android.material.internal.FlowLayout) self).itemSpacing = arg1;
        return;
    }

    /** setLineSpacing(I)V */
    public static void setLineSpacing(Object self, int arg1) throws Throwable {
        ((api.com.google.android.material.internal.FlowLayout) self).lineSpacing = arg1;
        return;
    }

    /** setSingleLine(Z)V */
    public static void setSingleLine(Object self, int arg1) throws Throwable {
        ((api.com.google.android.material.internal.FlowLayout) self).singleLine = arg1;
        return;
    }
}
