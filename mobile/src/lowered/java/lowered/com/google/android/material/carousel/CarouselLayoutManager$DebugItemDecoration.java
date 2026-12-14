package lowered.com.google.android.material.carousel;

/** com.google.android.material.carousel.CarouselLayoutManager$DebugItemDecoration */
public final class CarouselLayoutManager$DebugItemDecoration {
    /** Ljava/util/List; */
    public Object keylines;
    /** Landroid/graphics/Paint; */
    public Object linePaint;

    /** <init>()V */
    public static void initialize(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        int i1 = 0;
        ((api.androidx.recyclerview.widget.RecyclerView$ItemDecoration) self).$init();
        o0 = api.android.graphics.Paint.$allocate();
        ((api.android.graphics.Paint) o0).$init();
        ((api.com.google.android.material.carousel.CarouselLayoutManager$DebugItemDecoration) self).linePaint = o0;
        o1 = api.java.util.ArrayList.$allocate();
        ((api.java.util.ArrayList) o1).$init();
        o1 = api.java.util.Collections.unmodifiableList(o1);
        ((api.com.google.android.material.carousel.CarouselLayoutManager$DebugItemDecoration) self).keylines = o1;
        i1 = 0x40a00000;
        ((api.android.graphics.Paint) o0).setStrokeWidth(Float.intBitsToFloat(i1));
        i1 = -65281;
        ((api.android.graphics.Paint) o0).setColor(i1);
        return;
    }

    /** onDrawOver(Landroid/graphics/Canvas;Landroidx/recyclerview/widget/RecyclerView;Landroidx/recyclerview/widget/RecyclerView$State;)V */
    public static void onDrawOver(Object self, Object arg1, Object arg2, Object arg3) throws Throwable {
        Object o0 = null, o1 = null, o3 = null, o8 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, i4 = 0, i5 = 0, i6 = 0, i7 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    ((api.androidx.recyclerview.widget.RecyclerView$ItemDecoration) self).$parent$onDrawOver(arg1, arg2, arg3);
                    arg3 = ((api.com.google.android.material.carousel.CarouselLayoutManager$DebugItemDecoration) self).linePaint;
                    o0 = ((api.android.view.View) arg2).getResources();
                    i1 = api.com.google.android.material.R$dimen.m3_carousel_debug_keyline_width;
                    i0 = Float.floatToRawIntBits(((api.android.content.res.Resources) o0).getDimension(i1));
                    ((api.android.graphics.Paint) arg3).setStrokeWidth(Float.intBitsToFloat(i0));
                    arg3 = ((api.com.google.android.material.carousel.CarouselLayoutManager$DebugItemDecoration) self).keylines;
                    arg3 = ((api.java.util.List) arg3).iterator();
                case 1:
                    i0 = ((api.java.util.Iterator) arg3).hasNext();
                    if (i0 == 0) { block = 3; continue; }
                case 2:
                    o0 = ((api.java.util.Iterator) arg3).next();
                    o0 = bridge.Runtime.cast(o0, api.com.google.android.material.carousel.KeylineState$Keyline.class);
                    o1 = ((api.com.google.android.material.carousel.CarouselLayoutManager$DebugItemDecoration) self).linePaint;
                    i2 = Float.floatToRawIntBits(((api.com.google.android.material.carousel.KeylineState$Keyline) o0).mask);
                    i3 = -65281;
                    i4 = -16776961;
                    i2 = api.androidx.core.graphics.ColorUtils.blendARGB(i3, i4, Float.intBitsToFloat(i2));
                    ((api.android.graphics.Paint) o1).setColor(i2);
                    i4 = Float.floatToRawIntBits(((api.com.google.android.material.carousel.KeylineState$Keyline) o0).locOffset);
                    o1 = ((api.androidx.recyclerview.widget.RecyclerView) arg2).getLayoutManager();
                    o1 = bridge.Runtime.cast(o1, api.com.google.android.material.carousel.CarouselLayoutManager.class);
                    i1 = api.com.google.android.material.carousel.CarouselLayoutManager.access$300(o1);
                    i5 = Float.floatToRawIntBits((float) i1);
                    i6 = Float.floatToRawIntBits(((api.com.google.android.material.carousel.KeylineState$Keyline) o0).locOffset);
                    o0 = ((api.androidx.recyclerview.widget.RecyclerView) arg2).getLayoutManager();
                    o0 = bridge.Runtime.cast(o0, api.com.google.android.material.carousel.CarouselLayoutManager.class);
                    i0 = api.com.google.android.material.carousel.CarouselLayoutManager.access$400(o0);
                    i7 = Float.floatToRawIntBits((float) i0);
                    o8 = ((api.com.google.android.material.carousel.CarouselLayoutManager$DebugItemDecoration) self).linePaint;
                    o3 = arg1;
                    ((api.android.graphics.Canvas) o3).drawLine(Float.intBitsToFloat(i4), Float.intBitsToFloat(i5), Float.intBitsToFloat(i6), Float.intBitsToFloat(i7), o8);
                    block = 1; continue;
                case 3:
                    return;
            }
        }
    }

    /** setKeylines(Ljava/util/List;)V */
    public static void setKeylines(Object self, Object arg1) throws Throwable {
        arg1 = api.java.util.Collections.unmodifiableList(arg1);
        ((api.com.google.android.material.carousel.CarouselLayoutManager$DebugItemDecoration) self).keylines = arg1;
        return;
    }
}
