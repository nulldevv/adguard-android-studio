package lowered.androidx.appcompat.widget;

/** androidx.appcompat.widget.AlertDialogLayout */
public final class AlertDialogLayout {

    /** <init>(Landroid/content/Context;)V */
    public static void initialize(Object self, Object arg1) throws Throwable {
        ((api.androidx.appcompat.widget.LinearLayoutCompat) self).$init(arg1);
        return;
    }

    /** <init>(Landroid/content/Context;Landroid/util/AttributeSet;)V */
    public static void initialize$2(Object self, Object arg1, Object arg2) throws Throwable {
        ((api.androidx.appcompat.widget.LinearLayoutCompat) self).$init(arg1, arg2);
        return;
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
                    o3 = ((api.android.view.ViewGroup) self).getChildAt(i1);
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

    /** resolveMinimumHeight(Landroid/view/View;)I */
    public static int resolveMinimumHeight(Object arg1) throws Throwable {
        Object o1 = null;
        int i0 = 0, i1 = 0, i2 = 0, iA0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = api.androidx.core.view.ViewCompat.getMinimumHeight(arg1);
                    if (i0 <= 0) { block = 2; continue; }
                case 1:
                    return i0;
                case 2:
                    i0 = (arg1 instanceof api.android.view.ViewGroup ? 1 : 0);
                    i1 = 0;
                    o1 = null;
                    if (i0 == 0) { block = 5; continue; }
                case 3:
                    arg1 = bridge.Runtime.cast(arg1, api.android.view.ViewGroup.class);
                    i0 = ((api.android.view.ViewGroup) arg1).getChildCount();
                    i2 = 1;
                    if (i0 != i2) { block = 5; continue; }
                case 4:
                    arg1 = ((api.android.view.ViewGroup) arg1).getChildAt(i1);
                    iA0 = api.androidx.appcompat.widget.AlertDialogLayout.resolveMinimumHeight(arg1);
                    return iA0;
                case 5:
                    return i1;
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

    /** tryOnMeasure(II)Z */
    public static int tryOnMeasure(Object self, int arg1, int arg2) throws Throwable {
        Object o0 = null, o4 = null, o5 = null, o6 = null, o7 = null, o8 = null, o10 = null, o15 = null;
        int i1 = 0, i2 = 0, i3 = 0, i4 = 0, i5 = 0, i6 = 0, i7 = 0, i8 = 0, i9 = 0, i10 = 0, i11 = 0, i12 = 0, i13 = 0, i14 = 0, i15 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = self;
                    i1 = arg1;
                    i2 = arg2;
                    i3 = ((api.android.view.ViewGroup) self).getChildCount();
                    i4 = 0;
                    o4 = null;
                    i5 = 0;
                    o5 = null;
                    o6 = o4;
                    o7 = o6;
                    i8 = i5;
                case 1:
                    i9 = 8;
                    if (i8 >= i3) { block = 16; continue; }
                case 2:
                    o10 = ((api.android.view.ViewGroup) o0).getChildAt(i8);
                    i11 = ((api.android.view.View) o10).getVisibility();
                    if (i11 != i9) { block = 4; continue; }
                case 3:
                    block = 15; continue;
                case 4:
                    i9 = ((api.android.view.View) o10).getId();
                    i11 = api.androidx.appcompat.R$id.topPanel;
                    if (i9 != i11) { block = 6; continue; }
                case 5:
                    o4 = o10;
                    block = 15; continue;
                case 6:
                    i11 = api.androidx.appcompat.R$id.buttonPanel;
                    if (i9 != i11) { block = 8; continue; }
                case 7:
                    o6 = o10;
                    block = 15; continue;
                case 8:
                    i11 = api.androidx.appcompat.R$id.contentPanel;
                    if (i9 == i11) { block = 12; continue; }
                case 9:
                    i11 = api.androidx.appcompat.R$id.customPanel;
                    if (i9 != i11) { block = 11; continue; }
                case 10:
                    block = 12; continue;
                case 11:
                    return i5;
                case 12:
                    if (o7 == null) { block = 14; continue; }
                case 13:
                    return i5;
                case 14:
                    o7 = o10;
                case 15:
                    i8 = i8 + 1;
                    block = 1; continue;
                case 16:
                    i8 = api.android.view.View$MeasureSpec.getMode(arg2);
                    i10 = api.android.view.View$MeasureSpec.getSize(arg2);
                    i11 = api.android.view.View$MeasureSpec.getMode(arg1);
                    i12 = ((api.android.view.View) self).getPaddingTop();
                    i13 = ((api.android.view.View) self).getPaddingBottom();
                    i12 = i12 + i13;
                    if (o4 == null) { block = 18; continue; }
                case 17:
                    ((api.android.view.View) o4).measure(i1, i5);
                    i13 = ((api.android.view.View) o4).getMeasuredHeight();
                    i12 = i12 + i13;
                    i4 = ((api.android.view.View) o4).getMeasuredState();
                    i4 = api.android.view.View.combineMeasuredStates(i5, i4);
                    block = 19; continue;
                case 18:
                    i4 = i5;
                case 19:
                    if (o6 == null) { block = 21; continue; }
                case 20:
                    ((api.android.view.View) o6).measure(i1, i5);
                    i13 = api.androidx.appcompat.widget.AlertDialogLayout.resolveMinimumHeight(o6);
                    i14 = ((api.android.view.View) o6).getMeasuredHeight();
                    i14 = i14 - i13;
                    i12 = i12 + i13;
                    i15 = ((api.android.view.View) o6).getMeasuredState();
                    i4 = api.android.view.View.combineMeasuredStates(i4, i15);
                    block = 22; continue;
                case 21:
                    i13 = i5;
                    i14 = i13;
                case 22:
                    if (o7 == null) { block = 27; continue; }
                case 23:
                    if (i8 != 0) { block = 25; continue; }
                case 24:
                    i15 = i5;
                    block = 26; continue;
                case 25:
                    i15 = i10 - i12;
                    i15 = api.java.lang.Math.max(i5, i15);
                    i15 = api.android.view.View$MeasureSpec.makeMeasureSpec(i15, i8);
                case 26:
                    ((api.android.view.View) o7).measure(i1, i15);
                    i15 = ((api.android.view.View) o7).getMeasuredHeight();
                    i12 = i12 + i15;
                    i5 = ((api.android.view.View) o7).getMeasuredState();
                    i4 = api.android.view.View.combineMeasuredStates(i4, i5);
                    block = 28; continue;
                case 27:
                    i15 = 0;
                    o15 = null;
                case 28:
                    i10 = i10 - i12;
                    i5 = 0x40000000;
                    if (o6 == null) { block = 32; continue; }
                case 29:
                    i12 = i12 - i13;
                    i14 = api.java.lang.Math.min(i10, i14);
                    if (i14 <= 0) { block = 31; continue; }
                case 30:
                    i10 = i10 - i14;
                    i13 = i13 + i14;
                case 31:
                    i13 = api.android.view.View$MeasureSpec.makeMeasureSpec(i13, i5);
                    ((api.android.view.View) o6).measure(i1, i13);
                    i13 = ((api.android.view.View) o6).getMeasuredHeight();
                    i12 = i12 + i13;
                    i6 = ((api.android.view.View) o6).getMeasuredState();
                    i4 = api.android.view.View.combineMeasuredStates(i4, i6);
                case 32:
                    if (o7 == null) { block = 35; continue; }
                case 33:
                    if (i10 <= 0) { block = 35; continue; }
                case 34:
                    i12 = i12 - i15;
                    i15 = i15 + i10;
                    i6 = api.android.view.View$MeasureSpec.makeMeasureSpec(i15, i8);
                    ((api.android.view.View) o7).measure(i1, i6);
                    i6 = ((api.android.view.View) o7).getMeasuredHeight();
                    i12 = i12 + i6;
                    i6 = ((api.android.view.View) o7).getMeasuredState();
                    i4 = api.android.view.View.combineMeasuredStates(i4, i6);
                case 35:
                    i6 = 0;
                    o6 = null;
                    i7 = 0;
                    o7 = null;
                case 36:
                    if (i6 >= i3) { block = 40; continue; }
                case 37:
                    o8 = ((api.android.view.ViewGroup) o0).getChildAt(i6);
                    i10 = ((api.android.view.View) o8).getVisibility();
                    if (i10 == i9) { block = 39; continue; }
                case 38:
                    i8 = ((api.android.view.View) o8).getMeasuredWidth();
                    i7 = api.java.lang.Math.max(i7, i8);
                case 39:
                    i6 = i6 + 1;
                    block = 36; continue;
                case 40:
                    i6 = ((api.android.view.View) self).getPaddingLeft();
                    i8 = ((api.android.view.View) self).getPaddingRight();
                    i6 = i6 + i8;
                    i7 = i7 + i6;
                    i1 = api.android.view.View.resolveSizeAndState(i7, i1, i4);
                    i4 = 0;
                    o4 = null;
                    i4 = api.android.view.View.resolveSizeAndState(i12, i2, i4);
                    ((api.android.view.View) o0).setMeasuredDimension(i1, i4);
                    if (i11 == i5) { block = 42; continue; }
                case 41:
                    ((api.androidx.appcompat.widget.AlertDialogLayout) o0).forceUniformWidth(i3, i2);
                case 42:
                    i1 = 1;
                    return i1;
            }
        }
    }

    /** onLayout(ZIIII)V */
    public static void onLayout(Object self, int arg1, int arg2, int arg3, int arg4, int arg5) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o6 = null, o15 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, i4 = 0, i5 = 0, i7 = 0, i8 = 0, i9 = 0, i10 = 0, i11 = 0, i12 = 0, i13 = 0, i14 = 0, i16 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o6 = self;
                    i7 = ((api.android.view.View) self).getPaddingLeft();
                    i0 = arg4 - arg2;
                    i1 = ((api.android.view.View) self).getPaddingRight();
                    i8 = i0 - i1;
                    i0 = i0 - i7;
                    i1 = ((api.android.view.View) self).getPaddingRight();
                    i9 = i0 - i1;
                    i0 = ((api.android.view.View) self).getMeasuredHeight();
                    i10 = ((api.android.view.ViewGroup) self).getChildCount();
                    i1 = ((api.androidx.appcompat.widget.LinearLayoutCompat) self).getGravity();
                    i2 = i1 & 112;
                    i3 = 0x800007;
                    i11 = i1 & i3;
                    i1 = 16;
                    if (i2 == i1) { block = 4; continue; }
                case 1:
                    i1 = 80;
                    if (i2 == i1) { block = 3; continue; }
                case 2:
                    i0 = ((api.android.view.View) self).getPaddingTop();
                    block = 5; continue;
                case 3:
                    i1 = ((api.android.view.View) self).getPaddingTop();
                    i1 = i1 + arg5;
                    i1 = i1 - arg3;
                    i0 = i1 - i0;
                    block = 5; continue;
                case 4:
                    i1 = ((api.android.view.View) self).getPaddingTop();
                    i2 = arg5 - arg3;
                    i2 = i2 - i0;
                    i2 = i2 / 2;
                    i0 = i1 + i2;
                case 5:
                    o1 = ((api.androidx.appcompat.widget.LinearLayoutCompat) self).getDividerDrawable();
                    i2 = 0;
                    o2 = null;
                    if (o1 != null) { block = 7; continue; }
                case 6:
                    i12 = i2;
                    block = 8; continue;
                case 7:
                    i1 = ((api.android.graphics.drawable.Drawable) o1).getIntrinsicHeight();
                    i12 = i1;
                case 8:
                    i13 = i2;
                case 9:
                    if (i13 >= i10) { block = 24; continue; }
                case 10:
                    o1 = ((api.android.view.ViewGroup) o6).getChildAt(i13);
                    if (o1 == null) { block = 23; continue; }
                case 11:
                    i2 = ((api.android.view.View) o1).getVisibility();
                    i3 = 8;
                    if (i2 == i3) { block = 23; continue; }
                case 12:
                    i4 = ((api.android.view.View) o1).getMeasuredWidth();
                    i14 = ((api.android.view.View) o1).getMeasuredHeight();
                    o2 = ((api.android.view.View) o1).getLayoutParams();
                    o15 = o2;
                    o15 = bridge.Runtime.cast(o15, api.androidx.appcompat.widget.LinearLayoutCompat$LayoutParams.class);
                    i2 = ((api.android.widget.LinearLayout$LayoutParams) o15).gravity;
                    if (i2 >= 0) { block = 14; continue; }
                case 13:
                    i2 = i11;
                case 14:
                    i3 = ((api.android.view.View) self).getLayoutDirection();
                    i2 = api.androidx.core.view.GravityCompat.getAbsoluteGravity(i2, i3);
                    i2 = i2 & 7;
                    i3 = 1;
                    if (i2 == i3) { block = 19; continue; }
                case 15:
                    i3 = 5;
                    if (i2 == i3) { block = 17; continue; }
                case 16:
                    i2 = ((api.android.widget.LinearLayout$LayoutParams) o15).leftMargin;
                    i2 = i2 + i7;
                    block = 20; continue;
                case 17:
                    i2 = i8 - i4;
                    i3 = ((api.android.widget.LinearLayout$LayoutParams) o15).rightMargin;
                case 18:
                    i2 = i2 - i3;
                    block = 20; continue;
                case 19:
                    i2 = i9 - i4;
                    i2 = i2 / 2;
                    i2 = i2 + i7;
                    i3 = ((api.android.widget.LinearLayout$LayoutParams) o15).leftMargin;
                    i2 = i2 + i3;
                    i3 = ((api.android.widget.LinearLayout$LayoutParams) o15).rightMargin;
                    block = 18; continue;
                case 20:
                    i3 = ((api.androidx.appcompat.widget.LinearLayoutCompat) o6).hasDividerBeforeChildAt(i13);
                    if (i3 == 0) { block = 22; continue; }
                case 21:
                    i0 = i0 + i12;
                case 22:
                    i3 = ((api.android.widget.LinearLayout$LayoutParams) o15).topMargin;
                    i16 = i0 + i3;
                    o0 = self;
                    i3 = i16;
                    i5 = i14;
                    ((api.androidx.appcompat.widget.AlertDialogLayout) o0).setChildFrame(o1, i2, i3, i4, i5);
                    i0 = ((api.android.widget.LinearLayout$LayoutParams) o15).bottomMargin;
                    i14 = i14 + i0;
                    i16 = i16 + i14;
                    i0 = i16;
                case 23:
                    i13 = i13 + 1;
                    block = 9; continue;
                case 24:
                    return;
            }
        }
    }

    /** onMeasure(II)V */
    public static void onMeasure(Object self, int arg1, int arg2) throws Throwable {
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.androidx.appcompat.widget.AlertDialogLayout) self).tryOnMeasure(arg1, arg2);
                    if (i0 != 0) { block = 2; continue; }
                case 1:
                    ((api.androidx.appcompat.widget.LinearLayoutCompat) self).$parent$onMeasure(arg1, arg2);
                case 2:
                    return;
            }
        }
    }
}
