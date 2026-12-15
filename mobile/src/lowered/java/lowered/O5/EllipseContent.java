package lowered.O5;

/** EllipseContent.java (O5.f) */
public final class EllipseContent {
    /** Landroid/graphics/Path; */
    public Object a;
    public String b;
    /** Lcom/airbnb/lottie/D; */
    public Object c;
    /** LP5/a; */
    public Object d;
    /** LP5/a; */
    public Object e;
    /** LT5/b; */
    public Object f;
    /** LO5/b; */
    public Object g;
    public boolean h;

    /** <init>(Lcom/airbnb/lottie/D;LU5/b;LT5/b;)V */
    public static void initialize(Object self, Object arg1, Object arg2, Object arg3) throws Throwable {
        Object o0 = null;
        ((api.java.lang.Object) self).$init();
        o0 = api.android.graphics.Path.$allocate();
        ((api.android.graphics.Path) o0).$init();
        ((api.O5.EllipseContent) self).a = o0;
        o0 = api.O5.CompoundTrimPathContent.$allocate();
        ((api.O5.CompoundTrimPathContent) o0).$init();
        ((api.O5.EllipseContent) self).g = o0;
        o0 = ((api.T5.CircleShape) arg3).b();
        ((api.O5.EllipseContent) self).b = o0;
        ((api.O5.EllipseContent) self).c = arg1;
        arg1 = ((api.T5.CircleShape) arg3).d();
        arg1 = ((api.S5.AnimatablePointValue) arg1).m();
        ((api.O5.EllipseContent) self).d = arg1;
        o0 = ((api.T5.CircleShape) arg3).c();
        o0 = ((api.S5.AnimatableValue) o0).m();
        ((api.O5.EllipseContent) self).e = o0;
        ((api.O5.EllipseContent) self).f = arg3;
        ((api.U5.BaseLayer) arg2).i(arg1);
        ((api.U5.BaseLayer) arg2).i(o0);
        ((api.P5.BaseKeyframeAnimation) arg1).a(self);
        ((api.P5.BaseKeyframeAnimation) o0).a(self);
        return;
    }

    /** a()V */
    public static void a(Object self) throws Throwable {
        ((api.O5.EllipseContent) self).f();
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
                    o1 = ((api.O5.EllipseContent) self).g;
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
        Object o0 = null;
        int i0 = 0;
        i0 = 0;
        o0 = null;
        ((api.O5.EllipseContent) self).h = i0;
        o0 = ((api.O5.EllipseContent) self).c;
        ((api.com.airbnb.lottie.LottieDrawable) o0).invalidateSelf();
        return;
    }

    /** g(Ljava/lang/Object;LZ5/c;)V */
    public static void g(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.com.airbnb.lottie.LottieProperty.k;
                    if (arg1 != o0) { block = 2; continue; }
                case 1:
                    arg1 = ((api.O5.EllipseContent) self).d;
                    ((api.P5.BaseKeyframeAnimation) arg1).n(arg2);
                    block = 4; continue;
                case 2:
                    o0 = api.com.airbnb.lottie.LottieProperty.n;
                    if (arg1 != o0) { block = 4; continue; }
                case 3:
                    arg1 = ((api.O5.EllipseContent) self).e;
                    ((api.P5.BaseKeyframeAnimation) arg1).n(arg2);
                case 4:
                    return;
            }
        }
    }

    /** getName()Ljava/lang/String; */
    public static Object getName(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.O5.EllipseContent) self).b;
        return o0;
    }

    /** getPath()Landroid/graphics/Path; */
    public static Object getPath(Object self) throws Throwable {
        Object o0 = null, o1 = null, o3 = null, o5 = null, o10 = null, o11 = null, o13 = null, o14 = null, o19 = null, o20 = null;
        int i1 = 0, i2 = 0, i3 = 0, i4 = 0, i5 = 0, i6 = 0, i7 = 0, i8 = 0, i9 = 0, i10 = 0, i11 = 0, i12 = 0, i13 = 0, i14 = 0, i15 = 0, i16 = 0, i17 = 0, i18 = 0, i19 = 0, i20 = 0, i21 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = self;
                    i1 = ((api.O5.EllipseContent) o0).h;
                    if (i1 == 0) { block = 2; continue; }
                case 1:
                    o1 = ((api.O5.EllipseContent) o0).a;
                    return o1;
                case 2:
                    o1 = ((api.O5.EllipseContent) o0).a;
                    ((api.android.graphics.Path) o1).reset();
                    o1 = ((api.O5.EllipseContent) o0).f;
                    i1 = ((api.T5.CircleShape) o1).e();
                    i2 = 1;
                    if (i1 == 0) { block = 4; continue; }
                case 3:
                    ((api.O5.EllipseContent) o0).h = i2;
                    o1 = ((api.O5.EllipseContent) o0).a;
                    return o1;
                case 4:
                    o1 = ((api.O5.EllipseContent) o0).d;
                    o1 = ((api.P5.BaseKeyframeAnimation) o1).h();
                    o1 = bridge.Runtime.cast(o1, api.android.graphics.PointF.class);
                    i3 = Float.floatToRawIntBits(((api.android.graphics.PointF) o1).x);
                    i4 = 0x40000000;
                    i3 = Float.floatToRawIntBits(Float.intBitsToFloat(i3) / Float.intBitsToFloat(i4));
                    i1 = Float.floatToRawIntBits(((api.android.graphics.PointF) o1).y);
                    i1 = Float.floatToRawIntBits(Float.intBitsToFloat(i1) / Float.intBitsToFloat(i4));
                    i4 = 0x3f0d6239;
                    i12 = Float.floatToRawIntBits(Float.intBitsToFloat(i3) * Float.intBitsToFloat(i4));
                    i4 = Float.floatToRawIntBits(Float.intBitsToFloat(i4) * Float.intBitsToFloat(i1));
                    o5 = ((api.O5.EllipseContent) o0).a;
                    ((api.android.graphics.Path) o5).reset();
                    o5 = ((api.O5.EllipseContent) o0).f;
                    i5 = ((api.T5.CircleShape) o5).f();
                    i13 = 0;
                    o13 = null;
                    if (i5 == 0) { block = 6; continue; }
                case 5:
                    o5 = ((api.O5.EllipseContent) o0).a;
                    i11 = Float.floatToRawIntBits(-Float.intBitsToFloat(i1));
                    ((api.android.graphics.Path) o5).moveTo(Float.intBitsToFloat(i13), Float.intBitsToFloat(i11));
                    o14 = ((api.O5.EllipseContent) o0).a;
                    i8 = Float.floatToRawIntBits(Float.intBitsToFloat(i13) - Float.intBitsToFloat(i12));
                    i6 = Float.floatToRawIntBits(-Float.intBitsToFloat(i3));
                    i21 = Float.floatToRawIntBits(Float.intBitsToFloat(i13) - Float.intBitsToFloat(i4));
                    i20 = 0;
                    o20 = null;
                    i15 = i8;
                    i16 = i11;
                    i17 = i6;
                    i18 = i21;
                    i19 = i6;
                    ((api.android.graphics.Path) o14).cubicTo(Float.intBitsToFloat(i15), Float.intBitsToFloat(i16), Float.intBitsToFloat(i17), Float.intBitsToFloat(i18), Float.intBitsToFloat(i19), Float.intBitsToFloat(i20));
                    o5 = ((api.O5.EllipseContent) o0).a;
                    i4 = Float.floatToRawIntBits(Float.intBitsToFloat(i4) + Float.intBitsToFloat(i13));
                    i10 = 0;
                    o10 = null;
                    i7 = i4;
                    i9 = i1;
                    i14 = i11;
                    i11 = i1;
                    ((api.android.graphics.Path) o5).cubicTo(Float.intBitsToFloat(i6), Float.intBitsToFloat(i7), Float.intBitsToFloat(i8), Float.intBitsToFloat(i9), Float.intBitsToFloat(i10), Float.intBitsToFloat(i11));
                    o5 = ((api.O5.EllipseContent) o0).a;
                    i12 = Float.floatToRawIntBits(Float.intBitsToFloat(i12) + Float.intBitsToFloat(i13));
                    i11 = 0;
                    o11 = null;
                    i6 = i12;
                    i7 = i1;
                    i8 = i3;
                    i9 = i4;
                    i10 = i3;
                    ((api.android.graphics.Path) o5).cubicTo(Float.intBitsToFloat(i6), Float.intBitsToFloat(i7), Float.intBitsToFloat(i8), Float.intBitsToFloat(i9), Float.intBitsToFloat(i10), Float.intBitsToFloat(i11));
                    o5 = ((api.O5.EllipseContent) o0).a;
                    i10 = 0;
                    o10 = null;
                    i6 = i3;
                    i7 = i21;
                    i8 = i12;
                    i9 = i14;
                    i11 = i14;
                    ((api.android.graphics.Path) o5).cubicTo(Float.intBitsToFloat(i6), Float.intBitsToFloat(i7), Float.intBitsToFloat(i8), Float.intBitsToFloat(i9), Float.intBitsToFloat(i10), Float.intBitsToFloat(i11));
                    block = 7; continue;
                case 6:
                    o5 = ((api.O5.EllipseContent) o0).a;
                    i15 = Float.floatToRawIntBits(-Float.intBitsToFloat(i1));
                    ((api.android.graphics.Path) o5).moveTo(Float.intBitsToFloat(i13), Float.intBitsToFloat(i15));
                    o5 = ((api.O5.EllipseContent) o0).a;
                    i14 = Float.floatToRawIntBits(Float.intBitsToFloat(i12) + Float.intBitsToFloat(i13));
                    i16 = Float.floatToRawIntBits(Float.intBitsToFloat(i13) - Float.intBitsToFloat(i4));
                    i11 = 0;
                    o11 = null;
                    i6 = i14;
                    i7 = i15;
                    i8 = i3;
                    i9 = i16;
                    i10 = i3;
                    ((api.android.graphics.Path) o5).cubicTo(Float.intBitsToFloat(i6), Float.intBitsToFloat(i7), Float.intBitsToFloat(i8), Float.intBitsToFloat(i9), Float.intBitsToFloat(i10), Float.intBitsToFloat(i11));
                    o5 = ((api.O5.EllipseContent) o0).a;
                    i4 = Float.floatToRawIntBits(Float.intBitsToFloat(i4) + Float.intBitsToFloat(i13));
                    i10 = 0;
                    o10 = null;
                    i6 = i3;
                    i7 = i4;
                    i8 = i14;
                    i9 = i1;
                    i11 = i1;
                    ((api.android.graphics.Path) o5).cubicTo(Float.intBitsToFloat(i6), Float.intBitsToFloat(i7), Float.intBitsToFloat(i8), Float.intBitsToFloat(i9), Float.intBitsToFloat(i10), Float.intBitsToFloat(i11));
                    o5 = ((api.O5.EllipseContent) o0).a;
                    i17 = Float.floatToRawIntBits(Float.intBitsToFloat(i13) - Float.intBitsToFloat(i12));
                    i3 = Float.floatToRawIntBits(-Float.intBitsToFloat(i3));
                    i11 = 0;
                    o11 = null;
                    i6 = i17;
                    i7 = i1;
                    i8 = i3;
                    i9 = i4;
                    i10 = i3;
                    ((api.android.graphics.Path) o5).cubicTo(Float.intBitsToFloat(i6), Float.intBitsToFloat(i7), Float.intBitsToFloat(i8), Float.intBitsToFloat(i9), Float.intBitsToFloat(i10), Float.intBitsToFloat(i11));
                    o14 = ((api.O5.EllipseContent) o0).a;
                    i19 = 0;
                    o19 = null;
                    i1 = i15;
                    i15 = i3;
                    i18 = i1;
                    i20 = i1;
                    ((api.android.graphics.Path) o14).cubicTo(Float.intBitsToFloat(i15), Float.intBitsToFloat(i16), Float.intBitsToFloat(i17), Float.intBitsToFloat(i18), Float.intBitsToFloat(i19), Float.intBitsToFloat(i20));
                case 7:
                    o1 = ((api.O5.EllipseContent) o0).e;
                    o1 = ((api.P5.BaseKeyframeAnimation) o1).h();
                    o1 = bridge.Runtime.cast(o1, api.android.graphics.PointF.class);
                    o3 = ((api.O5.EllipseContent) o0).a;
                    i4 = Float.floatToRawIntBits(((api.android.graphics.PointF) o1).x);
                    i1 = Float.floatToRawIntBits(((api.android.graphics.PointF) o1).y);
                    ((api.android.graphics.Path) o3).offset(Float.intBitsToFloat(i4), Float.intBitsToFloat(i1));
                    o1 = ((api.O5.EllipseContent) o0).a;
                    ((api.android.graphics.Path) o1).close();
                    o1 = ((api.O5.EllipseContent) o0).g;
                    o3 = ((api.O5.EllipseContent) o0).a;
                    ((api.O5.CompoundTrimPathContent) o1).b(o3);
                    ((api.O5.EllipseContent) o0).h = i2;
                    o1 = ((api.O5.EllipseContent) o0).a;
                    return o1;
            }
        }
    }
}
