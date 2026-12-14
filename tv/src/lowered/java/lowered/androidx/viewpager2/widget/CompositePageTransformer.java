package lowered.androidx.viewpager2.widget;

/** androidx.viewpager2.widget.CompositePageTransformer */
public final class CompositePageTransformer {
    /** Ljava/util/List; */
    public Object mTransformers;

    /** <init>()V */
    public static void initialize(Object self) throws Throwable {
        Object o0 = null;
        ((api.java.lang.Object) self).$init();
        o0 = api.java.util.ArrayList.$allocate();
        ((api.java.util.ArrayList) o0).$init();
        ((api.androidx.viewpager2.widget.CompositePageTransformer) self).mTransformers = o0;
        return;
    }

    /** addTransformer(Landroidx/viewpager2/widget/ViewPager2$PageTransformer;)V */
    public static void addTransformer(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        o0 = ((api.androidx.viewpager2.widget.CompositePageTransformer) self).mTransformers;
        ((api.java.util.List) o0).add(arg1);
        return;
    }

    /** removeTransformer(Landroidx/viewpager2/widget/ViewPager2$PageTransformer;)V */
    public static void removeTransformer(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        o0 = ((api.androidx.viewpager2.widget.CompositePageTransformer) self).mTransformers;
        ((api.java.util.List) o0).remove(arg1);
        return;
    }

    /** transformPage(Landroid/view/View;F)V */
    public static void transformPage(Object self, Object arg1, float arg2) throws Throwable {
        int bits2 = Float.floatToRawIntBits(arg2);
        Object o0 = null, o1 = null;
        int i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.viewpager2.widget.CompositePageTransformer) self).mTransformers;
                    o0 = ((api.java.util.List) o0).iterator();
                case 1:
                    i1 = ((api.java.util.Iterator) o0).hasNext();
                    if (i1 == 0) { block = 3; continue; }
                case 2:
                    o1 = ((api.java.util.Iterator) o0).next();
                    o1 = bridge.Runtime.cast(o1, api.androidx.viewpager2.widget.ViewPager2$PageTransformer.class);
                    ((api.androidx.viewpager2.widget.ViewPager2$PageTransformer) o1).transformPage(arg1, Float.intBitsToFloat(bits2));
                    block = 1; continue;
                case 3:
                    return;
            }
        }
    }
}
