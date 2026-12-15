package lowered.com.adguard.mobile.multikit.common.ui.view.collapsing;

/** CollapsingView.kt (com.adguard.mobile.multikit.common.ui.view.collapsing.CollapsingView$a) */
public final class CollapsingView$a {
    /** Ljava/util/List; */
    public Object expandedViews;
    /** Ljava/util/List; */
    public Object collapsedViews;
    public boolean touchable;

    /** <init>(Ljava/util/List;Ljava/util/List;Z)V */
    public static void initialize(Object self, Object expandedViews, Object collapsedViews, int touchable) throws Throwable {
        Object o0 = null;
        int iA2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "expandedViews";
                    api.kotlin.jvm.internal.Intrinsics.g(expandedViews, o0);
                    o0 = "collapsedViews";
                    api.kotlin.jvm.internal.Intrinsics.g(collapsedViews, o0);
                    ((api.java.lang.Object) self).$init();
                    ((api.com.adguard.mobile.multikit.common.ui.view.collapsing.CollapsingView$a) self).expandedViews = expandedViews;
                    ((api.com.adguard.mobile.multikit.common.ui.view.collapsing.CollapsingView$a) self).collapsedViews = collapsedViews;
                    ((api.com.adguard.mobile.multikit.common.ui.view.collapsing.CollapsingView$a) self).touchable = touchable;
                    expandedViews = ((api.java.lang.Iterable) collapsedViews).iterator();
                case 1:
                    iA2 = ((api.java.util.Iterator) expandedViews).hasNext();
                    if (iA2 == 0) { block = 3; continue; }
                case 2:
                    collapsedViews = ((api.java.util.Iterator) expandedViews).next();
                    collapsedViews = bridge.Runtime.cast(collapsedViews, api.android.view.View.class);
                    ((api.com.adguard.mobile.multikit.common.ui.view.collapsing.CollapsingView$a) self).a(collapsedViews);
                    block = 1; continue;
                case 3:
                    return;
            }
        }
    }

    /** a(Landroid/view/View;)V */
    public static void a(Object self, Object arg1) throws Throwable {
        Object o1 = null, o2 = null;
        int i0 = 0, i1 = 0, i2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.com.adguard.mobile.multikit.common.ui.view.collapsing.CollapsingView$a) self).touchable;
                    if (i0 != 0) { block = 6; continue; }
                case 1:
                    if (arg1 == null) { block = 4; continue; }
                case 2:
                    i0 = ((api.android.view.View) arg1).getVisibility();
                    i1 = 8;
                    if (i0 != i1) { block = 4; continue; }
                case 3:
                    block = 6; continue;
                case 4:
                    if (arg1 == null) { block = 6; continue; }
                case 5:
                    i0 = 1;
                    i1 = 0;
                    o1 = null;
                    i2 = 0;
                    o2 = null;
                    api.W4.VisibilityExtensions.b(arg1, i2, i0, o1);
                case 6:
                    return;
            }
        }
    }

    /** b(DI)V */
    public static void b(Object self, double percentage, int absoluteOffset) throws Throwable {
        long bits1 = Double.doubleToRawLongBits(percentage);
        ((api.com.adguard.mobile.multikit.common.ui.view.collapsing.CollapsingView$a) self).d(Double.longBitsToDouble(bits1));
        return;
    }

    /** c(Landroid/view/View;)V */
    public static void c(Object self, Object arg1) throws Throwable {
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.com.adguard.mobile.multikit.common.ui.view.collapsing.CollapsingView$a) self).touchable;
                    if (i0 != 0) { block = 6; continue; }
                case 1:
                    if (arg1 == null) { block = 4; continue; }
                case 2:
                    i0 = ((api.android.view.View) arg1).getVisibility();
                    if (i0 != 0) { block = 4; continue; }
                case 3:
                    block = 6; continue;
                case 4:
                    if (arg1 == null) { block = 6; continue; }
                case 5:
                    api.W4.VisibilityExtensions.c(arg1);
                case 6:
                    return;
            }
        }
    }

    /** d(D)V */
    public static void d(Object self, double offsetPercentage) throws Throwable {
        long bits1 = Double.doubleToRawLongBits(offsetPercentage);
        Object o0 = null, o1 = null, o2 = null, oA1 = null, oA2 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, iA1 = 0, iA2 = 0;
        long l0 = 0L, l4 = 0L;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    l0 = 0L;
                    i0 = bridge.Runtime.cmpg(Double.longBitsToDouble(l0), Double.longBitsToDouble(bits1));
                    i1 = 0;
                    o1 = null;
                    i2 = 0;
                    o2 = null;
                    i3 = 0x3f000000;
                    if (i0 > 0) { block = 18; continue; }
                case 1:
                    l4 = 4602678819172646912L;
                    i0 = bridge.Runtime.cmpg(Double.longBitsToDouble(bits1), Double.longBitsToDouble(l4));
                    if (i0 > 0) { block = 18; continue; }
                case 2:
                    iA1 = Float.floatToRawIntBits((float) Double.longBitsToDouble(bits1));
                    iA1 = Float.floatToRawIntBits(-Float.intBitsToFloat(iA1));
                    iA1 = Float.floatToRawIntBits(Float.intBitsToFloat(iA1) + Float.intBitsToFloat(i3));
                    iA1 = Float.floatToRawIntBits(Float.intBitsToFloat(iA1) / Float.intBitsToFloat(i3));
                    oA2 = ((api.com.adguard.mobile.multikit.common.ui.view.collapsing.CollapsingView$a) self).expandedViews;
                    oA2 = ((api.java.lang.Iterable) oA2).iterator();
                case 3:
                    i0 = ((api.java.util.Iterator) oA2).hasNext();
                    if (i0 == 0) { block = 8; continue; }
                case 4:
                    o0 = ((api.java.util.Iterator) oA2).next();
                    o0 = bridge.Runtime.cast(o0, api.android.view.View.class);
                    if (o0 != null) { block = 6; continue; }
                case 5:
                    block = 7; continue;
                case 6:
                    ((api.android.view.View) o0).setAlpha(Float.intBitsToFloat(iA1));
                case 7:
                    ((api.com.adguard.mobile.multikit.common.ui.view.collapsing.CollapsingView$a) self).c(o0);
                    block = 3; continue;
                case 8:
                    oA1 = ((api.com.adguard.mobile.multikit.common.ui.view.collapsing.CollapsingView$a) self).collapsedViews;
                    oA1 = ((api.java.lang.Iterable) oA1).iterator();
                case 9:
                    iA2 = ((api.java.util.Iterator) oA1).hasNext();
                    if (iA2 == 0) { block = 34; continue; }
                case 10:
                    oA2 = ((api.java.util.Iterator) oA1).next();
                    oA2 = bridge.Runtime.cast(oA2, api.android.view.View.class);
                    if (oA2 == null) { block = 12; continue; }
                case 11:
                    i0 = Float.floatToRawIntBits(((api.android.view.View) oA2).getAlpha());
                    o0 = api.java.lang.Float.valueOf(Float.intBitsToFloat(i0));
                    block = 13; continue;
                case 12:
                    o0 = o1;
                case 13:
                    i0 = api.kotlin.jvm.internal.Intrinsics.a(o0, Float.intBitsToFloat(i2));
                    if (i0 != 0) { block = 9; continue; }
                case 14:
                    if (oA2 != null) { block = 16; continue; }
                case 15:
                    block = 17; continue;
                case 16:
                    ((api.android.view.View) oA2).setAlpha(Float.intBitsToFloat(i2));
                case 17:
                    ((api.com.adguard.mobile.multikit.common.ui.view.collapsing.CollapsingView$a) self).a(oA2);
                    block = 9; continue;
                case 18:
                    iA1 = Float.floatToRawIntBits((float) Double.longBitsToDouble(bits1));
                    iA1 = Float.floatToRawIntBits(Float.intBitsToFloat(iA1) - Float.intBitsToFloat(i3));
                    iA1 = Float.floatToRawIntBits(Float.intBitsToFloat(iA1) / Float.intBitsToFloat(i3));
                    oA2 = ((api.com.adguard.mobile.multikit.common.ui.view.collapsing.CollapsingView$a) self).collapsedViews;
                    oA2 = ((api.java.lang.Iterable) oA2).iterator();
                case 19:
                    i0 = ((api.java.util.Iterator) oA2).hasNext();
                    if (i0 == 0) { block = 24; continue; }
                case 20:
                    o0 = ((api.java.util.Iterator) oA2).next();
                    o0 = bridge.Runtime.cast(o0, api.android.view.View.class);
                    if (o0 != null) { block = 22; continue; }
                case 21:
                    block = 23; continue;
                case 22:
                    ((api.android.view.View) o0).setAlpha(Float.intBitsToFloat(iA1));
                case 23:
                    ((api.com.adguard.mobile.multikit.common.ui.view.collapsing.CollapsingView$a) self).c(o0);
                    block = 19; continue;
                case 24:
                    oA1 = ((api.com.adguard.mobile.multikit.common.ui.view.collapsing.CollapsingView$a) self).expandedViews;
                    oA1 = ((api.java.lang.Iterable) oA1).iterator();
                case 25:
                    iA2 = ((api.java.util.Iterator) oA1).hasNext();
                    if (iA2 == 0) { block = 34; continue; }
                case 26:
                    oA2 = ((api.java.util.Iterator) oA1).next();
                    oA2 = bridge.Runtime.cast(oA2, api.android.view.View.class);
                    if (oA2 == null) { block = 28; continue; }
                case 27:
                    i0 = Float.floatToRawIntBits(((api.android.view.View) oA2).getAlpha());
                    o0 = api.java.lang.Float.valueOf(Float.intBitsToFloat(i0));
                    block = 29; continue;
                case 28:
                    o0 = o1;
                case 29:
                    i0 = api.kotlin.jvm.internal.Intrinsics.a(o0, Float.intBitsToFloat(i2));
                    if (i0 != 0) { block = 25; continue; }
                case 30:
                    if (oA2 != null) { block = 32; continue; }
                case 31:
                    block = 33; continue;
                case 32:
                    ((api.android.view.View) oA2).setAlpha(Float.intBitsToFloat(i2));
                case 33:
                    ((api.com.adguard.mobile.multikit.common.ui.view.collapsing.CollapsingView$a) self).a(oA2);
                    block = 25; continue;
                case 34:
                    return;
            }
        }
    }

    /** invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object; */
    public static Object invoke(Object self, Object arg1, Object arg2) throws Throwable {
        int iA1 = 0;
        long l0 = 0L;
        arg1 = bridge.Runtime.cast(arg1, api.java.lang.Number.class);
        l0 = Double.doubleToRawLongBits(((api.java.lang.Number) arg1).doubleValue());
        arg2 = bridge.Runtime.cast(arg2, api.java.lang.Number.class);
        iA1 = ((api.java.lang.Number) arg2).intValue();
        ((api.com.adguard.mobile.multikit.common.ui.view.collapsing.CollapsingView$a) self).b(Double.longBitsToDouble(l0), iA1);
        arg1 = api.e7.Unit.a;
        return arg1;
    }
}
