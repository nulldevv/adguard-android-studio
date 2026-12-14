package lowered.com.google.android.material.sidesheet;

/** com.google.android.material.sidesheet.RightSheetDelegate */
public final class RightSheetDelegate {
    /** Lcom/google/android/material/sidesheet/SideSheetBehavior; */
    public Object sheetBehavior;

    /** <init>(Lcom/google/android/material/sidesheet/SideSheetBehavior;)V */
    public static void initialize(Object self, Object arg1) throws Throwable {
        ((api.com.google.android.material.sidesheet.SheetDelegate) self).$init();
        ((api.com.google.android.material.sidesheet.RightSheetDelegate) self).sheetBehavior = arg1;
        return;
    }

    /** isReleasedCloseToOriginEdge(Landroid/view/View;)Z */
    public static int isReleasedCloseToOriginEdge(Object self, Object arg1) throws Throwable {
        int i0 = 0, i1 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    iA1 = ((api.android.view.View) arg1).getLeft();
                    i0 = ((api.com.google.android.material.sidesheet.RightSheetDelegate) self).getHiddenOffset();
                    i1 = ((api.com.google.android.material.sidesheet.RightSheetDelegate) self).getExpandedOffset();
                    i0 = i0 - i1;
                    i0 = i0 / 2;
                    if (iA1 <= i0) { block = 2; continue; }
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

    /** isSwipeSignificant(FF)Z */
    public static int isSwipeSignificant(Object self, float arg1, float arg2) throws Throwable {
        int bits1 = Float.floatToRawIntBits(arg1);
        int bits2 = Float.floatToRawIntBits(arg2);
        Object oA1 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    bits1 = api.com.google.android.material.sidesheet.SheetUtils.isSwipeMostlyHorizontal(Float.intBitsToFloat(bits1), Float.intBitsToFloat(bits2));
                    if (bits1 == 0) { block = 3; continue; }
                case 1:
                    oA1 = ((api.com.google.android.material.sidesheet.RightSheetDelegate) self).sheetBehavior;
                    bits1 = ((api.com.google.android.material.sidesheet.SideSheetBehavior) oA1).getSignificantVelocityThreshold();
                    bits1 = Float.floatToRawIntBits((float) bits1);
                    bits1 = bridge.Runtime.cmpl(Float.intBitsToFloat(bits2), Float.intBitsToFloat(bits1));
                    if (bits1 <= 0) { block = 3; continue; }
                case 2:
                    bits1 = 1;
                    block = 4; continue;
                case 3:
                    bits1 = 0;
                    oA1 = null;
                case 4:
                    return bits1;
            }
        }
    }

    /** calculateInnerMargin(Landroid/view/ViewGroup$MarginLayoutParams;)I */
    public static int calculateInnerMargin(Object self, Object arg1) throws Throwable {
        int iA1 = 0;
        iA1 = ((api.android.view.ViewGroup$MarginLayoutParams) arg1).rightMargin;
        return iA1;
    }

    /** calculateSlideOffset(I)F */
    public static float calculateSlideOffset(Object self, int arg1) throws Throwable {
        int i0 = 0, i1 = 0;
        i0 = ((api.com.google.android.material.sidesheet.RightSheetDelegate) self).getHiddenOffset();
        i0 = Float.floatToRawIntBits((float) i0);
        i1 = ((api.com.google.android.material.sidesheet.RightSheetDelegate) self).getExpandedOffset();
        i1 = Float.floatToRawIntBits((float) i1);
        i1 = Float.floatToRawIntBits(Float.intBitsToFloat(i0) - Float.intBitsToFloat(i1));
        arg1 = Float.floatToRawIntBits((float) arg1);
        i0 = Float.floatToRawIntBits(Float.intBitsToFloat(i0) - Float.intBitsToFloat(arg1));
        i0 = Float.floatToRawIntBits(Float.intBitsToFloat(i0) / Float.intBitsToFloat(i1));
        return Float.intBitsToFloat(i0);
    }

    /** calculateTargetStateOnViewReleased(Landroid/view/View;FF)I */
    public static int calculateTargetStateOnViewReleased(Object self, Object arg1, float arg2, float arg3) throws Throwable {
        int bits2 = Float.floatToRawIntBits(arg2);
        int bits3 = Float.floatToRawIntBits(arg3);
        Object o0 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = 0;
                    o0 = null;
                    i1 = bridge.Runtime.cmpg(Float.intBitsToFloat(bits2), Float.intBitsToFloat(i0));
                    i2 = 3;
                    if (i1 >= 0) { block = 2; continue; }
                case 1:
                    block = 9; continue;
                case 2:
                    i1 = ((api.com.google.android.material.sidesheet.RightSheetDelegate) self).shouldHide(arg1, Float.intBitsToFloat(bits2));
                    i3 = 5;
                    if (i1 == 0) { block = 6; continue; }
                case 3:
                    bits2 = ((api.com.google.android.material.sidesheet.RightSheetDelegate) self).isSwipeSignificant(Float.intBitsToFloat(bits2), Float.intBitsToFloat(bits3));
                    if (bits2 != 0) { block = 5; continue; }
                case 4:
                    iA1 = ((api.com.google.android.material.sidesheet.RightSheetDelegate) self).isReleasedCloseToOriginEdge(arg1);
                    if (iA1 == 0) { block = 9; continue; }
                case 5:
                    i2 = i3;
                    block = 9; continue;
                case 6:
                    i0 = bridge.Runtime.cmpl(Float.intBitsToFloat(bits2), Float.intBitsToFloat(i0));
                    if (i0 == 0) { block = 8; continue; }
                case 7:
                    bits2 = api.com.google.android.material.sidesheet.SheetUtils.isSwipeMostlyHorizontal(Float.intBitsToFloat(bits2), Float.intBitsToFloat(bits3));
                    if (bits2 != 0) { block = 5; continue; }
                case 8:
                    iA1 = ((api.android.view.View) arg1).getLeft();
                    bits2 = ((api.com.google.android.material.sidesheet.RightSheetDelegate) self).getExpandedOffset();
                    bits2 = iA1 - bits2;
                    bits2 = api.java.lang.Math.abs(bits2);
                    bits3 = ((api.com.google.android.material.sidesheet.RightSheetDelegate) self).getHiddenOffset();
                    iA1 = iA1 - bits3;
                    iA1 = api.java.lang.Math.abs(iA1);
                    if (bits2 >= iA1) { block = 5; continue; }
                case 9:
                    return i2;
            }
        }
    }

    /** getExpandedOffset()I */
    public static int getExpandedOffset(Object self) throws Throwable {
        Object o1 = null;
        int i0 = 0, i1 = 0;
        i0 = ((api.com.google.android.material.sidesheet.RightSheetDelegate) self).getHiddenOffset();
        o1 = ((api.com.google.android.material.sidesheet.RightSheetDelegate) self).sheetBehavior;
        i1 = ((api.com.google.android.material.sidesheet.SideSheetBehavior) o1).getChildWidth();
        i0 = i0 - i1;
        o1 = ((api.com.google.android.material.sidesheet.RightSheetDelegate) self).sheetBehavior;
        i1 = ((api.com.google.android.material.sidesheet.SideSheetBehavior) o1).getInnerMargin();
        i0 = i0 - i1;
        i1 = 0;
        o1 = null;
        i0 = api.java.lang.Math.max(i1, i0);
        return i0;
    }

    /** getHiddenOffset()I */
    public static int getHiddenOffset(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        o0 = ((api.com.google.android.material.sidesheet.RightSheetDelegate) self).sheetBehavior;
        i0 = ((api.com.google.android.material.sidesheet.SideSheetBehavior) o0).getParentWidth();
        return i0;
    }

    /** getOuterEdge(Landroid/view/View;)I */
    public static int getOuterEdge(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int i0 = 0, iA1 = 0;
        iA1 = ((api.android.view.View) arg1).getLeft();
        o0 = ((api.com.google.android.material.sidesheet.RightSheetDelegate) self).sheetBehavior;
        i0 = ((api.com.google.android.material.sidesheet.SideSheetBehavior) o0).getInnerMargin();
        iA1 = iA1 - i0;
        return iA1;
    }

    /** getSheetEdge()I */
    public static int getSheetEdge(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        i0 = 0;
        o0 = null;
        return i0;
    }

    /** isSettling(Landroid/view/View;IZ)Z */
    public static int isSettling(Object self, Object arg1, int arg2, int arg3) throws Throwable {
        Object o0 = null;
        int iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.google.android.material.sidesheet.RightSheetDelegate) self).sheetBehavior;
                    arg2 = ((api.com.google.android.material.sidesheet.SideSheetBehavior) o0).getOuterEdgeOffsetForState(arg2);
                    o0 = ((api.com.google.android.material.sidesheet.RightSheetDelegate) self).sheetBehavior;
                    o0 = ((api.com.google.android.material.sidesheet.SideSheetBehavior) o0).getViewDragHelper();
                    if (o0 == null) { block = 6; continue; }
                case 1:
                    if (arg3 == 0) { block = 4; continue; }
                case 2:
                    iA1 = ((api.android.view.View) arg1).getTop();
                    iA1 = ((api.androidx.customview.widget.ViewDragHelper) o0).settleCapturedViewAt(arg2, iA1);
                    if (iA1 == 0) { block = 6; continue; }
                case 3:
                    block = 5; continue;
                case 4:
                    arg3 = ((api.android.view.View) arg1).getTop();
                    iA1 = ((api.androidx.customview.widget.ViewDragHelper) o0).smoothSlideViewTo(arg1, arg2, arg3);
                    if (iA1 == 0) { block = 6; continue; }
                case 5:
                    iA1 = 1;
                    block = 7; continue;
                case 6:
                    iA1 = 0;
                    arg1 = null;
                case 7:
                    return iA1;
            }
        }
    }

    /** shouldHide(Landroid/view/View;F)Z */
    public static int shouldHide(Object self, Object arg1, float arg2) throws Throwable {
        int bits2 = Float.floatToRawIntBits(arg2);
        Object o0 = null, oA2 = null;
        int i0 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    iA1 = ((api.android.view.View) arg1).getRight();
                    iA1 = Float.floatToRawIntBits((float) iA1);
                    o0 = ((api.com.google.android.material.sidesheet.RightSheetDelegate) self).sheetBehavior;
                    i0 = Float.floatToRawIntBits(((api.com.google.android.material.sidesheet.SideSheetBehavior) o0).getHideFriction());
                    bits2 = Float.floatToRawIntBits(Float.intBitsToFloat(bits2) * Float.intBitsToFloat(i0));
                    iA1 = Float.floatToRawIntBits(Float.intBitsToFloat(iA1) + Float.intBitsToFloat(bits2));
                    iA1 = Float.floatToRawIntBits(api.java.lang.Math.abs(Float.intBitsToFloat(iA1)));
                    oA2 = ((api.com.google.android.material.sidesheet.RightSheetDelegate) self).sheetBehavior;
                    bits2 = Float.floatToRawIntBits(((api.com.google.android.material.sidesheet.SideSheetBehavior) oA2).getHideThreshold());
                    iA1 = bridge.Runtime.cmpl(Float.intBitsToFloat(iA1), Float.intBitsToFloat(bits2));
                    if (iA1 <= 0) { block = 2; continue; }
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

    /** updateCoplanarSiblingLayoutParams(Landroid/view/ViewGroup$MarginLayoutParams;II)V */
    public static void updateCoplanarSiblingLayoutParams(Object self, Object arg1, int arg2, int arg3) throws Throwable {
        Object oA3 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    oA3 = ((api.com.google.android.material.sidesheet.RightSheetDelegate) self).sheetBehavior;
                    arg3 = ((api.com.google.android.material.sidesheet.SideSheetBehavior) oA3).getParentWidth();
                    if (arg2 > arg3) { block = 2; continue; }
                case 1:
                    arg3 = arg3 - arg2;
                    ((api.android.view.ViewGroup$MarginLayoutParams) arg1).rightMargin = arg3;
                case 2:
                    return;
            }
        }
    }
}
