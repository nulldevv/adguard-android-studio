package lowered.androidx.window.layout;

/** ExtensionsWindowLayoutInfoAdapter.kt (androidx.window.layout.ExtensionsWindowLayoutInfoAdapter) */
public final class ExtensionsWindowLayoutInfoAdapter {
    /** Landroidx/window/layout/ExtensionsWindowLayoutInfoAdapter; */
    public static Object INSTANCE;

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        Object o0 = null;
        o0 = api.androidx.window.layout.ExtensionsWindowLayoutInfoAdapter.$allocate();
        ((api.androidx.window.layout.ExtensionsWindowLayoutInfoAdapter) o0).$init();
        api.androidx.window.layout.ExtensionsWindowLayoutInfoAdapter.INSTANCE = o0;
        return;
    }

    /** <init>()V */
    public static void initialize(Object self) throws Throwable {
        ((api.java.lang.Object) self).$init();
        return;
    }

    /** validBounds(Landroid/app/Activity;Landroidx/window/core/Bounds;)Z */
    public static int validBounds(Object self, Object activity, Object bounds) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0, i1 = 0, i2 = 0, iA1 = 0, iA2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.androidx.window.layout.WindowMetricsCalculatorCompat.INSTANCE;
                    activity = ((api.androidx.window.layout.WindowMetricsCalculatorCompat) o0).computeCurrentWindowMetrics(activity);
                    activity = ((api.androidx.window.layout.WindowMetrics) activity).getBounds();
                    i0 = ((api.androidx.window.core.Bounds) bounds).isZero();
                    i1 = 0;
                    o1 = null;
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    return i1;
                case 2:
                    i0 = ((api.androidx.window.core.Bounds) bounds).getWidth();
                    i2 = ((api.android.graphics.Rect) activity).width();
                    if (i0 == i2) { block = 5; continue; }
                case 3:
                    i0 = ((api.androidx.window.core.Bounds) bounds).getHeight();
                    i2 = ((api.android.graphics.Rect) activity).height();
                    if (i0 == i2) { block = 5; continue; }
                case 4:
                    return i1;
                case 5:
                    i0 = ((api.androidx.window.core.Bounds) bounds).getWidth();
                    i2 = ((api.android.graphics.Rect) activity).width();
                    if (i0 >= i2) { block = 8; continue; }
                case 6:
                    i0 = ((api.androidx.window.core.Bounds) bounds).getHeight();
                    i2 = ((api.android.graphics.Rect) activity).height();
                    if (i0 >= i2) { block = 8; continue; }
                case 7:
                    return i1;
                case 8:
                    i0 = ((api.androidx.window.core.Bounds) bounds).getWidth();
                    i2 = ((api.android.graphics.Rect) activity).width();
                    if (i0 != i2) { block = 11; continue; }
                case 9:
                    iA2 = ((api.androidx.window.core.Bounds) bounds).getHeight();
                    iA1 = ((api.android.graphics.Rect) activity).height();
                    if (iA2 != iA1) { block = 11; continue; }
                case 10:
                    return i1;
                case 11:
                    iA1 = 1;
                    return iA1;
            }
        }
    }

    /** translate$window_release(Landroid/app/Activity;Landroidx/window/extensions/layout/FoldingFeature;)Landroidx/window/layout/FoldingFeature; */
    public static Object translate(Object self, Object activity, Object arg2) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, i4 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "activity";
                    api.kotlin.jvm.internal.Intrinsics.g(activity, o0);
                    o0 = "oemFeature";
                    api.kotlin.jvm.internal.Intrinsics.g(arg2, o0);
                    i0 = ((api.androidx.window.extensions.layout.FoldingFeature) arg2).getType();
                    i1 = 2;
                    i2 = 1;
                    i3 = 0;
                    o3 = null;
                    if (i0 == i2) { block = 4; continue; }
                case 1:
                    if (i0 == i1) { block = 3; continue; }
                case 2:
                    return o3;
                case 3:
                    o0 = api.androidx.window.layout.HardwareFoldingFeature$Type.Companion;
                    o0 = ((api.androidx.window.layout.HardwareFoldingFeature$Type$Companion) o0).getHINGE();
                    block = 5; continue;
                case 4:
                    o0 = api.androidx.window.layout.HardwareFoldingFeature$Type.Companion;
                    o0 = ((api.androidx.window.layout.HardwareFoldingFeature$Type$Companion) o0).getFOLD();
                case 5:
                    i4 = ((api.androidx.window.extensions.layout.FoldingFeature) arg2).getState();
                    if (i4 == i2) { block = 9; continue; }
                case 6:
                    if (i4 == i1) { block = 8; continue; }
                case 7:
                    return o3;
                case 8:
                    o1 = api.androidx.window.layout.FoldingFeature$State.HALF_OPENED;
                    block = 10; continue;
                case 9:
                    o1 = api.androidx.window.layout.FoldingFeature$State.FLAT;
                case 10:
                    o2 = api.androidx.window.core.Bounds.$allocate();
                    o4 = ((api.androidx.window.extensions.layout.FoldingFeature) arg2).getBounds();
                    o5 = "oemFeature.bounds";
                    api.kotlin.jvm.internal.Intrinsics.f(o4, o5);
                    ((api.androidx.window.core.Bounds) o2).$init(o4);
                    iA1 = ((api.androidx.window.layout.ExtensionsWindowLayoutInfoAdapter) self).validBounds(activity, o2);
                    if (iA1 == 0) { block = 12; continue; }
                case 11:
                    o3 = api.androidx.window.layout.HardwareFoldingFeature.$allocate();
                    activity = api.androidx.window.core.Bounds.$allocate();
                    arg2 = ((api.androidx.window.extensions.layout.FoldingFeature) arg2).getBounds();
                    api.kotlin.jvm.internal.Intrinsics.f(arg2, o5);
                    ((api.androidx.window.core.Bounds) activity).$init(arg2);
                    ((api.androidx.window.layout.HardwareFoldingFeature) o3).$init(activity, o0, o1);
                case 12:
                    return o3;
            }
        }
    }

    /** translate$window_release(Landroid/app/Activity;Landroidx/window/extensions/layout/WindowLayoutInfo;)Landroidx/window/layout/WindowLayoutInfo; */
    public static Object translate2(Object self, Object activity, Object arg2) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null;
        int i1 = 0, i2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "activity";
                    api.kotlin.jvm.internal.Intrinsics.g(activity, o0);
                    o0 = "info";
                    api.kotlin.jvm.internal.Intrinsics.g(arg2, o0);
                    arg2 = ((api.androidx.window.extensions.layout.WindowLayoutInfo) arg2).getDisplayFeatures();
                    o0 = "info.displayFeatures";
                    api.kotlin.jvm.internal.Intrinsics.f(arg2, o0);
                    o0 = api.java.util.ArrayList.$allocate();
                    ((api.java.util.ArrayList) o0).$init();
                    arg2 = ((api.java.lang.Iterable) arg2).iterator();
                case 1:
                    i1 = ((api.java.util.Iterator) arg2).hasNext();
                    if (i1 == 0) { block = 8; continue; }
                case 2:
                    o1 = ((api.java.util.Iterator) arg2).next();
                    o1 = bridge.Runtime.cast(o1, api.androidx.window.extensions.layout.DisplayFeature.class);
                    i2 = (o1 instanceof api.androidx.window.extensions.layout.FoldingFeature ? 1 : 0);
                    if (i2 == 0) { block = 4; continue; }
                case 3:
                    o2 = api.androidx.window.layout.ExtensionsWindowLayoutInfoAdapter.INSTANCE;
                    o3 = "feature";
                    api.kotlin.jvm.internal.Intrinsics.f(o1, o3);
                    o1 = bridge.Runtime.cast(o1, api.androidx.window.extensions.layout.FoldingFeature.class);
                    o1 = ((api.androidx.window.layout.ExtensionsWindowLayoutInfoAdapter) o2).translate2(activity, o1);
                    block = 5; continue;
                case 4:
                    i1 = 0;
                    o1 = null;
                case 5:
                    if (o1 != null) { block = 7; continue; }
                case 6:
                    block = 1; continue;
                case 7:
                    ((api.java.util.Collection) o0).add(o1);
                    block = 1; continue;
                case 8:
                    activity = api.androidx.window.layout.WindowLayoutInfo.$allocate();
                    ((api.androidx.window.layout.WindowLayoutInfo) activity).$init(o0);
                    return activity;
            }
        }
    }
}
