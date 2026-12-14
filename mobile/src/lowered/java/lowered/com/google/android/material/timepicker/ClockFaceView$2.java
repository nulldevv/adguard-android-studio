package lowered.com.google.android.material.timepicker;

/** com.google.android.material.timepicker.ClockFaceView$2 */
public final class ClockFaceView$2 {
    /** Lcom/google/android/material/timepicker/ClockFaceView; */
    public Object this$0;

    /** <init>(Lcom/google/android/material/timepicker/ClockFaceView;)V */
    public static void initialize(Object self, Object arg1) throws Throwable {
        ((api.com.google.android.material.timepicker.ClockFaceView$2) self).this$0 = arg1;
        ((api.androidx.core.view.AccessibilityDelegateCompat) self).$init();
        return;
    }

    /** onInitializeAccessibilityNodeInfo(Landroid/view/View;Landroidx/core/view/accessibility/AccessibilityNodeInfoCompat;)V */
    public static void onInitializeAccessibilityNodeInfo(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null, o5 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, i4 = 0, i5 = 0, i6 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    ((api.androidx.core.view.AccessibilityDelegateCompat) self).$parent$onInitializeAccessibilityNodeInfo(arg1, arg2);
                    i0 = api.com.google.android.material.R$id.material_value_index;
                    o0 = ((api.android.view.View) arg1).getTag(i0);
                    o0 = bridge.Runtime.cast(o0, api.java.lang.Integer.class);
                    i3 = ((api.java.lang.Integer) o0).intValue();
                    if (i3 <= 0) { block = 2; continue; }
                case 1:
                    o0 = ((api.com.google.android.material.timepicker.ClockFaceView$2) self).this$0;
                    o0 = api.com.google.android.material.timepicker.ClockFaceView.access$200(o0);
                    i1 = i3 + -1;
                    o0 = ((api.android.util.SparseArray) o0).get(i1);
                    o0 = bridge.Runtime.cast(o0, api.android.view.View.class);
                    ((api.androidx.core.view.accessibility.AccessibilityNodeInfoCompat) arg2).setTraversalAfter(o0);
                case 2:
                    i5 = 0;
                    o5 = null;
                    i6 = ((api.android.view.View) arg1).isSelected();
                    i1 = 0;
                    o1 = null;
                    i2 = 1;
                    i4 = 1;
                    arg1 = api.androidx.core.view.accessibility.AccessibilityNodeInfoCompat$CollectionItemInfoCompat.obtain(i1, i2, i3, i4, i5, i6);
                    ((api.androidx.core.view.accessibility.AccessibilityNodeInfoCompat) arg2).setCollectionItemInfo(arg1);
                    iA1 = 1;
                    ((api.androidx.core.view.accessibility.AccessibilityNodeInfoCompat) arg2).setClickable(iA1);
                    arg1 = api.androidx.core.view.accessibility.AccessibilityNodeInfoCompat$AccessibilityActionCompat.ACTION_CLICK;
                    ((api.androidx.core.view.accessibility.AccessibilityNodeInfoCompat) arg2).addAction(arg1);
                    return;
            }
        }
    }

    /** performAccessibilityAction(Landroid/view/View;ILandroid/os/Bundle;)Z */
    public static int performAccessibilityAction(Object self, Object arg1, int arg2, Object arg3) throws Throwable {
        Object o0 = null, o1 = null, o5 = null, o8 = null, o9 = null;
        int i0 = 0, i5 = 0, i6 = 0, i7 = 0, i8 = 0, iA1 = 0;
        long l1 = 0L, l3 = 0L, lA2 = 0L;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = 16;
                    if (arg2 != i0) { block = 2; continue; }
                case 1:
                    lA2 = api.android.os.SystemClock.uptimeMillis();
                    o0 = ((api.com.google.android.material.timepicker.ClockFaceView$2) self).this$0;
                    o0 = api.com.google.android.material.timepicker.ClockFaceView.access$300(o0);
                    ((api.android.view.View) arg1).getHitRect(o0);
                    arg1 = ((api.com.google.android.material.timepicker.ClockFaceView$2) self).this$0;
                    arg1 = api.com.google.android.material.timepicker.ClockFaceView.access$300(arg1);
                    iA1 = ((api.android.graphics.Rect) arg1).centerX();
                    iA1 = Float.floatToRawIntBits((float) iA1);
                    o0 = ((api.com.google.android.material.timepicker.ClockFaceView$2) self).this$0;
                    o0 = api.com.google.android.material.timepicker.ClockFaceView.access$300(o0);
                    i0 = ((api.android.graphics.Rect) o0).centerY();
                    i0 = Float.floatToRawIntBits((float) i0);
                    o1 = ((api.com.google.android.material.timepicker.ClockFaceView$2) self).this$0;
                    o9 = api.com.google.android.material.timepicker.ClockFaceView.access$000(o1);
                    i5 = 0;
                    o5 = null;
                    i8 = 0;
                    o8 = null;
                    l1 = lA2;
                    l3 = lA2;
                    i6 = iA1;
                    i7 = i0;
                    o1 = api.android.view.MotionEvent.obtain(l1, l3, i5, Float.intBitsToFloat(i6), Float.intBitsToFloat(i7), i8);
                    ((api.com.google.android.material.timepicker.ClockHandView) o9).onTouchEvent(o1);
                    o1 = ((api.com.google.android.material.timepicker.ClockFaceView$2) self).this$0;
                    o9 = api.com.google.android.material.timepicker.ClockFaceView.access$000(o1);
                    i5 = 1;
                    l1 = lA2;
                    arg1 = api.android.view.MotionEvent.obtain(l1, l3, i5, Float.intBitsToFloat(i6), Float.intBitsToFloat(i7), i8);
                    ((api.com.google.android.material.timepicker.ClockHandView) o9).onTouchEvent(arg1);
                    iA1 = 1;
                    return iA1;
                case 2:
                    iA1 = ((api.androidx.core.view.AccessibilityDelegateCompat) self).$parent$performAccessibilityAction(arg1, arg2, arg3);
                    return iA1;
            }
        }
    }
}
