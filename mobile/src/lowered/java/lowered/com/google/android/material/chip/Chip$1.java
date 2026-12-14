package lowered.com.google.android.material.chip;

/** com.google.android.material.chip.Chip$1 */
public final class Chip$1 {
    /** Lcom/google/android/material/chip/Chip; */
    public Object this$0;

    /** <init>(Lcom/google/android/material/chip/Chip;)V */
    public static void initialize(Object self, Object arg1) throws Throwable {
        ((api.com.google.android.material.chip.Chip$1) self).this$0 = arg1;
        ((api.com.google.android.material.resources.TextAppearanceFontCallback) self).$init();
        return;
    }

    /** onFontRetrievalFailed(I)V */
    public static void onFontRetrievalFailed(Object self, int arg1) throws Throwable {
        return;
    }

    /** onFontRetrieved(Landroid/graphics/Typeface;Z)V */
    public static void onFontRetrieved(Object self, Object arg1, int arg2) throws Throwable {
        Object oA2 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    arg1 = ((api.com.google.android.material.chip.Chip$1) self).this$0;
                    oA2 = api.com.google.android.material.chip.Chip.access$000(arg1);
                    arg2 = ((api.com.google.android.material.chip.ChipDrawable) oA2).shouldDrawText();
                    if (arg2 == 0) { block = 2; continue; }
                case 1:
                    oA2 = ((api.com.google.android.material.chip.Chip$1) self).this$0;
                    oA2 = api.com.google.android.material.chip.Chip.access$000(oA2);
                    oA2 = ((api.com.google.android.material.chip.ChipDrawable) oA2).getText();
                    block = 3; continue;
                case 2:
                    oA2 = ((api.com.google.android.material.chip.Chip$1) self).this$0;
                    oA2 = ((api.android.widget.TextView) oA2).getText();
                case 3:
                    ((api.android.widget.TextView) arg1).setText(oA2);
                    arg1 = ((api.com.google.android.material.chip.Chip$1) self).this$0;
                    ((api.android.view.View) arg1).requestLayout();
                    arg1 = ((api.com.google.android.material.chip.Chip$1) self).this$0;
                    ((api.android.view.View) arg1).invalidate();
                    return;
            }
        }
    }
}
