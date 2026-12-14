package lowered.androidx.core.view;

/** androidx.core.view.NestedScrollingChildHelper */
public final class NestedScrollingChildHelper {
    public boolean mIsNestedScrollingEnabled;
    /** Landroid/view/ViewParent; */
    public Object mNestedScrollingParentNonTouch;
    /** Landroid/view/ViewParent; */
    public Object mNestedScrollingParentTouch;
    /** [I */
    public int[] mTempNestedScrollConsumed;
    /** Landroid/view/View; */
    public Object mView;

    /** <init>(Landroid/view/View;)V */
    public static void initialize(Object self, Object arg1) throws Throwable {
        ((api.java.lang.Object) self).$init();
        ((api.androidx.core.view.NestedScrollingChildHelper) self).mView = arg1;
        return;
    }

    /** dispatchNestedScrollInternal(IIII[II[I)Z */
    public static int dispatchNestedScrollInternal(Object self, int arg1, int arg2, int arg3, int arg4, Object arg5, int arg6, Object arg7) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o11 = null;
        int i2 = 0, i3 = 0, i5 = 0, i6 = 0, i7 = 0, i8 = 0, i9 = 0, i10 = 0, i12 = 0, i13 = 0, i14 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = self;
                    o1 = arg5;
                    i2 = ((api.androidx.core.view.NestedScrollingChildHelper) self).isNestedScrollingEnabled();
                    i3 = 0;
                    o3 = null;
                    if (i2 == 0) { block = 19; continue; }
                case 1:
                    i2 = arg6;
                    o4 = ((api.androidx.core.view.NestedScrollingChildHelper) self).getNestedScrollingParentForType(i2);
                    if (o4 != null) { block = 3; continue; }
                case 2:
                    return i3;
                case 3:
                    i12 = 1;
                    if (arg1 != 0) { block = 10; continue; }
                case 4:
                    if (arg2 != 0) { block = 10; continue; }
                case 5:
                    if (arg3 != 0) { block = 10; continue; }
                case 6:
                    if (arg4 == 0) { block = 8; continue; }
                case 7:
                    block = 10; continue;
                case 8:
                    if (o1 == null) { block = 19; continue; }
                case 9:
                    ((int[]) o1)[i3] = i3;
                    ((int[]) o1)[i12] = i3;
                    block = 19; continue;
                case 10:
                    if (o1 == null) { block = 12; continue; }
                case 11:
                    o5 = ((api.androidx.core.view.NestedScrollingChildHelper) o0).mView;
                    ((api.android.view.View) o5).getLocationInWindow(o1);
                    i5 = ((int[]) o1)[i3];
                    i6 = ((int[]) o1)[i12];
                    i13 = i5;
                    i14 = i6;
                    block = 13; continue;
                case 12:
                    i13 = i3;
                    i14 = i13;
                case 13:
                    if (arg7 != null) { block = 15; continue; }
                case 14:
                    o5 = ((api.androidx.core.view.NestedScrollingChildHelper) self).getTempNestedScrollConsumed();
                    ((int[]) o5)[i3] = i3;
                    ((int[]) o5)[i12] = i3;
                    o11 = o5;
                    block = 16; continue;
                case 15:
                    o11 = arg7;
                case 16:
                    o5 = ((api.androidx.core.view.NestedScrollingChildHelper) o0).mView;
                    i6 = arg1;
                    i7 = arg2;
                    i8 = arg3;
                    i9 = arg4;
                    i10 = arg6;
                    api.androidx.core.view.ViewParentCompat.onNestedScroll(o4, o5, i6, i7, i8, i9, i10, o11);
                    if (o1 == null) { block = 18; continue; }
                case 17:
                    o2 = ((api.androidx.core.view.NestedScrollingChildHelper) o0).mView;
                    ((api.android.view.View) o2).getLocationInWindow(o1);
                    i2 = ((int[]) o1)[i3];
                    i2 = i2 - i13;
                    ((int[]) o1)[i3] = i2;
                    i2 = ((int[]) o1)[i12];
                    i2 = i2 - i14;
                    ((int[]) o1)[i12] = i2;
                case 18:
                    return i12;
                case 19:
                    return i3;
            }
        }
    }

    /** getNestedScrollingParentForType(I)Landroid/view/ViewParent; */
    public static Object getNestedScrollingParentForType(Object self, int arg1) throws Throwable {
        Object oA1 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    if (arg1 == 0) { block = 4; continue; }
                case 1:
                    i0 = 1;
                    if (arg1 == i0) { block = 3; continue; }
                case 2:
                    arg1 = 0;
                    oA1 = null;
                    return oA1;
                case 3:
                    oA1 = ((api.androidx.core.view.NestedScrollingChildHelper) self).mNestedScrollingParentNonTouch;
                    return oA1;
                case 4:
                    oA1 = ((api.androidx.core.view.NestedScrollingChildHelper) self).mNestedScrollingParentTouch;
                    return oA1;
            }
        }
    }

    /** getTempNestedScrollConsumed()[I */
    public static Object getTempNestedScrollConsumed(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.core.view.NestedScrollingChildHelper) self).mTempNestedScrollConsumed;
                    if (o0 != null) { block = 2; continue; }
                case 1:
                    i0 = 2;
                    o0 = new int[i0];
                    ((api.androidx.core.view.NestedScrollingChildHelper) self).mTempNestedScrollConsumed = o0;
                case 2:
                    o0 = ((api.androidx.core.view.NestedScrollingChildHelper) self).mTempNestedScrollConsumed;
                    return o0;
            }
        }
    }

    /** setNestedScrollingParentForType(ILandroid/view/ViewParent;)V */
    public static void setNestedScrollingParentForType(Object self, int arg1, Object arg2) throws Throwable {
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    if (arg1 == 0) { block = 4; continue; }
                case 1:
                    i0 = 1;
                    if (arg1 == i0) { block = 3; continue; }
                case 2:
                    block = 5; continue;
                case 3:
                    ((api.androidx.core.view.NestedScrollingChildHelper) self).mNestedScrollingParentNonTouch = arg2;
                    block = 5; continue;
                case 4:
                    ((api.androidx.core.view.NestedScrollingChildHelper) self).mNestedScrollingParentTouch = arg2;
                case 5:
                    return;
            }
        }
    }

    /** dispatchNestedFling(FFZ)Z */
    public static int dispatchNestedFling(Object self, float arg1, float arg2, int arg3) throws Throwable {
        int bits1 = Float.floatToRawIntBits(arg1);
        int bits2 = Float.floatToRawIntBits(arg2);
        Object o0 = null, o1 = null;
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.androidx.core.view.NestedScrollingChildHelper) self).isNestedScrollingEnabled();
                    i1 = 0;
                    o1 = null;
                    if (i0 == 0) { block = 3; continue; }
                case 1:
                    o0 = ((api.androidx.core.view.NestedScrollingChildHelper) self).getNestedScrollingParentForType(i1);
                    if (o0 == null) { block = 3; continue; }
                case 2:
                    o1 = ((api.androidx.core.view.NestedScrollingChildHelper) self).mView;
                    bits1 = api.androidx.core.view.ViewParentCompat.onNestedFling(o0, o1, Float.intBitsToFloat(bits1), Float.intBitsToFloat(bits2), arg3);
                    return bits1;
                case 3:
                    return i1;
            }
        }
    }

    /** dispatchNestedPreFling(FF)Z */
    public static int dispatchNestedPreFling(Object self, float arg1, float arg2) throws Throwable {
        int bits1 = Float.floatToRawIntBits(arg1);
        int bits2 = Float.floatToRawIntBits(arg2);
        Object o0 = null, o1 = null;
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.androidx.core.view.NestedScrollingChildHelper) self).isNestedScrollingEnabled();
                    i1 = 0;
                    o1 = null;
                    if (i0 == 0) { block = 3; continue; }
                case 1:
                    o0 = ((api.androidx.core.view.NestedScrollingChildHelper) self).getNestedScrollingParentForType(i1);
                    if (o0 == null) { block = 3; continue; }
                case 2:
                    o1 = ((api.androidx.core.view.NestedScrollingChildHelper) self).mView;
                    bits1 = api.androidx.core.view.ViewParentCompat.onNestedPreFling(o0, o1, Float.intBitsToFloat(bits1), Float.intBitsToFloat(bits2));
                    return bits1;
                case 3:
                    return i1;
            }
        }
    }

    /** dispatchNestedPreScroll(II[I[I)Z */
    public static int dispatchNestedPreScroll(Object self, int arg1, int arg2, Object arg3, Object arg4) throws Throwable {
        Object o0 = null, o3 = null, o4 = null, o5 = null;
        int i1 = 0, i2 = 0, i5 = 0;
        i5 = 0;
        o5 = null;
        o0 = self;
        i1 = arg1;
        i2 = arg2;
        o3 = arg3;
        o4 = arg4;
        arg1 = ((api.androidx.core.view.NestedScrollingChildHelper) o0).dispatchNestedPreScroll(i1, i2, o3, o4, i5);
        return arg1;
    }

    /** dispatchNestedPreScroll(II[I[II)Z */
    public static int dispatchNestedPreScroll$2(Object self, int arg1, int arg2, Object arg3, Object arg4, int arg5) throws Throwable {
        Object o1 = null, o2 = null, o3 = null, o6 = null, oA1 = null;
        int i0 = 0, i1 = 0, i3 = 0, i4 = 0, i5 = 0, i7 = 0, i8 = 0, i9 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.androidx.core.view.NestedScrollingChildHelper) self).isNestedScrollingEnabled();
                    i1 = 0;
                    o1 = null;
                    if (i0 == 0) { block = 18; continue; }
                case 1:
                    o2 = ((api.androidx.core.view.NestedScrollingChildHelper) self).getNestedScrollingParentForType(arg5);
                    if (o2 != null) { block = 3; continue; }
                case 2:
                    return i1;
                case 3:
                    i0 = 1;
                    if (arg1 != 0) { block = 8; continue; }
                case 4:
                    if (arg2 == 0) { block = 6; continue; }
                case 5:
                    block = 8; continue;
                case 6:
                    if (arg4 == null) { block = 18; continue; }
                case 7:
                    ((int[]) arg4)[i1] = i1;
                    ((int[]) arg4)[i0] = i1;
                    block = 18; continue;
                case 8:
                    if (arg4 == null) { block = 10; continue; }
                case 9:
                    o3 = ((api.androidx.core.view.NestedScrollingChildHelper) self).mView;
                    ((api.android.view.View) o3).getLocationInWindow(arg4);
                    i3 = ((int[]) arg4)[i1];
                    i4 = ((int[]) arg4)[i0];
                    i8 = i3;
                    i9 = i4;
                    block = 11; continue;
                case 10:
                    i8 = i1;
                    i9 = i8;
                case 11:
                    if (arg3 != null) { block = 13; continue; }
                case 12:
                    arg3 = ((api.androidx.core.view.NestedScrollingChildHelper) self).getTempNestedScrollConsumed();
                case 13:
                    ((int[]) arg3)[i1] = i1;
                    ((int[]) arg3)[i0] = i1;
                    o3 = ((api.androidx.core.view.NestedScrollingChildHelper) self).mView;
                    i4 = arg1;
                    i5 = arg2;
                    o6 = arg3;
                    i7 = arg5;
                    api.androidx.core.view.ViewParentCompat.onNestedPreScroll(o2, o3, i4, i5, o6, i7);
                    if (arg4 == null) { block = 15; continue; }
                case 14:
                    oA1 = ((api.androidx.core.view.NestedScrollingChildHelper) self).mView;
                    ((api.android.view.View) oA1).getLocationInWindow(arg4);
                    arg1 = ((int[]) arg4)[i1];
                    arg1 = arg1 - i8;
                    ((int[]) arg4)[i1] = arg1;
                    arg1 = ((int[]) arg4)[i0];
                    arg1 = arg1 - i9;
                    ((int[]) arg4)[i0] = arg1;
                case 15:
                    arg1 = ((int[]) arg3)[i1];
                    if (arg1 != 0) { block = 17; continue; }
                case 16:
                    arg1 = ((int[]) arg3)[i0];
                    if (arg1 == 0) { block = 18; continue; }
                case 17:
                    i1 = i0;
                case 18:
                    return i1;
            }
        }
    }

    /** dispatchNestedScroll(IIII[II[I)V */
    public static void dispatchNestedScroll(Object self, int arg1, int arg2, int arg3, int arg4, Object arg5, int arg6, Object arg7) throws Throwable {
        ((api.androidx.core.view.NestedScrollingChildHelper) self).dispatchNestedScrollInternal(arg1, arg2, arg3, arg4, arg5, arg6, arg7);
        return;
    }

    /** dispatchNestedScroll(IIII[I)Z */
    public static int dispatchNestedScroll$2(Object self, int arg1, int arg2, int arg3, int arg4, Object arg5) throws Throwable {
        Object o0 = null, o5 = null, o6 = null, o7 = null;
        int i1 = 0, i2 = 0, i3 = 0, i4 = 0, i6 = 0, i7 = 0;
        i6 = 0;
        o6 = null;
        i7 = 0;
        o7 = null;
        o0 = self;
        i1 = arg1;
        i2 = arg2;
        i3 = arg3;
        i4 = arg4;
        o5 = arg5;
        arg1 = ((api.androidx.core.view.NestedScrollingChildHelper) o0).dispatchNestedScrollInternal(i1, i2, i3, i4, o5, i6, o7);
        return arg1;
    }

    /** dispatchNestedScroll(IIII[II)Z */
    public static int dispatchNestedScroll$3(Object self, int arg1, int arg2, int arg3, int arg4, Object arg5, int arg6) throws Throwable {
        Object o0 = null, o5 = null, o7 = null;
        int i1 = 0, i2 = 0, i3 = 0, i4 = 0, i6 = 0, i7 = 0;
        i7 = 0;
        o7 = null;
        o0 = self;
        i1 = arg1;
        i2 = arg2;
        i3 = arg3;
        i4 = arg4;
        o5 = arg5;
        i6 = arg6;
        arg1 = ((api.androidx.core.view.NestedScrollingChildHelper) o0).dispatchNestedScrollInternal(i1, i2, i3, i4, o5, i6, o7);
        return arg1;
    }

    /** hasNestedScrollingParent()Z */
    public static int hasNestedScrollingParent(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        i0 = 0;
        o0 = null;
        i0 = ((api.androidx.core.view.NestedScrollingChildHelper) self).hasNestedScrollingParent(i0);
        return i0;
    }

    /** hasNestedScrollingParent(I)Z */
    public static int hasNestedScrollingParent$2(Object self, int arg1) throws Throwable {
        Object oA1 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    oA1 = ((api.androidx.core.view.NestedScrollingChildHelper) self).getNestedScrollingParentForType(arg1);
                    if (oA1 == null) { block = 2; continue; }
                case 1:
                    arg1 = 1;
                    block = 3; continue;
                case 2:
                    arg1 = 0;
                    oA1 = null;
                case 3:
                    return arg1;
            }
        }
    }

    /** isNestedScrollingEnabled()Z */
    public static int isNestedScrollingEnabled(Object self) throws Throwable {
        int i0 = 0;
        i0 = ((api.androidx.core.view.NestedScrollingChildHelper) self).mIsNestedScrollingEnabled;
        return i0;
    }

    /** onDetachedFromWindow()V */
    public static void onDetachedFromWindow(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.androidx.core.view.NestedScrollingChildHelper) self).mView;
        api.androidx.core.view.ViewCompat.stopNestedScroll(o0);
        return;
    }

    /** onStopNestedScroll(Landroid/view/View;)V */
    public static void onStopNestedScroll(Object self, Object arg1) throws Throwable {
        arg1 = ((api.androidx.core.view.NestedScrollingChildHelper) self).mView;
        api.androidx.core.view.ViewCompat.stopNestedScroll(arg1);
        return;
    }

    /** setNestedScrollingEnabled(Z)V */
    public static void setNestedScrollingEnabled(Object self, int arg1) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.androidx.core.view.NestedScrollingChildHelper) self).mIsNestedScrollingEnabled;
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    o0 = ((api.androidx.core.view.NestedScrollingChildHelper) self).mView;
                    api.androidx.core.view.ViewCompat.stopNestedScroll(o0);
                case 2:
                    ((api.androidx.core.view.NestedScrollingChildHelper) self).mIsNestedScrollingEnabled = arg1;
                    return;
            }
        }
    }

    /** startNestedScroll(I)Z */
    public static int startNestedScroll(Object self, int arg1) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        i0 = 0;
        o0 = null;
        arg1 = ((api.androidx.core.view.NestedScrollingChildHelper) self).startNestedScroll(arg1, i0);
        return arg1;
    }

    /** startNestedScroll(II)Z */
    public static int startNestedScroll$2(Object self, int arg1, int arg2) throws Throwable {
        Object o0 = null, o2 = null, o3 = null, oA1 = null;
        int i0 = 0, i1 = 0, i3 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.androidx.core.view.NestedScrollingChildHelper) self).hasNestedScrollingParent(arg2);
                    i1 = 1;
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    return i1;
                case 2:
                    i0 = ((api.androidx.core.view.NestedScrollingChildHelper) self).isNestedScrollingEnabled();
                    if (i0 == 0) { block = 10; continue; }
                case 3:
                    o0 = ((api.androidx.core.view.NestedScrollingChildHelper) self).mView;
                    o0 = ((api.android.view.View) o0).getParent();
                    o2 = ((api.androidx.core.view.NestedScrollingChildHelper) self).mView;
                case 4:
                    if (o0 == null) { block = 10; continue; }
                case 5:
                    o3 = ((api.androidx.core.view.NestedScrollingChildHelper) self).mView;
                    i3 = api.androidx.core.view.ViewParentCompat.onStartNestedScroll(o0, o2, o3, arg1, arg2);
                    if (i3 == 0) { block = 7; continue; }
                case 6:
                    ((api.androidx.core.view.NestedScrollingChildHelper) self).setNestedScrollingParentForType(arg2, o0);
                    o3 = ((api.androidx.core.view.NestedScrollingChildHelper) self).mView;
                    api.androidx.core.view.ViewParentCompat.onNestedScrollAccepted(o0, o2, o3, arg1, arg2);
                    return i1;
                case 7:
                    i3 = (o0 instanceof api.android.view.View ? 1 : 0);
                    if (i3 == 0) { block = 9; continue; }
                case 8:
                    o2 = o0;
                    o2 = bridge.Runtime.cast(o2, api.android.view.View.class);
                case 9:
                    o0 = ((api.android.view.ViewParent) o0).getParent();
                    block = 4; continue;
                case 10:
                    arg1 = 0;
                    oA1 = null;
                    return arg1;
            }
        }
    }

    /** stopNestedScroll()V */
    public static void stopNestedScroll(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        i0 = 0;
        o0 = null;
        ((api.androidx.core.view.NestedScrollingChildHelper) self).stopNestedScroll(i0);
        return;
    }

    /** stopNestedScroll(I)V */
    public static void stopNestedScroll$2(Object self, int arg1) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.core.view.NestedScrollingChildHelper) self).getNestedScrollingParentForType(arg1);
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    o1 = ((api.androidx.core.view.NestedScrollingChildHelper) self).mView;
                    api.androidx.core.view.ViewParentCompat.onStopNestedScroll(o0, o1, arg1);
                    i0 = 0;
                    o0 = null;
                    ((api.androidx.core.view.NestedScrollingChildHelper) self).setNestedScrollingParentForType(arg1, o0);
                case 2:
                    return;
            }
        }
    }
}
