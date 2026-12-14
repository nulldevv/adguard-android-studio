package lowered.P5;

/** P5.p */
public final class p {
    /** Landroid/graphics/Matrix; */
    public Object a;
    /** Landroid/graphics/Matrix; */
    public Object b;
    /** Landroid/graphics/Matrix; */
    public Object c;
    /** Landroid/graphics/Matrix; */
    public Object d;
    /** [F */
    public float[] e;
    /** LP5/a; */
    public Object f;
    /** LP5/a; */
    public Object g;
    /** LP5/a; */
    public Object h;
    /** LP5/a; */
    public Object i;
    /** LP5/a; */
    public Object j;
    /** LP5/d; */
    public Object k;
    /** LP5/d; */
    public Object l;
    /** LP5/a; */
    public Object m;
    /** LP5/a; */
    public Object n;

    /** <init>(LS5/l;)V */
    public static void initialize(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    ((api.java.lang.Object) self).$init();
                    o0 = api.android.graphics.Matrix.$allocate();
                    ((api.android.graphics.Matrix) o0).$init();
                    ((api.P5.p) self).a = o0;
                    o0 = ((api.S5.l) arg1).c();
                    i1 = 0;
                    o1 = null;
                    if (o0 != null) { block = 2; continue; }
                case 1:
                    o0 = o1;
                    block = 3; continue;
                case 2:
                    o0 = ((api.S5.l) arg1).c();
                    o0 = ((api.S5.e) o0).m();
                case 3:
                    ((api.P5.p) self).f = o0;
                    o0 = ((api.S5.l) arg1).f();
                    if (o0 != null) { block = 5; continue; }
                case 4:
                    o0 = o1;
                    block = 6; continue;
                case 5:
                    o0 = ((api.S5.l) arg1).f();
                    o0 = ((api.S5.m) o0).m();
                case 6:
                    ((api.P5.p) self).g = o0;
                    o0 = ((api.S5.l) arg1).h();
                    if (o0 != null) { block = 8; continue; }
                case 7:
                    o0 = o1;
                    block = 9; continue;
                case 8:
                    o0 = ((api.S5.l) arg1).h();
                    o0 = ((api.S5.g) o0).m();
                case 9:
                    ((api.P5.p) self).h = o0;
                    o0 = ((api.S5.l) arg1).g();
                    if (o0 != null) { block = 11; continue; }
                case 10:
                    o0 = o1;
                    block = 12; continue;
                case 11:
                    o0 = ((api.S5.l) arg1).g();
                    o0 = ((api.S5.b) o0).m();
                case 12:
                    ((api.P5.p) self).i = o0;
                    o0 = ((api.S5.l) arg1).i();
                    if (o0 != null) { block = 14; continue; }
                case 13:
                    o0 = o1;
                    block = 15; continue;
                case 14:
                    o0 = ((api.S5.l) arg1).i();
                    o0 = ((api.S5.b) o0).m();
                    o0 = bridge.Runtime.cast(o0, api.P5.d.class);
                case 15:
                    ((api.P5.p) self).k = o0;
                    if (o0 == null) { block = 17; continue; }
                case 16:
                    o0 = api.android.graphics.Matrix.$allocate();
                    ((api.android.graphics.Matrix) o0).$init();
                    ((api.P5.p) self).b = o0;
                    o0 = api.android.graphics.Matrix.$allocate();
                    ((api.android.graphics.Matrix) o0).$init();
                    ((api.P5.p) self).c = o0;
                    o0 = api.android.graphics.Matrix.$allocate();
                    ((api.android.graphics.Matrix) o0).$init();
                    ((api.P5.p) self).d = o0;
                    i0 = 9;
                    o0 = new float[i0];
                    ((api.P5.p) self).e = o0;
                    block = 18; continue;
                case 17:
                    ((api.P5.p) self).b = o1;
                    ((api.P5.p) self).c = o1;
                    ((api.P5.p) self).d = o1;
                    ((api.P5.p) self).e = o1;
                case 18:
                    o0 = ((api.S5.l) arg1).j();
                    if (o0 != null) { block = 20; continue; }
                case 19:
                    o0 = o1;
                    block = 21; continue;
                case 20:
                    o0 = ((api.S5.l) arg1).j();
                    o0 = ((api.S5.b) o0).m();
                    o0 = bridge.Runtime.cast(o0, api.P5.d.class);
                case 21:
                    ((api.P5.p) self).l = o0;
                    o0 = ((api.S5.l) arg1).e();
                    if (o0 == null) { block = 23; continue; }
                case 22:
                    o0 = ((api.S5.l) arg1).e();
                    o0 = ((api.S5.d) o0).m();
                    ((api.P5.p) self).j = o0;
                case 23:
                    o0 = ((api.S5.l) arg1).k();
                    if (o0 == null) { block = 25; continue; }
                case 24:
                    o0 = ((api.S5.l) arg1).k();
                    o0 = ((api.S5.b) o0).m();
                    ((api.P5.p) self).m = o0;
                    block = 26; continue;
                case 25:
                    ((api.P5.p) self).m = o1;
                case 26:
                    o0 = ((api.S5.l) arg1).d();
                    if (o0 == null) { block = 28; continue; }
                case 27:
                    arg1 = ((api.S5.l) arg1).d();
                    arg1 = ((api.S5.b) arg1).m();
                    ((api.P5.p) self).n = arg1;
                    block = 29; continue;
                case 28:
                    ((api.P5.p) self).n = o1;
                case 29:
                    return;
            }
        }
    }

    /** a(LU5/b;)V */
    public static void a(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        o0 = ((api.P5.p) self).j;
        ((api.U5.b) arg1).i(o0);
        o0 = ((api.P5.p) self).m;
        ((api.U5.b) arg1).i(o0);
        o0 = ((api.P5.p) self).n;
        ((api.U5.b) arg1).i(o0);
        o0 = ((api.P5.p) self).f;
        ((api.U5.b) arg1).i(o0);
        o0 = ((api.P5.p) self).g;
        ((api.U5.b) arg1).i(o0);
        o0 = ((api.P5.p) self).h;
        ((api.U5.b) arg1).i(o0);
        o0 = ((api.P5.p) self).i;
        ((api.U5.b) arg1).i(o0);
        o0 = ((api.P5.p) self).k;
        ((api.U5.b) arg1).i(o0);
        o0 = ((api.P5.p) self).l;
        ((api.U5.b) arg1).i(o0);
        return;
    }

    /** b(LP5/a$b;)V */
    public static void b(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.P5.p) self).j;
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    ((api.P5.a) o0).a(arg1);
                case 2:
                    o0 = ((api.P5.p) self).m;
                    if (o0 == null) { block = 4; continue; }
                case 3:
                    ((api.P5.a) o0).a(arg1);
                case 4:
                    o0 = ((api.P5.p) self).n;
                    if (o0 == null) { block = 6; continue; }
                case 5:
                    ((api.P5.a) o0).a(arg1);
                case 6:
                    o0 = ((api.P5.p) self).f;
                    if (o0 == null) { block = 8; continue; }
                case 7:
                    ((api.P5.a) o0).a(arg1);
                case 8:
                    o0 = ((api.P5.p) self).g;
                    if (o0 == null) { block = 10; continue; }
                case 9:
                    ((api.P5.a) o0).a(arg1);
                case 10:
                    o0 = ((api.P5.p) self).h;
                    if (o0 == null) { block = 12; continue; }
                case 11:
                    ((api.P5.a) o0).a(arg1);
                case 12:
                    o0 = ((api.P5.p) self).i;
                    if (o0 == null) { block = 14; continue; }
                case 13:
                    ((api.P5.a) o0).a(arg1);
                case 14:
                    o0 = ((api.P5.p) self).k;
                    if (o0 == null) { block = 16; continue; }
                case 15:
                    ((api.P5.a) o0).a(arg1);
                case 16:
                    o0 = ((api.P5.p) self).l;
                    if (o0 == null) { block = 18; continue; }
                case 17:
                    ((api.P5.a) o0).a(arg1);
                case 18:
                    return;
            }
        }
    }

    /** c(Ljava/lang/Object;LZ5/c;)Z */
    public static int c(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0, i1 = 0, i2 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.com.airbnb.lottie.I.f;
                    if (arg1 != o0) { block = 4; continue; }
                case 1:
                    arg1 = ((api.P5.p) self).f;
                    if (arg1 != null) { block = 3; continue; }
                case 2:
                    arg1 = api.P5.q.$allocate();
                    o0 = api.android.graphics.PointF.$allocate();
                    ((api.android.graphics.PointF) o0).$init();
                    ((api.P5.q) arg1).$init(arg2, o0);
                    ((api.P5.p) self).f = arg1;
                    block = 42; continue;
                case 3:
                    ((api.P5.a) arg1).n(arg2);
                    block = 42; continue;
                case 4:
                    o0 = api.com.airbnb.lottie.I.g;
                    if (arg1 != o0) { block = 8; continue; }
                case 5:
                    arg1 = ((api.P5.p) self).g;
                    if (arg1 != null) { block = 7; continue; }
                case 6:
                    arg1 = api.P5.q.$allocate();
                    o0 = api.android.graphics.PointF.$allocate();
                    ((api.android.graphics.PointF) o0).$init();
                    ((api.P5.q) arg1).$init(arg2, o0);
                    ((api.P5.p) self).g = arg1;
                    block = 42; continue;
                case 7:
                    ((api.P5.a) arg1).n(arg2);
                    block = 42; continue;
                case 8:
                    o0 = api.com.airbnb.lottie.I.h;
                    if (arg1 != o0) { block = 11; continue; }
                case 9:
                    o0 = ((api.P5.p) self).g;
                    i1 = (o0 instanceof api.P5.n ? 1 : 0);
                    if (i1 == 0) { block = 11; continue; }
                case 10:
                    o0 = bridge.Runtime.cast(o0, api.P5.n.class);
                    ((api.P5.n) o0).r(arg2);
                    block = 42; continue;
                case 11:
                    o0 = api.com.airbnb.lottie.I.i;
                    if (arg1 != o0) { block = 14; continue; }
                case 12:
                    o0 = ((api.P5.p) self).g;
                    i1 = (o0 instanceof api.P5.n ? 1 : 0);
                    if (i1 == 0) { block = 14; continue; }
                case 13:
                    o0 = bridge.Runtime.cast(o0, api.P5.n.class);
                    ((api.P5.n) o0).s(arg2);
                    block = 42; continue;
                case 14:
                    o0 = api.com.airbnb.lottie.I.o;
                    if (arg1 != o0) { block = 18; continue; }
                case 15:
                    arg1 = ((api.P5.p) self).h;
                    if (arg1 != null) { block = 17; continue; }
                case 16:
                    arg1 = api.P5.q.$allocate();
                    o0 = api.Z5.d.$allocate();
                    ((api.Z5.d) o0).$init();
                    ((api.P5.q) arg1).$init(arg2, o0);
                    ((api.P5.p) self).h = arg1;
                    block = 42; continue;
                case 17:
                    ((api.P5.a) arg1).n(arg2);
                    block = 42; continue;
                case 18:
                    o0 = api.com.airbnb.lottie.I.p;
                    i1 = 0;
                    o1 = null;
                    if (arg1 != o0) { block = 22; continue; }
                case 19:
                    arg1 = ((api.P5.p) self).i;
                    if (arg1 != null) { block = 21; continue; }
                case 20:
                    arg1 = api.P5.q.$allocate();
                    o0 = api.java.lang.Float.valueOf(Float.intBitsToFloat(i1));
                    ((api.P5.q) arg1).$init(arg2, o0);
                    ((api.P5.p) self).i = arg1;
                    block = 42; continue;
                case 21:
                    ((api.P5.a) arg1).n(arg2);
                    block = 42; continue;
                case 22:
                    o0 = api.com.airbnb.lottie.I.c;
                    if (arg1 != o0) { block = 26; continue; }
                case 23:
                    arg1 = ((api.P5.p) self).j;
                    if (arg1 != null) { block = 25; continue; }
                case 24:
                    arg1 = api.P5.q.$allocate();
                    i0 = 100;
                    o0 = api.java.lang.Integer.valueOf(i0);
                    ((api.P5.q) arg1).$init(arg2, o0);
                    ((api.P5.p) self).j = arg1;
                    block = 42; continue;
                case 25:
                    ((api.P5.a) arg1).n(arg2);
                    block = 42; continue;
                case 26:
                    o0 = api.com.airbnb.lottie.I.C;
                    i2 = 0x42c80000;
                    if (arg1 != o0) { block = 30; continue; }
                case 27:
                    arg1 = ((api.P5.p) self).m;
                    if (arg1 != null) { block = 29; continue; }
                case 28:
                    arg1 = api.P5.q.$allocate();
                    o0 = api.java.lang.Float.valueOf(Float.intBitsToFloat(i2));
                    ((api.P5.q) arg1).$init(arg2, o0);
                    ((api.P5.p) self).m = arg1;
                    block = 42; continue;
                case 29:
                    ((api.P5.a) arg1).n(arg2);
                    block = 42; continue;
                case 30:
                    o0 = api.com.airbnb.lottie.I.D;
                    if (arg1 != o0) { block = 34; continue; }
                case 31:
                    arg1 = ((api.P5.p) self).n;
                    if (arg1 != null) { block = 33; continue; }
                case 32:
                    arg1 = api.P5.q.$allocate();
                    o0 = api.java.lang.Float.valueOf(Float.intBitsToFloat(i2));
                    ((api.P5.q) arg1).$init(arg2, o0);
                    ((api.P5.p) self).n = arg1;
                    block = 42; continue;
                case 33:
                    ((api.P5.a) arg1).n(arg2);
                    block = 42; continue;
                case 34:
                    o0 = api.com.airbnb.lottie.I.q;
                    if (arg1 != o0) { block = 38; continue; }
                case 35:
                    arg1 = ((api.P5.p) self).k;
                    if (arg1 != null) { block = 37; continue; }
                case 36:
                    arg1 = api.P5.d.$allocate();
                    o0 = api.Z5.a.$allocate();
                    o1 = api.java.lang.Float.valueOf(Float.intBitsToFloat(i1));
                    ((api.Z5.a) o0).$init(o1);
                    o0 = api.java.util.Collections.singletonList(o0);
                    ((api.P5.d) arg1).$init(o0);
                    ((api.P5.p) self).k = arg1;
                case 37:
                    arg1 = ((api.P5.p) self).k;
                    ((api.P5.a) arg1).n(arg2);
                    block = 42; continue;
                case 38:
                    o0 = api.com.airbnb.lottie.I.r;
                    if (arg1 != o0) { block = 43; continue; }
                case 39:
                    arg1 = ((api.P5.p) self).l;
                    if (arg1 != null) { block = 41; continue; }
                case 40:
                    arg1 = api.P5.d.$allocate();
                    o0 = api.Z5.a.$allocate();
                    o1 = api.java.lang.Float.valueOf(Float.intBitsToFloat(i1));
                    ((api.Z5.a) o0).$init(o1);
                    o0 = api.java.util.Collections.singletonList(o0);
                    ((api.P5.d) arg1).$init(o0);
                    ((api.P5.p) self).l = arg1;
                case 41:
                    arg1 = ((api.P5.p) self).l;
                    ((api.P5.a) arg1).n(arg2);
                case 42:
                    iA1 = 1;
                    return iA1;
                case 43:
                    iA1 = 0;
                    arg1 = null;
                    return iA1;
            }
        }
    }

    /** d()V */
    public static void d(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i0 = 0, i1 = 0, i2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = 0;
                    o0 = null;
                case 1:
                    i1 = 9;
                    if (i0 >= i1) { block = 3; continue; }
                case 2:
                    o1 = ((api.P5.p) self).e;
                    i2 = 0;
                    o2 = null;
                    ((float[]) o1)[i0] = Float.intBitsToFloat(i2);
                    i0 = i0 + 1;
                    block = 1; continue;
                case 3:
                    return;
            }
        }
    }

    /** e()LP5/a; */
    public static Object e(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.P5.p) self).n;
        return o0;
    }

    /** f()Landroid/graphics/Matrix; */
    public static Object f(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o5 = null, o6 = null, o12 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, i4 = 0, i5 = 0, i6 = 0, i7 = 0, i8 = 0, i9 = 0, i10 = 0, i11 = 0;
        long l4 = 0L, l5 = 0L;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.P5.p) self).a;
                    ((api.android.graphics.Matrix) o0).reset();
                    o0 = ((api.P5.p) self).g;
                    i1 = 0;
                    o1 = null;
                    if (o0 == null) { block = 5; continue; }
                case 1:
                    o0 = ((api.P5.a) o0).h();
                    o0 = bridge.Runtime.cast(o0, api.android.graphics.PointF.class);
                    if (o0 == null) { block = 5; continue; }
                case 2:
                    i2 = Float.floatToRawIntBits(((api.android.graphics.PointF) o0).x);
                    i3 = bridge.Runtime.cmpl(Float.intBitsToFloat(i2), Float.intBitsToFloat(i1));
                    if (i3 != 0) { block = 4; continue; }
                case 3:
                    i3 = Float.floatToRawIntBits(((api.android.graphics.PointF) o0).y);
                    i3 = bridge.Runtime.cmpl(Float.intBitsToFloat(i3), Float.intBitsToFloat(i1));
                    if (i3 == 0) { block = 5; continue; }
                case 4:
                    o3 = ((api.P5.p) self).a;
                    i0 = Float.floatToRawIntBits(((api.android.graphics.PointF) o0).y);
                    ((api.android.graphics.Matrix) o3).preTranslate(Float.intBitsToFloat(i2), Float.intBitsToFloat(i0));
                case 5:
                    o0 = ((api.P5.p) self).i;
                    if (o0 == null) { block = 11; continue; }
                case 6:
                    i2 = (o0 instanceof api.P5.q ? 1 : 0);
                    if (i2 == 0) { block = 8; continue; }
                case 7:
                    o0 = ((api.P5.a) o0).h();
                    o0 = bridge.Runtime.cast(o0, api.java.lang.Float.class);
                    i0 = Float.floatToRawIntBits(((api.java.lang.Float) o0).floatValue());
                    block = 9; continue;
                case 8:
                    o0 = bridge.Runtime.cast(o0, api.P5.d.class);
                    i0 = Float.floatToRawIntBits(((api.P5.d) o0).p());
                case 9:
                    i2 = bridge.Runtime.cmpl(Float.intBitsToFloat(i0), Float.intBitsToFloat(i1));
                    if (i2 == 0) { block = 11; continue; }
                case 10:
                    o2 = ((api.P5.p) self).a;
                    ((api.android.graphics.Matrix) o2).preRotate(Float.intBitsToFloat(i0));
                case 11:
                    o0 = ((api.P5.p) self).k;
                    i2 = 0x3f800000;
                    if (o0 == null) { block = 19; continue; }
                case 12:
                    o3 = ((api.P5.p) self).l;
                    i4 = 0x42b40000;
                    if (o3 != null) { block = 14; continue; }
                case 13:
                    i3 = i1;
                    block = 15; continue;
                case 14:
                    i3 = Float.floatToRawIntBits(((api.P5.d) o3).p());
                    i3 = Float.floatToRawIntBits(-Float.intBitsToFloat(i3));
                    i3 = Float.floatToRawIntBits(Float.intBitsToFloat(i3) + Float.intBitsToFloat(i4));
                    l5 = Double.doubleToRawLongBits((double) Float.intBitsToFloat(i3));
                    l5 = Double.doubleToRawLongBits(api.java.lang.Math.toRadians(Double.longBitsToDouble(l5)));
                    l5 = Double.doubleToRawLongBits(api.java.lang.Math.cos(Double.longBitsToDouble(l5)));
                    i3 = Float.floatToRawIntBits((float) Double.longBitsToDouble(l5));
                case 15:
                    o5 = ((api.P5.p) self).l;
                    if (o5 != null) { block = 17; continue; }
                case 16:
                    i4 = i2;
                    block = 18; continue;
                case 17:
                    i5 = Float.floatToRawIntBits(((api.P5.d) o5).p());
                    i5 = Float.floatToRawIntBits(-Float.intBitsToFloat(i5));
                    i5 = Float.floatToRawIntBits(Float.intBitsToFloat(i5) + Float.intBitsToFloat(i4));
                    l4 = Double.doubleToRawLongBits((double) Float.intBitsToFloat(i5));
                    l4 = Double.doubleToRawLongBits(api.java.lang.Math.toRadians(Double.longBitsToDouble(l4)));
                    l4 = Double.doubleToRawLongBits(api.java.lang.Math.sin(Double.longBitsToDouble(l4)));
                    i4 = Float.floatToRawIntBits((float) Double.longBitsToDouble(l4));
                case 18:
                    i0 = Float.floatToRawIntBits(((api.P5.d) o0).p());
                    l5 = Double.doubleToRawLongBits((double) Float.intBitsToFloat(i0));
                    l5 = Double.doubleToRawLongBits(api.java.lang.Math.toRadians(Double.longBitsToDouble(l5)));
                    l5 = Double.doubleToRawLongBits(api.java.lang.Math.tan(Double.longBitsToDouble(l5)));
                    i0 = Float.floatToRawIntBits((float) Double.longBitsToDouble(l5));
                    ((api.P5.p) self).d();
                    o5 = ((api.P5.p) self).e;
                    i6 = 0;
                    o6 = null;
                    ((float[]) o5)[i6] = Float.intBitsToFloat(i3);
                    i7 = 1;
                    ((float[]) o5)[i7] = Float.intBitsToFloat(i4);
                    i8 = Float.floatToRawIntBits(-Float.intBitsToFloat(i4));
                    i9 = 3;
                    ((float[]) o5)[i9] = Float.intBitsToFloat(i8);
                    i10 = 4;
                    ((float[]) o5)[i10] = Float.intBitsToFloat(i3);
                    i11 = 8;
                    ((float[]) o5)[i11] = Float.intBitsToFloat(i2);
                    o12 = ((api.P5.p) self).b;
                    ((api.android.graphics.Matrix) o12).setValues(o5);
                    ((api.P5.p) self).d();
                    o5 = ((api.P5.p) self).e;
                    ((float[]) o5)[i6] = Float.intBitsToFloat(i2);
                    ((float[]) o5)[i9] = Float.intBitsToFloat(i0);
                    ((float[]) o5)[i10] = Float.intBitsToFloat(i2);
                    ((float[]) o5)[i11] = Float.intBitsToFloat(i2);
                    o0 = ((api.P5.p) self).c;
                    ((api.android.graphics.Matrix) o0).setValues(o5);
                    ((api.P5.p) self).d();
                    o0 = ((api.P5.p) self).e;
                    ((float[]) o0)[i6] = Float.intBitsToFloat(i3);
                    ((float[]) o0)[i7] = Float.intBitsToFloat(i8);
                    ((float[]) o0)[i9] = Float.intBitsToFloat(i4);
                    ((float[]) o0)[i10] = Float.intBitsToFloat(i3);
                    ((float[]) o0)[i11] = Float.intBitsToFloat(i2);
                    o3 = ((api.P5.p) self).d;
                    ((api.android.graphics.Matrix) o3).setValues(o0);
                    o0 = ((api.P5.p) self).c;
                    o3 = ((api.P5.p) self).b;
                    ((api.android.graphics.Matrix) o0).preConcat(o3);
                    o0 = ((api.P5.p) self).d;
                    o3 = ((api.P5.p) self).c;
                    ((api.android.graphics.Matrix) o0).preConcat(o3);
                    o0 = ((api.P5.p) self).a;
                    o3 = ((api.P5.p) self).d;
                    ((api.android.graphics.Matrix) o0).preConcat(o3);
                case 19:
                    o0 = ((api.P5.p) self).h;
                    if (o0 == null) { block = 23; continue; }
                case 20:
                    o0 = ((api.P5.a) o0).h();
                    o0 = bridge.Runtime.cast(o0, api.Z5.d.class);
                    i3 = Float.floatToRawIntBits(((api.Z5.d) o0).b());
                    i3 = bridge.Runtime.cmpl(Float.intBitsToFloat(i3), Float.intBitsToFloat(i2));
                    if (i3 != 0) { block = 22; continue; }
                case 21:
                    i3 = Float.floatToRawIntBits(((api.Z5.d) o0).c());
                    i2 = bridge.Runtime.cmpl(Float.intBitsToFloat(i3), Float.intBitsToFloat(i2));
                    if (i2 == 0) { block = 23; continue; }
                case 22:
                    o2 = ((api.P5.p) self).a;
                    i3 = Float.floatToRawIntBits(((api.Z5.d) o0).b());
                    i0 = Float.floatToRawIntBits(((api.Z5.d) o0).c());
                    ((api.android.graphics.Matrix) o2).preScale(Float.intBitsToFloat(i3), Float.intBitsToFloat(i0));
                case 23:
                    o0 = ((api.P5.p) self).f;
                    if (o0 == null) { block = 27; continue; }
                case 24:
                    o0 = ((api.P5.a) o0).h();
                    o0 = bridge.Runtime.cast(o0, api.android.graphics.PointF.class);
                    i2 = Float.floatToRawIntBits(((api.android.graphics.PointF) o0).x);
                    i3 = bridge.Runtime.cmpl(Float.intBitsToFloat(i2), Float.intBitsToFloat(i1));
                    if (i3 != 0) { block = 26; continue; }
                case 25:
                    i3 = Float.floatToRawIntBits(((api.android.graphics.PointF) o0).y);
                    i1 = bridge.Runtime.cmpl(Float.intBitsToFloat(i3), Float.intBitsToFloat(i1));
                    if (i1 == 0) { block = 27; continue; }
                case 26:
                    o1 = ((api.P5.p) self).a;
                    i2 = Float.floatToRawIntBits(-Float.intBitsToFloat(i2));
                    i0 = Float.floatToRawIntBits(((api.android.graphics.PointF) o0).y);
                    i0 = Float.floatToRawIntBits(-Float.intBitsToFloat(i0));
                    ((api.android.graphics.Matrix) o1).preTranslate(Float.intBitsToFloat(i2), Float.intBitsToFloat(i0));
                case 27:
                    o0 = ((api.P5.p) self).a;
                    return o0;
            }
        }
    }

    /** g(F)Landroid/graphics/Matrix; */
    public static Object g(Object self, float arg1) throws Throwable {
        int bits1 = Float.floatToRawIntBits(arg1);
        Object o0 = null, o1 = null, o2 = null, o3 = null, oA1 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, i4 = 0;
        long l3 = 0L, l4 = 0L, l5 = 0L, l7 = 0L;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.P5.p) self).g;
                    i1 = 0;
                    o1 = null;
                    if (o0 != null) { block = 2; continue; }
                case 1:
                    o0 = o1;
                    block = 3; continue;
                case 2:
                    o0 = ((api.P5.a) o0).h();
                    o0 = bridge.Runtime.cast(o0, api.android.graphics.PointF.class);
                case 3:
                    o2 = ((api.P5.p) self).h;
                    if (o2 != null) { block = 5; continue; }
                case 4:
                    o2 = o1;
                    block = 6; continue;
                case 5:
                    o2 = ((api.P5.a) o2).h();
                    o2 = bridge.Runtime.cast(o2, api.Z5.d.class);
                case 6:
                    o3 = ((api.P5.p) self).a;
                    ((api.android.graphics.Matrix) o3).reset();
                    if (o0 == null) { block = 8; continue; }
                case 7:
                    o3 = ((api.P5.p) self).a;
                    i4 = Float.floatToRawIntBits(((api.android.graphics.PointF) o0).x);
                    i4 = Float.floatToRawIntBits(Float.intBitsToFloat(i4) * Float.intBitsToFloat(bits1));
                    i0 = Float.floatToRawIntBits(((api.android.graphics.PointF) o0).y);
                    i0 = Float.floatToRawIntBits(Float.intBitsToFloat(i0) * Float.intBitsToFloat(bits1));
                    ((api.android.graphics.Matrix) o3).preTranslate(Float.intBitsToFloat(i4), Float.intBitsToFloat(i0));
                case 8:
                    if (o2 == null) { block = 10; continue; }
                case 9:
                    o0 = ((api.P5.p) self).a;
                    i3 = Float.floatToRawIntBits(((api.Z5.d) o2).b());
                    l3 = Double.doubleToRawLongBits((double) Float.intBitsToFloat(i3));
                    l5 = Double.doubleToRawLongBits((double) Float.intBitsToFloat(bits1));
                    l3 = Double.doubleToRawLongBits(api.java.lang.Math.pow(Double.longBitsToDouble(l3), Double.longBitsToDouble(l5)));
                    i3 = Float.floatToRawIntBits((float) Double.longBitsToDouble(l3));
                    i2 = Float.floatToRawIntBits(((api.Z5.d) o2).c());
                    l7 = Double.doubleToRawLongBits((double) Float.intBitsToFloat(i2));
                    l4 = Double.doubleToRawLongBits(api.java.lang.Math.pow(Double.longBitsToDouble(l7), Double.longBitsToDouble(l5)));
                    i2 = Float.floatToRawIntBits((float) Double.longBitsToDouble(l4));
                    ((api.android.graphics.Matrix) o0).preScale(Float.intBitsToFloat(i3), Float.intBitsToFloat(i2));
                case 10:
                    o0 = ((api.P5.p) self).i;
                    if (o0 == null) { block = 21; continue; }
                case 11:
                    o0 = ((api.P5.a) o0).h();
                    o0 = bridge.Runtime.cast(o0, api.java.lang.Float.class);
                    i0 = Float.floatToRawIntBits(((api.java.lang.Float) o0).floatValue());
                    o2 = ((api.P5.p) self).f;
                    if (o2 != null) { block = 13; continue; }
                case 12:
                    block = 14; continue;
                case 13:
                    o1 = ((api.P5.a) o2).h();
                    o1 = bridge.Runtime.cast(o1, api.android.graphics.PointF.class);
                case 14:
                    o2 = ((api.P5.p) self).a;
                    i0 = Float.floatToRawIntBits(Float.intBitsToFloat(i0) * Float.intBitsToFloat(bits1));
                    bits1 = 0;
                    oA1 = null;
                    if (o1 != null) { block = 16; continue; }
                case 15:
                    i3 = bits1;
                    block = 17; continue;
                case 16:
                    i3 = Float.floatToRawIntBits(((api.android.graphics.PointF) o1).x);
                case 17:
                    if (o1 != null) { block = 19; continue; }
                case 18:
                    block = 20; continue;
                case 19:
                    bits1 = Float.floatToRawIntBits(((api.android.graphics.PointF) o1).y);
                case 20:
                    ((api.android.graphics.Matrix) o2).preRotate(Float.intBitsToFloat(i0), Float.intBitsToFloat(i3), Float.intBitsToFloat(bits1));
                case 21:
                    oA1 = ((api.P5.p) self).a;
                    return oA1;
            }
        }
    }

    /** h()LP5/a; */
    public static Object h(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.P5.p) self).j;
        return o0;
    }

    /** i()LP5/a; */
    public static Object i(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.P5.p) self).m;
        return o0;
    }

    /** j(F)V */
    public static void j(Object self, float arg1) throws Throwable {
        int bits1 = Float.floatToRawIntBits(arg1);
        Object o0 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.P5.p) self).j;
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    ((api.P5.a) o0).m(Float.intBitsToFloat(bits1));
                case 2:
                    o0 = ((api.P5.p) self).m;
                    if (o0 == null) { block = 4; continue; }
                case 3:
                    ((api.P5.a) o0).m(Float.intBitsToFloat(bits1));
                case 4:
                    o0 = ((api.P5.p) self).n;
                    if (o0 == null) { block = 6; continue; }
                case 5:
                    ((api.P5.a) o0).m(Float.intBitsToFloat(bits1));
                case 6:
                    o0 = ((api.P5.p) self).f;
                    if (o0 == null) { block = 8; continue; }
                case 7:
                    ((api.P5.a) o0).m(Float.intBitsToFloat(bits1));
                case 8:
                    o0 = ((api.P5.p) self).g;
                    if (o0 == null) { block = 10; continue; }
                case 9:
                    ((api.P5.a) o0).m(Float.intBitsToFloat(bits1));
                case 10:
                    o0 = ((api.P5.p) self).h;
                    if (o0 == null) { block = 12; continue; }
                case 11:
                    ((api.P5.a) o0).m(Float.intBitsToFloat(bits1));
                case 12:
                    o0 = ((api.P5.p) self).i;
                    if (o0 == null) { block = 14; continue; }
                case 13:
                    ((api.P5.a) o0).m(Float.intBitsToFloat(bits1));
                case 14:
                    o0 = ((api.P5.p) self).k;
                    if (o0 == null) { block = 16; continue; }
                case 15:
                    ((api.P5.a) o0).m(Float.intBitsToFloat(bits1));
                case 16:
                    o0 = ((api.P5.p) self).l;
                    if (o0 == null) { block = 18; continue; }
                case 17:
                    ((api.P5.a) o0).m(Float.intBitsToFloat(bits1));
                case 18:
                    return;
            }
        }
    }
}
