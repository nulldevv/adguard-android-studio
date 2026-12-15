package lowered.com.adguard.mobile.multikit.common.ui.view.collapsing;

/** CollapsingView.kt (com.adguard.mobile.multikit.common.ui.view.collapsing.CollapsingView$b) */
public final class CollapsingView$b {
    /** Ljava/util/HashSet; */
    public Object offsetListeners;
    public boolean isViewCollapsed;

    /** <init>()V */
    public static void initialize(Object self) throws Throwable {
        Object o0 = null;
        ((api.java.lang.Object) self).$init();
        o0 = api.java.util.HashSet.$allocate();
        ((api.java.util.HashSet) o0).$init();
        ((api.com.adguard.mobile.multikit.common.ui.view.collapsing.CollapsingView$b) self).offsetListeners = o0;
        return;
    }

    /** a(Lkotlin/jvm/functions/Function2;)V */
    public static void a(Object self, Object listener) throws Throwable {
        Object o0 = null;
        o0 = "listener";
        api.kotlin.jvm.internal.Intrinsics.g(listener, o0);
        o0 = ((api.com.adguard.mobile.multikit.common.ui.view.collapsing.CollapsingView$b) self).offsetListeners;
        ((api.java.util.HashSet) o0).add(listener);
        return;
    }

    /** b(Lcom/google/android/material/appbar/AppBarLayout;I)D */
    public static double b(Object self, Object appBarLayout, int verticalOffset) throws Throwable {
        int i0 = 0, iA1 = 0;
        long l0 = 0L, l2 = 0L, lA1 = 0L;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    iA1 = ((api.com.google.android.material.appbar.AppBarLayout) appBarLayout).getTotalScrollRange();
                    appBarLayout = api.java.lang.Integer.valueOf(iA1);
                    i0 = ((api.java.lang.Number) appBarLayout).intValue();
                    if (i0 <= 0) { block = 2; continue; }
                case 1:
                    block = 3; continue;
                case 2:
                    iA1 = 0;
                    appBarLayout = null;
                case 3:
                    if (appBarLayout == null) { block = 5; continue; }
                case 4:
                    iA1 = ((api.java.lang.Integer) appBarLayout).intValue();
                    l0 = Double.doubleToRawLongBits((double) verticalOffset);
                    l2 = 4607182418800017408L;
                    l0 = Double.doubleToRawLongBits(Double.longBitsToDouble(l0) * Double.longBitsToDouble(l2));
                    lA1 = Double.doubleToRawLongBits((double) iA1);
                    l0 = Double.doubleToRawLongBits(Double.longBitsToDouble(l0) / Double.longBitsToDouble(lA1));
                    lA1 = Double.doubleToRawLongBits(api.java.lang.Math.abs(Double.longBitsToDouble(l0)));
                    return Double.longBitsToDouble(lA1);
                case 5:
                    lA1 = 0L;
                    return Double.longBitsToDouble(lA1);
            }
        }
    }

    /** c()Z */
    public static int c(Object self) throws Throwable {
        int i0 = 0;
        i0 = ((api.com.adguard.mobile.multikit.common.ui.view.collapsing.CollapsingView$b) self).isViewCollapsed;
        return i0;
    }

    /** onOffsetChanged(Lcom/google/android/material/appbar/AppBarLayout;I)V */
    public static void onOffsetChanged(Object self, Object appBarLayout, int verticalOffset) throws Throwable {
        Object o0 = null, o2 = null, o3 = null, o4 = null;
        int i2 = 0, iA1 = 0;
        long l0 = 0L, lA1 = 0L;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "appBarLayout";
                    api.kotlin.jvm.internal.Intrinsics.g(appBarLayout, o0);
                    l0 = Double.doubleToRawLongBits(((api.com.adguard.mobile.multikit.common.ui.view.collapsing.CollapsingView$b) self).b(appBarLayout, verticalOffset));
                    appBarLayout = ((api.com.adguard.mobile.multikit.common.ui.view.collapsing.CollapsingView$b) self).offsetListeners;
                    appBarLayout = ((api.java.lang.Iterable) appBarLayout).iterator();
                case 1:
                    i2 = ((api.java.util.Iterator) appBarLayout).hasNext();
                    if (i2 == 0) { block = 3; continue; }
                case 2:
                    o2 = ((api.java.util.Iterator) appBarLayout).next();
                    o2 = bridge.Runtime.cast(o2, api.kotlin.jvm.functions.Function2.class);
                    o3 = api.java.lang.Double.valueOf(Double.longBitsToDouble(l0));
                    o4 = api.java.lang.Integer.valueOf(verticalOffset);
                    ((api.kotlin.jvm.functions.Function2) o2).invoke(o3, o4);
                    block = 1; continue;
                case 3:
                    lA1 = 4607182418800017408L;
                    iA1 = bridge.Runtime.cmpg(Double.longBitsToDouble(l0), Double.longBitsToDouble(lA1));
                    if (iA1 != 0) { block = 5; continue; }
                case 4:
                    iA1 = 1;
                    block = 6; continue;
                case 5:
                    iA1 = 0;
                    appBarLayout = null;
                case 6:
                    ((api.com.adguard.mobile.multikit.common.ui.view.collapsing.CollapsingView$b) self).isViewCollapsed = iA1;
                    return;
            }
        }
    }
}
