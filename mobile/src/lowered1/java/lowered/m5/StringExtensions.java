package lowered.m5;

/** StringExtensions.kt (m5.l) */
public final class StringExtensions {

    /** a(Ljava/lang/String;Landroid/graphics/Paint;)F */
    public static float a(Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null;
        int i0 = 0, i1 = 0, i3 = 0, iA0 = 0, iA1 = 0;
        long l0 = 0L;
        o0 = "<this>";
        api.kotlin.jvm.internal.Intrinsics.g(arg1, o0);
        o0 = "paint";
        api.kotlin.jvm.internal.Intrinsics.g(arg2, o0);
        arg2 = ((api.android.graphics.Paint) arg2).getFontMetrics();
        i0 = Float.floatToRawIntBits(((api.android.graphics.Paint$FontMetrics) arg2).bottom);
        iA1 = Float.floatToRawIntBits(((api.android.graphics.Paint$FontMetrics) arg2).top);
        i0 = Float.floatToRawIntBits(Float.intBitsToFloat(i0) - Float.intBitsToFloat(iA1));
        l0 = Double.doubleToRawLongBits((double) Float.intBitsToFloat(i0));
        l0 = Double.doubleToRawLongBits(api.java.lang.Math.ceil(Double.longBitsToDouble(l0)));
        iA1 = Float.floatToRawIntBits((float) Double.longBitsToDouble(l0));
        i0 = 2;
        i1 = 0;
        o1 = null;
        o2 = "\n";
        i3 = 0;
        o3 = null;
        arg1 = api.x3.CharSequenceExtensions.e(arg1, o2, i3, i0, o1);
        iA0 = ((api.java.util.List) arg1).size();
        iA0 = Float.floatToRawIntBits((float) iA0);
        iA0 = Float.floatToRawIntBits(Float.intBitsToFloat(iA0) * Float.intBitsToFloat(iA1));
        return Float.intBitsToFloat(iA0);
    }

    /** b(Ljava/lang/String;Landroid/graphics/Paint;Landroid/graphics/Rect;)F */
    public static float b(Object arg1, Object arg2, Object arg3) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, iA0 = 0;
        long l1 = 0L;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "<this>";
                    api.kotlin.jvm.internal.Intrinsics.g(arg1, o0);
                    o0 = "paint";
                    api.kotlin.jvm.internal.Intrinsics.g(arg2, o0);
                    o0 = "textBoundsRect";
                    api.kotlin.jvm.internal.Intrinsics.g(arg3, o0);
                    i0 = 2;
                    i1 = 0;
                    o1 = null;
                    o2 = "\n";
                    i3 = 0;
                    o3 = null;
                    arg1 = api.x3.CharSequenceExtensions.e(arg1, o2, i3, i0, o1);
                    o0 = api.java.util.ArrayList.$allocate();
                    i1 = 10;
                    i1 = api.f7.q.x(arg1, i1);
                    ((api.java.util.ArrayList) o0).$init(i1);
                    arg1 = ((api.java.lang.Iterable) arg1).iterator();
                case 1:
                    i1 = ((api.java.util.Iterator) arg1).hasNext();
                    if (i1 == 0) { block = 3; continue; }
                case 2:
                    o1 = ((api.java.util.Iterator) arg1).next();
                    o1 = bridge.Runtime.cast(o1, api.java.lang.String.class);
                    i2 = ((api.java.lang.String) o1).length();
                    ((api.android.graphics.Paint) arg2).getTextBounds(o1, i3, i2, arg3);
                    i1 = ((api.android.graphics.Rect) arg3).width();
                    l1 = Double.doubleToRawLongBits((double) i1);
                    l1 = Double.doubleToRawLongBits(api.java.lang.Math.ceil(Double.longBitsToDouble(l1)));
                    i1 = Float.floatToRawIntBits((float) Double.longBitsToDouble(l1));
                    o1 = api.java.lang.Float.valueOf(Float.intBitsToFloat(i1));
                    ((api.java.util.Collection) o0).add(o1);
                    block = 1; continue;
                case 3:
                    arg1 = api.m5.Comparisons$a.$allocate();
                    ((api.m5.Comparisons$a) arg1).$init();
                    arg1 = api.f7.q.S0(o0, arg1);
                    arg1 = api.f7.q.w0(arg1);
                    arg1 = bridge.Runtime.cast(arg1, api.java.lang.Number.class);
                    iA0 = Float.floatToRawIntBits(((api.java.lang.Number) arg1).floatValue());
                    return Float.intBitsToFloat(iA0);
            }
        }
    }
}
