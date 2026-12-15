package lowered.androidx.window.layout;

/** WindowMetrics.kt (androidx.window.layout.WindowMetrics) */
public final class WindowMetrics {
    /** Landroidx/window/core/Bounds; */
    public Object _bounds;

    /** <init>(Landroid/graphics/Rect;)V */
    public static void initialize(Object self, Object bounds) throws Throwable {
        Object o0 = null;
        o0 = "bounds";
        api.kotlin.jvm.internal.Intrinsics.f(bounds, o0);
        o0 = api.androidx.window.core.Bounds.$allocate();
        ((api.androidx.window.core.Bounds) o0).$init(bounds);
        ((api.androidx.window.layout.WindowMetrics) self).$init(o0);
        return;
    }

    /** <init>(Landroidx/window/core/Bounds;)V */
    public static void initialize$2(Object self, Object _bounds) throws Throwable {
        Object o0 = null;
        o0 = "_bounds";
        api.kotlin.jvm.internal.Intrinsics.f(_bounds, o0);
        ((api.java.lang.Object) self).$init();
        ((api.androidx.window.layout.WindowMetrics) self)._bounds = _bounds;
        return;
    }

    /** equals(Ljava/lang/Object;)Z */
    public static int $equals(Object self, Object other) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    if (self != other) { block = 2; continue; }
                case 1:
                    iA1 = 1;
                    return iA1;
                case 2:
                    if (other == null) { block = 6; continue; }
                case 3:
                    o0 = ((api.java.lang.Object) other).$getClass();
                    o1 = api.androidx.window.layout.WindowMetrics.class;
                    i0 = api.kotlin.jvm.internal.Intrinsics.a(o1, o0);
                    if (i0 != 0) { block = 5; continue; }
                case 4:
                    block = 6; continue;
                case 5:
                    other = bridge.Runtime.cast(other, api.androidx.window.layout.WindowMetrics.class);
                    o0 = ((api.androidx.window.layout.WindowMetrics) self)._bounds;
                    other = ((api.androidx.window.layout.WindowMetrics) other)._bounds;
                    iA1 = api.kotlin.jvm.internal.Intrinsics.a(o0, other);
                    return iA1;
                case 6:
                    iA1 = 0;
                    other = null;
                    return iA1;
            }
        }
    }

    /** getBounds()Landroid/graphics/Rect; */
    public static Object getBounds(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.androidx.window.layout.WindowMetrics) self)._bounds;
        o0 = ((api.androidx.window.core.Bounds) o0).toRect();
        return o0;
    }

    /** hashCode()I */
    public static int $hashCode(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        o0 = ((api.androidx.window.layout.WindowMetrics) self)._bounds;
        i0 = ((api.androidx.window.core.Bounds) o0).$hashCode();
        return i0;
    }

    /** toString()Ljava/lang/String; */
    public static Object $toString(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = api.java.lang.StringBuilder.$allocate();
        ((api.java.lang.StringBuilder) o0).$init();
        o1 = "WindowMetrics { bounds: ";
        ((api.java.lang.StringBuilder) o0).append(o1);
        o1 = ((api.androidx.window.layout.WindowMetrics) self).getBounds();
        ((api.java.lang.StringBuilder) o0).append$2(o1);
        o1 = " }";
        ((api.java.lang.StringBuilder) o0).append(o1);
        o0 = ((api.java.lang.StringBuilder) o0).$toString();
        return o0;
    }
}
