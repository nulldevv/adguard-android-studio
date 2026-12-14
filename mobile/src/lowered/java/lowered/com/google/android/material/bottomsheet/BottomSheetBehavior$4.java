package lowered.com.google.android.material.bottomsheet;

/** com.google.android.material.bottomsheet.BottomSheetBehavior$4 */
public final class BottomSheetBehavior$4 {
    /** Lcom/google/android/material/bottomsheet/BottomSheetBehavior; */
    public Object this$0;
    public long viewCapturedMillis;

    /** <init>(Lcom/google/android/material/bottomsheet/BottomSheetBehavior;)V */
    public static void initialize(Object self, Object arg1) throws Throwable {
        ((api.com.google.android.material.bottomsheet.BottomSheetBehavior$4) self).this$0 = arg1;
        ((api.androidx.customview.widget.ViewDragHelper$Callback) self).$init();
        return;
    }

    /** releasedLow(Landroid/view/View;)Z */
    public static int releasedLow(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int i0 = 0, i1 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    iA1 = ((api.android.view.View) arg1).getTop();
                    o0 = ((api.com.google.android.material.bottomsheet.BottomSheetBehavior$4) self).this$0;
                    i1 = ((api.com.google.android.material.bottomsheet.BottomSheetBehavior) o0).parentHeight;
                    i0 = ((api.com.google.android.material.bottomsheet.BottomSheetBehavior) o0).getExpandedOffset();
                    i1 = i1 + i0;
                    i1 = i1 / 2;
                    if (iA1 <= i1) { block = 2; continue; }
                case 1:
                    iA1 = 1;
                    block = 3; continue;
                case 2:
                    iA1 = 0;
                    arg1 = null;
                case 3:
                    return iA1;
            }
        }
    }

    /** clampViewPositionHorizontal(Landroid/view/View;II)I */
    public static int clampViewPositionHorizontal(Object self, Object arg1, int arg2, int arg3) throws Throwable {
        int iA1 = 0;
        iA1 = ((api.android.view.View) arg1).getLeft();
        return iA1;
    }

    /** clampViewPositionVertical(Landroid/view/View;II)I */
    public static int clampViewPositionVertical(Object self, Object arg1, int arg2, int arg3) throws Throwable {
        Object oA3 = null;
        int iA1 = 0;
        oA3 = ((api.com.google.android.material.bottomsheet.BottomSheetBehavior$4) self).this$0;
        arg3 = ((api.com.google.android.material.bottomsheet.BottomSheetBehavior) oA3).getExpandedOffset();
        iA1 = ((api.com.google.android.material.bottomsheet.BottomSheetBehavior$4) self).getViewVerticalDragRange(arg1);
        iA1 = api.androidx.core.math.MathUtils.clamp(arg2, arg3, iA1);
        return iA1;
    }

    /** getViewVerticalDragRange(Landroid/view/View;)I */
    public static int getViewVerticalDragRange(Object self, Object arg1) throws Throwable {
        int iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    arg1 = ((api.com.google.android.material.bottomsheet.BottomSheetBehavior$4) self).this$0;
                    iA1 = api.com.google.android.material.bottomsheet.BottomSheetBehavior.access$1600(arg1);
                    if (iA1 == 0) { block = 2; continue; }
                case 1:
                    arg1 = ((api.com.google.android.material.bottomsheet.BottomSheetBehavior$4) self).this$0;
                    iA1 = ((api.com.google.android.material.bottomsheet.BottomSheetBehavior) arg1).parentHeight;
                    return iA1;
                case 2:
                    arg1 = ((api.com.google.android.material.bottomsheet.BottomSheetBehavior$4) self).this$0;
                    iA1 = ((api.com.google.android.material.bottomsheet.BottomSheetBehavior) arg1).collapsedOffset;
                    return iA1;
            }
        }
    }

    /** onViewDragStateChanged(I)V */
    public static void onViewDragStateChanged(Object self, int arg1) throws Throwable {
        Object oA1 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = 1;
                    if (arg1 != i0) { block = 3; continue; }
                case 1:
                    oA1 = ((api.com.google.android.material.bottomsheet.BottomSheetBehavior$4) self).this$0;
                    arg1 = api.com.google.android.material.bottomsheet.BottomSheetBehavior.access$1300(oA1);
                    if (arg1 == 0) { block = 3; continue; }
                case 2:
                    oA1 = ((api.com.google.android.material.bottomsheet.BottomSheetBehavior$4) self).this$0;
                    ((api.com.google.android.material.bottomsheet.BottomSheetBehavior) oA1).setStateInternal(i0);
                case 3:
                    return;
            }
        }
    }

    /** onViewPositionChanged(Landroid/view/View;IIII)V */
    public static void onViewPositionChanged(Object self, Object arg1, int arg2, int arg3, int arg4, int arg5) throws Throwable {
        arg1 = ((api.com.google.android.material.bottomsheet.BottomSheetBehavior$4) self).this$0;
        ((api.com.google.android.material.bottomsheet.BottomSheetBehavior) arg1).dispatchOnSlide(arg3);
        return;
    }

    /** onViewReleased(Landroid/view/View;FF)V */
    public static void onViewReleased(Object self, Object arg1, float arg2, float arg3) throws Throwable {
        int bits2 = Float.floatToRawIntBits(arg2);
        int bits3 = Float.floatToRawIntBits(arg3);
        Object o0 = null, o1 = null, oA2 = null, oA3 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, i4 = 0, i5 = 0;
        long l0 = 0L, l5 = 0L;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = 0;
                    o0 = null;
                    i1 = bridge.Runtime.cmpg(Float.intBitsToFloat(bits3), Float.intBitsToFloat(i0));
                    i2 = 6;
                    i3 = 3;
                    i4 = 4;
                    if (i1 >= 0) { block = 8; continue; }
                case 1:
                    oA2 = ((api.com.google.android.material.bottomsheet.BottomSheetBehavior$4) self).this$0;
                    bits2 = api.com.google.android.material.bottomsheet.BottomSheetBehavior.access$1400(oA2);
                    if (bits2 == 0) { block = 3; continue; }
                case 2:
                    i2 = i3;
                    block = 37; continue;
                case 3:
                    bits2 = ((api.android.view.View) arg1).getTop();
                    l0 = api.java.lang.System.currentTimeMillis();
                    l5 = ((api.com.google.android.material.bottomsheet.BottomSheetBehavior$4) self).viewCapturedMillis;
                    l0 = l0 - l5;
                    oA3 = ((api.com.google.android.material.bottomsheet.BottomSheetBehavior$4) self).this$0;
                    bits3 = ((api.com.google.android.material.bottomsheet.BottomSheetBehavior) oA3).shouldSkipHalfExpandedStateWhenDragging();
                    if (bits3 == 0) { block = 6; continue; }
                case 4:
                    bits2 = Float.floatToRawIntBits((float) bits2);
                    bits3 = 0x42c80000;
                    bits2 = Float.floatToRawIntBits(Float.intBitsToFloat(bits2) * Float.intBitsToFloat(bits3));
                    oA3 = ((api.com.google.android.material.bottomsheet.BottomSheetBehavior$4) self).this$0;
                    i2 = ((api.com.google.android.material.bottomsheet.BottomSheetBehavior) oA3).parentHeight;
                    i2 = Float.floatToRawIntBits((float) i2);
                    bits2 = Float.floatToRawIntBits(Float.intBitsToFloat(bits2) / Float.intBitsToFloat(i2));
                    bits2 = ((api.com.google.android.material.bottomsheet.BottomSheetBehavior) oA3).shouldExpandOnUpwardDrag(l0, Float.intBitsToFloat(bits2));
                    if (bits2 == 0) { block = 22; continue; }
                case 5:
                    block = 2; continue;
                case 6:
                    oA3 = ((api.com.google.android.material.bottomsheet.BottomSheetBehavior$4) self).this$0;
                    bits3 = ((api.com.google.android.material.bottomsheet.BottomSheetBehavior) oA3).halfExpandedOffset;
                    if (bits2 <= bits3) { block = 2; continue; }
                case 7:
                    block = 37; continue;
                case 8:
                    o1 = ((api.com.google.android.material.bottomsheet.BottomSheetBehavior$4) self).this$0;
                    i5 = ((api.com.google.android.material.bottomsheet.BottomSheetBehavior) o1).hideable;
                    if (i5 == 0) { block = 18; continue; }
                case 9:
                    i1 = ((api.com.google.android.material.bottomsheet.BottomSheetBehavior) o1).shouldHide(arg1, Float.intBitsToFloat(bits3));
                    if (i1 == 0) { block = 18; continue; }
                case 10:
                    bits2 = Float.floatToRawIntBits(api.java.lang.Math.abs(Float.intBitsToFloat(bits2)));
                    i0 = Float.floatToRawIntBits(api.java.lang.Math.abs(Float.intBitsToFloat(bits3)));
                    bits2 = bridge.Runtime.cmpg(Float.intBitsToFloat(bits2), Float.intBitsToFloat(i0));
                    if (bits2 >= 0) { block = 12; continue; }
                case 11:
                    oA2 = ((api.com.google.android.material.bottomsheet.BottomSheetBehavior$4) self).this$0;
                    bits2 = api.com.google.android.material.bottomsheet.BottomSheetBehavior.access$1500(oA2);
                    bits2 = Float.floatToRawIntBits((float) bits2);
                    bits2 = bridge.Runtime.cmpl(Float.intBitsToFloat(bits3), Float.intBitsToFloat(bits2));
                    if (bits2 > 0) { block = 13; continue; }
                case 12:
                    bits2 = ((api.com.google.android.material.bottomsheet.BottomSheetBehavior$4) self).releasedLow(arg1);
                    if (bits2 == 0) { block = 14; continue; }
                case 13:
                    i2 = 5;
                    block = 37; continue;
                case 14:
                    oA2 = ((api.com.google.android.material.bottomsheet.BottomSheetBehavior$4) self).this$0;
                    bits2 = api.com.google.android.material.bottomsheet.BottomSheetBehavior.access$1400(oA2);
                    if (bits2 == 0) { block = 16; continue; }
                case 15:
                    block = 2; continue;
                case 16:
                    bits2 = ((api.android.view.View) arg1).getTop();
                    oA3 = ((api.com.google.android.material.bottomsheet.BottomSheetBehavior$4) self).this$0;
                    bits3 = ((api.com.google.android.material.bottomsheet.BottomSheetBehavior) oA3).getExpandedOffset();
                    bits2 = bits2 - bits3;
                    bits2 = api.java.lang.Math.abs(bits2);
                    bits3 = ((api.android.view.View) arg1).getTop();
                    o0 = ((api.com.google.android.material.bottomsheet.BottomSheetBehavior$4) self).this$0;
                    i0 = ((api.com.google.android.material.bottomsheet.BottomSheetBehavior) o0).halfExpandedOffset;
                    bits3 = bits3 - i0;
                    bits3 = api.java.lang.Math.abs(bits3);
                    if (bits2 >= bits3) { block = 37; continue; }
                case 17:
                    block = 2; continue;
                case 18:
                    i0 = bridge.Runtime.cmpl(Float.intBitsToFloat(bits3), Float.intBitsToFloat(i0));
                    if (i0 == 0) { block = 26; continue; }
                case 19:
                    bits2 = Float.floatToRawIntBits(api.java.lang.Math.abs(Float.intBitsToFloat(bits2)));
                    bits3 = Float.floatToRawIntBits(api.java.lang.Math.abs(Float.intBitsToFloat(bits3)));
                    bits2 = bridge.Runtime.cmpl(Float.intBitsToFloat(bits2), Float.intBitsToFloat(bits3));
                    if (bits2 <= 0) { block = 21; continue; }
                case 20:
                    block = 26; continue;
                case 21:
                    oA2 = ((api.com.google.android.material.bottomsheet.BottomSheetBehavior$4) self).this$0;
                    bits2 = api.com.google.android.material.bottomsheet.BottomSheetBehavior.access$1400(oA2);
                    if (bits2 == 0) { block = 23; continue; }
                case 22:
                    i2 = i4;
                    block = 37; continue;
                case 23:
                    bits2 = ((api.android.view.View) arg1).getTop();
                    oA3 = ((api.com.google.android.material.bottomsheet.BottomSheetBehavior$4) self).this$0;
                    bits3 = ((api.com.google.android.material.bottomsheet.BottomSheetBehavior) oA3).halfExpandedOffset;
                    bits3 = bits2 - bits3;
                    bits3 = api.java.lang.Math.abs(bits3);
                    o0 = ((api.com.google.android.material.bottomsheet.BottomSheetBehavior$4) self).this$0;
                    i0 = ((api.com.google.android.material.bottomsheet.BottomSheetBehavior) o0).collapsedOffset;
                    bits2 = bits2 - i0;
                    bits2 = api.java.lang.Math.abs(bits2);
                    if (bits3 >= bits2) { block = 22; continue; }
                case 24:
                    oA2 = ((api.com.google.android.material.bottomsheet.BottomSheetBehavior$4) self).this$0;
                    bits2 = ((api.com.google.android.material.bottomsheet.BottomSheetBehavior) oA2).shouldSkipHalfExpandedStateWhenDragging();
                    if (bits2 == 0) { block = 37; continue; }
                case 25:
                    block = 22; continue;
                case 26:
                    bits2 = ((api.android.view.View) arg1).getTop();
                    oA3 = ((api.com.google.android.material.bottomsheet.BottomSheetBehavior$4) self).this$0;
                    bits3 = api.com.google.android.material.bottomsheet.BottomSheetBehavior.access$1400(oA3);
                    if (bits3 == 0) { block = 29; continue; }
                case 27:
                    oA3 = ((api.com.google.android.material.bottomsheet.BottomSheetBehavior$4) self).this$0;
                    bits3 = ((api.com.google.android.material.bottomsheet.BottomSheetBehavior) oA3).fitToContentsOffset;
                    bits3 = bits2 - bits3;
                    bits3 = api.java.lang.Math.abs(bits3);
                    o0 = ((api.com.google.android.material.bottomsheet.BottomSheetBehavior$4) self).this$0;
                    i0 = ((api.com.google.android.material.bottomsheet.BottomSheetBehavior) o0).collapsedOffset;
                    bits2 = bits2 - i0;
                    bits2 = api.java.lang.Math.abs(bits2);
                    if (bits3 >= bits2) { block = 22; continue; }
                case 28:
                    block = 2; continue;
                case 29:
                    oA3 = ((api.com.google.android.material.bottomsheet.BottomSheetBehavior$4) self).this$0;
                    i0 = ((api.com.google.android.material.bottomsheet.BottomSheetBehavior) oA3).halfExpandedOffset;
                    if (bits2 >= i0) { block = 34; continue; }
                case 30:
                    bits3 = ((api.com.google.android.material.bottomsheet.BottomSheetBehavior) oA3).collapsedOffset;
                    bits3 = bits2 - bits3;
                    bits3 = api.java.lang.Math.abs(bits3);
                    if (bits2 >= bits3) { block = 32; continue; }
                case 31:
                    block = 2; continue;
                case 32:
                    oA2 = ((api.com.google.android.material.bottomsheet.BottomSheetBehavior$4) self).this$0;
                    bits2 = ((api.com.google.android.material.bottomsheet.BottomSheetBehavior) oA2).shouldSkipHalfExpandedStateWhenDragging();
                    if (bits2 == 0) { block = 37; continue; }
                case 33:
                    block = 22; continue;
                case 34:
                    bits3 = bits2 - i0;
                    bits3 = api.java.lang.Math.abs(bits3);
                    o0 = ((api.com.google.android.material.bottomsheet.BottomSheetBehavior$4) self).this$0;
                    i0 = ((api.com.google.android.material.bottomsheet.BottomSheetBehavior) o0).collapsedOffset;
                    bits2 = bits2 - i0;
                    bits2 = api.java.lang.Math.abs(bits2);
                    if (bits3 >= bits2) { block = 22; continue; }
                case 35:
                    oA2 = ((api.com.google.android.material.bottomsheet.BottomSheetBehavior$4) self).this$0;
                    bits2 = ((api.com.google.android.material.bottomsheet.BottomSheetBehavior) oA2).shouldSkipHalfExpandedStateWhenDragging();
                    if (bits2 == 0) { block = 37; continue; }
                case 36:
                    block = 22; continue;
                case 37:
                    oA2 = ((api.com.google.android.material.bottomsheet.BottomSheetBehavior$4) self).this$0;
                    bits3 = ((api.com.google.android.material.bottomsheet.BottomSheetBehavior) oA2).shouldSkipSmoothAnimation();
                    api.com.google.android.material.bottomsheet.BottomSheetBehavior.access$100(oA2, arg1, i2, bits3);
                    return;
            }
        }
    }

    /** tryCaptureView(Landroid/view/View;I)Z */
    public static int tryCaptureView(Object self, Object arg1, int arg2) throws Throwable {
        Object o0 = null, o2 = null, oA2 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, i4 = 0;
        long l0 = 0L;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.google.android.material.bottomsheet.BottomSheetBehavior$4) self).this$0;
                    i1 = ((api.com.google.android.material.bottomsheet.BottomSheetBehavior) o0).state;
                    i2 = 0;
                    o2 = null;
                    i3 = 1;
                    if (i1 != i3) { block = 2; continue; }
                case 1:
                    return i2;
                case 2:
                    i4 = ((api.com.google.android.material.bottomsheet.BottomSheetBehavior) o0).touchingScrollingChild;
                    if (i4 == 0) { block = 4; continue; }
                case 3:
                    return i2;
                case 4:
                    i4 = 3;
                    if (i1 != i4) { block = 12; continue; }
                case 5:
                    i1 = ((api.com.google.android.material.bottomsheet.BottomSheetBehavior) o0).activePointerId;
                    if (i1 != arg2) { block = 12; continue; }
                case 6:
                    oA2 = ((api.com.google.android.material.bottomsheet.BottomSheetBehavior) o0).nestedScrollingChildRef;
                    if (oA2 == null) { block = 8; continue; }
                case 7:
                    oA2 = ((api.java.lang.ref.Reference) oA2).get();
                    oA2 = bridge.Runtime.cast(oA2, api.android.view.View.class);
                    block = 9; continue;
                case 8:
                    arg2 = 0;
                    oA2 = null;
                case 9:
                    if (oA2 == null) { block = 12; continue; }
                case 10:
                    i0 = -1;
                    arg2 = ((api.android.view.View) oA2).canScrollVertically(i0);
                    if (arg2 == 0) { block = 12; continue; }
                case 11:
                    return i2;
                case 12:
                    l0 = api.java.lang.System.currentTimeMillis();
                    ((api.com.google.android.material.bottomsheet.BottomSheetBehavior$4) self).viewCapturedMillis = l0;
                    oA2 = ((api.com.google.android.material.bottomsheet.BottomSheetBehavior$4) self).this$0;
                    oA2 = ((api.com.google.android.material.bottomsheet.BottomSheetBehavior) oA2).viewRef;
                    if (oA2 == null) { block = 15; continue; }
                case 13:
                    oA2 = ((api.java.lang.ref.Reference) oA2).get();
                    if (oA2 != arg1) { block = 15; continue; }
                case 14:
                    i2 = i3;
                case 15:
                    return i2;
            }
        }
    }
}
