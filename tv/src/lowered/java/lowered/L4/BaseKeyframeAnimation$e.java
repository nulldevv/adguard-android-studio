package lowered.L4;

/** BaseKeyframeAnimation.java (L4.a$e) */
public final class BaseKeyframeAnimation$e {
    /** Ljava/util/List; */
    public Object a;
    /** LV4/a; */
    public Object b;
    /** LV4/a; */
    public Object c;
    public float d;

    /** <init>(Ljava/util/List;)V */
    public static void initialize(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int i0 = 0, iA1 = 0;
        ((api.java.lang.Object) self).$init();
        i0 = 0;
        o0 = null;
        ((api.L4.BaseKeyframeAnimation$e) self).c = o0;
        i0 = -1082130432;
        ((api.L4.BaseKeyframeAnimation$e) self).d = Float.intBitsToFloat(i0);
        ((api.L4.BaseKeyframeAnimation$e) self).a = arg1;
        iA1 = 0;
        arg1 = null;
        arg1 = ((api.L4.BaseKeyframeAnimation$e) self).f(Float.intBitsToFloat(iA1));
        ((api.L4.BaseKeyframeAnimation$e) self).b = arg1;
        return;
    }

    /** a(F)Z */
    public static int a(Object self, float arg1) throws Throwable {
        int bits1 = Float.floatToRawIntBits(arg1);
        Object o0 = null, o1 = null, oA1 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.L4.BaseKeyframeAnimation$e) self).c;
                    o1 = ((api.L4.BaseKeyframeAnimation$e) self).b;
                    if (o0 != o1) { block = 3; continue; }
                case 1:
                    i0 = Float.floatToRawIntBits(((api.L4.BaseKeyframeAnimation$e) self).d);
                    i0 = bridge.Runtime.cmpl(Float.intBitsToFloat(i0), Float.intBitsToFloat(bits1));
                    if (i0 != 0) { block = 3; continue; }
                case 2:
                    bits1 = 1;
                    return bits1;
                case 3:
                    ((api.L4.BaseKeyframeAnimation$e) self).c = o1;
                    ((api.L4.BaseKeyframeAnimation$e) self).d = Float.intBitsToFloat(bits1);
                    bits1 = 0;
                    oA1 = null;
                    return bits1;
            }
        }
    }

    /** b()LV4/a; */
    public static Object b(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.L4.BaseKeyframeAnimation$e) self).b;
        return o0;
    }

    /** c(F)Z */
    public static int c(Object self, float arg1) throws Throwable {
        int bits1 = Float.floatToRawIntBits(arg1);
        Object o0 = null, oA1 = null;
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.L4.BaseKeyframeAnimation$e) self).b;
                    i0 = ((api.V4.Keyframe) o0).a(Float.intBitsToFloat(bits1));
                    i1 = 1;
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    oA1 = ((api.L4.BaseKeyframeAnimation$e) self).b;
                    bits1 = ((api.V4.Keyframe) oA1).h();
                    bits1 = bits1 ^ i1;
                    return bits1;
                case 2:
                    oA1 = ((api.L4.BaseKeyframeAnimation$e) self).f(Float.intBitsToFloat(bits1));
                    ((api.L4.BaseKeyframeAnimation$e) self).b = oA1;
                    return i1;
            }
        }
    }

    /** d()F */
    public static float d(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0, i1 = 0;
        o0 = ((api.L4.BaseKeyframeAnimation$e) self).a;
        i1 = ((api.java.util.List) o0).size();
        i1 = i1 + -1;
        o0 = ((api.java.util.List) o0).get(i1);
        o0 = bridge.Runtime.cast(o0, api.V4.Keyframe.class);
        i0 = Float.floatToRawIntBits(((api.V4.Keyframe) o0).b());
        return Float.intBitsToFloat(i0);
    }

    /** e()F */
    public static float e(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0, i1 = 0;
        o0 = ((api.L4.BaseKeyframeAnimation$e) self).a;
        i1 = 0;
        o1 = null;
        o0 = ((api.java.util.List) o0).get(i1);
        o0 = bridge.Runtime.cast(o0, api.V4.Keyframe.class);
        i0 = Float.floatToRawIntBits(((api.V4.Keyframe) o0).e());
        return Float.intBitsToFloat(i0);
    }

    /** f(F)LV4/a; */
    public static Object f(Object self, float arg1) throws Throwable {
        int bits1 = Float.floatToRawIntBits(arg1);
        Object o0 = null, o1 = null, o3 = null, oA1 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.L4.BaseKeyframeAnimation$e) self).a;
                    i1 = ((api.java.util.List) o0).size();
                    i2 = 1;
                    i1 = i1 - i2;
                    o0 = ((api.java.util.List) o0).get(i1);
                    o0 = bridge.Runtime.cast(o0, api.V4.Keyframe.class);
                    i1 = Float.floatToRawIntBits(((api.V4.Keyframe) o0).e());
                    i1 = bridge.Runtime.cmpl(Float.intBitsToFloat(bits1), Float.intBitsToFloat(i1));
                    if (i1 < 0) { block = 2; continue; }
                case 1:
                    return o0;
                case 2:
                    o0 = ((api.L4.BaseKeyframeAnimation$e) self).a;
                    i0 = ((api.java.util.List) o0).size();
                    i0 = i0 + -2;
                case 3:
                    if (i0 < i2) { block = 9; continue; }
                case 4:
                    o1 = ((api.L4.BaseKeyframeAnimation$e) self).a;
                    o1 = ((api.java.util.List) o1).get(i0);
                    o1 = bridge.Runtime.cast(o1, api.V4.Keyframe.class);
                    o3 = ((api.L4.BaseKeyframeAnimation$e) self).b;
                    if (o3 != o1) { block = 6; continue; }
                case 5:
                    block = 8; continue;
                case 6:
                    i3 = ((api.V4.Keyframe) o1).a(Float.intBitsToFloat(bits1));
                    if (i3 == 0) { block = 8; continue; }
                case 7:
                    return o1;
                case 8:
                    i0 = i0 + -1;
                    block = 3; continue;
                case 9:
                    oA1 = ((api.L4.BaseKeyframeAnimation$e) self).a;
                    i0 = 0;
                    o0 = null;
                    oA1 = ((api.java.util.List) oA1).get(i0);
                    oA1 = bridge.Runtime.cast(oA1, api.V4.Keyframe.class);
                    return oA1;
            }
        }
    }

    /** isEmpty()Z */
    public static int isEmpty(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        i0 = 0;
        o0 = null;
        return i0;
    }
}
