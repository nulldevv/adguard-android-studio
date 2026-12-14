package lowered.com.google.android.material.sidesheet;

/** com.google.android.material.sidesheet.SideSheetBehavior$1 */
public final class SideSheetBehavior$1 {
    /** Lcom/google/android/material/sidesheet/SideSheetBehavior; */
    public Object this$0;

    /** <init>(Lcom/google/android/material/sidesheet/SideSheetBehavior;)V */
    public static void initialize(Object self, Object arg1) throws Throwable {
        ((api.com.google.android.material.sidesheet.SideSheetBehavior$1) self).this$0 = arg1;
        ((api.androidx.customview.widget.ViewDragHelper$Callback) self).$init();
        return;
    }

    /** clampViewPositionHorizontal(Landroid/view/View;II)I */
    public static int clampViewPositionHorizontal(Object self, Object arg1, int arg2, int arg3) throws Throwable {
        Object oA3 = null;
        int iA1 = 0;
        arg1 = ((api.com.google.android.material.sidesheet.SideSheetBehavior$1) self).this$0;
        iA1 = ((api.com.google.android.material.sidesheet.SideSheetBehavior) arg1).getExpandedOffset();
        oA3 = ((api.com.google.android.material.sidesheet.SideSheetBehavior$1) self).this$0;
        arg3 = api.com.google.android.material.sidesheet.SideSheetBehavior.access$600(oA3);
        iA1 = api.androidx.core.math.MathUtils.clamp(arg2, iA1, arg3);
        return iA1;
    }

    /** clampViewPositionVertical(Landroid/view/View;II)I */
    public static int clampViewPositionVertical(Object self, Object arg1, int arg2, int arg3) throws Throwable {
        int iA1 = 0;
        iA1 = ((api.android.view.View) arg1).getTop();
        return iA1;
    }

    /** getViewHorizontalDragRange(Landroid/view/View;)I */
    public static int getViewHorizontalDragRange(Object self, Object arg1) throws Throwable {
        int iA1 = 0;
        arg1 = ((api.com.google.android.material.sidesheet.SideSheetBehavior$1) self).this$0;
        iA1 = api.com.google.android.material.sidesheet.SideSheetBehavior.access$600(arg1);
        return iA1;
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
                    oA1 = ((api.com.google.android.material.sidesheet.SideSheetBehavior$1) self).this$0;
                    arg1 = api.com.google.android.material.sidesheet.SideSheetBehavior.access$400(oA1);
                    if (arg1 == 0) { block = 3; continue; }
                case 2:
                    oA1 = ((api.com.google.android.material.sidesheet.SideSheetBehavior$1) self).this$0;
                    ((api.com.google.android.material.sidesheet.SideSheetBehavior) oA1).setStateInternal(i0);
                case 3:
                    return;
            }
        }
    }

    /** onViewPositionChanged(Landroid/view/View;IIII)V */
    public static void onViewPositionChanged(Object self, Object arg1, int arg2, int arg3, int arg4, int arg5) throws Throwable {
        Object oA3 = null, oA4 = null, oA5 = null;
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    oA3 = ((api.com.google.android.material.sidesheet.SideSheetBehavior$1) self).this$0;
                    oA3 = ((api.com.google.android.material.sidesheet.SideSheetBehavior) oA3).getCoplanarSiblingView();
                    if (oA3 == null) { block = 3; continue; }
                case 1:
                    oA4 = ((api.android.view.View) oA3).getLayoutParams();
                    oA4 = bridge.Runtime.cast(oA4, api.android.view.ViewGroup$MarginLayoutParams.class);
                    if (oA4 == null) { block = 3; continue; }
                case 2:
                    oA5 = ((api.com.google.android.material.sidesheet.SideSheetBehavior$1) self).this$0;
                    oA5 = api.com.google.android.material.sidesheet.SideSheetBehavior.access$200(oA5);
                    i0 = ((api.android.view.View) arg1).getLeft();
                    i1 = ((api.android.view.View) arg1).getRight();
                    ((api.com.google.android.material.sidesheet.SheetDelegate) oA5).updateCoplanarSiblingLayoutParams(oA4, i0, i1);
                    ((api.android.view.View) oA3).setLayoutParams(oA4);
                case 3:
                    oA3 = ((api.com.google.android.material.sidesheet.SideSheetBehavior$1) self).this$0;
                    api.com.google.android.material.sidesheet.SideSheetBehavior.access$300(oA3, arg1, arg2);
                    return;
            }
        }
    }

    /** onViewReleased(Landroid/view/View;FF)V */
    public static void onViewReleased(Object self, Object arg1, float arg2, float arg3) throws Throwable {
        int bits2 = Float.floatToRawIntBits(arg2);
        int bits3 = Float.floatToRawIntBits(arg3);
        Object o0 = null, oA3 = null;
        int i0 = 0;
        o0 = ((api.com.google.android.material.sidesheet.SideSheetBehavior$1) self).this$0;
        o0 = api.com.google.android.material.sidesheet.SideSheetBehavior.access$200(o0);
        bits2 = ((api.com.google.android.material.sidesheet.SheetDelegate) o0).calculateTargetStateOnViewReleased(arg1, Float.intBitsToFloat(bits2), Float.intBitsToFloat(bits3));
        oA3 = ((api.com.google.android.material.sidesheet.SideSheetBehavior$1) self).this$0;
        i0 = ((api.com.google.android.material.sidesheet.SideSheetBehavior) oA3).shouldSkipSmoothAnimation();
        api.com.google.android.material.sidesheet.SideSheetBehavior.access$500(oA3, arg1, bits2, i0);
        return;
    }

    /** tryCaptureView(Landroid/view/View;I)Z */
    public static int tryCaptureView(Object self, Object arg1, int arg2) throws Throwable {
        Object o0 = null, oA2 = null;
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    oA2 = ((api.com.google.android.material.sidesheet.SideSheetBehavior$1) self).this$0;
                    arg2 = api.com.google.android.material.sidesheet.SideSheetBehavior.access$000(oA2);
                    i0 = 0;
                    o0 = null;
                    i1 = 1;
                    if (arg2 != i1) { block = 2; continue; }
                case 1:
                    return i0;
                case 2:
                    oA2 = ((api.com.google.android.material.sidesheet.SideSheetBehavior$1) self).this$0;
                    oA2 = api.com.google.android.material.sidesheet.SideSheetBehavior.access$100(oA2);
                    if (oA2 == null) { block = 5; continue; }
                case 3:
                    oA2 = ((api.com.google.android.material.sidesheet.SideSheetBehavior$1) self).this$0;
                    oA2 = api.com.google.android.material.sidesheet.SideSheetBehavior.access$100(oA2);
                    oA2 = ((api.java.lang.ref.Reference) oA2).get();
                    if (oA2 != arg1) { block = 5; continue; }
                case 4:
                    i0 = i1;
                case 5:
                    return i0;
            }
        }
    }
}
