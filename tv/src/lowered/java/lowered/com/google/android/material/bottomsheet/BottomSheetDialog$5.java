package lowered.com.google.android.material.bottomsheet;

/** com.google.android.material.bottomsheet.BottomSheetDialog$5 */
public final class BottomSheetDialog$5 {
    /** Lcom/google/android/material/bottomsheet/BottomSheetDialog; */
    public Object this$0;

    /** <init>(Lcom/google/android/material/bottomsheet/BottomSheetDialog;)V */
    public static void initialize(Object self, Object arg1) throws Throwable {
        ((api.com.google.android.material.bottomsheet.BottomSheetDialog$5) self).this$0 = arg1;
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
        int iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    iA1 = 5;
                    if (arg2 != iA1) { block = 2; continue; }
                case 1:
                    arg1 = ((api.com.google.android.material.bottomsheet.BottomSheetDialog$5) self).this$0;
                    ((api.com.google.android.material.bottomsheet.BottomSheetDialog) arg1).cancel();
                case 2:
                    return;
            }
        }
    }
}
