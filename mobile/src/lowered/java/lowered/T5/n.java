package lowered.T5;

/** T5.n */
public final class n {
    /** Ljava/util/List; */
    public Object a;
    /** Landroid/graphics/PointF; */
    public Object b;
    public boolean c;

    /** <init>()V */
    public static void initialize(Object self) throws Throwable {
        Object o0 = null;
        ((api.java.lang.Object) self).$init();
        o0 = api.java.util.ArrayList.$allocate();
        ((api.java.util.ArrayList) o0).$init();
        ((api.T5.n) self).a = o0;
        return;
    }

    /** <init>(Landroid/graphics/PointF;ZLjava/util/List;)V */
    public static void initialize$2(Object self, Object arg1, int arg2, Object arg3) throws Throwable {
        ((api.java.lang.Object) self).$init();
        ((api.T5.n) self).b = arg1;
        ((api.T5.n) self).c = arg2;
        arg1 = api.java.util.ArrayList.$allocate();
        ((api.java.util.ArrayList) arg1).$init(arg3);
        ((api.T5.n) self).a = arg1;
        return;
    }

    /** a()Ljava/util/List; */
    public static Object a(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.T5.n) self).a;
        return o0;
    }

    /** b()Landroid/graphics/PointF; */
    public static Object b(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.T5.n) self).b;
        return o0;
    }

    /** c(LT5/n;LT5/n;F)V */
    public static void c(Object self, Object arg1, Object arg2, float arg3) throws Throwable {
        int bits3 = Float.floatToRawIntBits(arg3);
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null, o7 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, i4 = 0, i5 = 0, i6 = 0, i7 = 0, i8 = 0, i9 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.T5.n) self).b;
                    if (o0 != null) { block = 2; continue; }
                case 1:
                    o0 = api.android.graphics.PointF.$allocate();
                    ((api.android.graphics.PointF) o0).$init();
                    ((api.T5.n) self).b = o0;
                case 2:
                    i0 = ((api.T5.n) arg1).d();
                    i1 = 1;
                    if (i0 != 0) { block = 6; continue; }
                case 3:
                    i0 = ((api.T5.n) arg2).d();
                    if (i0 == 0) { block = 5; continue; }
                case 4:
                    block = 6; continue;
                case 5:
                    i0 = 0;
                    o0 = null;
                    block = 7; continue;
                case 6:
                    i0 = i1;
                case 7:
                    ((api.T5.n) self).c = i0;
                    o0 = ((api.T5.n) arg1).a();
                    i0 = ((api.java.util.List) o0).size();
                    o2 = ((api.T5.n) arg2).a();
                    i2 = ((api.java.util.List) o2).size();
                    if (i0 == i2) { block = 9; continue; }
                case 8:
                    o0 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o0).$init();
                    o2 = "Curves must have the same number of control points. Shape 1: ";
                    ((api.java.lang.StringBuilder) o0).append(o2);
                    o2 = ((api.T5.n) arg1).a();
                    i2 = ((api.java.util.List) o2).size();
                    ((api.java.lang.StringBuilder) o0).append(i2);
                    o2 = "\tShape 2: ";
                    ((api.java.lang.StringBuilder) o0).append(o2);
                    o2 = ((api.T5.n) arg2).a();
                    i2 = ((api.java.util.List) o2).size();
                    ((api.java.lang.StringBuilder) o0).append(i2);
                    o0 = ((api.java.lang.StringBuilder) o0).$toString();
                    api.Y5.d.c(o0);
                case 9:
                    o0 = ((api.T5.n) arg1).a();
                    i0 = ((api.java.util.List) o0).size();
                    o2 = ((api.T5.n) arg2).a();
                    i2 = ((api.java.util.List) o2).size();
                    i0 = api.java.lang.Math.min(i0, i2);
                    o2 = ((api.T5.n) self).a;
                    i2 = ((api.java.util.List) o2).size();
                    if (i2 >= i0) { block = 13; continue; }
                case 10:
                    o2 = ((api.T5.n) self).a;
                    i2 = ((api.java.util.List) o2).size();
                case 11:
                    if (i2 >= i0) { block = 17; continue; }
                case 12:
                    o3 = ((api.T5.n) self).a;
                    o4 = api.R5.a.$allocate();
                    ((api.R5.a) o4).$init();
                    ((api.java.util.List) o3).add(o4);
                    i2 = i2 + 1;
                    block = 11; continue;
                case 13:
                    o2 = ((api.T5.n) self).a;
                    i2 = ((api.java.util.List) o2).size();
                    if (i2 <= i0) { block = 17; continue; }
                case 14:
                    o2 = ((api.T5.n) self).a;
                    i2 = ((api.java.util.List) o2).size();
                    i2 = i2 - i1;
                case 15:
                    if (i2 < i0) { block = 17; continue; }
                case 16:
                    o3 = ((api.T5.n) self).a;
                    i4 = ((api.java.util.List) o3).size();
                    i4 = i4 - i1;
                    ((api.java.util.List) o3).remove(i4);
                    i2 = i2 + -1;
                    block = 15; continue;
                case 17:
                    o0 = ((api.T5.n) arg1).b();
                    o2 = ((api.T5.n) arg2).b();
                    i3 = Float.floatToRawIntBits(((api.android.graphics.PointF) o0).x);
                    i4 = Float.floatToRawIntBits(((api.android.graphics.PointF) o2).x);
                    i3 = Float.floatToRawIntBits(api.Y5.g.i(Float.intBitsToFloat(i3), Float.intBitsToFloat(i4), Float.intBitsToFloat(bits3)));
                    i0 = Float.floatToRawIntBits(((api.android.graphics.PointF) o0).y);
                    i2 = Float.floatToRawIntBits(((api.android.graphics.PointF) o2).y);
                    i0 = Float.floatToRawIntBits(api.Y5.g.i(Float.intBitsToFloat(i0), Float.intBitsToFloat(i2), Float.intBitsToFloat(bits3)));
                    ((api.T5.n) self).f(Float.intBitsToFloat(i3), Float.intBitsToFloat(i0));
                    o0 = ((api.T5.n) self).a;
                    i0 = ((api.java.util.List) o0).size();
                    i0 = i0 - i1;
                case 18:
                    if (i0 < 0) { block = 20; continue; }
                case 19:
                    o1 = ((api.T5.n) arg1).a();
                    o1 = ((api.java.util.List) o1).get(i0);
                    o1 = bridge.Runtime.cast(o1, api.R5.a.class);
                    o2 = ((api.T5.n) arg2).a();
                    o2 = ((api.java.util.List) o2).get(i0);
                    o2 = bridge.Runtime.cast(o2, api.R5.a.class);
                    o3 = ((api.R5.a) o1).a();
                    o4 = ((api.R5.a) o1).b();
                    o1 = ((api.R5.a) o1).c();
                    o5 = ((api.R5.a) o2).a();
                    o6 = ((api.R5.a) o2).b();
                    o2 = ((api.R5.a) o2).c();
                    o7 = ((api.T5.n) self).a;
                    o7 = ((api.java.util.List) o7).get(i0);
                    o7 = bridge.Runtime.cast(o7, api.R5.a.class);
                    i8 = Float.floatToRawIntBits(((api.android.graphics.PointF) o3).x);
                    i9 = Float.floatToRawIntBits(((api.android.graphics.PointF) o5).x);
                    i8 = Float.floatToRawIntBits(api.Y5.g.i(Float.intBitsToFloat(i8), Float.intBitsToFloat(i9), Float.intBitsToFloat(bits3)));
                    i3 = Float.floatToRawIntBits(((api.android.graphics.PointF) o3).y);
                    i5 = Float.floatToRawIntBits(((api.android.graphics.PointF) o5).y);
                    i3 = Float.floatToRawIntBits(api.Y5.g.i(Float.intBitsToFloat(i3), Float.intBitsToFloat(i5), Float.intBitsToFloat(bits3)));
                    ((api.R5.a) o7).d(Float.intBitsToFloat(i8), Float.intBitsToFloat(i3));
                    o3 = ((api.T5.n) self).a;
                    o3 = ((api.java.util.List) o3).get(i0);
                    o3 = bridge.Runtime.cast(o3, api.R5.a.class);
                    i5 = Float.floatToRawIntBits(((api.android.graphics.PointF) o4).x);
                    i7 = Float.floatToRawIntBits(((api.android.graphics.PointF) o6).x);
                    i5 = Float.floatToRawIntBits(api.Y5.g.i(Float.intBitsToFloat(i5), Float.intBitsToFloat(i7), Float.intBitsToFloat(bits3)));
                    i4 = Float.floatToRawIntBits(((api.android.graphics.PointF) o4).y);
                    i6 = Float.floatToRawIntBits(((api.android.graphics.PointF) o6).y);
                    i4 = Float.floatToRawIntBits(api.Y5.g.i(Float.intBitsToFloat(i4), Float.intBitsToFloat(i6), Float.intBitsToFloat(bits3)));
                    ((api.R5.a) o3).e(Float.intBitsToFloat(i5), Float.intBitsToFloat(i4));
                    o3 = ((api.T5.n) self).a;
                    o3 = ((api.java.util.List) o3).get(i0);
                    o3 = bridge.Runtime.cast(o3, api.R5.a.class);
                    i4 = Float.floatToRawIntBits(((api.android.graphics.PointF) o1).x);
                    i5 = Float.floatToRawIntBits(((api.android.graphics.PointF) o2).x);
                    i4 = Float.floatToRawIntBits(api.Y5.g.i(Float.intBitsToFloat(i4), Float.intBitsToFloat(i5), Float.intBitsToFloat(bits3)));
                    i1 = Float.floatToRawIntBits(((api.android.graphics.PointF) o1).y);
                    i2 = Float.floatToRawIntBits(((api.android.graphics.PointF) o2).y);
                    i1 = Float.floatToRawIntBits(api.Y5.g.i(Float.intBitsToFloat(i1), Float.intBitsToFloat(i2), Float.intBitsToFloat(bits3)));
                    ((api.R5.a) o3).f(Float.intBitsToFloat(i4), Float.intBitsToFloat(i1));
                    i0 = i0 + -1;
                    block = 18; continue;
                case 20:
                    return;
            }
        }
    }

    /** d()Z */
    public static int d(Object self) throws Throwable {
        int i0 = 0;
        i0 = ((api.T5.n) self).c;
        return i0;
    }

    /** e(Z)V */
    public static void e(Object self, int arg1) throws Throwable {
        ((api.T5.n) self).c = arg1;
        return;
    }

    /** f(FF)V */
    public static void f(Object self, float arg1, float arg2) throws Throwable {
        int bits1 = Float.floatToRawIntBits(arg1);
        int bits2 = Float.floatToRawIntBits(arg2);
        Object o0 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.T5.n) self).b;
                    if (o0 != null) { block = 2; continue; }
                case 1:
                    o0 = api.android.graphics.PointF.$allocate();
                    ((api.android.graphics.PointF) o0).$init();
                    ((api.T5.n) self).b = o0;
                case 2:
                    o0 = ((api.T5.n) self).b;
                    ((api.android.graphics.PointF) o0).set(Float.intBitsToFloat(bits1), Float.intBitsToFloat(bits2));
                    return;
            }
        }
    }

    /** toString()Ljava/lang/String; */
    public static Object $toString(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        int i1 = 0;
        o0 = api.java.lang.StringBuilder.$allocate();
        ((api.java.lang.StringBuilder) o0).$init();
        o1 = "ShapeData{numCurves=";
        ((api.java.lang.StringBuilder) o0).append(o1);
        o1 = ((api.T5.n) self).a;
        i1 = ((api.java.util.List) o1).size();
        ((api.java.lang.StringBuilder) o0).append(i1);
        o1 = "closed=";
        ((api.java.lang.StringBuilder) o0).append(o1);
        i1 = ((api.T5.n) self).c;
        ((api.java.lang.StringBuilder) o0).append$2(i1);
        i1 = 125;
        ((api.java.lang.StringBuilder) o0).append$3(i1);
        o0 = ((api.java.lang.StringBuilder) o0).$toString();
        return o0;
    }
}
