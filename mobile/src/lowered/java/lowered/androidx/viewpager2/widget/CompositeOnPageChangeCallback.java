package lowered.androidx.viewpager2.widget;

/** CompositeOnPageChangeCallback.java (androidx.viewpager2.widget.CompositeOnPageChangeCallback) */
public final class CompositeOnPageChangeCallback {
    /** Ljava/util/List; */
    public Object mCallbacks;

    /** <init>(I)V */
    public static void initialize(Object self, int arg1) throws Throwable {
        Object o0 = null;
        ((api.androidx.viewpager2.widget.ViewPager2$OnPageChangeCallback) self).$init();
        o0 = api.java.util.ArrayList.$allocate();
        ((api.java.util.ArrayList) o0).$init(arg1);
        ((api.androidx.viewpager2.widget.CompositeOnPageChangeCallback) self).mCallbacks = o0;
        return;
    }

    /** throwCallbackListModifiedWhileInUse(Ljava/util/ConcurrentModificationException;)V */
    public static void throwCallbackListModifiedWhileInUse(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = api.java.lang.IllegalStateException.$allocate();
        o1 = "Adding and removing callbacks during dispatch to callbacks is not supported";
        ((api.java.lang.IllegalStateException) o0).$init(o1, arg1);
        throw (Throwable) o0;
    }

    /** addOnPageChangeCallback(Landroidx/viewpager2/widget/ViewPager2$OnPageChangeCallback;)V */
    public static void addOnPageChangeCallback(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        o0 = ((api.androidx.viewpager2.widget.CompositeOnPageChangeCallback) self).mCallbacks;
        ((api.java.util.List) o0).add(arg1);
        return;
    }

    /** onPageScrollStateChanged(I)V */
    public static void onPageScrollStateChanged(Object self, int arg1) throws Throwable {
        Object o0 = null, o1 = null, oA1 = null;
        int i1 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    try {
                        o0 = ((api.androidx.viewpager2.widget.CompositeOnPageChangeCallback) self).mCallbacks;
                        o0 = ((api.java.util.List) o0).iterator();
                    } catch (caught.api.java.util.ConcurrentModificationException error) {
                        caughtError = error;
                        block = 4; continue;
                    }
                case 1:
                    try {
                        i1 = ((api.java.util.Iterator) o0).hasNext();
                        if (i1 == 0) { block = 5; continue; }
                    } catch (caught.api.java.util.ConcurrentModificationException error) {
                        caughtError = error;
                        block = 4; continue;
                    }
                case 2:
                    try {
                        o1 = ((api.java.util.Iterator) o0).next();
                        o1 = bridge.Runtime.cast(o1, api.androidx.viewpager2.widget.ViewPager2$OnPageChangeCallback.class);
                        ((api.androidx.viewpager2.widget.ViewPager2$OnPageChangeCallback) o1).onPageScrollStateChanged(arg1);
                    } catch (caught.api.java.util.ConcurrentModificationException error) {
                        caughtError = error;
                        block = 4; continue;
                    }
                case 3:
                    block = 1; continue;
                case 4:
                    oA1 = caughtError;
                    ((api.androidx.viewpager2.widget.CompositeOnPageChangeCallback) self).throwCallbackListModifiedWhileInUse(oA1);
                case 5:
                    return;
            }
        }
    }

    /** onPageScrolled(IFI)V */
    public static void onPageScrolled(Object self, int arg1, float arg2, int arg3) throws Throwable {
        int bits2 = Float.floatToRawIntBits(arg2);
        Object o0 = null, o1 = null, oA1 = null;
        int i1 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    try {
                        o0 = ((api.androidx.viewpager2.widget.CompositeOnPageChangeCallback) self).mCallbacks;
                        o0 = ((api.java.util.List) o0).iterator();
                    } catch (caught.api.java.util.ConcurrentModificationException error) {
                        caughtError = error;
                        block = 4; continue;
                    }
                case 1:
                    try {
                        i1 = ((api.java.util.Iterator) o0).hasNext();
                        if (i1 == 0) { block = 5; continue; }
                    } catch (caught.api.java.util.ConcurrentModificationException error) {
                        caughtError = error;
                        block = 4; continue;
                    }
                case 2:
                    try {
                        o1 = ((api.java.util.Iterator) o0).next();
                        o1 = bridge.Runtime.cast(o1, api.androidx.viewpager2.widget.ViewPager2$OnPageChangeCallback.class);
                        ((api.androidx.viewpager2.widget.ViewPager2$OnPageChangeCallback) o1).onPageScrolled(arg1, Float.intBitsToFloat(bits2), arg3);
                    } catch (caught.api.java.util.ConcurrentModificationException error) {
                        caughtError = error;
                        block = 4; continue;
                    }
                case 3:
                    block = 1; continue;
                case 4:
                    oA1 = caughtError;
                    ((api.androidx.viewpager2.widget.CompositeOnPageChangeCallback) self).throwCallbackListModifiedWhileInUse(oA1);
                case 5:
                    return;
            }
        }
    }

    /** onPageSelected(I)V */
    public static void onPageSelected(Object self, int arg1) throws Throwable {
        Object o0 = null, o1 = null, oA1 = null;
        int i1 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    try {
                        o0 = ((api.androidx.viewpager2.widget.CompositeOnPageChangeCallback) self).mCallbacks;
                        o0 = ((api.java.util.List) o0).iterator();
                    } catch (caught.api.java.util.ConcurrentModificationException error) {
                        caughtError = error;
                        block = 4; continue;
                    }
                case 1:
                    try {
                        i1 = ((api.java.util.Iterator) o0).hasNext();
                        if (i1 == 0) { block = 5; continue; }
                    } catch (caught.api.java.util.ConcurrentModificationException error) {
                        caughtError = error;
                        block = 4; continue;
                    }
                case 2:
                    try {
                        o1 = ((api.java.util.Iterator) o0).next();
                        o1 = bridge.Runtime.cast(o1, api.androidx.viewpager2.widget.ViewPager2$OnPageChangeCallback.class);
                        ((api.androidx.viewpager2.widget.ViewPager2$OnPageChangeCallback) o1).onPageSelected(arg1);
                    } catch (caught.api.java.util.ConcurrentModificationException error) {
                        caughtError = error;
                        block = 4; continue;
                    }
                case 3:
                    block = 1; continue;
                case 4:
                    oA1 = caughtError;
                    ((api.androidx.viewpager2.widget.CompositeOnPageChangeCallback) self).throwCallbackListModifiedWhileInUse(oA1);
                case 5:
                    return;
            }
        }
    }

    /** removeOnPageChangeCallback(Landroidx/viewpager2/widget/ViewPager2$OnPageChangeCallback;)V */
    public static void removeOnPageChangeCallback(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        o0 = ((api.androidx.viewpager2.widget.CompositeOnPageChangeCallback) self).mCallbacks;
        ((api.java.util.List) o0).remove(arg1);
        return;
    }
}
