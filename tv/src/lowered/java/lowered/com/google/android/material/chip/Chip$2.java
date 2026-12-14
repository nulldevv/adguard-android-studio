package lowered.com.google.android.material.chip;

/** com.google.android.material.chip.Chip$2 */
public final class Chip$2 {
    /** Lcom/google/android/material/chip/Chip; */
    public Object this$0;

    /** <init>(Lcom/google/android/material/chip/Chip;)V */
    public static void initialize(Object self, Object arg1) throws Throwable {
        ((api.com.google.android.material.chip.Chip$2) self).this$0 = arg1;
        ((api.android.view.ViewOutlineProvider) self).$init();
        return;
    }

    /** getOutline(Landroid/view/View;Landroid/graphics/Outline;)V */
    public static void getOutline(Object self, Object arg1, Object arg2) throws Throwable {
        int iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    arg1 = ((api.com.google.android.material.chip.Chip$2) self).this$0;
                    arg1 = api.com.google.android.material.chip.Chip.access$000(arg1);
                    if (arg1 == null) { block = 2; continue; }
                case 1:
                    arg1 = ((api.com.google.android.material.chip.Chip$2) self).this$0;
                    arg1 = api.com.google.android.material.chip.Chip.access$000(arg1);
                    ((api.com.google.android.material.chip.ChipDrawable) arg1).getOutline(arg2);
                    block = 3; continue;
                case 2:
                    iA1 = 0;
                    arg1 = null;
                    ((api.android.graphics.Outline) arg2).setAlpha(Float.intBitsToFloat(iA1));
                case 3:
                    return;
            }
        }
    }
}
