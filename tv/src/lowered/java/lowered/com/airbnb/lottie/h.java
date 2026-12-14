package lowered.com.airbnb.lottie;

/** com.airbnb.lottie.h */
public final class h {
    /** Lcom/airbnb/lottie/M; */
    public Object a;
    /** Ljava/util/HashSet; */
    public Object b;
    /** Ljava/util/Map; */
    public Object c;
    /** Ljava/util/Map; */
    public Object d;
    /** Ljava/util/Map; */
    public Object e;
    /** Ljava/util/List; */
    public Object f;
    /** Landroidx/collection/SparseArrayCompat; */
    public Object g;
    /** Landroidx/collection/LongSparseArray; */
    public Object h;
    /** Ljava/util/List; */
    public Object i;
    /** Landroid/graphics/Rect; */
    public Object j;
    public float k;
    public float l;
    public float m;
    public boolean n;
    public int o;

    /** <init>()V */
    public static void initialize(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        ((api.java.lang.Object) self).$init();
        o0 = api.com.airbnb.lottie.M.$allocate();
        ((api.com.airbnb.lottie.M) o0).$init();
        ((api.com.airbnb.lottie.h) self).a = o0;
        o0 = api.java.util.HashSet.$allocate();
        ((api.java.util.HashSet) o0).$init();
        ((api.com.airbnb.lottie.h) self).b = o0;
        i0 = 0;
        o0 = null;
        ((api.com.airbnb.lottie.h) self).o = i0;
        return;
    }

    /** a(Ljava/lang/String;)V */
    public static void a(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        api.U4.d.c(arg1);
        o0 = ((api.com.airbnb.lottie.h) self).b;
        ((api.java.util.HashSet) o0).add(arg1);
        return;
    }

    /** b()Landroid/graphics/Rect; */
    public static Object b(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.airbnb.lottie.h) self).j;
        return o0;
    }

    /** c()Landroidx/collection/SparseArrayCompat; */
    public static Object c(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.airbnb.lottie.h) self).g;
        return o0;
    }

    /** d()F */
    public static float d(Object self) throws Throwable {
        int i0 = 0, i1 = 0;
        long l0 = 0L;
        i0 = Float.floatToRawIntBits(((api.com.airbnb.lottie.h) self).e());
        i1 = Float.floatToRawIntBits(((api.com.airbnb.lottie.h) self).m);
        i0 = Float.floatToRawIntBits(Float.intBitsToFloat(i0) / Float.intBitsToFloat(i1));
        i1 = 0x447a0000;
        i0 = Float.floatToRawIntBits(Float.intBitsToFloat(i0) * Float.intBitsToFloat(i1));
        l0 = (long) Float.intBitsToFloat(i0);
        i0 = Float.floatToRawIntBits((float) l0);
        return Float.intBitsToFloat(i0);
    }

    /** e()F */
    public static float e(Object self) throws Throwable {
        int i0 = 0, i1 = 0;
        i0 = Float.floatToRawIntBits(((api.com.airbnb.lottie.h) self).l);
        i1 = Float.floatToRawIntBits(((api.com.airbnb.lottie.h) self).k);
        i0 = Float.floatToRawIntBits(Float.intBitsToFloat(i0) - Float.intBitsToFloat(i1));
        return Float.intBitsToFloat(i0);
    }

    /** f()F */
    public static float f(Object self) throws Throwable {
        int i0 = 0;
        i0 = Float.floatToRawIntBits(((api.com.airbnb.lottie.h) self).l);
        return Float.intBitsToFloat(i0);
    }

    /** g()Ljava/util/Map; */
    public static Object g(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.airbnb.lottie.h) self).e;
        return o0;
    }

    /** h(F)F */
    public static float h(Object self, float arg1) throws Throwable {
        int bits1 = Float.floatToRawIntBits(arg1);
        int i0 = 0, i1 = 0;
        i0 = Float.floatToRawIntBits(((api.com.airbnb.lottie.h) self).k);
        i1 = Float.floatToRawIntBits(((api.com.airbnb.lottie.h) self).l);
        bits1 = Float.floatToRawIntBits(api.U4.g.i(Float.intBitsToFloat(i0), Float.intBitsToFloat(i1), Float.intBitsToFloat(bits1)));
        return Float.intBitsToFloat(bits1);
    }

    /** i()F */
    public static float i(Object self) throws Throwable {
        int i0 = 0;
        i0 = Float.floatToRawIntBits(((api.com.airbnb.lottie.h) self).m);
        return Float.intBitsToFloat(i0);
    }

    /** j()Ljava/util/Map; */
    public static Object j(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.airbnb.lottie.h) self).d;
        return o0;
    }

    /** k()Ljava/util/List; */
    public static Object k(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.airbnb.lottie.h) self).i;
        return o0;
    }

    /** l(Ljava/lang/String;)LN4/h; */
    public static Object l(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i0 = 0, i1 = 0, i3 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.airbnb.lottie.h) self).f;
                    i0 = ((api.java.util.List) o0).size();
                    i1 = 0;
                    o1 = null;
                case 1:
                    if (i1 >= i0) { block = 5; continue; }
                case 2:
                    o2 = ((api.com.airbnb.lottie.h) self).f;
                    o2 = ((api.java.util.List) o2).get(i1);
                    o2 = bridge.Runtime.cast(o2, api.N4.h.class);
                    i3 = ((api.N4.h) o2).a(arg1);
                    if (i3 == 0) { block = 4; continue; }
                case 3:
                    return o2;
                case 4:
                    i1 = i1 + 1;
                    block = 1; continue;
                case 5:
                    iA1 = 0;
                    arg1 = null;
                    return arg1;
            }
        }
    }

    /** m()I */
    public static int m(Object self) throws Throwable {
        int i0 = 0;
        i0 = ((api.com.airbnb.lottie.h) self).o;
        return i0;
    }

    /** n()Lcom/airbnb/lottie/M; */
    public static Object n(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.airbnb.lottie.h) self).a;
        return o0;
    }

    /** o(Ljava/lang/String;)Ljava/util/List; */
    public static Object o(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.airbnb.lottie.h) self).c;
        arg1 = ((api.java.util.Map) o0).get(arg1);
        arg1 = bridge.Runtime.cast(arg1, api.java.util.List.class);
        return arg1;
    }

    /** p()F */
    public static float p(Object self) throws Throwable {
        int i0 = 0;
        i0 = Float.floatToRawIntBits(((api.com.airbnb.lottie.h) self).k);
        return Float.intBitsToFloat(i0);
    }

    /** q()Z */
    public static int q(Object self) throws Throwable {
        int i0 = 0;
        i0 = ((api.com.airbnb.lottie.h) self).n;
        return i0;
    }

    /** r(I)V */
    public static void r(Object self, int arg1) throws Throwable {
        int i0 = 0;
        i0 = ((api.com.airbnb.lottie.h) self).o;
        i0 = i0 + arg1;
        ((api.com.airbnb.lottie.h) self).o = i0;
        return;
    }

    /** s(Landroid/graphics/Rect;FFFLjava/util/List;Landroidx/collection/LongSparseArray;Ljava/util/Map;Ljava/util/Map;Landroidx/collection/SparseArrayCompat;Ljava/util/Map;Ljava/util/List;)V */
    public static void s(Object self, Object arg1, float arg2, float arg3, float arg4, Object arg5, Object arg6, Object arg7, Object arg8, Object arg9, Object arg10, Object arg11) throws Throwable {
        int bits2 = Float.floatToRawIntBits(arg2);
        int bits3 = Float.floatToRawIntBits(arg3);
        int bits4 = Float.floatToRawIntBits(arg4);
        ((api.com.airbnb.lottie.h) self).j = arg1;
        ((api.com.airbnb.lottie.h) self).k = Float.intBitsToFloat(bits2);
        ((api.com.airbnb.lottie.h) self).l = Float.intBitsToFloat(bits3);
        ((api.com.airbnb.lottie.h) self).m = Float.intBitsToFloat(bits4);
        ((api.com.airbnb.lottie.h) self).i = arg5;
        ((api.com.airbnb.lottie.h) self).h = arg6;
        ((api.com.airbnb.lottie.h) self).c = arg7;
        ((api.com.airbnb.lottie.h) self).d = arg8;
        ((api.com.airbnb.lottie.h) self).g = arg9;
        ((api.com.airbnb.lottie.h) self).e = arg10;
        ((api.com.airbnb.lottie.h) self).f = arg11;
        return;
    }

    /** t(J)LQ4/e; */
    public static Object t(Object self, long arg1) throws Throwable {
        Object o0 = null, oA1 = null;
        o0 = ((api.com.airbnb.lottie.h) self).h;
        oA1 = ((api.androidx.collection.LongSparseArray) o0).get(arg1);
        oA1 = bridge.Runtime.cast(oA1, api.Q4.e.class);
        return oA1;
    }

    /** toString()Ljava/lang/String; */
    public static Object $toString(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null;
        int i2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.java.lang.StringBuilder.$allocate();
                    o1 = "LottieComposition:\n";
                    ((api.java.lang.StringBuilder) o0).$init$2(o1);
                    o1 = ((api.com.airbnb.lottie.h) self).i;
                    o1 = ((api.java.util.List) o1).iterator();
                case 1:
                    i2 = ((api.java.util.Iterator) o1).hasNext();
                    if (i2 == 0) { block = 3; continue; }
                case 2:
                    o2 = ((api.java.util.Iterator) o1).next();
                    o2 = bridge.Runtime.cast(o2, api.Q4.e.class);
                    o3 = "\t";
                    o2 = ((api.Q4.e) o2).y(o3);
                    ((api.java.lang.StringBuilder) o0).append(o2);
                    block = 1; continue;
                case 3:
                    o0 = ((api.java.lang.StringBuilder) o0).$toString();
                    return o0;
            }
        }
    }

    /** u(Z)V */
    public static void u(Object self, int arg1) throws Throwable {
        ((api.com.airbnb.lottie.h) self).n = arg1;
        return;
    }

    /** v(Z)V */
    public static void v(Object self, int arg1) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.airbnb.lottie.h) self).a;
        ((api.com.airbnb.lottie.M) o0).b(arg1);
        return;
    }
}
