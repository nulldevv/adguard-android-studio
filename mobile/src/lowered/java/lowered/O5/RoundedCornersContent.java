package lowered.O5;

/** RoundedCornersContent.java (O5.q) */
public final class RoundedCornersContent {
    /** Lcom/airbnb/lottie/D; */
    public Object a;
    public String b;
    /** LP5/a; */
    public Object c;
    /** LT5/n; */
    public Object d;

    /** <init>(Lcom/airbnb/lottie/D;LU5/b;LT5/m;)V */
    public static void initialize(Object self, Object arg1, Object arg2, Object arg3) throws Throwable {
        ((api.java.lang.Object) self).$init();
        ((api.O5.RoundedCornersContent) self).a = arg1;
        arg1 = ((api.T5.RoundedCorners) arg3).c();
        ((api.O5.RoundedCornersContent) self).b = arg1;
        arg1 = ((api.T5.RoundedCorners) arg3).b();
        arg1 = ((api.S5.AnimatableValue) arg1).m();
        ((api.O5.RoundedCornersContent) self).c = arg1;
        ((api.U5.BaseLayer) arg2).i(arg1);
        ((api.P5.BaseKeyframeAnimation) arg1).a(self);
        return;
    }

    /** c(II)I */
    public static int c(int arg1, int arg2) throws Throwable {
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = arg1 / arg2;
                    i1 = arg1 ^ arg2;
                    if (i1 >= 0) { block = 3; continue; }
                case 1:
                    arg2 = arg2 * i0;
                    if (arg2 == arg1) { block = 3; continue; }
                case 2:
                    i0 = i0 + -1;
                case 3:
                    return i0;
            }
        }
    }

    /** f(II)I */
    public static int f(int arg1, int arg2) throws Throwable {
        int i0 = 0;
        i0 = api.O5.RoundedCornersContent.c(arg1, arg2);
        i0 = i0 * arg2;
        arg1 = arg1 - i0;
        return arg1;
    }

    /** a()V */
    public static void a(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.O5.RoundedCornersContent) self).a;
        ((api.com.airbnb.lottie.LottieDrawable) o0).invalidateSelf();
        return;
    }

    /** b(Ljava/util/List;Ljava/util/List;)V */
    public static void b(Object self, Object arg1, Object arg2) throws Throwable {
        return;
    }

    /** d(LT5/n;)LT5/n; */
    public static Object d(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null, o7 = null, o8 = null, o9 = null, o10 = null, o11 = null, o12 = null, o13 = null, o14 = null, o15 = null, o16 = null, o17 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, i4 = 0, i5 = 0, i6 = 0, i7 = 0, i8 = 0, i9 = 0, i10 = 0, i11 = 0, i12 = 0, i13 = 0, i14 = 0, i15 = 0, i16 = 0, i17 = 0;
        long l0 = 0L, l9 = 0L, l13 = 0L;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.T5.ShapeData) arg1).a();
                    i1 = ((api.java.util.List) o0).size();
                    i2 = 2;
                    if (i1 > i2) { block = 2; continue; }
                case 1:
                    return arg1;
                case 2:
                    o1 = self;
                    o2 = ((api.O5.RoundedCornersContent) o1).c;
                    o2 = ((api.P5.BaseKeyframeAnimation) o2).h();
                    o2 = bridge.Runtime.cast(o2, api.java.lang.Float.class);
                    i2 = Float.floatToRawIntBits(((api.java.lang.Float) o2).floatValue());
                    i3 = 0;
                    o3 = null;
                    i3 = bridge.Runtime.cmpl(Float.intBitsToFloat(i2), Float.intBitsToFloat(i3));
                    if (i3 != 0) { block = 4; continue; }
                case 3:
                    return arg1;
                case 4:
                    o3 = ((api.O5.RoundedCornersContent) self).i(arg1);
                    o4 = ((api.T5.ShapeData) arg1).b();
                    i4 = Float.floatToRawIntBits(((api.android.graphics.PointF) o4).x);
                    o5 = ((api.T5.ShapeData) arg1).b();
                    i5 = Float.floatToRawIntBits(((api.android.graphics.PointF) o5).y);
                    ((api.T5.ShapeData) o3).f(Float.intBitsToFloat(i4), Float.intBitsToFloat(i5));
                    o4 = ((api.T5.ShapeData) o3).a();
                    i5 = ((api.T5.ShapeData) arg1).d();
                    i7 = 0;
                    o7 = null;
                    i8 = 0;
                    o8 = null;
                case 5:
                    i9 = ((api.java.util.List) o0).size();
                    if (i7 >= i9) { block = 27; continue; }
                case 6:
                    o9 = ((api.java.util.List) o0).get(i7);
                    o9 = bridge.Runtime.cast(o9, api.R5.CubicCurveData.class);
                    i10 = i7 + -1;
                    i11 = ((api.java.util.List) o0).size();
                    i10 = api.O5.RoundedCornersContent.f(i10, i11);
                    o10 = ((api.java.util.List) o0).get(i10);
                    o10 = bridge.Runtime.cast(o10, api.R5.CubicCurveData.class);
                    i11 = i7 + -2;
                    i12 = ((api.java.util.List) o0).size();
                    i11 = api.O5.RoundedCornersContent.f(i11, i12);
                    o11 = ((api.java.util.List) o0).get(i11);
                    o11 = bridge.Runtime.cast(o11, api.R5.CubicCurveData.class);
                    if (i7 != 0) { block = 9; continue; }
                case 7:
                    if (i5 != 0) { block = 9; continue; }
                case 8:
                    o12 = ((api.T5.ShapeData) arg1).b();
                    block = 10; continue;
                case 9:
                    o12 = ((api.R5.CubicCurveData) o10).c();
                case 10:
                    if (i7 != 0) { block = 13; continue; }
                case 11:
                    if (i5 != 0) { block = 13; continue; }
                case 12:
                    o13 = o12;
                    block = 14; continue;
                case 13:
                    o13 = ((api.R5.CubicCurveData) o10).b();
                case 14:
                    o14 = ((api.R5.CubicCurveData) o9).a();
                    o11 = ((api.R5.CubicCurveData) o11).c();
                    o15 = ((api.R5.CubicCurveData) o9).c();
                    i16 = ((api.T5.ShapeData) arg1).d();
                    if (i16 != 0) { block = 18; continue; }
                case 15:
                    if (i7 != 0) { block = 18; continue; }
                case 16:
                    i16 = ((api.java.util.List) o0).size();
                    i17 = 1;
                    i6 = i16 + -1;
                    if (i7 != i6) { block = 18; continue; }
                case 17:
                    block = 19; continue;
                case 18:
                    i17 = 0;
                    o17 = null;
                case 19:
                    i6 = ((api.android.graphics.PointF) o13).$equals(o12);
                    if (i6 == 0) { block = 25; continue; }
                case 20:
                    i6 = ((api.android.graphics.PointF) o14).$equals(o12);
                    if (i6 == 0) { block = 25; continue; }
                case 21:
                    if (i17 != 0) { block = 25; continue; }
                case 22:
                    i6 = Float.floatToRawIntBits(((api.android.graphics.PointF) o12).x);
                    i9 = Float.floatToRawIntBits(((api.android.graphics.PointF) o11).x);
                    i9 = Float.floatToRawIntBits(Float.intBitsToFloat(i6) - Float.intBitsToFloat(i9));
                    i10 = Float.floatToRawIntBits(((api.android.graphics.PointF) o12).y);
                    i13 = Float.floatToRawIntBits(((api.android.graphics.PointF) o11).y);
                    i13 = Float.floatToRawIntBits(Float.intBitsToFloat(i10) - Float.intBitsToFloat(i13));
                    i14 = Float.floatToRawIntBits(((api.android.graphics.PointF) o15).x);
                    i14 = Float.floatToRawIntBits(Float.intBitsToFloat(i14) - Float.intBitsToFloat(i6));
                    i6 = Float.floatToRawIntBits(((api.android.graphics.PointF) o15).y);
                    i6 = Float.floatToRawIntBits(Float.intBitsToFloat(i6) - Float.intBitsToFloat(i10));
                    l9 = Double.doubleToRawLongBits((double) Float.intBitsToFloat(i9));
                    o16 = o0;
                    l0 = Double.doubleToRawLongBits((double) Float.intBitsToFloat(i13));
                    l0 = Double.doubleToRawLongBits(api.java.lang.Math.hypot(Double.longBitsToDouble(l9), Double.longBitsToDouble(l0)));
                    i0 = Float.floatToRawIntBits((float) Double.longBitsToDouble(l0));
                    l9 = Double.doubleToRawLongBits((double) Float.intBitsToFloat(i14));
                    l13 = Double.doubleToRawLongBits((double) Float.intBitsToFloat(i6));
                    l9 = Double.doubleToRawLongBits(api.java.lang.Math.hypot(Double.longBitsToDouble(l9), Double.longBitsToDouble(l13)));
                    i1 = Float.floatToRawIntBits((float) Double.longBitsToDouble(l9));
                    i0 = Float.floatToRawIntBits(Float.intBitsToFloat(i2) / Float.intBitsToFloat(i0));
                    i6 = 0x3f000000;
                    i0 = Float.floatToRawIntBits(api.java.lang.Math.min(Float.intBitsToFloat(i0), Float.intBitsToFloat(i6)));
                    i1 = Float.floatToRawIntBits(Float.intBitsToFloat(i2) / Float.intBitsToFloat(i1));
                    i1 = Float.floatToRawIntBits(api.java.lang.Math.min(Float.intBitsToFloat(i1), Float.intBitsToFloat(i6)));
                    i6 = Float.floatToRawIntBits(((api.android.graphics.PointF) o12).x);
                    i9 = Float.floatToRawIntBits(((api.android.graphics.PointF) o11).x);
                    i9 = Float.floatToRawIntBits(Float.intBitsToFloat(i9) - Float.intBitsToFloat(i6));
                    i9 = Float.floatToRawIntBits(Float.intBitsToFloat(i9) * Float.intBitsToFloat(i0));
                    i9 = Float.floatToRawIntBits(Float.intBitsToFloat(i9) + Float.intBitsToFloat(i6));
                    i10 = Float.floatToRawIntBits(((api.android.graphics.PointF) o12).y);
                    i11 = Float.floatToRawIntBits(((api.android.graphics.PointF) o11).y);
                    i11 = Float.floatToRawIntBits(Float.intBitsToFloat(i11) - Float.intBitsToFloat(i10));
                    i11 = Float.floatToRawIntBits(Float.intBitsToFloat(i11) * Float.intBitsToFloat(i0));
                    i11 = Float.floatToRawIntBits(Float.intBitsToFloat(i11) + Float.intBitsToFloat(i10));
                    i0 = Float.floatToRawIntBits(((api.android.graphics.PointF) o15).x);
                    i0 = Float.floatToRawIntBits(Float.intBitsToFloat(i0) - Float.intBitsToFloat(i6));
                    i0 = Float.floatToRawIntBits(Float.intBitsToFloat(i0) * Float.intBitsToFloat(i1));
                    i0 = Float.floatToRawIntBits(Float.intBitsToFloat(i0) + Float.intBitsToFloat(i6));
                    i12 = Float.floatToRawIntBits(((api.android.graphics.PointF) o15).y);
                    i12 = Float.floatToRawIntBits(Float.intBitsToFloat(i12) - Float.intBitsToFloat(i10));
                    i12 = Float.floatToRawIntBits(Float.intBitsToFloat(i12) * Float.intBitsToFloat(i1));
                    i12 = Float.floatToRawIntBits(Float.intBitsToFloat(i12) + Float.intBitsToFloat(i10));
                    i1 = Float.floatToRawIntBits(Float.intBitsToFloat(i9) - Float.intBitsToFloat(i6));
                    i13 = 0x3f0d4952;
                    i1 = Float.floatToRawIntBits(Float.intBitsToFloat(i1) * Float.intBitsToFloat(i13));
                    i1 = Float.floatToRawIntBits(Float.intBitsToFloat(i9) - Float.intBitsToFloat(i1));
                    i14 = Float.floatToRawIntBits(Float.intBitsToFloat(i11) - Float.intBitsToFloat(i10));
                    i14 = Float.floatToRawIntBits(Float.intBitsToFloat(i14) * Float.intBitsToFloat(i13));
                    i14 = Float.floatToRawIntBits(Float.intBitsToFloat(i11) - Float.intBitsToFloat(i14));
                    i6 = Float.floatToRawIntBits(Float.intBitsToFloat(i0) - Float.intBitsToFloat(i6));
                    i6 = Float.floatToRawIntBits(Float.intBitsToFloat(i6) * Float.intBitsToFloat(i13));
                    i6 = Float.floatToRawIntBits(Float.intBitsToFloat(i0) - Float.intBitsToFloat(i6));
                    i10 = Float.floatToRawIntBits(Float.intBitsToFloat(i12) - Float.intBitsToFloat(i10));
                    i10 = Float.floatToRawIntBits(Float.intBitsToFloat(i10) * Float.intBitsToFloat(i13));
                    i10 = Float.floatToRawIntBits(Float.intBitsToFloat(i12) - Float.intBitsToFloat(i10));
                    i13 = i8 + -1;
                    i15 = ((api.java.util.List) o4).size();
                    i13 = api.O5.RoundedCornersContent.f(i13, i15);
                    o13 = ((api.java.util.List) o4).get(i13);
                    o13 = bridge.Runtime.cast(o13, api.R5.CubicCurveData.class);
                    o15 = ((api.java.util.List) o4).get(i8);
                    o15 = bridge.Runtime.cast(o15, api.R5.CubicCurveData.class);
                    ((api.R5.CubicCurveData) o13).e(Float.intBitsToFloat(i9), Float.intBitsToFloat(i11));
                    ((api.R5.CubicCurveData) o13).f(Float.intBitsToFloat(i9), Float.intBitsToFloat(i11));
                    if (i7 != 0) { block = 24; continue; }
                case 23:
                    ((api.T5.ShapeData) o3).f(Float.intBitsToFloat(i9), Float.intBitsToFloat(i11));
                case 24:
                    ((api.R5.CubicCurveData) o15).d(Float.intBitsToFloat(i1), Float.intBitsToFloat(i14));
                    i1 = i8 + 1;
                    o1 = ((api.java.util.List) o4).get(i1);
                    o1 = bridge.Runtime.cast(o1, api.R5.CubicCurveData.class);
                    ((api.R5.CubicCurveData) o15).e(Float.intBitsToFloat(i6), Float.intBitsToFloat(i10));
                    ((api.R5.CubicCurveData) o15).f(Float.intBitsToFloat(i0), Float.intBitsToFloat(i12));
                    ((api.R5.CubicCurveData) o1).d(Float.intBitsToFloat(i0), Float.intBitsToFloat(i12));
                    i8 = i8 + 2;
                    block = 26; continue;
                case 25:
                    o16 = o0;
                    i0 = i8 + -1;
                    i1 = ((api.java.util.List) o4).size();
                    i0 = api.O5.RoundedCornersContent.f(i0, i1);
                    o0 = ((api.java.util.List) o4).get(i0);
                    o0 = bridge.Runtime.cast(o0, api.R5.CubicCurveData.class);
                    o1 = ((api.java.util.List) o4).get(i8);
                    o1 = bridge.Runtime.cast(o1, api.R5.CubicCurveData.class);
                    o6 = ((api.R5.CubicCurveData) o10).c();
                    i6 = Float.floatToRawIntBits(((api.android.graphics.PointF) o6).x);
                    o11 = ((api.R5.CubicCurveData) o10).c();
                    i11 = Float.floatToRawIntBits(((api.android.graphics.PointF) o11).y);
                    ((api.R5.CubicCurveData) o0).e(Float.intBitsToFloat(i6), Float.intBitsToFloat(i11));
                    o6 = ((api.R5.CubicCurveData) o10).c();
                    i6 = Float.floatToRawIntBits(((api.android.graphics.PointF) o6).x);
                    o10 = ((api.R5.CubicCurveData) o10).c();
                    i10 = Float.floatToRawIntBits(((api.android.graphics.PointF) o10).y);
                    ((api.R5.CubicCurveData) o0).f(Float.intBitsToFloat(i6), Float.intBitsToFloat(i10));
                    o0 = ((api.R5.CubicCurveData) o9).c();
                    i0 = Float.floatToRawIntBits(((api.android.graphics.PointF) o0).x);
                    o6 = ((api.R5.CubicCurveData) o9).c();
                    i6 = Float.floatToRawIntBits(((api.android.graphics.PointF) o6).y);
                    ((api.R5.CubicCurveData) o1).d(Float.intBitsToFloat(i0), Float.intBitsToFloat(i6));
                    i8 = i8 + 1;
                case 26:
                    i7 = i7 + 1;
                    o1 = self;
                    o0 = o16;
                    block = 5; continue;
                case 27:
                    return o3;
            }
        }
    }

    /** g()LP5/a; */
    public static Object g(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.O5.RoundedCornersContent) self).c;
        return o0;
    }

    /** i(LT5/n;)LT5/n; */
    public static Object i(Object self, Object arg1) throws Throwable {
        Object o0 = null, o2 = null, o3 = null, o4 = null, o6 = null, o7 = null, o8 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, i4 = 0, i5 = 0, i6 = 0, i7 = 0, i8 = 0, i9 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.T5.ShapeData) arg1).a();
                    i1 = ((api.T5.ShapeData) arg1).d();
                    i2 = ((api.java.util.List) o0).size();
                    i3 = 1;
                    i2 = i2 - i3;
                    i4 = 0;
                    o4 = null;
                    i5 = i4;
                case 1:
                    if (i2 < 0) { block = 21; continue; }
                case 2:
                    o6 = ((api.java.util.List) o0).get(i2);
                    o6 = bridge.Runtime.cast(o6, api.R5.CubicCurveData.class);
                    i7 = i2 + -1;
                    i8 = ((api.java.util.List) o0).size();
                    i7 = api.O5.RoundedCornersContent.f(i7, i8);
                    o7 = ((api.java.util.List) o0).get(i7);
                    o7 = bridge.Runtime.cast(o7, api.R5.CubicCurveData.class);
                    if (i2 != 0) { block = 5; continue; }
                case 3:
                    if (i1 != 0) { block = 5; continue; }
                case 4:
                    o8 = ((api.T5.ShapeData) arg1).b();
                    block = 6; continue;
                case 5:
                    o8 = ((api.R5.CubicCurveData) o7).c();
                case 6:
                    if (i2 != 0) { block = 9; continue; }
                case 7:
                    if (i1 != 0) { block = 9; continue; }
                case 8:
                    o7 = o8;
                    block = 10; continue;
                case 9:
                    o7 = ((api.R5.CubicCurveData) o7).b();
                case 10:
                    o6 = ((api.R5.CubicCurveData) o6).a();
                    i9 = ((api.T5.ShapeData) arg1).d();
                    if (i9 != 0) { block = 14; continue; }
                case 11:
                    if (i2 != 0) { block = 14; continue; }
                case 12:
                    i9 = ((api.java.util.List) o0).size();
                    i9 = i9 - i3;
                    if (i2 != i9) { block = 14; continue; }
                case 13:
                    i9 = i3;
                    block = 15; continue;
                case 14:
                    i9 = i4;
                case 15:
                    i7 = ((api.android.graphics.PointF) o7).$equals(o8);
                    if (i7 == 0) { block = 19; continue; }
                case 16:
                    i6 = ((api.android.graphics.PointF) o6).$equals(o8);
                    if (i6 == 0) { block = 19; continue; }
                case 17:
                    if (i9 != 0) { block = 19; continue; }
                case 18:
                    i5 = i5 + 2;
                    block = 20; continue;
                case 19:
                    i5 = i5 + 1;
                case 20:
                    i2 = i2 + -1;
                    block = 1; continue;
                case 21:
                    arg1 = ((api.O5.RoundedCornersContent) self).d;
                    if (arg1 == null) { block = 23; continue; }
                case 22:
                    arg1 = ((api.T5.ShapeData) arg1).a();
                    iA1 = ((api.java.util.List) arg1).size();
                    if (iA1 == i5) { block = 27; continue; }
                case 23:
                    arg1 = api.java.util.ArrayList.$allocate();
                    ((api.java.util.ArrayList) arg1).$init(i5);
                    i0 = i4;
                case 24:
                    if (i0 >= i5) { block = 26; continue; }
                case 25:
                    o2 = api.R5.CubicCurveData.$allocate();
                    ((api.R5.CubicCurveData) o2).$init();
                    ((api.java.util.List) arg1).add(o2);
                    i0 = i0 + 1;
                    block = 24; continue;
                case 26:
                    o0 = api.T5.ShapeData.$allocate();
                    o2 = api.android.graphics.PointF.$allocate();
                    i3 = 0;
                    o3 = null;
                    ((api.android.graphics.PointF) o2).$init(Float.intBitsToFloat(i3), Float.intBitsToFloat(i3));
                    ((api.T5.ShapeData) o0).$init(o2, i4, arg1);
                    ((api.O5.RoundedCornersContent) self).d = o0;
                case 27:
                    arg1 = ((api.O5.RoundedCornersContent) self).d;
                    ((api.T5.ShapeData) arg1).e(i1);
                    arg1 = ((api.O5.RoundedCornersContent) self).d;
                    return arg1;
            }
        }
    }
}
