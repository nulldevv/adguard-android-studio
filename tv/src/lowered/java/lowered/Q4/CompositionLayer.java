package lowered.Q4;

/** CompositionLayer.java (Q4.c) */
public final class CompositionLayer {
    /** LL4/a; */
    public Object D;
    /** Ljava/util/List; */
    public Object E;
    /** Landroid/graphics/RectF; */
    public Object F;
    /** Landroid/graphics/RectF; */
    public Object G;
    /** Landroid/graphics/Paint; */
    public Object H;
    public boolean I;

    /** <init>(Lcom/airbnb/lottie/D;LQ4/e;Ljava/util/List;Lcom/airbnb/lottie/h;)V */
    public static void initialize(Object self, Object arg1, Object arg2, Object arg3, Object arg4) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null, o7 = null;
        int i0 = 0, i1 = 0, i2 = 0, i4 = 0, i5 = 0, iA1 = 0;
        long l7 = 0L, lA3 = 0L;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    ((api.Q4.BaseLayer) self).$init(arg1, arg2);
                    o0 = api.java.util.ArrayList.$allocate();
                    ((api.java.util.ArrayList) o0).$init();
                    ((api.Q4.CompositionLayer) self).E = o0;
                    o0 = api.android.graphics.RectF.$allocate();
                    ((api.android.graphics.RectF) o0).$init();
                    ((api.Q4.CompositionLayer) self).F = o0;
                    o0 = api.android.graphics.RectF.$allocate();
                    ((api.android.graphics.RectF) o0).$init();
                    ((api.Q4.CompositionLayer) self).G = o0;
                    o0 = api.android.graphics.Paint.$allocate();
                    ((api.android.graphics.Paint) o0).$init();
                    ((api.Q4.CompositionLayer) self).H = o0;
                    i0 = 1;
                    ((api.Q4.CompositionLayer) self).I = i0;
                    arg2 = ((api.Q4.Layer) arg2).u();
                    i1 = 0;
                    o1 = null;
                    if (arg2 == null) { block = 2; continue; }
                case 1:
                    arg2 = ((api.O4.AnimatableFloatValue) arg2).m();
                    ((api.Q4.CompositionLayer) self).D = arg2;
                    ((api.Q4.BaseLayer) self).i(arg2);
                    arg2 = ((api.Q4.CompositionLayer) self).D;
                    ((api.L4.BaseKeyframeAnimation) arg2).a(self);
                    block = 3; continue;
                case 2:
                    ((api.Q4.CompositionLayer) self).D = o1;
                case 3:
                    arg2 = api.androidx.collection.LongSparseArray.$allocate();
                    o2 = ((api.com.airbnb.lottie.LottieComposition) arg4).k();
                    i2 = ((api.java.util.List) o2).size();
                    ((api.androidx.collection.LongSparseArray) arg2).$init(i2);
                    i2 = ((api.java.util.List) arg3).size();
                    i2 = i2 - i0;
                    o3 = o1;
                case 4:
                    i4 = 0;
                    o4 = null;
                    if (i2 < 0) { block = 14; continue; }
                case 5:
                    o5 = ((api.java.util.List) arg3).get(i2);
                    o5 = bridge.Runtime.cast(o5, api.Q4.Layer.class);
                    o6 = api.Q4.BaseLayer.u(self, o5, arg1, arg4);
                    if (o6 != null) { block = 7; continue; }
                case 6:
                    block = 13; continue;
                case 7:
                    o7 = ((api.Q4.BaseLayer) o6).y();
                    l7 = ((api.Q4.Layer) o7).d();
                    ((api.androidx.collection.LongSparseArray) arg2).put(l7, o6);
                    if (o3 == null) { block = 9; continue; }
                case 8:
                    ((api.Q4.BaseLayer) o3).I(o6);
                    o3 = o1;
                    block = 13; continue;
                case 9:
                    o7 = ((api.Q4.CompositionLayer) self).E;
                    ((api.java.util.List) o7).add(i4, o6);
                    o4 = api.Q4.CompositionLayer$a.a;
                    o5 = ((api.Q4.Layer) o5).h();
                    i5 = ((api.java.lang.Enum) o5).ordinal();
                    i4 = ((int[]) o4)[i5];
                    if (i4 == i0) { block = 12; continue; }
                case 10:
                    i5 = 2;
                    if (i4 == i5) { block = 12; continue; }
                case 11:
                    block = 13; continue;
                case 12:
                    o3 = o6;
                case 13:
                    i2 = i2 + -1;
                    block = 4; continue;
                case 14:
                    iA1 = ((api.androidx.collection.LongSparseArray) arg2).size();
                    if (i4 >= iA1) { block = 20; continue; }
                case 15:
                    lA3 = ((api.androidx.collection.LongSparseArray) arg2).keyAt(i4);
                    arg1 = ((api.androidx.collection.LongSparseArray) arg2).get(lA3);
                    arg1 = bridge.Runtime.cast(arg1, api.Q4.BaseLayer.class);
                    if (arg1 != null) { block = 17; continue; }
                case 16:
                    block = 19; continue;
                case 17:
                    arg3 = ((api.Q4.BaseLayer) arg1).y();
                    lA3 = ((api.Q4.Layer) arg3).j();
                    arg3 = ((api.androidx.collection.LongSparseArray) arg2).get(lA3);
                    arg3 = bridge.Runtime.cast(arg3, api.Q4.BaseLayer.class);
                    if (arg3 == null) { block = 19; continue; }
                case 18:
                    ((api.Q4.BaseLayer) arg1).K(arg3);
                case 19:
                    i4 = i4 + 1;
                    block = 14; continue;
                case 20:
                    return;
            }
        }
    }

    /** H(LN4/e;ILjava/util/List;LN4/e;)V */
    public static void H(Object self, Object arg1, int arg2, Object arg3, Object arg4) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = 0;
                    o0 = null;
                case 1:
                    o1 = ((api.Q4.CompositionLayer) self).E;
                    i1 = ((api.java.util.List) o1).size();
                    if (i0 >= i1) { block = 3; continue; }
                case 2:
                    o1 = ((api.Q4.CompositionLayer) self).E;
                    o1 = ((api.java.util.List) o1).get(i0);
                    o1 = bridge.Runtime.cast(o1, api.Q4.BaseLayer.class);
                    ((api.Q4.BaseLayer) o1).c(arg1, arg2, arg3, arg4);
                    i0 = i0 + 1;
                    block = 1; continue;
                case 3:
                    return;
            }
        }
    }

    /** J(Z)V */
    public static void J(Object self, int arg1) throws Throwable {
        Object o0 = null, o1 = null;
        int i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    ((api.Q4.BaseLayer) self).$parent$J(arg1);
                    o0 = ((api.Q4.CompositionLayer) self).E;
                    o0 = ((api.java.util.List) o0).iterator();
                case 1:
                    i1 = ((api.java.util.Iterator) o0).hasNext();
                    if (i1 == 0) { block = 3; continue; }
                case 2:
                    o1 = ((api.java.util.Iterator) o0).next();
                    o1 = bridge.Runtime.cast(o1, api.Q4.BaseLayer.class);
                    ((api.Q4.BaseLayer) o1).J(arg1);
                    block = 1; continue;
                case 3:
                    return;
            }
        }
    }

    /** L(F)V */
    public static void L(Object self, float arg1) throws Throwable {
        int bits1 = Float.floatToRawIntBits(arg1);
        Object o0 = null, o1 = null, o2 = null, oA1 = null;
        int i0 = 0, i1 = 0, i2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    ((api.Q4.BaseLayer) self).$parent$L(Float.intBitsToFloat(bits1));
                    o0 = ((api.Q4.CompositionLayer) self).D;
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    oA1 = ((api.Q4.BaseLayer) self).p;
                    oA1 = ((api.com.airbnb.lottie.LottieDrawable) oA1).G();
                    bits1 = Float.floatToRawIntBits(((api.com.airbnb.lottie.LottieComposition) oA1).e());
                    i0 = 0x3c23d70a;
                    bits1 = Float.floatToRawIntBits(Float.intBitsToFloat(bits1) + Float.intBitsToFloat(i0));
                    o0 = ((api.Q4.BaseLayer) self).q;
                    o0 = ((api.Q4.Layer) o0).b();
                    i0 = Float.floatToRawIntBits(((api.com.airbnb.lottie.LottieComposition) o0).p());
                    o1 = ((api.Q4.CompositionLayer) self).D;
                    o1 = ((api.L4.BaseKeyframeAnimation) o1).h();
                    o1 = bridge.Runtime.cast(o1, api.java.lang.Float.class);
                    i1 = Float.floatToRawIntBits(((api.java.lang.Float) o1).floatValue());
                    o2 = ((api.Q4.BaseLayer) self).q;
                    o2 = ((api.Q4.Layer) o2).b();
                    i2 = Float.floatToRawIntBits(((api.com.airbnb.lottie.LottieComposition) o2).i());
                    i1 = Float.floatToRawIntBits(Float.intBitsToFloat(i1) * Float.intBitsToFloat(i2));
                    i1 = Float.floatToRawIntBits(Float.intBitsToFloat(i1) - Float.intBitsToFloat(i0));
                    bits1 = Float.floatToRawIntBits(Float.intBitsToFloat(i1) / Float.intBitsToFloat(bits1));
                case 2:
                    o0 = ((api.Q4.CompositionLayer) self).D;
                    if (o0 != null) { block = 4; continue; }
                case 3:
                    o0 = ((api.Q4.BaseLayer) self).q;
                    i0 = Float.floatToRawIntBits(((api.Q4.Layer) o0).r());
                    bits1 = Float.floatToRawIntBits(Float.intBitsToFloat(bits1) - Float.intBitsToFloat(i0));
                case 4:
                    o0 = ((api.Q4.BaseLayer) self).q;
                    i0 = Float.floatToRawIntBits(((api.Q4.Layer) o0).v());
                    i1 = 0;
                    o1 = null;
                    i0 = bridge.Runtime.cmpl(Float.intBitsToFloat(i0), Float.intBitsToFloat(i1));
                    if (i0 == 0) { block = 7; continue; }
                case 5:
                    o0 = ((api.Q4.BaseLayer) self).q;
                    o0 = ((api.Q4.Layer) o0).i();
                    o1 = "__container";
                    i0 = ((api.java.lang.String) o1).$equals(o0);
                    if (i0 != 0) { block = 7; continue; }
                case 6:
                    o0 = ((api.Q4.BaseLayer) self).q;
                    i0 = Float.floatToRawIntBits(((api.Q4.Layer) o0).v());
                    bits1 = Float.floatToRawIntBits(Float.intBitsToFloat(bits1) / Float.intBitsToFloat(i0));
                case 7:
                    o0 = ((api.Q4.CompositionLayer) self).E;
                    i0 = ((api.java.util.List) o0).size();
                    i0 = i0 + -1;
                case 8:
                    if (i0 < 0) { block = 10; continue; }
                case 9:
                    o1 = ((api.Q4.CompositionLayer) self).E;
                    o1 = ((api.java.util.List) o1).get(i0);
                    o1 = bridge.Runtime.cast(o1, api.Q4.BaseLayer.class);
                    ((api.Q4.BaseLayer) o1).L(Float.intBitsToFloat(bits1));
                    i0 = i0 + -1;
                    block = 8; continue;
                case 10:
                    return;
            }
        }
    }

    /** O(Z)V */
    public static void O(Object self, int arg1) throws Throwable {
        ((api.Q4.CompositionLayer) self).I = arg1;
        return;
    }

    /** e(Landroid/graphics/RectF;Landroid/graphics/Matrix;Z)V */
    public static void e(Object self, Object arg1, Object arg2, int arg3) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i1 = 0, iA2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    ((api.Q4.BaseLayer) self).$parent$e(arg1, arg2, arg3);
                    arg2 = ((api.Q4.CompositionLayer) self).E;
                    iA2 = ((api.java.util.List) arg2).size();
                    arg3 = 1;
                    iA2 = iA2 - arg3;
                case 1:
                    if (iA2 < 0) { block = 3; continue; }
                case 2:
                    o0 = ((api.Q4.CompositionLayer) self).F;
                    i1 = 0;
                    o1 = null;
                    ((api.android.graphics.RectF) o0).set(Float.intBitsToFloat(i1), Float.intBitsToFloat(i1), Float.intBitsToFloat(i1), Float.intBitsToFloat(i1));
                    o0 = ((api.Q4.CompositionLayer) self).E;
                    o0 = ((api.java.util.List) o0).get(iA2);
                    o0 = bridge.Runtime.cast(o0, api.Q4.BaseLayer.class);
                    o1 = ((api.Q4.CompositionLayer) self).F;
                    o2 = ((api.Q4.BaseLayer) self).o;
                    ((api.Q4.BaseLayer) o0).e(o1, o2, arg3);
                    o0 = ((api.Q4.CompositionLayer) self).F;
                    ((api.android.graphics.RectF) arg1).union(o0);
                    iA2 = iA2 + -1;
                    block = 1; continue;
                case 3:
                    return;
            }
        }
    }

    /** g(Ljava/lang/Object;LV4/c;)V */
    public static void g(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null;
        int iA2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    ((api.Q4.BaseLayer) self).$parent$g(arg1, arg2);
                    o0 = api.com.airbnb.lottie.LottieProperty.E;
                    if (arg1 != o0) { block = 5; continue; }
                case 1:
                    if (arg2 != null) { block = 4; continue; }
                case 2:
                    arg1 = ((api.Q4.CompositionLayer) self).D;
                    if (arg1 == null) { block = 5; continue; }
                case 3:
                    iA2 = 0;
                    arg2 = null;
                    ((api.L4.BaseKeyframeAnimation) arg1).n(arg2);
                    block = 5; continue;
                case 4:
                    arg1 = api.L4.ValueCallbackKeyframeAnimation.$allocate();
                    ((api.L4.ValueCallbackKeyframeAnimation) arg1).$init(arg2);
                    ((api.Q4.CompositionLayer) self).D = arg1;
                    ((api.L4.BaseKeyframeAnimation) arg1).a(self);
                    arg1 = ((api.Q4.CompositionLayer) self).D;
                    ((api.Q4.BaseLayer) self).i(arg1);
                case 5:
                    return;
            }
        }
    }

    /** t(Landroid/graphics/Canvas;Landroid/graphics/Matrix;I)V */
    public static void t(Object self, Object arg1, Object arg2, int arg3) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null;
        int i1 = 0, i2 = 0, i3 = 0, i4 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "CompositionLayer#draw";
                    api.com.airbnb.lottie.c.a(o0);
                    o1 = ((api.Q4.CompositionLayer) self).G;
                    o2 = ((api.Q4.BaseLayer) self).q;
                    i2 = ((api.Q4.Layer) o2).l();
                    i2 = Float.floatToRawIntBits((float) i2);
                    o3 = ((api.Q4.BaseLayer) self).q;
                    i3 = ((api.Q4.Layer) o3).k();
                    i3 = Float.floatToRawIntBits((float) i3);
                    i4 = 0;
                    o4 = null;
                    ((api.android.graphics.RectF) o1).set(Float.intBitsToFloat(i4), Float.intBitsToFloat(i4), Float.intBitsToFloat(i2), Float.intBitsToFloat(i3));
                    o1 = ((api.Q4.CompositionLayer) self).G;
                    ((api.android.graphics.Matrix) arg2).mapRect(o1);
                    o1 = ((api.Q4.BaseLayer) self).p;
                    i1 = ((api.com.airbnb.lottie.LottieDrawable) o1).b0();
                    i2 = 255;
                    i3 = 1;
                    if (i1 == 0) { block = 4; continue; }
                case 1:
                    o1 = ((api.Q4.CompositionLayer) self).E;
                    i1 = ((api.java.util.List) o1).size();
                    if (i1 <= i3) { block = 4; continue; }
                case 2:
                    if (arg3 == i2) { block = 4; continue; }
                case 3:
                    i1 = i3;
                    block = 5; continue;
                case 4:
                    i1 = 0;
                    o1 = null;
                case 5:
                    if (i1 == 0) { block = 7; continue; }
                case 6:
                    o4 = ((api.Q4.CompositionLayer) self).H;
                    ((api.android.graphics.Paint) o4).setAlpha(arg3);
                    o4 = ((api.Q4.CompositionLayer) self).G;
                    o5 = ((api.Q4.CompositionLayer) self).H;
                    api.U4.Utils.m(arg1, o4, o5);
                    block = 8; continue;
                case 7:
                    ((api.android.graphics.Canvas) arg1).save();
                case 8:
                    if (i1 == 0) { block = 10; continue; }
                case 9:
                    arg3 = i2;
                case 10:
                    o1 = ((api.Q4.CompositionLayer) self).E;
                    i1 = ((api.java.util.List) o1).size();
                    i1 = i1 - i3;
                case 11:
                    if (i1 < 0) { block = 19; continue; }
                case 12:
                    i2 = ((api.Q4.CompositionLayer) self).I;
                    if (i2 != 0) { block = 15; continue; }
                case 13:
                    o2 = ((api.Q4.BaseLayer) self).q;
                    o2 = ((api.Q4.Layer) o2).i();
                    o3 = "__container";
                    i2 = ((api.java.lang.String) o3).$equals(o2);
                    if (i2 == 0) { block = 15; continue; }
                case 14:
                    block = 17; continue;
                case 15:
                    o2 = ((api.Q4.CompositionLayer) self).G;
                    i2 = ((api.android.graphics.RectF) o2).isEmpty();
                    if (i2 != 0) { block = 17; continue; }
                case 16:
                    o2 = ((api.Q4.CompositionLayer) self).G;
                    i2 = ((api.android.graphics.Canvas) arg1).clipRect(o2);
                    if (i2 == 0) { block = 18; continue; }
                case 17:
                    o2 = ((api.Q4.CompositionLayer) self).E;
                    o2 = ((api.java.util.List) o2).get(i1);
                    o2 = bridge.Runtime.cast(o2, api.Q4.BaseLayer.class);
                    ((api.Q4.BaseLayer) o2).h(arg1, arg2, arg3);
                case 18:
                    i1 = i1 + -1;
                    block = 11; continue;
                case 19:
                    ((api.android.graphics.Canvas) arg1).restore();
                    api.com.airbnb.lottie.c.b(o0);
                    return;
            }
        }
    }
}
