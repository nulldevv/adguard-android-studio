package lowered.W5;

/** JsonUtils.java (W5.s) */
public final class JsonUtils {
    /** LX5/c$a; */
    public static Object a;

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        Object o0 = null, o1 = null;
        o0 = "x";
        o1 = "y";
        o0 = new api.java.lang.String[] {(api.java.lang.String) o0, (api.java.lang.String) o1};
        o0 = api.X5.JsonReader$a.a(o0);
        api.W5.JsonUtils.a = o0;
        return;
    }

    /** a(LX5/c;F)Landroid/graphics/PointF; */
    public static Object a(Object arg1, float arg2) throws Throwable {
        int bits1 = Float.floatToRawIntBits(arg2);
        Object o2 = null, o3 = null;
        int i0 = 0, i1 = 0;
        long l0 = 0L, l1 = 0L;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    ((api.X5.JsonReader) arg1).i();
                    l0 = Double.doubleToRawLongBits(((api.X5.JsonReader) arg1).O());
                    i0 = Float.floatToRawIntBits((float) Double.longBitsToDouble(l0));
                    l1 = Double.doubleToRawLongBits(((api.X5.JsonReader) arg1).O());
                    i1 = Float.floatToRawIntBits((float) Double.longBitsToDouble(l1));
                case 1:
                    o2 = ((api.X5.JsonReader) arg1).K();
                    o3 = api.X5.JsonReader$b.END_ARRAY;
                    if (o2 == o3) { block = 3; continue; }
                case 2:
                    ((api.X5.JsonReader) arg1).x();
                    block = 1; continue;
                case 3:
                    ((api.X5.JsonReader) arg1).n();
                    arg1 = api.android.graphics.PointF.$allocate();
                    i0 = Float.floatToRawIntBits(Float.intBitsToFloat(i0) * Float.intBitsToFloat(bits1));
                    i1 = Float.floatToRawIntBits(Float.intBitsToFloat(i1) * Float.intBitsToFloat(bits1));
                    ((api.android.graphics.PointF) arg1).$init(Float.intBitsToFloat(i0), Float.intBitsToFloat(i1));
                    return arg1;
            }
        }
    }

    /** b(LX5/c;F)Landroid/graphics/PointF; */
    public static Object b(Object arg1, float arg2) throws Throwable {
        int bits1 = Float.floatToRawIntBits(arg2);
        int i0 = 0, i1 = 0, i2 = 0;
        long l0 = 0L, l1 = 0L;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    l0 = Double.doubleToRawLongBits(((api.X5.JsonReader) arg1).O());
                    i0 = Float.floatToRawIntBits((float) Double.longBitsToDouble(l0));
                    l1 = Double.doubleToRawLongBits(((api.X5.JsonReader) arg1).O());
                    i1 = Float.floatToRawIntBits((float) Double.longBitsToDouble(l1));
                case 1:
                    i2 = ((api.X5.JsonReader) arg1).p();
                    if (i2 == 0) { block = 3; continue; }
                case 2:
                    ((api.X5.JsonReader) arg1).x();
                    block = 1; continue;
                case 3:
                    arg1 = api.android.graphics.PointF.$allocate();
                    i0 = Float.floatToRawIntBits(Float.intBitsToFloat(i0) * Float.intBitsToFloat(bits1));
                    i1 = Float.floatToRawIntBits(Float.intBitsToFloat(i1) * Float.intBitsToFloat(bits1));
                    ((api.android.graphics.PointF) arg1).$init(Float.intBitsToFloat(i0), Float.intBitsToFloat(i1));
                    return arg1;
            }
        }
    }

    /** c(LX5/c;F)Landroid/graphics/PointF; */
    public static Object c(Object arg1, float arg2) throws Throwable {
        int bits1 = Float.floatToRawIntBits(arg2);
        Object o0 = null, o2 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    ((api.X5.JsonReader) arg1).m();
                    i0 = 0;
                    o0 = null;
                    i1 = i0;
                case 1:
                    i2 = ((api.X5.JsonReader) arg1).p();
                    if (i2 == 0) { block = 7; continue; }
                case 2:
                    o2 = api.W5.JsonUtils.a;
                    i2 = ((api.X5.JsonReader) arg1).R(o2);
                    if (i2 == 0) { block = 6; continue; }
                case 3:
                    i3 = 1;
                    if (i2 == i3) { block = 5; continue; }
                case 4:
                    ((api.X5.JsonReader) arg1).X();
                    ((api.X5.JsonReader) arg1).x();
                    block = 1; continue;
                case 5:
                    i1 = Float.floatToRawIntBits(api.W5.JsonUtils.g(arg1));
                    block = 1; continue;
                case 6:
                    i0 = Float.floatToRawIntBits(api.W5.JsonUtils.g(arg1));
                    block = 1; continue;
                case 7:
                    ((api.X5.JsonReader) arg1).k();
                    arg1 = api.android.graphics.PointF.$allocate();
                    i0 = Float.floatToRawIntBits(Float.intBitsToFloat(i0) * Float.intBitsToFloat(bits1));
                    i1 = Float.floatToRawIntBits(Float.intBitsToFloat(i1) * Float.intBitsToFloat(bits1));
                    ((api.android.graphics.PointF) arg1).$init(Float.intBitsToFloat(i0), Float.intBitsToFloat(i1));
                    return arg1;
            }
        }
    }

    /** d(LX5/c;)I */
    public static int d(Object arg1) throws Throwable {
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, iA0 = 0;
        long l0 = 0L, l2 = 0L, l4 = 0L;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    ((api.X5.JsonReader) arg1).i();
                    l0 = Double.doubleToRawLongBits(((api.X5.JsonReader) arg1).O());
                    l2 = 4643176031446892544L;
                    l0 = Double.doubleToRawLongBits(Double.longBitsToDouble(l0) * Double.longBitsToDouble(l2));
                    i0 = (int) Double.longBitsToDouble(l0);
                    l4 = Double.doubleToRawLongBits(((api.X5.JsonReader) arg1).O());
                    l4 = Double.doubleToRawLongBits(Double.longBitsToDouble(l4) * Double.longBitsToDouble(l2));
                    i1 = (int) Double.longBitsToDouble(l4);
                    l4 = Double.doubleToRawLongBits(((api.X5.JsonReader) arg1).O());
                    l4 = Double.doubleToRawLongBits(Double.longBitsToDouble(l4) * Double.longBitsToDouble(l2));
                    i2 = (int) Double.longBitsToDouble(l4);
                case 1:
                    i3 = ((api.X5.JsonReader) arg1).p();
                    if (i3 == 0) { block = 3; continue; }
                case 2:
                    ((api.X5.JsonReader) arg1).x();
                    block = 1; continue;
                case 3:
                    ((api.X5.JsonReader) arg1).n();
                    iA0 = 255;
                    iA0 = api.android.graphics.Color.argb(iA0, i0, i1, i2);
                    return iA0;
            }
        }
    }

    /** e(LX5/c;F)Landroid/graphics/PointF; */
    public static Object e(Object arg1, float arg2) throws Throwable {
        int bits1 = Float.floatToRawIntBits(arg2);
        Object o0 = null, o1 = null, oA1 = null;
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.W5.JsonUtils$a.a;
                    o1 = ((api.X5.JsonReader) arg1).K();
                    i1 = ((api.java.lang.Enum) o1).ordinal();
                    i0 = ((int[]) o0)[i1];
                    i1 = 1;
                    if (i0 == i1) { block = 6; continue; }
                case 1:
                    i1 = 2;
                    if (i0 == i1) { block = 5; continue; }
                case 2:
                    i1 = 3;
                    if (i0 != i1) { block = 4; continue; }
                case 3:
                    arg1 = api.W5.JsonUtils.c(arg1, Float.intBitsToFloat(bits1));
                    return arg1;
                case 4:
                    oA1 = api.java.lang.IllegalArgumentException.$allocate();
                    o0 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o0).$init();
                    o1 = "Unknown point starts with ";
                    ((api.java.lang.StringBuilder) o0).append(o1);
                    arg1 = ((api.X5.JsonReader) arg1).K();
                    ((api.java.lang.StringBuilder) o0).append$2(arg1);
                    arg1 = ((api.java.lang.StringBuilder) o0).$toString();
                    ((api.java.lang.IllegalArgumentException) oA1).$init(arg1);
                    throw (Throwable) oA1;
                case 5:
                    arg1 = api.W5.JsonUtils.a(arg1, Float.intBitsToFloat(bits1));
                    return arg1;
                case 6:
                    arg1 = api.W5.JsonUtils.b(arg1, Float.intBitsToFloat(bits1));
                    return arg1;
            }
        }
    }

    /** f(LX5/c;F)Ljava/util/List; */
    public static Object f(Object arg1, float arg2) throws Throwable {
        int bits1 = Float.floatToRawIntBits(arg2);
        Object o0 = null, o1 = null, o2 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.java.util.ArrayList.$allocate();
                    ((api.java.util.ArrayList) o0).$init();
                    ((api.X5.JsonReader) arg1).i();
                case 1:
                    o1 = ((api.X5.JsonReader) arg1).K();
                    o2 = api.X5.JsonReader$b.BEGIN_ARRAY;
                    if (o1 != o2) { block = 3; continue; }
                case 2:
                    ((api.X5.JsonReader) arg1).i();
                    o1 = api.W5.JsonUtils.e(arg1, Float.intBitsToFloat(bits1));
                    ((api.java.util.List) o0).add(o1);
                    ((api.X5.JsonReader) arg1).n();
                    block = 1; continue;
                case 3:
                    ((api.X5.JsonReader) arg1).n();
                    return o0;
            }
        }
    }

    /** g(LX5/c;)F */
    public static float g(Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i0 = 0, i1 = 0, i2 = 0, iA0 = 0;
        long l0 = 0L;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.X5.JsonReader) arg1).K();
                    o1 = api.W5.JsonUtils$a.a;
                    i2 = ((api.java.lang.Enum) o0).ordinal();
                    i1 = ((int[]) o1)[i2];
                    i2 = 1;
                    if (i1 == i2) { block = 7; continue; }
                case 1:
                    i2 = 2;
                    if (i1 != i2) { block = 6; continue; }
                case 2:
                    ((api.X5.JsonReader) arg1).i();
                    l0 = Double.doubleToRawLongBits(((api.X5.JsonReader) arg1).O());
                    i0 = Float.floatToRawIntBits((float) Double.longBitsToDouble(l0));
                case 3:
                    i1 = ((api.X5.JsonReader) arg1).p();
                    if (i1 == 0) { block = 5; continue; }
                case 4:
                    ((api.X5.JsonReader) arg1).x();
                    block = 3; continue;
                case 5:
                    ((api.X5.JsonReader) arg1).n();
                    return Float.intBitsToFloat(i0);
                case 6:
                    arg1 = api.java.lang.IllegalArgumentException.$allocate();
                    o1 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o1).$init();
                    o2 = "Unknown value for token of type ";
                    ((api.java.lang.StringBuilder) o1).append(o2);
                    ((api.java.lang.StringBuilder) o1).append$2(o0);
                    o0 = ((api.java.lang.StringBuilder) o1).$toString();
                    ((api.java.lang.IllegalArgumentException) arg1).$init(o0);
                    throw (Throwable) arg1;
                case 7:
                    l0 = Double.doubleToRawLongBits(((api.X5.JsonReader) arg1).O());
                    iA0 = Float.floatToRawIntBits((float) Double.longBitsToDouble(l0));
                    return Float.intBitsToFloat(iA0);
            }
        }
    }
}
