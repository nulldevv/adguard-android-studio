package lowered.com.google.android.material.carousel;

/** com.google.android.material.carousel.MaskableFrameLayout$MaskableDelegateV33$1 */
public final class MaskableFrameLayout$MaskableDelegateV33$1 {
    /** Lcom/google/android/material/carousel/MaskableFrameLayout$MaskableDelegateV33; */
    public Object this$0;

    /** <init>(Lcom/google/android/material/carousel/MaskableFrameLayout$MaskableDelegateV33;)V */
    public static void initialize(Object self, Object arg1) throws Throwable {
        ((api.com.google.android.material.carousel.MaskableFrameLayout$MaskableDelegateV33$1) self).this$0 = arg1;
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
                    arg1 = ((api.com.google.android.material.carousel.MaskableFrameLayout$MaskableDelegateV33$1) self).this$0;
                    arg1 = ((api.com.google.android.material.carousel.MaskableFrameLayout$MaskableDelegate) arg1).shapePath;
                    iA1 = ((api.android.graphics.Path) arg1).isEmpty();
                    if (iA1 != 0) { block = 2; continue; }
                case 1:
                    arg1 = ((api.com.google.android.material.carousel.MaskableFrameLayout$MaskableDelegateV33$1) self).this$0;
                    arg1 = ((api.com.google.android.material.carousel.MaskableFrameLayout$MaskableDelegate) arg1).shapePath;
                    api.com.google.android.material.carousel.c.a(arg2, arg1);
                case 2:
                    return;
            }
        }
    }
}
