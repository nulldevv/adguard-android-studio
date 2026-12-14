package lowered.com.google.android.material.internal;

/** com.google.android.material.internal.BaselineLayout */
public final class BaselineLayout {
    public int baseline;

    /** <init>(Landroid/content/Context;)V */
    public static void initialize(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0, i1 = 0, iA1 = 0;
        i0 = 0;
        o0 = null;
        i1 = 0;
        o1 = null;
        ((api.android.view.ViewGroup) self).$init(arg1, o0, i1);
        iA1 = -1;
        ((api.com.google.android.material.internal.BaselineLayout) self).baseline = iA1;
        return;
    }

    /** <init>(Landroid/content/Context;Landroid/util/AttributeSet;)V */
    public static void initialize$2(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null;
        int i0 = 0, iA1 = 0;
        i0 = 0;
        o0 = null;
        ((api.android.view.ViewGroup) self).$init(arg1, arg2, i0);
        iA1 = -1;
        ((api.com.google.android.material.internal.BaselineLayout) self).baseline = iA1;
        return;
    }

    /** <init>(Landroid/content/Context;Landroid/util/AttributeSet;I)V */
    public static void initialize$3(Object self, Object arg1, Object arg2, int arg3) throws Throwable {
        int iA1 = 0;
        ((api.android.view.ViewGroup) self).$init(arg1, arg2, arg3);
        iA1 = -1;
        ((api.com.google.android.material.internal.BaselineLayout) self).baseline = iA1;
        return;
    }

    /** getBaseline()I */
    public static int getBaseline(Object self) throws Throwable {
        int i0 = 0;
        i0 = ((api.com.google.android.material.internal.BaselineLayout) self).baseline;
        return i0;
    }

    /** onLayout(ZIIII)V */
    public static void onLayout(Object self, int arg1, int arg2, int arg3, int arg4, int arg5) throws Throwable {
        Object o0 = null, oA5 = null;
        int i1 = 0, i2 = 0, i3 = 0, i4 = 0, i5 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    arg1 = ((api.android.view.ViewGroup) self).getChildCount();
                    arg3 = ((api.android.view.View) self).getPaddingLeft();
                    arg4 = arg4 - arg2;
                    arg2 = ((api.android.view.View) self).getPaddingRight();
                    arg4 = arg4 - arg2;
                    arg4 = arg4 - arg3;
                    arg2 = ((api.android.view.View) self).getPaddingTop();
                    arg5 = 0;
                    oA5 = null;
                case 1:
                    if (arg5 >= arg1) { block = 10; continue; }
                case 2:
                    o0 = ((api.android.view.ViewGroup) self).getChildAt(arg5);
                    i1 = ((api.android.view.View) o0).getVisibility();
                    i2 = 8;
                    if (i1 != i2) { block = 4; continue; }
                case 3:
                    block = 9; continue;
                case 4:
                    i1 = ((api.android.view.View) o0).getMeasuredWidth();
                    i2 = ((api.android.view.View) o0).getMeasuredHeight();
                    i3 = arg4 - i1;
                    i3 = i3 / 2;
                    i3 = i3 + arg3;
                    i4 = ((api.com.google.android.material.internal.BaselineLayout) self).baseline;
                    i5 = -1;
                    if (i4 == i5) { block = 7; continue; }
                case 5:
                    i4 = ((api.android.view.View) o0).getBaseline();
                    if (i4 == i5) { block = 7; continue; }
                case 6:
                    i4 = ((api.com.google.android.material.internal.BaselineLayout) self).baseline;
                    i4 = i4 + arg2;
                    i5 = ((api.android.view.View) o0).getBaseline();
                    i4 = i4 - i5;
                    block = 8; continue;
                case 7:
                    i4 = arg2;
                case 8:
                    i1 = i1 + i3;
                    i2 = i2 + i4;
                    ((api.android.view.View) o0).layout(i3, i4, i1, i2);
                case 9:
                    arg5 = arg5 + 1;
                    block = 1; continue;
                case 10:
                    return;
            }
        }
    }

    /** onMeasure(II)V */
    public static void onMeasure(Object self, int arg1, int arg2) throws Throwable {
        Object o1 = null, o8 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, i4 = 0, i5 = 0, i6 = 0, i7 = 0, i8 = 0, i9 = 0, i10 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.android.view.ViewGroup) self).getChildCount();
                    i1 = 0;
                    o1 = null;
                    i2 = -1;
                    i3 = i1;
                    i4 = i3;
                    i5 = i4;
                    i6 = i2;
                    i7 = i6;
                case 1:
                    if (i1 >= i0) { block = 8; continue; }
                case 2:
                    o8 = ((api.android.view.ViewGroup) self).getChildAt(i1);
                    i9 = ((api.android.view.View) o8).getVisibility();
                    i10 = 8;
                    if (i9 != i10) { block = 4; continue; }
                case 3:
                    block = 7; continue;
                case 4:
                    ((api.android.view.ViewGroup) self).measureChild(o8, arg1, arg2);
                    i9 = ((api.android.view.View) o8).getBaseline();
                    if (i9 == i2) { block = 6; continue; }
                case 5:
                    i6 = api.java.lang.Math.max(i6, i9);
                    i10 = ((api.android.view.View) o8).getMeasuredHeight();
                    i10 = i10 - i9;
                    i7 = api.java.lang.Math.max(i7, i10);
                case 6:
                    i9 = ((api.android.view.View) o8).getMeasuredWidth();
                    i4 = api.java.lang.Math.max(i4, i9);
                    i9 = ((api.android.view.View) o8).getMeasuredHeight();
                    i3 = api.java.lang.Math.max(i3, i9);
                    i8 = ((api.android.view.View) o8).getMeasuredState();
                    i5 = api.android.view.View.combineMeasuredStates(i5, i8);
                case 7:
                    i1 = i1 + 1;
                    block = 1; continue;
                case 8:
                    if (i6 == i2) { block = 10; continue; }
                case 9:
                    i0 = ((api.android.view.View) self).getPaddingBottom();
                    i0 = api.java.lang.Math.max(i7, i0);
                    i0 = i0 + i6;
                    i3 = api.java.lang.Math.max(i3, i0);
                    ((api.com.google.android.material.internal.BaselineLayout) self).baseline = i6;
                case 10:
                    i0 = ((api.android.view.View) self).getSuggestedMinimumHeight();
                    i0 = api.java.lang.Math.max(i3, i0);
                    i1 = ((api.android.view.View) self).getSuggestedMinimumWidth();
                    i1 = api.java.lang.Math.max(i4, i1);
                    arg1 = api.android.view.View.resolveSizeAndState(i1, arg1, i5);
                    i1 = i5 << 16;
                    arg2 = api.android.view.View.resolveSizeAndState(i0, arg2, i1);
                    ((api.android.view.View) self).setMeasuredDimension(arg1, arg2);
                    return;
            }
        }
    }
}
