package lowered.com.google.android.material.carousel;

/** com.google.android.material.carousel.CarouselLayoutManager$1 */
public final class CarouselLayoutManager$1 {
    /** Lcom/google/android/material/carousel/CarouselLayoutManager; */
    public Object this$0;

    /** <init>(Lcom/google/android/material/carousel/CarouselLayoutManager;Landroid/content/Context;)V */
    public static void initialize(Object self, Object arg1, Object arg2) throws Throwable {
        ((api.com.google.android.material.carousel.CarouselLayoutManager$1) self).this$0 = arg1;
        ((api.androidx.recyclerview.widget.LinearSmoothScroller) self).$init(arg2);
        return;
    }

    /** calculateDxToMakeVisible(Landroid/view/View;I)I */
    public static int calculateDxToMakeVisible(Object self, Object arg1, int arg2) throws Throwable {
        Object o0 = null, o1 = null, oA2 = null;
        int iA1 = 0;
        oA2 = ((api.com.google.android.material.carousel.CarouselLayoutManager$1) self).this$0;
        o0 = api.com.google.android.material.carousel.CarouselLayoutManager.access$000(oA2);
        o0 = ((api.com.google.android.material.carousel.KeylineStateList) o0).getDefaultState();
        o1 = ((api.com.google.android.material.carousel.CarouselLayoutManager$1) self).this$0;
        iA1 = ((api.androidx.recyclerview.widget.RecyclerView$LayoutManager) o1).getPosition(arg1);
        iA1 = api.com.google.android.material.carousel.CarouselLayoutManager.access$100(oA2, o0, iA1);
        iA1 = Float.floatToRawIntBits((float) iA1);
        oA2 = ((api.com.google.android.material.carousel.CarouselLayoutManager$1) self).this$0;
        arg2 = api.com.google.android.material.carousel.CarouselLayoutManager.access$200(oA2);
        arg2 = Float.floatToRawIntBits((float) arg2);
        arg2 = Float.floatToRawIntBits(Float.intBitsToFloat(arg2) - Float.intBitsToFloat(iA1));
        iA1 = (int) Float.intBitsToFloat(arg2);
        return iA1;
    }

    /** computeScrollVectorForPosition(I)Landroid/graphics/PointF; */
    public static Object computeScrollVectorForPosition(Object self, int arg1) throws Throwable {
        Object o0 = null, o1 = null, oA1 = null;
        int i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.google.android.material.carousel.CarouselLayoutManager$1) self).this$0;
                    o0 = api.com.google.android.material.carousel.CarouselLayoutManager.access$000(o0);
                    if (o0 != null) { block = 2; continue; }
                case 1:
                    arg1 = 0;
                    oA1 = null;
                    return oA1;
                case 2:
                    o0 = ((api.com.google.android.material.carousel.CarouselLayoutManager$1) self).this$0;
                    o1 = api.com.google.android.material.carousel.CarouselLayoutManager.access$000(o0);
                    o1 = ((api.com.google.android.material.carousel.KeylineStateList) o1).getDefaultState();
                    arg1 = api.com.google.android.material.carousel.CarouselLayoutManager.access$100(o0, o1, arg1);
                    arg1 = Float.floatToRawIntBits((float) arg1);
                    o0 = api.android.graphics.PointF.$allocate();
                    o1 = ((api.com.google.android.material.carousel.CarouselLayoutManager$1) self).this$0;
                    i1 = api.com.google.android.material.carousel.CarouselLayoutManager.access$200(o1);
                    i1 = Float.floatToRawIntBits((float) i1);
                    arg1 = Float.floatToRawIntBits(Float.intBitsToFloat(arg1) - Float.intBitsToFloat(i1));
                    i1 = 0;
                    o1 = null;
                    ((api.android.graphics.PointF) o0).$init(Float.intBitsToFloat(arg1), Float.intBitsToFloat(i1));
                    return o0;
            }
        }
    }
}
