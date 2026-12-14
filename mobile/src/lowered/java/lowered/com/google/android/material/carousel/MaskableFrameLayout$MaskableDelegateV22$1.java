package lowered.com.google.android.material.carousel;

/** com.google.android.material.carousel.MaskableFrameLayout$MaskableDelegateV22$1 */
public final class MaskableFrameLayout$MaskableDelegateV22$1 {
    /** Lcom/google/android/material/carousel/MaskableFrameLayout$MaskableDelegateV22; */
    public Object this$0;

    /** <init>(Lcom/google/android/material/carousel/MaskableFrameLayout$MaskableDelegateV22;)V */
    public static void initialize(Object self, Object arg1) throws Throwable {
        ((api.com.google.android.material.carousel.MaskableFrameLayout$MaskableDelegateV22$1) self).this$0 = arg1;
        ((api.android.view.ViewOutlineProvider) self).$init();
        return;
    }

    /** getOutline(Landroid/view/View;Landroid/graphics/Outline;)V */
    public static void getOutline(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i1 = 0, i3 = 0, i4 = 0, i5 = 0, i6 = 0, i7 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    arg1 = ((api.com.google.android.material.carousel.MaskableFrameLayout$MaskableDelegateV22$1) self).this$0;
                    o0 = ((api.com.google.android.material.carousel.MaskableFrameLayout$MaskableDelegate) arg1).shapeAppearanceModel;
                    if (o0 == null) { block = 3; continue; }
                case 1:
                    arg1 = ((api.com.google.android.material.carousel.MaskableFrameLayout$MaskableDelegate) arg1).maskBounds;
                    iA1 = ((api.android.graphics.RectF) arg1).isEmpty();
                    if (iA1 != 0) { block = 3; continue; }
                case 2:
                    arg1 = ((api.com.google.android.material.carousel.MaskableFrameLayout$MaskableDelegateV22$1) self).this$0;
                    o0 = ((api.com.google.android.material.carousel.MaskableFrameLayout$MaskableDelegate) arg1).maskBounds;
                    i1 = Float.floatToRawIntBits(((api.android.graphics.RectF) o0).left);
                    i3 = (int) Float.intBitsToFloat(i1);
                    i1 = Float.floatToRawIntBits(((api.android.graphics.RectF) o0).top);
                    i4 = (int) Float.intBitsToFloat(i1);
                    i1 = Float.floatToRawIntBits(((api.android.graphics.RectF) o0).right);
                    i5 = (int) Float.intBitsToFloat(i1);
                    i1 = Float.floatToRawIntBits(((api.android.graphics.RectF) o0).bottom);
                    i6 = (int) Float.intBitsToFloat(i1);
                    o1 = ((api.com.google.android.material.carousel.MaskableFrameLayout$MaskableDelegate) arg1).shapeAppearanceModel;
                    i7 = Float.floatToRawIntBits(api.com.google.android.material.carousel.MaskableFrameLayout$MaskableDelegateV22.access$200(arg1, o1, o0));
                    o2 = arg2;
                    ((api.android.graphics.Outline) o2).setRoundRect(i3, i4, i5, i6, Float.intBitsToFloat(i7));
                case 3:
                    return;
            }
        }
    }
}
