package lowered.com.google.android.material.sidesheet;

/** com.google.android.material.sidesheet.SideSheetDialog$1 */
public final class SideSheetDialog$1 {
    /** Lcom/google/android/material/sidesheet/SideSheetDialog; */
    public Object this$0;

    /** <init>(Lcom/google/android/material/sidesheet/SideSheetDialog;)V */
    public static void initialize(Object self, Object arg1) throws Throwable {
        ((api.com.google.android.material.sidesheet.SideSheetDialog$1) self).this$0 = arg1;
        ((api.com.google.android.material.sidesheet.SideSheetCallback) self).$init();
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
                    arg1 = ((api.com.google.android.material.sidesheet.SideSheetDialog$1) self).this$0;
                    ((api.com.google.android.material.sidesheet.SideSheetDialog) arg1).cancel();
                case 2:
                    return;
            }
        }
    }
}
