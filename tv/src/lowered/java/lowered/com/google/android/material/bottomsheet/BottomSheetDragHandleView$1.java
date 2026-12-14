package lowered.com.google.android.material.bottomsheet;

/** com.google.android.material.bottomsheet.BottomSheetDragHandleView$1 */
public final class BottomSheetDragHandleView$1 {
    /** Lcom/google/android/material/bottomsheet/BottomSheetDragHandleView; */
    public Object this$0;

    /** <init>(Lcom/google/android/material/bottomsheet/BottomSheetDragHandleView;)V */
    public static void initialize(Object self, Object arg1) throws Throwable {
        ((api.com.google.android.material.bottomsheet.BottomSheetDragHandleView$1) self).this$0 = arg1;
        ((api.com.google.android.material.bottomsheet.BottomSheetBehavior$BottomSheetCallback) self).$init();
        return;
    }

    /** onSlide(Landroid/view/View;F)V */
    public static void onSlide(Object self, Object arg1, float arg2) throws Throwable {
        int bits2 = Float.floatToRawIntBits(arg2);
        return;
    }

    /** onStateChanged(Landroid/view/View;I)V */
    public static void onStateChanged(Object self, Object arg1, int arg2) throws Throwable {
        arg1 = ((api.com.google.android.material.bottomsheet.BottomSheetDragHandleView$1) self).this$0;
        api.com.google.android.material.bottomsheet.BottomSheetDragHandleView.access$000(arg1, arg2);
        return;
    }
}
