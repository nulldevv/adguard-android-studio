package lowered.L4;

/** L4.q */
public final class q {
    /** Ljava/lang/Object; */
    public Object i;

    /** <init>(LV4/c;)V */
    public static void initialize(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        i0 = 0;
        o0 = null;
        ((api.L4.q) self).$init(arg1, o0);
        return;
    }

    /** <init>(LV4/c;Ljava/lang/Object;)V */
    public static void initialize$2(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null;
        o0 = api.java.util.Collections.emptyList();
        ((api.L4.a) self).$init(o0);
        ((api.L4.a) self).n(arg1);
        ((api.L4.q) self).i = arg2;
        return;
    }

    /** c()F */
    public static float c(Object self) throws Throwable {
        int i0 = 0;
        i0 = 0x3f800000;
        return Float.intBitsToFloat(i0);
    }

    /** h()Ljava/lang/Object; */
    public static Object h(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null;
        int i1 = 0, i2 = 0, i5 = 0, i6 = 0, i7 = 0;
        o0 = ((api.L4.a) self).e;
        o4 = ((api.L4.q) self).i;
        i5 = Float.floatToRawIntBits(((api.L4.a) self).f());
        i6 = Float.floatToRawIntBits(((api.L4.a) self).f());
        i7 = Float.floatToRawIntBits(((api.L4.a) self).f());
        i1 = 0;
        o1 = null;
        i2 = 0;
        o2 = null;
        o3 = o4;
        o0 = ((api.V4.c) o0).b(Float.intBitsToFloat(i1), Float.intBitsToFloat(i2), o3, o4, Float.intBitsToFloat(i5), Float.intBitsToFloat(i6), Float.intBitsToFloat(i7));
        return o0;
    }

    /** i(LV4/a;F)Ljava/lang/Object; */
    public static Object i(Object self, Object arg1, float arg2) throws Throwable {
        int bits2 = Float.floatToRawIntBits(arg2);
        arg1 = ((api.L4.q) self).h();
        return arg1;
    }

    /** k()V */
    public static void k(Object self) throws Throwable {
        Object o0 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.L4.a) self).e;
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    ((api.L4.a) self).$parent$k();
                case 2:
                    return;
            }
        }
    }

    /** m(F)V */
    public static void m(Object self, float arg1) throws Throwable {
        int bits1 = Float.floatToRawIntBits(arg1);
        ((api.L4.a) self).d = Float.intBitsToFloat(bits1);
        return;
    }
}
