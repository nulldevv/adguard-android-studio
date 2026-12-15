package lowered.O5;

/** PolystarContent.java (O5.n) */
public final class PolystarContent {
    /** Landroid/graphics/Path; */
    public Object a;
    public String b;
    /** Lcom/airbnb/lottie/D; */
    public Object c;
    /** LT5/j$a; */
    public Object d;
    public boolean e;
    public boolean f;
    /** LP5/a; */
    public Object g;
    /** LP5/a; */
    public Object h;
    /** LP5/a; */
    public Object i;
    /** LP5/a; */
    public Object j;
    /** LP5/a; */
    public Object k;
    /** LP5/a; */
    public Object l;
    /** LP5/a; */
    public Object m;
    /** LO5/b; */
    public Object n;
    public boolean o;

    /** <init>(Lcom/airbnb/lottie/D;LU5/b;LT5/j;)V */
    public static void initialize(Object self, Object arg1, Object arg2, Object arg3) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null;
        int i0 = 0, iA3 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    ((api.java.lang.Object) self).$init();
                    o0 = api.android.graphics.Path.$allocate();
                    ((api.android.graphics.Path) o0).$init();
                    ((api.O5.PolystarContent) self).a = o0;
                    o0 = api.O5.CompoundTrimPathContent.$allocate();
                    ((api.O5.CompoundTrimPathContent) o0).$init();
                    ((api.O5.PolystarContent) self).n = o0;
                    ((api.O5.PolystarContent) self).c = arg1;
                    arg1 = ((api.T5.PolystarShape) arg3).d();
                    ((api.O5.PolystarContent) self).b = arg1;
                    arg1 = ((api.T5.PolystarShape) arg3).j();
                    ((api.O5.PolystarContent) self).d = arg1;
                    i0 = ((api.T5.PolystarShape) arg3).k();
                    ((api.O5.PolystarContent) self).e = i0;
                    i0 = ((api.T5.PolystarShape) arg3).l();
                    ((api.O5.PolystarContent) self).f = i0;
                    o0 = ((api.T5.PolystarShape) arg3).g();
                    o0 = ((api.S5.AnimatableFloatValue) o0).m();
                    ((api.O5.PolystarContent) self).g = o0;
                    o1 = ((api.T5.PolystarShape) arg3).h();
                    o1 = ((api.S5.AnimatableValue) o1).m();
                    ((api.O5.PolystarContent) self).h = o1;
                    o2 = ((api.T5.PolystarShape) arg3).i();
                    o2 = ((api.S5.AnimatableFloatValue) o2).m();
                    ((api.O5.PolystarContent) self).i = o2;
                    o3 = ((api.T5.PolystarShape) arg3).e();
                    o3 = ((api.S5.AnimatableFloatValue) o3).m();
                    ((api.O5.PolystarContent) self).k = o3;
                    o4 = ((api.T5.PolystarShape) arg3).f();
                    o4 = ((api.S5.AnimatableFloatValue) o4).m();
                    ((api.O5.PolystarContent) self).m = o4;
                    o5 = api.T5.PolystarShape$a.STAR;
                    if (arg1 != o5) { block = 2; continue; }
                case 1:
                    o6 = ((api.T5.PolystarShape) arg3).b();
                    o6 = ((api.S5.AnimatableFloatValue) o6).m();
                    ((api.O5.PolystarContent) self).j = o6;
                    arg3 = ((api.T5.PolystarShape) arg3).c();
                    arg3 = ((api.S5.AnimatableFloatValue) arg3).m();
                    ((api.O5.PolystarContent) self).l = arg3;
                    block = 3; continue;
                case 2:
                    iA3 = 0;
                    arg3 = null;
                    ((api.O5.PolystarContent) self).j = arg3;
                    ((api.O5.PolystarContent) self).l = arg3;
                case 3:
                    ((api.U5.BaseLayer) arg2).i(o0);
                    ((api.U5.BaseLayer) arg2).i(o1);
                    ((api.U5.BaseLayer) arg2).i(o2);
                    ((api.U5.BaseLayer) arg2).i(o3);
                    ((api.U5.BaseLayer) arg2).i(o4);
                    if (arg1 != o5) { block = 5; continue; }
                case 4:
                    arg3 = ((api.O5.PolystarContent) self).j;
                    ((api.U5.BaseLayer) arg2).i(arg3);
                    arg3 = ((api.O5.PolystarContent) self).l;
                    ((api.U5.BaseLayer) arg2).i(arg3);
                case 5:
                    ((api.P5.BaseKeyframeAnimation) o0).a(self);
                    ((api.P5.BaseKeyframeAnimation) o1).a(self);
                    ((api.P5.BaseKeyframeAnimation) o2).a(self);
                    ((api.P5.BaseKeyframeAnimation) o3).a(self);
                    ((api.P5.BaseKeyframeAnimation) o4).a(self);
                    if (arg1 != o5) { block = 7; continue; }
                case 6:
                    arg1 = ((api.O5.PolystarContent) self).j;
                    ((api.P5.BaseKeyframeAnimation) arg1).a(self);
                    arg1 = ((api.O5.PolystarContent) self).l;
                    ((api.P5.BaseKeyframeAnimation) arg1).a(self);
                case 7:
                    return;
            }
        }
    }

    /** j()V */
    public static void j(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        i0 = 0;
        o0 = null;
        ((api.O5.PolystarContent) self).o = i0;
        o0 = ((api.O5.PolystarContent) self).c;
        ((api.com.airbnb.lottie.LottieDrawable) o0).invalidateSelf();
        return;
    }

    /** a()V */
    public static void a(Object self) throws Throwable {
        ((api.O5.PolystarContent) self).j();
        return;
    }

    /** b(Ljava/util/List;Ljava/util/List;)V */
    public static void b(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i0 = 0, i1 = 0, iA2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    iA2 = 0;
                    arg2 = null;
                case 1:
                    i0 = ((api.java.util.List) arg1).size();
                    if (iA2 >= i0) { block = 6; continue; }
                case 2:
                    o0 = ((api.java.util.List) arg1).get(iA2);
                    o0 = bridge.Runtime.cast(o0, api.O5.Content.class);
                    i1 = (o0 instanceof api.O5.TrimPathContent ? 1 : 0);
                    if (i1 == 0) { block = 5; continue; }
                case 3:
                    o0 = bridge.Runtime.cast(o0, api.O5.TrimPathContent.class);
                    o1 = ((api.O5.TrimPathContent) o0).j();
                    o2 = api.T5.ShapeTrimPath$a.SIMULTANEOUSLY;
                    if (o1 != o2) { block = 5; continue; }
                case 4:
                    o1 = ((api.O5.PolystarContent) self).n;
                    ((api.O5.CompoundTrimPathContent) o1).a(o0);
                    ((api.O5.TrimPathContent) o0).c(self);
                case 5:
                    iA2 = iA2 + 1;
                    block = 1; continue;
                case 6:
                    return;
            }
        }
    }

    /** c(LR5/e;ILjava/util/List;LR5/e;)V */
    public static void c(Object self, Object arg1, int arg2, Object arg3, Object arg4) throws Throwable {
        api.Y5.MiscUtils.k(arg1, arg2, arg3, arg4, self);
        return;
    }

    /** f()V */
    public static void f(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o5 = null, o6 = null, o7 = null, o8 = null, o12 = null, o16 = null;
        int i1 = 0, i2 = 0, i3 = 0, i4 = 0, i5 = 0, i6 = 0, i7 = 0, i8 = 0, i9 = 0, i10 = 0, i11 = 0, i12 = 0, i14 = 0, i17 = 0, i18 = 0, i19 = 0, i20 = 0, i21 = 0, i22 = 0;
        long l1 = 0L, l2 = 0L, l4 = 0L, l6 = 0L, l8 = 0L, l10 = 0L, l11 = 0L, l12 = 0L, l14 = 0L, l15 = 0L, l23 = 0L, l25 = 0L, l27 = 0L, l29 = 0L;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = self;
                    o1 = ((api.O5.PolystarContent) o0).g;
                    o1 = ((api.P5.BaseKeyframeAnimation) o1).h();
                    o1 = bridge.Runtime.cast(o1, api.java.lang.Float.class);
                    i1 = Float.floatToRawIntBits(((api.java.lang.Float) o1).floatValue());
                    l1 = Double.doubleToRawLongBits((double) Float.intBitsToFloat(i1));
                    l1 = Double.doubleToRawLongBits(api.java.lang.Math.floor(Double.longBitsToDouble(l1)));
                    i1 = (int) Double.longBitsToDouble(l1);
                    o2 = ((api.O5.PolystarContent) o0).i;
                    if (o2 != null) { block = 2; continue; }
                case 1:
                    l2 = 0L;
                    block = 3; continue;
                case 2:
                    o2 = ((api.P5.BaseKeyframeAnimation) o2).h();
                    o2 = bridge.Runtime.cast(o2, api.java.lang.Float.class);
                    i2 = Float.floatToRawIntBits(((api.java.lang.Float) o2).floatValue());
                    l2 = Double.doubleToRawLongBits((double) Float.intBitsToFloat(i2));
                case 3:
                    l4 = 4636033603912859648L;
                    l2 = Double.doubleToRawLongBits(Double.longBitsToDouble(l2) - Double.longBitsToDouble(l4));
                    l2 = Double.doubleToRawLongBits(api.java.lang.Math.toRadians(Double.longBitsToDouble(l2)));
                    l4 = Double.doubleToRawLongBits((double) i1);
                    l6 = 4618760256179416344L;
                    l6 = Double.doubleToRawLongBits(Double.longBitsToDouble(l6) / Double.longBitsToDouble(l4));
                    i1 = Float.floatToRawIntBits((float) Double.longBitsToDouble(l6));
                    o6 = ((api.O5.PolystarContent) o0).m;
                    o6 = ((api.P5.BaseKeyframeAnimation) o6).h();
                    o6 = bridge.Runtime.cast(o6, api.java.lang.Float.class);
                    i6 = Float.floatToRawIntBits(((api.java.lang.Float) o6).floatValue());
                    i7 = 0x42c80000;
                    i6 = Float.floatToRawIntBits(Float.intBitsToFloat(i6) / Float.intBitsToFloat(i7));
                    o7 = ((api.O5.PolystarContent) o0).k;
                    o7 = ((api.P5.BaseKeyframeAnimation) o7).h();
                    o7 = bridge.Runtime.cast(o7, api.java.lang.Float.class);
                    i7 = Float.floatToRawIntBits(((api.java.lang.Float) o7).floatValue());
                    l8 = Double.doubleToRawLongBits((double) Float.intBitsToFloat(i7));
                    l10 = Double.doubleToRawLongBits(api.java.lang.Math.cos(Double.longBitsToDouble(l2)));
                    l10 = Double.doubleToRawLongBits(Double.longBitsToDouble(l10) * Double.longBitsToDouble(l8));
                    i10 = Float.floatToRawIntBits((float) Double.longBitsToDouble(l10));
                    l11 = Double.doubleToRawLongBits(api.java.lang.Math.sin(Double.longBitsToDouble(l2)));
                    l11 = Double.doubleToRawLongBits(Double.longBitsToDouble(l11) * Double.longBitsToDouble(l8));
                    i11 = Float.floatToRawIntBits((float) Double.longBitsToDouble(l11));
                    o12 = ((api.O5.PolystarContent) o0).a;
                    ((api.android.graphics.Path) o12).moveTo(Float.intBitsToFloat(i10), Float.intBitsToFloat(i11));
                    l12 = Double.doubleToRawLongBits((double) Float.intBitsToFloat(i1));
                    l2 = Double.doubleToRawLongBits(Double.longBitsToDouble(l2) + Double.longBitsToDouble(l12));
                    l4 = Double.doubleToRawLongBits(api.java.lang.Math.ceil(Double.longBitsToDouble(l4)));
                    i1 = 0;
                    o1 = null;
                case 4:
                    l14 = Double.doubleToRawLongBits((double) i1);
                    i14 = bridge.Runtime.cmpg(Double.longBitsToDouble(l14), Double.longBitsToDouble(l4));
                    if (i14 >= 0) { block = 9; continue; }
                case 5:
                    l14 = Double.doubleToRawLongBits(api.java.lang.Math.cos(Double.longBitsToDouble(l2)));
                    l14 = Double.doubleToRawLongBits(Double.longBitsToDouble(l14) * Double.longBitsToDouble(l8));
                    i14 = Float.floatToRawIntBits((float) Double.longBitsToDouble(l14));
                    l15 = Double.doubleToRawLongBits(api.java.lang.Math.sin(Double.longBitsToDouble(l2)));
                    l23 = l4;
                    l4 = Double.doubleToRawLongBits(Double.longBitsToDouble(l8) * Double.longBitsToDouble(l15));
                    i4 = Float.floatToRawIntBits((float) Double.longBitsToDouble(l4));
                    i5 = 0;
                    o5 = null;
                    i5 = bridge.Runtime.cmpl(Float.intBitsToFloat(i6), Float.intBitsToFloat(i5));
                    if (i5 == 0) { block = 7; continue; }
                case 6:
                    l25 = l8;
                    l8 = Double.doubleToRawLongBits((double) Float.intBitsToFloat(i11));
                    i5 = i1;
                    l27 = l2;
                    l1 = Double.doubleToRawLongBits((double) Float.intBitsToFloat(i10));
                    l1 = Double.doubleToRawLongBits(api.java.lang.Math.atan2(Double.longBitsToDouble(l8), Double.longBitsToDouble(l1)));
                    l8 = 4609753056924675352L;
                    l1 = Double.doubleToRawLongBits(Double.longBitsToDouble(l1) - Double.longBitsToDouble(l8));
                    i1 = Float.floatToRawIntBits((float) Double.longBitsToDouble(l1));
                    l1 = Double.doubleToRawLongBits((double) Float.intBitsToFloat(i1));
                    l8 = Double.doubleToRawLongBits(api.java.lang.Math.cos(Double.longBitsToDouble(l1)));
                    i3 = Float.floatToRawIntBits((float) Double.longBitsToDouble(l8));
                    l1 = Double.doubleToRawLongBits(api.java.lang.Math.sin(Double.longBitsToDouble(l1)));
                    i1 = Float.floatToRawIntBits((float) Double.longBitsToDouble(l1));
                    l8 = Double.doubleToRawLongBits((double) Float.intBitsToFloat(i4));
                    l29 = l12;
                    l12 = Double.doubleToRawLongBits((double) Float.intBitsToFloat(i14));
                    l8 = Double.doubleToRawLongBits(api.java.lang.Math.atan2(Double.longBitsToDouble(l8), Double.longBitsToDouble(l12)));
                    l12 = 4609753056924675352L;
                    l8 = Double.doubleToRawLongBits(Double.longBitsToDouble(l8) - Double.longBitsToDouble(l12));
                    i2 = Float.floatToRawIntBits((float) Double.longBitsToDouble(l8));
                    l8 = Double.doubleToRawLongBits((double) Float.intBitsToFloat(i2));
                    l12 = Double.doubleToRawLongBits(api.java.lang.Math.cos(Double.longBitsToDouble(l8)));
                    i2 = Float.floatToRawIntBits((float) Double.longBitsToDouble(l12));
                    l8 = Double.doubleToRawLongBits(api.java.lang.Math.sin(Double.longBitsToDouble(l8)));
                    i8 = Float.floatToRawIntBits((float) Double.longBitsToDouble(l8));
                    i9 = Float.floatToRawIntBits(Float.intBitsToFloat(i7) * Float.intBitsToFloat(i6));
                    i12 = 0x3e800000;
                    i9 = Float.floatToRawIntBits(Float.intBitsToFloat(i9) * Float.intBitsToFloat(i12));
                    i3 = Float.floatToRawIntBits(Float.intBitsToFloat(i3) * Float.intBitsToFloat(i9));
                    i1 = Float.floatToRawIntBits(Float.intBitsToFloat(i1) * Float.intBitsToFloat(i9));
                    i2 = Float.floatToRawIntBits(Float.intBitsToFloat(i2) * Float.intBitsToFloat(i9));
                    i9 = Float.floatToRawIntBits(Float.intBitsToFloat(i9) * Float.intBitsToFloat(i8));
                    o8 = ((api.O5.PolystarContent) o0).a;
                    i17 = Float.floatToRawIntBits(Float.intBitsToFloat(i10) - Float.intBitsToFloat(i3));
                    i18 = Float.floatToRawIntBits(Float.intBitsToFloat(i11) - Float.intBitsToFloat(i1));
                    i19 = Float.floatToRawIntBits(Float.intBitsToFloat(i14) + Float.intBitsToFloat(i2));
                    i20 = Float.floatToRawIntBits(Float.intBitsToFloat(i4) + Float.intBitsToFloat(i9));
                    o16 = o8;
                    i21 = i14;
                    i22 = i4;
                    ((api.android.graphics.Path) o16).cubicTo(Float.intBitsToFloat(i17), Float.intBitsToFloat(i18), Float.intBitsToFloat(i19), Float.intBitsToFloat(i20), Float.intBitsToFloat(i21), Float.intBitsToFloat(i22));
                    block = 8; continue;
                case 7:
                    i5 = i1;
                    l27 = l2;
                    l25 = l8;
                    l29 = l12;
                    o1 = ((api.O5.PolystarContent) o0).a;
                    ((api.android.graphics.Path) o1).lineTo(Float.intBitsToFloat(i14), Float.intBitsToFloat(i4));
                case 8:
                    l2 = Double.doubleToRawLongBits(Double.longBitsToDouble(l27) + Double.longBitsToDouble(l29));
                    i1 = i5 + 1;
                    i11 = i4;
                    i10 = i14;
                    l4 = l23;
                    l8 = l25;
                    l12 = l29;
                    block = 4; continue;
                case 9:
                    o1 = ((api.O5.PolystarContent) o0).h;
                    o1 = ((api.P5.BaseKeyframeAnimation) o1).h();
                    o1 = bridge.Runtime.cast(o1, api.android.graphics.PointF.class);
                    o2 = ((api.O5.PolystarContent) o0).a;
                    i3 = Float.floatToRawIntBits(((api.android.graphics.PointF) o1).x);
                    i1 = Float.floatToRawIntBits(((api.android.graphics.PointF) o1).y);
                    ((api.android.graphics.Path) o2).offset(Float.intBitsToFloat(i3), Float.intBitsToFloat(i1));
                    o1 = ((api.O5.PolystarContent) o0).a;
                    ((api.android.graphics.Path) o1).close();
                    return;
            }
        }
    }

    /** g(Ljava/lang/Object;LZ5/c;)V */
    public static void g(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.com.airbnb.lottie.LottieProperty.w;
                    if (arg1 != o0) { block = 2; continue; }
                case 1:
                    arg1 = ((api.O5.PolystarContent) self).g;
                    ((api.P5.BaseKeyframeAnimation) arg1).n(arg2);
                    block = 16; continue;
                case 2:
                    o0 = api.com.airbnb.lottie.LottieProperty.x;
                    if (arg1 != o0) { block = 4; continue; }
                case 3:
                    arg1 = ((api.O5.PolystarContent) self).i;
                    ((api.P5.BaseKeyframeAnimation) arg1).n(arg2);
                    block = 16; continue;
                case 4:
                    o0 = api.com.airbnb.lottie.LottieProperty.n;
                    if (arg1 != o0) { block = 6; continue; }
                case 5:
                    arg1 = ((api.O5.PolystarContent) self).h;
                    ((api.P5.BaseKeyframeAnimation) arg1).n(arg2);
                    block = 16; continue;
                case 6:
                    o0 = api.com.airbnb.lottie.LottieProperty.y;
                    if (arg1 != o0) { block = 9; continue; }
                case 7:
                    o0 = ((api.O5.PolystarContent) self).j;
                    if (o0 == null) { block = 9; continue; }
                case 8:
                    ((api.P5.BaseKeyframeAnimation) o0).n(arg2);
                    block = 16; continue;
                case 9:
                    o0 = api.com.airbnb.lottie.LottieProperty.z;
                    if (arg1 != o0) { block = 11; continue; }
                case 10:
                    arg1 = ((api.O5.PolystarContent) self).k;
                    ((api.P5.BaseKeyframeAnimation) arg1).n(arg2);
                    block = 16; continue;
                case 11:
                    o0 = api.com.airbnb.lottie.LottieProperty.A;
                    if (arg1 != o0) { block = 14; continue; }
                case 12:
                    o0 = ((api.O5.PolystarContent) self).l;
                    if (o0 == null) { block = 14; continue; }
                case 13:
                    ((api.P5.BaseKeyframeAnimation) o0).n(arg2);
                    block = 16; continue;
                case 14:
                    o0 = api.com.airbnb.lottie.LottieProperty.B;
                    if (arg1 != o0) { block = 16; continue; }
                case 15:
                    arg1 = ((api.O5.PolystarContent) self).m;
                    ((api.P5.BaseKeyframeAnimation) arg1).n(arg2);
                case 16:
                    return;
            }
        }
    }

    /** getName()Ljava/lang/String; */
    public static Object getName(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.O5.PolystarContent) self).b;
        return o0;
    }

    /** getPath()Landroid/graphics/Path; */
    public static Object getPath(Object self) throws Throwable {
        Object o0 = null, o2 = null;
        int i0 = 0, i1 = 0, i2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.O5.PolystarContent) self).o;
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    o0 = ((api.O5.PolystarContent) self).a;
                    return o0;
                case 2:
                    o0 = ((api.O5.PolystarContent) self).a;
                    ((api.android.graphics.Path) o0).reset();
                    i0 = ((api.O5.PolystarContent) self).e;
                    i1 = 1;
                    if (i0 == 0) { block = 4; continue; }
                case 3:
                    ((api.O5.PolystarContent) self).o = i1;
                    o0 = ((api.O5.PolystarContent) self).a;
                    return o0;
                case 4:
                    o0 = api.O5.PolystarContent$a.a;
                    o2 = ((api.O5.PolystarContent) self).d;
                    i2 = ((api.java.lang.Enum) o2).ordinal();
                    i0 = ((int[]) o0)[i2];
                    if (i0 == i1) { block = 8; continue; }
                case 5:
                    i2 = 2;
                    if (i0 == i2) { block = 7; continue; }
                case 6:
                    block = 9; continue;
                case 7:
                    ((api.O5.PolystarContent) self).f();
                    block = 9; continue;
                case 8:
                    ((api.O5.PolystarContent) self).i();
                case 9:
                    o0 = ((api.O5.PolystarContent) self).a;
                    ((api.android.graphics.Path) o0).close();
                    o0 = ((api.O5.PolystarContent) self).n;
                    o2 = ((api.O5.PolystarContent) self).a;
                    ((api.O5.CompoundTrimPathContent) o0).b(o2);
                    ((api.O5.PolystarContent) self).o = i1;
                    o0 = ((api.O5.PolystarContent) self).a;
                    return o0;
            }
        }
    }

    /** i()V */
    public static void i(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o7 = null, o9 = null, o11 = null, o12 = null, o13 = null, o14 = null, o15 = null, o16 = null, o35 = null;
        int i1 = 0, i2 = 0, i3 = 0, i4 = 0, i5 = 0, i6 = 0, i7 = 0, i8 = 0, i9 = 0, i10 = 0, i11 = 0, i12 = 0, i13 = 0, i14 = 0, i15 = 0, i16 = 0, i17 = 0, i20 = 0, i21 = 0, i22 = 0, i23 = 0, i24 = 0, i25 = 0, i26 = 0, i31 = 0, i32 = 0, i36 = 0, i37 = 0, i38 = 0, i39 = 0, i40 = 0, i41 = 0, i44 = 0;
        long l2 = 0L, l4 = 0L, l6 = 0L, l7 = 0L, l8 = 0L, l9 = 0L, l11 = 0L, l13 = 0L, l14 = 0L, l18 = 0L, l26 = 0L, l27 = 0L, l29 = 0L, l31 = 0L, l33 = 0L, l42 = 0L;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = self;
                    o1 = ((api.O5.PolystarContent) o0).g;
                    o1 = ((api.P5.BaseKeyframeAnimation) o1).h();
                    o1 = bridge.Runtime.cast(o1, api.java.lang.Float.class);
                    i1 = Float.floatToRawIntBits(((api.java.lang.Float) o1).floatValue());
                    o2 = ((api.O5.PolystarContent) o0).i;
                    if (o2 != null) { block = 2; continue; }
                case 1:
                    l2 = 0L;
                    block = 3; continue;
                case 2:
                    o2 = ((api.P5.BaseKeyframeAnimation) o2).h();
                    o2 = bridge.Runtime.cast(o2, api.java.lang.Float.class);
                    i2 = Float.floatToRawIntBits(((api.java.lang.Float) o2).floatValue());
                    l2 = Double.doubleToRawLongBits((double) Float.intBitsToFloat(i2));
                case 3:
                    l4 = 4636033603912859648L;
                    l2 = Double.doubleToRawLongBits(Double.longBitsToDouble(l2) - Double.longBitsToDouble(l4));
                    l2 = Double.doubleToRawLongBits(api.java.lang.Math.toRadians(Double.longBitsToDouble(l2)));
                    l4 = Double.doubleToRawLongBits((double) Float.intBitsToFloat(i1));
                    l6 = 4618760256179416344L;
                    l6 = Double.doubleToRawLongBits(Double.longBitsToDouble(l6) / Double.longBitsToDouble(l4));
                    i6 = Float.floatToRawIntBits((float) Double.longBitsToDouble(l6));
                    i7 = ((api.O5.PolystarContent) o0).f;
                    if (i7 == 0) { block = 5; continue; }
                case 4:
                    i7 = -1082130432;
                    i6 = Float.floatToRawIntBits(Float.intBitsToFloat(i6) * Float.intBitsToFloat(i7));
                case 5:
                    i7 = 0x40000000;
                    i8 = Float.floatToRawIntBits(Float.intBitsToFloat(i6) / Float.intBitsToFloat(i7));
                    i9 = (int) Float.intBitsToFloat(i1);
                    i9 = Float.floatToRawIntBits((float) i9);
                    i1 = Float.floatToRawIntBits(Float.intBitsToFloat(i1) - Float.intBitsToFloat(i9));
                    i9 = 0;
                    o9 = null;
                    i10 = bridge.Runtime.cmpl(Float.intBitsToFloat(i1), Float.intBitsToFloat(i9));
                    if (i10 == 0) { block = 7; continue; }
                case 6:
                    i11 = 0x3f800000;
                    i11 = Float.floatToRawIntBits(Float.intBitsToFloat(i11) - Float.intBitsToFloat(i1));
                    i11 = Float.floatToRawIntBits(Float.intBitsToFloat(i11) * Float.intBitsToFloat(i8));
                    l11 = Double.doubleToRawLongBits((double) Float.intBitsToFloat(i11));
                    l2 = Double.doubleToRawLongBits(Double.longBitsToDouble(l2) + Double.longBitsToDouble(l11));
                case 7:
                    o11 = ((api.O5.PolystarContent) o0).k;
                    o11 = ((api.P5.BaseKeyframeAnimation) o11).h();
                    o11 = bridge.Runtime.cast(o11, api.java.lang.Float.class);
                    i11 = Float.floatToRawIntBits(((api.java.lang.Float) o11).floatValue());
                    o12 = ((api.O5.PolystarContent) o0).j;
                    o12 = ((api.P5.BaseKeyframeAnimation) o12).h();
                    o12 = bridge.Runtime.cast(o12, api.java.lang.Float.class);
                    i12 = Float.floatToRawIntBits(((api.java.lang.Float) o12).floatValue());
                    o13 = ((api.O5.PolystarContent) o0).l;
                    i14 = 0x42c80000;
                    if (o13 == null) { block = 9; continue; }
                case 8:
                    o13 = ((api.P5.BaseKeyframeAnimation) o13).h();
                    o13 = bridge.Runtime.cast(o13, api.java.lang.Float.class);
                    i13 = Float.floatToRawIntBits(((api.java.lang.Float) o13).floatValue());
                    i13 = Float.floatToRawIntBits(Float.intBitsToFloat(i13) / Float.intBitsToFloat(i14));
                    block = 10; continue;
                case 9:
                    i13 = i9;
                case 10:
                    o15 = ((api.O5.PolystarContent) o0).m;
                    if (o15 == null) { block = 12; continue; }
                case 11:
                    o15 = ((api.P5.BaseKeyframeAnimation) o15).h();
                    o15 = bridge.Runtime.cast(o15, api.java.lang.Float.class);
                    i15 = Float.floatToRawIntBits(((api.java.lang.Float) o15).floatValue());
                    i15 = Float.floatToRawIntBits(Float.intBitsToFloat(i15) / Float.intBitsToFloat(i14));
                    block = 13; continue;
                case 12:
                    i15 = i9;
                case 13:
                    if (i10 == 0) { block = 15; continue; }
                case 14:
                    i14 = Float.floatToRawIntBits(Float.intBitsToFloat(i11) - Float.intBitsToFloat(i12));
                    i14 = Float.floatToRawIntBits(Float.intBitsToFloat(i14) * Float.intBitsToFloat(i1));
                    i14 = Float.floatToRawIntBits(Float.intBitsToFloat(i14) + Float.intBitsToFloat(i12));
                    i17 = i10;
                    l9 = Double.doubleToRawLongBits((double) Float.intBitsToFloat(i14));
                    l18 = Double.doubleToRawLongBits(api.java.lang.Math.cos(Double.longBitsToDouble(l2)));
                    i21 = i8;
                    l7 = Double.doubleToRawLongBits(Double.longBitsToDouble(l9) * Double.longBitsToDouble(l18));
                    i7 = Float.floatToRawIntBits((float) Double.longBitsToDouble(l7));
                    l18 = Double.doubleToRawLongBits(api.java.lang.Math.sin(Double.longBitsToDouble(l2)));
                    l9 = Double.doubleToRawLongBits(Double.longBitsToDouble(l9) * Double.longBitsToDouble(l18));
                    i8 = Float.floatToRawIntBits((float) Double.longBitsToDouble(l9));
                    o9 = ((api.O5.PolystarContent) o0).a;
                    ((api.android.graphics.Path) o9).moveTo(Float.intBitsToFloat(i7), Float.intBitsToFloat(i8));
                    i9 = Float.floatToRawIntBits(Float.intBitsToFloat(i6) * Float.intBitsToFloat(i1));
                    i10 = 0x40000000;
                    i9 = Float.floatToRawIntBits(Float.intBitsToFloat(i9) / Float.intBitsToFloat(i10));
                    l9 = Double.doubleToRawLongBits((double) Float.intBitsToFloat(i9));
                    l2 = Double.doubleToRawLongBits(Double.longBitsToDouble(l2) + Double.longBitsToDouble(l9));
                    i10 = i7;
                    i7 = i21;
                    block = 16; continue;
                case 15:
                    i21 = i8;
                    i17 = i10;
                    l7 = Double.doubleToRawLongBits((double) Float.intBitsToFloat(i11));
                    l9 = Double.doubleToRawLongBits(api.java.lang.Math.cos(Double.longBitsToDouble(l2)));
                    l9 = Double.doubleToRawLongBits(Double.longBitsToDouble(l9) * Double.longBitsToDouble(l7));
                    i9 = Float.floatToRawIntBits((float) Double.longBitsToDouble(l9));
                    l18 = Double.doubleToRawLongBits(api.java.lang.Math.sin(Double.longBitsToDouble(l2)));
                    l7 = Double.doubleToRawLongBits(Double.longBitsToDouble(l7) * Double.longBitsToDouble(l18));
                    i8 = Float.floatToRawIntBits((float) Double.longBitsToDouble(l7));
                    o7 = ((api.O5.PolystarContent) o0).a;
                    ((api.android.graphics.Path) o7).moveTo(Float.intBitsToFloat(i9), Float.intBitsToFloat(i8));
                    i14 = i8;
                    i10 = i9;
                    i7 = i21;
                    l8 = Double.doubleToRawLongBits((double) Float.intBitsToFloat(i7));
                    l2 = Double.doubleToRawLongBits(Double.longBitsToDouble(l2) + Double.longBitsToDouble(l8));
                    i8 = i14;
                    i14 = 0;
                    o14 = null;
                case 16:
                    l4 = Double.doubleToRawLongBits(api.java.lang.Math.ceil(Double.longBitsToDouble(l4)));
                    l18 = 4611686018427387904L;
                    l4 = Double.doubleToRawLongBits(Double.longBitsToDouble(l4) * Double.longBitsToDouble(l18));
                    i9 = 0;
                    o9 = null;
                    i21 = i7;
                    i7 = i10;
                    i22 = i11;
                    i23 = i12;
                    i10 = i9;
                case 17:
                    l11 = Double.doubleToRawLongBits((double) i9);
                    i24 = bridge.Runtime.cmpg(Double.longBitsToDouble(l11), Double.longBitsToDouble(l4));
                    if (i24 >= 0) { block = 52; continue; }
                case 18:
                    if (i10 == 0) { block = 21; continue; }
                case 19:
                    i24 = i22;
                case 20:
                    i16 = 0;
                    o16 = null;
                    block = 22; continue;
                case 21:
                    i24 = i23;
                    block = 20; continue;
                case 22:
                    i25 = bridge.Runtime.cmpl(Float.intBitsToFloat(i14), Float.intBitsToFloat(i16));
                    if (i25 == 0) { block = 25; continue; }
                case 23:
                    l26 = Double.doubleToRawLongBits(Double.longBitsToDouble(l4) - Double.longBitsToDouble(l18));
                    i26 = bridge.Runtime.cmpl(Double.longBitsToDouble(l11), Double.longBitsToDouble(l26));
                    if (i26 != 0) { block = 25; continue; }
                case 24:
                    i26 = Float.floatToRawIntBits(Float.intBitsToFloat(i6) * Float.intBitsToFloat(i1));
                    i20 = 0x40000000;
                    i26 = Float.floatToRawIntBits(Float.intBitsToFloat(i26) / Float.intBitsToFloat(i20));
                    i44 = i26;
                    i26 = i6;
                    i6 = i44;
                    block = 26; continue;
                case 25:
                    i20 = 0x40000000;
                    i26 = i6;
                    i6 = i21;
                case 26:
                    l27 = 4607182418800017408L;
                    if (i25 == 0) { block = 29; continue; }
                case 27:
                    l29 = Double.doubleToRawLongBits(Double.longBitsToDouble(l4) - Double.longBitsToDouble(l27));
                    i25 = bridge.Runtime.cmpl(Double.longBitsToDouble(l11), Double.longBitsToDouble(l29));
                    if (i25 != 0) { block = 29; continue; }
                case 28:
                    l29 = l11;
                    i25 = i14;
                    block = 30; continue;
                case 29:
                    l29 = l11;
                    i25 = i14;
                    i14 = i24;
                case 30:
                    l11 = Double.doubleToRawLongBits((double) Float.intBitsToFloat(i14));
                    l31 = Double.doubleToRawLongBits(api.java.lang.Math.cos(Double.longBitsToDouble(l2)));
                    l33 = l4;
                    l4 = Double.doubleToRawLongBits(Double.longBitsToDouble(l11) * Double.longBitsToDouble(l31));
                    i4 = Float.floatToRawIntBits((float) Double.longBitsToDouble(l4));
                    l31 = Double.doubleToRawLongBits(api.java.lang.Math.sin(Double.longBitsToDouble(l2)));
                    l11 = Double.doubleToRawLongBits(Double.longBitsToDouble(l11) * Double.longBitsToDouble(l31));
                    i5 = Float.floatToRawIntBits((float) Double.longBitsToDouble(l11));
                    i11 = 0;
                    o11 = null;
                    i12 = bridge.Runtime.cmpl(Float.intBitsToFloat(i13), Float.intBitsToFloat(i11));
                    if (i12 != 0) { block = 33; continue; }
                case 31:
                    i12 = bridge.Runtime.cmpl(Float.intBitsToFloat(i15), Float.intBitsToFloat(i11));
                    if (i12 != 0) { block = 33; continue; }
                case 32:
                    o7 = ((api.O5.PolystarContent) o0).a;
                    ((api.android.graphics.Path) o7).lineTo(Float.intBitsToFloat(i4), Float.intBitsToFloat(i5));
                    l42 = l2;
                    i24 = i13;
                    i12 = i15;
                    block = 51; continue;
                case 33:
                    l11 = Double.doubleToRawLongBits((double) Float.intBitsToFloat(i8));
                    i24 = i13;
                    l13 = Double.doubleToRawLongBits((double) Float.intBitsToFloat(i7));
                    l11 = Double.doubleToRawLongBits(api.java.lang.Math.atan2(Double.longBitsToDouble(l11), Double.longBitsToDouble(l13)));
                    l13 = 4609753056924675352L;
                    l11 = Double.doubleToRawLongBits(Double.longBitsToDouble(l11) - Double.longBitsToDouble(l13));
                    i11 = Float.floatToRawIntBits((float) Double.longBitsToDouble(l11));
                    l11 = Double.doubleToRawLongBits((double) Float.intBitsToFloat(i11));
                    l13 = Double.doubleToRawLongBits(api.java.lang.Math.cos(Double.longBitsToDouble(l11)));
                    i13 = Float.floatToRawIntBits((float) Double.longBitsToDouble(l13));
                    l11 = Double.doubleToRawLongBits(api.java.lang.Math.sin(Double.longBitsToDouble(l11)));
                    i11 = Float.floatToRawIntBits((float) Double.longBitsToDouble(l11));
                    i12 = i15;
                    l14 = Double.doubleToRawLongBits((double) Float.intBitsToFloat(i5));
                    l42 = l2;
                    l2 = Double.doubleToRawLongBits((double) Float.intBitsToFloat(i4));
                    l2 = Double.doubleToRawLongBits(api.java.lang.Math.atan2(Double.longBitsToDouble(l14), Double.longBitsToDouble(l2)));
                    l14 = 4609753056924675352L;
                    l2 = Double.doubleToRawLongBits(Double.longBitsToDouble(l2) - Double.longBitsToDouble(l14));
                    i2 = Float.floatToRawIntBits((float) Double.longBitsToDouble(l2));
                    l2 = Double.doubleToRawLongBits((double) Float.intBitsToFloat(i2));
                    l14 = Double.doubleToRawLongBits(api.java.lang.Math.cos(Double.longBitsToDouble(l2)));
                    i14 = Float.floatToRawIntBits((float) Double.longBitsToDouble(l14));
                    l2 = Double.doubleToRawLongBits(api.java.lang.Math.sin(Double.longBitsToDouble(l2)));
                    i2 = Float.floatToRawIntBits((float) Double.longBitsToDouble(l2));
                    if (i10 == 0) { block = 35; continue; }
                case 34:
                    i3 = i24;
                    block = 36; continue;
                case 35:
                    i3 = i12;
                case 36:
                    if (i10 == 0) { block = 38; continue; }
                case 37:
                    i15 = i12;
                    block = 39; continue;
                case 38:
                    i15 = i24;
                case 39:
                    if (i10 == 0) { block = 41; continue; }
                case 40:
                    i31 = i23;
                    block = 42; continue;
                case 41:
                    i31 = i22;
                case 42:
                    if (i10 == 0) { block = 44; continue; }
                case 43:
                    i32 = i22;
                    block = 45; continue;
                case 44:
                    i32 = i23;
                case 45:
                    i31 = Float.floatToRawIntBits(Float.intBitsToFloat(i31) * Float.intBitsToFloat(i3));
                    i3 = 0x3ef4e26d;
                    i31 = Float.floatToRawIntBits(Float.intBitsToFloat(i31) * Float.intBitsToFloat(i3));
                    i13 = Float.floatToRawIntBits(Float.intBitsToFloat(i13) * Float.intBitsToFloat(i31));
                    i31 = Float.floatToRawIntBits(Float.intBitsToFloat(i31) * Float.intBitsToFloat(i11));
                    i32 = Float.floatToRawIntBits(Float.intBitsToFloat(i32) * Float.intBitsToFloat(i15));
                    i32 = Float.floatToRawIntBits(Float.intBitsToFloat(i32) * Float.intBitsToFloat(i3));
                    i14 = Float.floatToRawIntBits(Float.intBitsToFloat(i14) * Float.intBitsToFloat(i32));
                    i32 = Float.floatToRawIntBits(Float.intBitsToFloat(i32) * Float.intBitsToFloat(i2));
                    if (i17 == 0) { block = 50; continue; }
                case 46:
                    if (i9 != 0) { block = 48; continue; }
                case 47:
                    i13 = Float.floatToRawIntBits(Float.intBitsToFloat(i13) * Float.intBitsToFloat(i1));
                    i31 = Float.floatToRawIntBits(Float.intBitsToFloat(i31) * Float.intBitsToFloat(i1));
                    block = 50; continue;
                case 48:
                    l2 = Double.doubleToRawLongBits(Double.longBitsToDouble(l33) - Double.longBitsToDouble(l27));
                    i2 = bridge.Runtime.cmpl(Double.longBitsToDouble(l29), Double.longBitsToDouble(l2));
                    if (i2 != 0) { block = 50; continue; }
                case 49:
                    i14 = Float.floatToRawIntBits(Float.intBitsToFloat(i14) * Float.intBitsToFloat(i1));
                    i32 = Float.floatToRawIntBits(Float.intBitsToFloat(i32) * Float.intBitsToFloat(i1));
                case 50:
                    o2 = ((api.O5.PolystarContent) o0).a;
                    i36 = Float.floatToRawIntBits(Float.intBitsToFloat(i7) - Float.intBitsToFloat(i13));
                    i37 = Float.floatToRawIntBits(Float.intBitsToFloat(i8) - Float.intBitsToFloat(i31));
                    i38 = Float.floatToRawIntBits(Float.intBitsToFloat(i4) + Float.intBitsToFloat(i14));
                    i39 = Float.floatToRawIntBits(Float.intBitsToFloat(i5) + Float.intBitsToFloat(i32));
                    o35 = o2;
                    i40 = i4;
                    i41 = i5;
                    ((api.android.graphics.Path) o35).cubicTo(Float.intBitsToFloat(i36), Float.intBitsToFloat(i37), Float.intBitsToFloat(i38), Float.intBitsToFloat(i39), Float.intBitsToFloat(i40), Float.intBitsToFloat(i41));
                case 51:
                    l2 = Double.doubleToRawLongBits((double) Float.intBitsToFloat(i6));
                    l2 = Double.doubleToRawLongBits(Double.longBitsToDouble(l42) + Double.longBitsToDouble(l2));
                    i10 = i10 ^ 1;
                    i9 = i9 + 1;
                    i7 = i4;
                    i8 = i5;
                    i15 = i12;
                    i13 = i24;
                    i14 = i25;
                    i6 = i26;
                    l4 = l33;
                    block = 17; continue;
                case 52:
                    o1 = ((api.O5.PolystarContent) o0).h;
                    o1 = ((api.P5.BaseKeyframeAnimation) o1).h();
                    o1 = bridge.Runtime.cast(o1, api.android.graphics.PointF.class);
                    o2 = ((api.O5.PolystarContent) o0).a;
                    i3 = Float.floatToRawIntBits(((api.android.graphics.PointF) o1).x);
                    i1 = Float.floatToRawIntBits(((api.android.graphics.PointF) o1).y);
                    ((api.android.graphics.Path) o2).offset(Float.intBitsToFloat(i3), Float.intBitsToFloat(i1));
                    o1 = ((api.O5.PolystarContent) o0).a;
                    ((api.android.graphics.Path) o1).close();
                    return;
            }
        }
    }
}
