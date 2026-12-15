package lowered.P5;

/** SplitDimensionPathKeyframeAnimation.java (P5.n) */
public final class SplitDimensionPathKeyframeAnimation {
    /** Landroid/graphics/PointF; */
    public Object i;
    /** Landroid/graphics/PointF; */
    public Object j;
    /** LP5/a; */
    public Object k;
    /** LP5/a; */
    public Object l;
    /** LZ5/c; */
    public Object m;
    /** LZ5/c; */
    public Object n;

    /** <init>(LP5/a;LP5/a;)V */
    public static void initialize(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null;
        int iA1 = 0;
        o0 = api.java.util.Collections.emptyList();
        ((api.P5.BaseKeyframeAnimation) self).$init(o0);
        o0 = api.android.graphics.PointF.$allocate();
        ((api.android.graphics.PointF) o0).$init();
        ((api.P5.SplitDimensionPathKeyframeAnimation) self).i = o0;
        o0 = api.android.graphics.PointF.$allocate();
        ((api.android.graphics.PointF) o0).$init();
        ((api.P5.SplitDimensionPathKeyframeAnimation) self).j = o0;
        ((api.P5.SplitDimensionPathKeyframeAnimation) self).k = arg1;
        ((api.P5.SplitDimensionPathKeyframeAnimation) self).l = arg2;
        iA1 = Float.floatToRawIntBits(((api.P5.BaseKeyframeAnimation) self).f());
        ((api.P5.SplitDimensionPathKeyframeAnimation) self).m(Float.intBitsToFloat(iA1));
        return;
    }

    /** h()Ljava/lang/Object; */
    public static Object h(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.P5.SplitDimensionPathKeyframeAnimation) self).p();
        return o0;
    }

    /** i(LZ5/a;F)Ljava/lang/Object; */
    public static Object i(Object self, Object arg1, float arg2) throws Throwable {
        int bits2 = Float.floatToRawIntBits(arg2);
        arg1 = ((api.P5.SplitDimensionPathKeyframeAnimation) self).q(arg1, Float.intBitsToFloat(bits2));
        return arg1;
    }

    /** m(F)V */
    public static void m(Object self, float arg1) throws Throwable {
        int bits1 = Float.floatToRawIntBits(arg1);
        Object o0 = null, o1 = null, oA1 = null;
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.P5.SplitDimensionPathKeyframeAnimation) self).k;
                    ((api.P5.BaseKeyframeAnimation) o0).m(Float.intBitsToFloat(bits1));
                    o0 = ((api.P5.SplitDimensionPathKeyframeAnimation) self).l;
                    ((api.P5.BaseKeyframeAnimation) o0).m(Float.intBitsToFloat(bits1));
                    oA1 = ((api.P5.SplitDimensionPathKeyframeAnimation) self).i;
                    o0 = ((api.P5.SplitDimensionPathKeyframeAnimation) self).k;
                    o0 = ((api.P5.BaseKeyframeAnimation) o0).h();
                    o0 = bridge.Runtime.cast(o0, api.java.lang.Float.class);
                    i0 = Float.floatToRawIntBits(((api.java.lang.Float) o0).floatValue());
                    o1 = ((api.P5.SplitDimensionPathKeyframeAnimation) self).l;
                    o1 = ((api.P5.BaseKeyframeAnimation) o1).h();
                    o1 = bridge.Runtime.cast(o1, api.java.lang.Float.class);
                    i1 = Float.floatToRawIntBits(((api.java.lang.Float) o1).floatValue());
                    ((api.android.graphics.PointF) oA1).set(Float.intBitsToFloat(i0), Float.intBitsToFloat(i1));
                    bits1 = 0;
                    oA1 = null;
                case 1:
                    o0 = ((api.P5.BaseKeyframeAnimation) self).a;
                    i0 = ((api.java.util.List) o0).size();
                    if (bits1 >= i0) { block = 3; continue; }
                case 2:
                    o0 = ((api.P5.BaseKeyframeAnimation) self).a;
                    o0 = ((api.java.util.List) o0).get(bits1);
                    o0 = bridge.Runtime.cast(o0, api.P5.BaseKeyframeAnimation$b.class);
                    ((api.P5.BaseKeyframeAnimation$b) o0).a();
                    bits1 = bits1 + 1;
                    block = 1; continue;
                case 3:
                    return;
            }
        }
    }

    /** p()Landroid/graphics/PointF; */
    public static Object p(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0, i1 = 0;
        i0 = 0;
        o0 = null;
        i1 = 0;
        o1 = null;
        o0 = ((api.P5.SplitDimensionPathKeyframeAnimation) self).q(o0, Float.intBitsToFloat(i1));
        return o0;
    }

    /** q(LZ5/a;F)Landroid/graphics/PointF; */
    public static Object q(Object self, Object arg1, float arg2) throws Throwable {
        int bits2 = Float.floatToRawIntBits(arg2);
        Object o0 = null, o1 = null, o2 = null, o5 = null, o6 = null, oA2 = null;
        int i0 = 0, i1 = 0, i3 = 0, i4 = 0, i7 = 0, i8 = 0, i9 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    arg1 = ((api.P5.SplitDimensionPathKeyframeAnimation) self).m;
                    i0 = 0;
                    o0 = null;
                    if (arg1 == null) { block = 6; continue; }
                case 1:
                    arg1 = ((api.P5.SplitDimensionPathKeyframeAnimation) self).k;
                    arg1 = ((api.P5.BaseKeyframeAnimation) arg1).b();
                    if (arg1 == null) { block = 6; continue; }
                case 2:
                    o1 = ((api.P5.SplitDimensionPathKeyframeAnimation) self).k;
                    i9 = Float.floatToRawIntBits(((api.P5.BaseKeyframeAnimation) o1).d());
                    o1 = ((api.Z5.Keyframe) arg1).h;
                    o2 = ((api.P5.SplitDimensionPathKeyframeAnimation) self).m;
                    i3 = Float.floatToRawIntBits(((api.Z5.Keyframe) arg1).g);
                    if (o1 != null) { block = 4; continue; }
                case 3:
                    i4 = i3;
                    block = 5; continue;
                case 4:
                    i1 = Float.floatToRawIntBits(((api.java.lang.Float) o1).floatValue());
                    i4 = i1;
                case 5:
                    o1 = ((api.Z5.Keyframe) arg1).b;
                    o5 = o1;
                    o5 = bridge.Runtime.cast(o5, api.java.lang.Float.class);
                    arg1 = ((api.Z5.Keyframe) arg1).c;
                    o6 = arg1;
                    o6 = bridge.Runtime.cast(o6, api.java.lang.Float.class);
                    i7 = bits2;
                    i8 = bits2;
                    arg1 = ((api.Z5.LottieValueCallback) o2).b(Float.intBitsToFloat(i3), Float.intBitsToFloat(i4), o5, o6, Float.intBitsToFloat(i7), Float.intBitsToFloat(i8), Float.intBitsToFloat(i9));
                    arg1 = bridge.Runtime.cast(arg1, api.java.lang.Float.class);
                    block = 7; continue;
                case 6:
                    arg1 = o0;
                case 7:
                    o1 = ((api.P5.SplitDimensionPathKeyframeAnimation) self).n;
                    if (o1 == null) { block = 13; continue; }
                case 8:
                    o1 = ((api.P5.SplitDimensionPathKeyframeAnimation) self).l;
                    o1 = ((api.P5.BaseKeyframeAnimation) o1).b();
                    if (o1 == null) { block = 13; continue; }
                case 9:
                    o0 = ((api.P5.SplitDimensionPathKeyframeAnimation) self).l;
                    i9 = Float.floatToRawIntBits(((api.P5.BaseKeyframeAnimation) o0).d());
                    o0 = ((api.Z5.Keyframe) o1).h;
                    o2 = ((api.P5.SplitDimensionPathKeyframeAnimation) self).n;
                    i3 = Float.floatToRawIntBits(((api.Z5.Keyframe) o1).g);
                    if (o0 != null) { block = 11; continue; }
                case 10:
                    i4 = i3;
                    block = 12; continue;
                case 11:
                    i0 = Float.floatToRawIntBits(((api.java.lang.Float) o0).floatValue());
                    i4 = i0;
                case 12:
                    o0 = ((api.Z5.Keyframe) o1).b;
                    o5 = o0;
                    o5 = bridge.Runtime.cast(o5, api.java.lang.Float.class);
                    o0 = ((api.Z5.Keyframe) o1).c;
                    o6 = o0;
                    o6 = bridge.Runtime.cast(o6, api.java.lang.Float.class);
                    i7 = bits2;
                    i8 = bits2;
                    oA2 = ((api.Z5.LottieValueCallback) o2).b(Float.intBitsToFloat(i3), Float.intBitsToFloat(i4), o5, o6, Float.intBitsToFloat(i7), Float.intBitsToFloat(i8), Float.intBitsToFloat(i9));
                    o0 = oA2;
                    o0 = bridge.Runtime.cast(o0, api.java.lang.Float.class);
                case 13:
                    bits2 = 0;
                    oA2 = null;
                    if (arg1 != null) { block = 15; continue; }
                case 14:
                    arg1 = ((api.P5.SplitDimensionPathKeyframeAnimation) self).j;
                    o1 = ((api.P5.SplitDimensionPathKeyframeAnimation) self).i;
                    i1 = Float.floatToRawIntBits(((api.android.graphics.PointF) o1).x);
                    ((api.android.graphics.PointF) arg1).set(Float.intBitsToFloat(i1), Float.intBitsToFloat(bits2));
                    block = 16; continue;
                case 15:
                    o1 = ((api.P5.SplitDimensionPathKeyframeAnimation) self).j;
                    iA1 = Float.floatToRawIntBits(((api.java.lang.Float) arg1).floatValue());
                    ((api.android.graphics.PointF) o1).set(Float.intBitsToFloat(iA1), Float.intBitsToFloat(bits2));
                case 16:
                    if (o0 != null) { block = 18; continue; }
                case 17:
                    arg1 = ((api.P5.SplitDimensionPathKeyframeAnimation) self).j;
                    bits2 = Float.floatToRawIntBits(((api.android.graphics.PointF) arg1).x);
                    o0 = ((api.P5.SplitDimensionPathKeyframeAnimation) self).i;
                    i0 = Float.floatToRawIntBits(((api.android.graphics.PointF) o0).y);
                    ((api.android.graphics.PointF) arg1).set(Float.intBitsToFloat(bits2), Float.intBitsToFloat(i0));
                    block = 19; continue;
                case 18:
                    arg1 = ((api.P5.SplitDimensionPathKeyframeAnimation) self).j;
                    bits2 = Float.floatToRawIntBits(((api.android.graphics.PointF) arg1).x);
                    i0 = Float.floatToRawIntBits(((api.java.lang.Float) o0).floatValue());
                    ((api.android.graphics.PointF) arg1).set(Float.intBitsToFloat(bits2), Float.intBitsToFloat(i0));
                case 19:
                    arg1 = ((api.P5.SplitDimensionPathKeyframeAnimation) self).j;
                    return arg1;
            }
        }
    }

    /** r(LZ5/c;)V */
    public static void r(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        int i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.P5.SplitDimensionPathKeyframeAnimation) self).m;
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    i1 = 0;
                    o1 = null;
                    ((api.Z5.LottieValueCallback) o0).c(o1);
                case 2:
                    ((api.P5.SplitDimensionPathKeyframeAnimation) self).m = arg1;
                    if (arg1 == null) { block = 4; continue; }
                case 3:
                    ((api.Z5.LottieValueCallback) arg1).c(self);
                case 4:
                    return;
            }
        }
    }

    /** s(LZ5/c;)V */
    public static void s(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        int i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.P5.SplitDimensionPathKeyframeAnimation) self).n;
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    i1 = 0;
                    o1 = null;
                    ((api.Z5.LottieValueCallback) o0).c(o1);
                case 2:
                    ((api.P5.SplitDimensionPathKeyframeAnimation) self).n = arg1;
                    if (arg1 == null) { block = 4; continue; }
                case 3:
                    ((api.Z5.LottieValueCallback) arg1).c(self);
                case 4:
                    return;
            }
        }
    }
}
