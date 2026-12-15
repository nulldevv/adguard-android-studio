package lowered.androidx.core.graphics;

/** PathUtils.java (androidx.core.graphics.PathUtils) */
public final class PathUtils {

    /** <init>()V */
    public static void initialize(Object self) throws Throwable {
        ((api.java.lang.Object) self).$init();
        return;
    }

    /** flatten(Landroid/graphics/Path;)Ljava/util/Collection; */
    public static Object flatten(Object arg1) throws Throwable {
        int i0 = 0;
        i0 = 0x3f000000;
        arg1 = api.androidx.core.graphics.PathUtils.flatten(arg1, Float.intBitsToFloat(i0));
        return arg1;
    }

    /** flatten(Landroid/graphics/Path;F)Ljava/util/Collection; */
    public static Object flatten$2(Object arg1, float arg2) throws Throwable {
        int bits1 = Float.floatToRawIntBits(arg2);
        Object o0 = null, o3 = null, o8 = null, o9 = null;
        int i1 = 0, i2 = 0, i3 = 0, i4 = 0, i5 = 0, i6 = 0, i7 = 0, i8 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    arg1 = api.androidx.core.graphics.PathUtils$Api26Impl.approximate(arg1, Float.intBitsToFloat(bits1));
                    bits1 = java.lang.reflect.Array.getLength(arg1);
                    bits1 = bits1 / 3;
                    o0 = api.java.util.ArrayList.$allocate();
                    ((api.java.util.ArrayList) o0).$init(bits1);
                    i1 = 1;
                case 1:
                    if (i1 >= bits1) { block = 7; continue; }
                case 2:
                    i2 = i1 * 3;
                    i3 = i1 + -1;
                    i3 = i3 * 3;
                    i4 = Float.floatToRawIntBits(((float[]) arg1)[i2]);
                    i5 = i2 + 1;
                    i5 = Float.floatToRawIntBits(((float[]) arg1)[i5]);
                    i2 = i2 + 2;
                    i2 = Float.floatToRawIntBits(((float[]) arg1)[i2]);
                    i6 = Float.floatToRawIntBits(((float[]) arg1)[i3]);
                    i7 = i3 + 1;
                    i7 = Float.floatToRawIntBits(((float[]) arg1)[i7]);
                    i3 = i3 + 2;
                    i3 = Float.floatToRawIntBits(((float[]) arg1)[i3]);
                    i8 = bridge.Runtime.cmpl(Float.intBitsToFloat(i4), Float.intBitsToFloat(i6));
                    if (i8 == 0) { block = 6; continue; }
                case 3:
                    i8 = bridge.Runtime.cmpl(Float.intBitsToFloat(i5), Float.intBitsToFloat(i7));
                    if (i8 != 0) { block = 5; continue; }
                case 4:
                    i8 = bridge.Runtime.cmpl(Float.intBitsToFloat(i2), Float.intBitsToFloat(i3));
                    if (i8 == 0) { block = 6; continue; }
                case 5:
                    o8 = api.androidx.core.graphics.PathSegment.$allocate();
                    o9 = api.android.graphics.PointF.$allocate();
                    ((api.android.graphics.PointF) o9).$init(Float.intBitsToFloat(i7), Float.intBitsToFloat(i3));
                    o3 = api.android.graphics.PointF.$allocate();
                    ((api.android.graphics.PointF) o3).$init(Float.intBitsToFloat(i5), Float.intBitsToFloat(i2));
                    ((api.androidx.core.graphics.PathSegment) o8).$init(o9, Float.intBitsToFloat(i6), o3, Float.intBitsToFloat(i4));
                    ((api.java.util.List) o0).add(o8);
                case 6:
                    i1 = i1 + 1;
                    block = 1; continue;
                case 7:
                    return o0;
            }
        }
    }
}
