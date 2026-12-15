package lowered.androidx.window.embedding;

/** SplitRule.kt (androidx.window.embedding.SplitRule) */
public final class SplitRule {
    public int layoutDirection;
    public int minSmallestWidth;
    public int minWidth;
    public float splitRatio;

    /** <init>()V */
    public static void initialize(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o6 = null;
        int i1 = 0, i2 = 0, i3 = 0, i4 = 0, i5 = 0, i6 = 0;
        i5 = 15;
        i6 = 0;
        o6 = null;
        i1 = 0;
        o1 = null;
        i2 = 0;
        o2 = null;
        i3 = 0;
        o3 = null;
        i4 = 0;
        o4 = null;
        o0 = self;
        ((api.androidx.window.embedding.SplitRule) o0).$init(i1, i2, Float.intBitsToFloat(i3), i4, i5, o6);
        return;
    }

    /** <init>(IIFI)V */
    public static void initialize$2(Object self, int minWidth, int minSmallestWidth, float splitRatio, int layoutDirection) throws Throwable {
        int bits3 = Float.floatToRawIntBits(splitRatio);
        ((api.androidx.window.embedding.EmbeddingRule) self).$init();
        ((api.androidx.window.embedding.SplitRule) self).minWidth = minWidth;
        ((api.androidx.window.embedding.SplitRule) self).minSmallestWidth = minSmallestWidth;
        ((api.androidx.window.embedding.SplitRule) self).splitRatio = Float.intBitsToFloat(bits3);
        ((api.androidx.window.embedding.SplitRule) self).layoutDirection = layoutDirection;
        return;
    }

    /** <init>(IIFIILkotlin/jvm/internal/h;)V */
    public static void initialize$3(Object self, int arg1, int arg2, float arg3, int arg4, int arg5, Object arg6) throws Throwable {
        int bits3 = Float.floatToRawIntBits(arg3);
        Object o0 = null;
        int i0 = 0, iA6 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    iA6 = arg5 & 1;
                    i0 = 0;
                    o0 = null;
                    if (iA6 == 0) { block = 2; continue; }
                case 1:
                    arg1 = i0;
                case 2:
                    iA6 = arg5 & 2;
                    if (iA6 == 0) { block = 4; continue; }
                case 3:
                    arg2 = i0;
                case 4:
                    iA6 = arg5 & 4;
                    if (iA6 == 0) { block = 6; continue; }
                case 5:
                    bits3 = 0x3f000000;
                case 6:
                    arg5 = arg5 & 8;
                    if (arg5 == 0) { block = 8; continue; }
                case 7:
                    arg4 = 3;
                case 8:
                    ((api.androidx.window.embedding.SplitRule) self).$init(arg1, arg2, Float.intBitsToFloat(bits3), arg4);
                    return;
            }
        }
    }

    /** checkParentMetrics(Landroid/view/WindowMetrics;)Z */
    public static int checkParentMetrics(Object self, Object parentMetrics) throws Throwable {
        Object o0 = null, o2 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "parentMetrics";
                    api.kotlin.jvm.internal.Intrinsics.g(parentMetrics, o0);
                    i0 = api.android.os.Build$VERSION.SDK_INT;
                    i1 = 30;
                    i2 = 0;
                    o2 = null;
                    if (i0 > i1) { block = 2; continue; }
                case 1:
                    return i2;
                case 2:
                    o0 = api.androidx.window.embedding.SplitRule$Api30Impl.INSTANCE;
                    parentMetrics = ((api.androidx.window.embedding.SplitRule$Api30Impl) o0).getBounds(parentMetrics);
                    i0 = ((api.androidx.window.embedding.SplitRule) self).minWidth;
                    i1 = 1;
                    if (i0 == 0) { block = 6; continue; }
                case 3:
                    i0 = ((api.android.graphics.Rect) parentMetrics).width();
                    i3 = ((api.androidx.window.embedding.SplitRule) self).minWidth;
                    if (i0 < i3) { block = 5; continue; }
                case 4:
                    block = 6; continue;
                case 5:
                    i0 = i2;
                    block = 7; continue;
                case 6:
                    i0 = i1;
                case 7:
                    i3 = ((api.androidx.window.embedding.SplitRule) self).minSmallestWidth;
                    if (i3 == 0) { block = 11; continue; }
                case 8:
                    i3 = ((api.android.graphics.Rect) parentMetrics).width();
                    iA1 = ((api.android.graphics.Rect) parentMetrics).height();
                    iA1 = api.java.lang.Math.min(i3, iA1);
                    i3 = ((api.androidx.window.embedding.SplitRule) self).minSmallestWidth;
                    if (iA1 < i3) { block = 10; continue; }
                case 9:
                    block = 11; continue;
                case 10:
                    iA1 = i2;
                    block = 12; continue;
                case 11:
                    iA1 = i1;
                case 12:
                    if (i0 == 0) { block = 15; continue; }
                case 13:
                    if (iA1 == 0) { block = 15; continue; }
                case 14:
                    i2 = i1;
                case 15:
                    return i2;
            }
        }
    }

    /** equals(Ljava/lang/Object;)Z */
    public static int $equals(Object self, Object other) throws Throwable {
        Object o2 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = 1;
                    if (self != other) { block = 2; continue; }
                case 1:
                    return i0;
                case 2:
                    i1 = (other instanceof api.androidx.window.embedding.SplitRule ? 1 : 0);
                    i2 = 0;
                    o2 = null;
                    if (i1 != 0) { block = 4; continue; }
                case 3:
                    return i2;
                case 4:
                    i1 = ((api.androidx.window.embedding.SplitRule) self).minWidth;
                    other = bridge.Runtime.cast(other, api.androidx.window.embedding.SplitRule.class);
                    i3 = ((api.androidx.window.embedding.SplitRule) other).minWidth;
                    if (i1 == i3) { block = 6; continue; }
                case 5:
                    return i2;
                case 6:
                    i1 = ((api.androidx.window.embedding.SplitRule) self).minSmallestWidth;
                    i3 = ((api.androidx.window.embedding.SplitRule) other).minSmallestWidth;
                    if (i1 == i3) { block = 8; continue; }
                case 7:
                    return i2;
                case 8:
                    i1 = Float.floatToRawIntBits(((api.androidx.window.embedding.SplitRule) self).splitRatio);
                    i3 = Float.floatToRawIntBits(((api.androidx.window.embedding.SplitRule) other).splitRatio);
                    i1 = bridge.Runtime.cmpg(Float.intBitsToFloat(i1), Float.intBitsToFloat(i3));
                    if (i1 != 0) { block = 12; continue; }
                case 9:
                    i1 = ((api.androidx.window.embedding.SplitRule) self).layoutDirection;
                    iA1 = ((api.androidx.window.embedding.SplitRule) other).layoutDirection;
                    if (i1 == iA1) { block = 11; continue; }
                case 10:
                    return i2;
                case 11:
                    return i0;
                case 12:
                    return i2;
            }
        }
    }

    /** getLayoutDirection()I */
    public static int getLayoutDirection(Object self) throws Throwable {
        int i0 = 0;
        i0 = ((api.androidx.window.embedding.SplitRule) self).layoutDirection;
        return i0;
    }

    /** getMinSmallestWidth()I */
    public static int getMinSmallestWidth(Object self) throws Throwable {
        int i0 = 0;
        i0 = ((api.androidx.window.embedding.SplitRule) self).minSmallestWidth;
        return i0;
    }

    /** getMinWidth()I */
    public static int getMinWidth(Object self) throws Throwable {
        int i0 = 0;
        i0 = ((api.androidx.window.embedding.SplitRule) self).minWidth;
        return i0;
    }

    /** getSplitRatio()F */
    public static float getSplitRatio(Object self) throws Throwable {
        int i0 = 0;
        i0 = Float.floatToRawIntBits(((api.androidx.window.embedding.SplitRule) self).splitRatio);
        return Float.intBitsToFloat(i0);
    }

    /** hashCode()I */
    public static int $hashCode(Object self) throws Throwable {
        int i0 = 0, i1 = 0;
        i0 = ((api.androidx.window.embedding.SplitRule) self).minWidth;
        i0 = i0 * 31;
        i1 = ((api.androidx.window.embedding.SplitRule) self).minSmallestWidth;
        i0 = i0 + i1;
        i0 = i0 * 31;
        i1 = Float.floatToRawIntBits(((api.androidx.window.embedding.SplitRule) self).splitRatio);
        i1 = api.java.lang.Float.$hashCode(Float.intBitsToFloat(i1));
        i0 = i0 + i1;
        i0 = i0 * 31;
        i1 = ((api.androidx.window.embedding.SplitRule) self).layoutDirection;
        i0 = i0 + i1;
        return i0;
    }
}
