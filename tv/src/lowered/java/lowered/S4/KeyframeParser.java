package lowered.S4;

/** KeyframeParser.java (S4.t) */
public final class KeyframeParser {
    /** Landroid/view/animation/Interpolator; */
    public static Object a;
    /** Landroidx/collection/SparseArrayCompat; */
    public static Object b;
    /** LT4/c$a; */
    public static Object c;
    /** LT4/c$a; */
    public static Object d;

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null, o7 = null, o8 = null;
        o0 = api.android.view.animation.LinearInterpolator.$allocate();
        ((api.android.view.animation.LinearInterpolator) o0).$init();
        api.S4.KeyframeParser.a = o0;
        o7 = "to";
        o8 = "ti";
        o1 = "t";
        o2 = "s";
        o3 = "e";
        o4 = "o";
        o5 = "i";
        o6 = "h";
        o0 = new api.java.lang.String[] {(api.java.lang.String) o1, (api.java.lang.String) o2, (api.java.lang.String) o3, (api.java.lang.String) o4, (api.java.lang.String) o5, (api.java.lang.String) o6, (api.java.lang.String) o7, (api.java.lang.String) o8};
        o0 = api.T4.JsonReader$a.a(o0);
        api.S4.KeyframeParser.c = o0;
        o0 = "x";
        o1 = "y";
        o0 = new api.java.lang.String[] {(api.java.lang.String) o0, (api.java.lang.String) o1};
        o0 = api.T4.JsonReader$a.a(o0);
        api.S4.KeyframeParser.d = o0;
        return;
    }

    /** <init>()V */
    public static void initialize(Object self) throws Throwable {
        ((api.java.lang.Object) self).$init();
        return;
    }

    /** a(I)Ljava/lang/ref/WeakReference; */
    public static Object a(int arg1) throws Throwable {
        Object o0 = null, o1 = null, oA0 = null;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.S4.KeyframeParser.class;
                    bridge.Runtime.lock(o0);
                case 1:
                    try {
                        o1 = api.S4.KeyframeParser.g();
                        oA0 = ((api.androidx.collection.SparseArrayCompat) o1).get(arg1);
                        oA0 = bridge.Runtime.cast(oA0, api.java.lang.ref.WeakReference.class);
                        bridge.Runtime.unlock(o0);
                        return oA0;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 2; continue;
                    }
                case 2:
                    try {
                        oA0 = caughtError;
                        bridge.Runtime.unlock(o0);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 2; continue;
                    }
                case 3:
                    throw (Throwable) oA0;
            }
        }
    }

    /** b(Landroid/graphics/PointF;Landroid/graphics/PointF;)Landroid/view/animation/Interpolator; */
    public static Object b(Object arg1, Object arg2) throws Throwable {
        Object o1 = null, o3 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, i4 = 0, i5 = 0, iA0 = 0, iA1 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = Float.floatToRawIntBits(((api.android.graphics.PointF) arg1).x);
                    i1 = -1082130432;
                    i2 = 0x3f800000;
                    i0 = Float.floatToRawIntBits(api.U4.MiscUtils.b(Float.intBitsToFloat(i0), Float.intBitsToFloat(i1), Float.intBitsToFloat(i2)));
                    ((api.android.graphics.PointF) arg1).x = Float.intBitsToFloat(i0);
                    i0 = Float.floatToRawIntBits(((api.android.graphics.PointF) arg1).y);
                    i3 = -1027080192;
                    i4 = 0x42c80000;
                    i0 = Float.floatToRawIntBits(api.U4.MiscUtils.b(Float.intBitsToFloat(i0), Float.intBitsToFloat(i3), Float.intBitsToFloat(i4)));
                    ((api.android.graphics.PointF) arg1).y = Float.intBitsToFloat(i0);
                    i0 = Float.floatToRawIntBits(((api.android.graphics.PointF) arg2).x);
                    i0 = Float.floatToRawIntBits(api.U4.MiscUtils.b(Float.intBitsToFloat(i0), Float.intBitsToFloat(i1), Float.intBitsToFloat(i2)));
                    ((api.android.graphics.PointF) arg2).x = Float.intBitsToFloat(i0);
                    i0 = Float.floatToRawIntBits(((api.android.graphics.PointF) arg2).y);
                    i0 = Float.floatToRawIntBits(api.U4.MiscUtils.b(Float.intBitsToFloat(i0), Float.intBitsToFloat(i3), Float.intBitsToFloat(i4)));
                    ((api.android.graphics.PointF) arg2).y = Float.intBitsToFloat(i0);
                    i1 = Float.floatToRawIntBits(((api.android.graphics.PointF) arg1).x);
                    i3 = Float.floatToRawIntBits(((api.android.graphics.PointF) arg1).y);
                    i4 = Float.floatToRawIntBits(((api.android.graphics.PointF) arg2).x);
                    i0 = api.U4.Utils.i(Float.intBitsToFloat(i1), Float.intBitsToFloat(i3), Float.intBitsToFloat(i4), Float.intBitsToFloat(i0));
                    o1 = api.S4.KeyframeParser.a(i0);
                    if (o1 == null) { block = 2; continue; }
                case 1:
                    o3 = ((api.java.lang.ref.Reference) o1).get();
                    o3 = bridge.Runtime.cast(o3, api.android.view.animation.Interpolator.class);
                    block = 3; continue;
                case 2:
                    i3 = 0;
                    o3 = null;
                case 3:
                    if (o1 == null) { block = 5; continue; }
                case 4:
                    if (o3 != null) { block = 11; continue; }
                case 5:
                    try {
                        i1 = Float.floatToRawIntBits(((api.android.graphics.PointF) arg1).x);
                        i3 = Float.floatToRawIntBits(((api.android.graphics.PointF) arg1).y);
                        i4 = Float.floatToRawIntBits(((api.android.graphics.PointF) arg2).x);
                        i5 = Float.floatToRawIntBits(((api.android.graphics.PointF) arg2).y);
                        arg1 = api.androidx.core.view.animation.PathInterpolatorCompat.create(Float.intBitsToFloat(i1), Float.intBitsToFloat(i3), Float.intBitsToFloat(i4), Float.intBitsToFloat(i5));
                    } catch (caught.api.java.lang.IllegalArgumentException error) {
                        caughtError = error;
                        block = 7; continue;
                    }
                case 6:
                    o3 = arg1;
                    block = 10; continue;
                case 7:
                    o1 = caughtError;
                    o3 = "The Path cannot loop back on itself.";
                    o1 = ((api.java.lang.Throwable) o1).getMessage();
                    i1 = ((api.java.lang.String) o3).$equals(o1);
                    if (i1 == 0) { block = 9; continue; }
                case 8:
                    i1 = Float.floatToRawIntBits(((api.android.graphics.PointF) arg1).x);
                    i1 = Float.floatToRawIntBits(api.java.lang.Math.min(Float.intBitsToFloat(i1), Float.intBitsToFloat(i2)));
                    iA0 = Float.floatToRawIntBits(((api.android.graphics.PointF) arg1).y);
                    i2 = Float.floatToRawIntBits(((api.android.graphics.PointF) arg2).x);
                    i3 = 0;
                    o3 = null;
                    i2 = Float.floatToRawIntBits(api.java.lang.Math.max(Float.intBitsToFloat(i2), Float.intBitsToFloat(i3)));
                    iA1 = Float.floatToRawIntBits(((api.android.graphics.PointF) arg2).y);
                    arg1 = api.androidx.core.view.animation.PathInterpolatorCompat.create(Float.intBitsToFloat(i1), Float.intBitsToFloat(iA0), Float.intBitsToFloat(i2), Float.intBitsToFloat(iA1));
                    block = 6; continue;
                case 9:
                    arg1 = api.android.view.animation.LinearInterpolator.$allocate();
                    ((api.android.view.animation.LinearInterpolator) arg1).$init();
                    block = 6; continue;
                case 10:
                    try {
                        arg1 = api.java.lang.ref.WeakReference.$allocate();
                        ((api.java.lang.ref.WeakReference) arg1).$init(o3);
                        api.S4.KeyframeParser.h(i0, arg1);
                    } catch (caught.api.java.lang.ArrayIndexOutOfBoundsException error) {
                        caughtError = error;
                        block = 11; continue;
                    }
                case 11:
                    return o3;
            }
        }
    }

    /** c(LT4/c;Lcom/airbnb/lottie/h;FLS4/N;ZZ)LV4/a; */
    public static Object c(Object arg1, Object arg2, float arg3, Object arg4, int arg5, int arg6) throws Throwable {
        int bits2 = Float.floatToRawIntBits(arg3);
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    if (arg5 == 0) { block = 3; continue; }
                case 1:
                    if (arg6 == 0) { block = 3; continue; }
                case 2:
                    arg1 = api.S4.KeyframeParser.e(arg2, arg1, Float.intBitsToFloat(bits2), arg4);
                    return arg1;
                case 3:
                    if (arg5 == 0) { block = 5; continue; }
                case 4:
                    arg1 = api.S4.KeyframeParser.d(arg2, arg1, Float.intBitsToFloat(bits2), arg4);
                    return arg1;
                case 5:
                    arg1 = api.S4.KeyframeParser.f(arg1, Float.intBitsToFloat(bits2), arg4);
                    return arg1;
            }
        }
    }

    /** d(Lcom/airbnb/lottie/h;LT4/c;FLS4/N;)LV4/a; */
    public static Object d(Object arg1, Object arg2, float arg3, Object arg4) throws Throwable {
        int bits2 = Float.floatToRawIntBits(arg3);
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null, o7 = null, o9 = null, o10 = null, o11 = null;
        int i0 = 0, i1 = 0, i2 = 0, i4 = 0, i6 = 0, i7 = 0, i8 = 0, i9 = 0;
        long l6 = 0L;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    ((api.T4.JsonReader) arg2).l();
                    i0 = 0;
                    o0 = null;
                    i1 = 0;
                    o1 = null;
                    i2 = 0;
                    o2 = null;
                    o3 = o0;
                    o5 = o3;
                    o10 = o5;
                    o11 = o10;
                    i8 = i1;
                    i4 = i2;
                    o1 = o11;
                case 1:
                    i6 = ((api.T4.JsonReader) arg2).o();
                    if (i6 == 0) { block = 14; continue; }
                case 2:
                    o6 = api.S4.KeyframeParser.c;
                    i6 = ((api.T4.JsonReader) arg2).S(o6);
                    i7 = 0x3f800000;
                    switch (i6) {
                        case 0: block = 13; continue;
                        case 1: block = 12; continue;
                        case 2: block = 11; continue;
                        case 3: block = 10; continue;
                        case 4: block = 9; continue;
                        case 5: block = 6; continue;
                        case 6: block = 5; continue;
                        case 7: block = 4; continue;
                    }
                case 3:
                    ((api.T4.JsonReader) arg2).w();
                    block = 1; continue;
                case 4:
                    o11 = api.S4.JsonUtils.e(arg2, Float.intBitsToFloat(bits2));
                    block = 1; continue;
                case 5:
                    o10 = api.S4.JsonUtils.e(arg2, Float.intBitsToFloat(bits2));
                    block = 1; continue;
                case 6:
                    i4 = ((api.T4.JsonReader) arg2).e0();
                    i6 = 1;
                    if (i4 != i6) { block = 8; continue; }
                case 7:
                    i4 = i6;
                    block = 1; continue;
                case 8:
                    i4 = i2;
                    block = 1; continue;
                case 9:
                    o1 = api.S4.JsonUtils.e(arg2, Float.intBitsToFloat(i7));
                    block = 1; continue;
                case 10:
                    o0 = api.S4.JsonUtils.e(arg2, Float.intBitsToFloat(i7));
                    block = 1; continue;
                case 11:
                    o3 = ((api.S4.ValueParser) arg4).a(arg2, Float.intBitsToFloat(bits2));
                    block = 1; continue;
                case 12:
                    o5 = ((api.S4.ValueParser) arg4).a(arg2, Float.intBitsToFloat(bits2));
                    block = 1; continue;
                case 13:
                    l6 = Double.doubleToRawLongBits(((api.T4.JsonReader) arg2).O());
                    i8 = Float.floatToRawIntBits((float) Double.longBitsToDouble(l6));
                    block = 1; continue;
                case 14:
                    ((api.T4.JsonReader) arg2).j();
                    if (i4 == 0) { block = 16; continue; }
                case 15:
                    arg2 = api.S4.KeyframeParser.a;
                    o7 = arg2;
                    o6 = o5;
                    block = 21; continue;
                case 16:
                    if (o0 == null) { block = 20; continue; }
                case 17:
                    if (o1 == null) { block = 20; continue; }
                case 18:
                    arg2 = api.S4.KeyframeParser.b(o0, o1);
                case 19:
                    o7 = arg2;
                    o6 = o3;
                    block = 21; continue;
                case 20:
                    arg2 = api.S4.KeyframeParser.a;
                    block = 19; continue;
                case 21:
                    arg2 = api.V4.Keyframe.$allocate();
                    i9 = 0;
                    o9 = null;
                    o3 = arg2;
                    o4 = arg1;
                    ((api.V4.Keyframe) o3).$init(o4, o5, o6, o7, Float.intBitsToFloat(i8), o9);
                    ((api.V4.Keyframe) arg2).o = o10;
                    ((api.V4.Keyframe) arg2).p = o11;
                    return arg2;
            }
        }
    }

    /** e(Lcom/airbnb/lottie/h;LT4/c;FLS4/N;)LV4/a; */
    public static Object e(Object arg1, Object arg2, float arg3, Object arg4) throws Throwable {
        int bits2 = Float.floatToRawIntBits(arg3);
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null, o7 = null, o8 = null, o9 = null, o10 = null, o11 = null, o12 = null, o13 = null, o14 = null, o15 = null, o16 = null, o18 = null, o19 = null;
        int i0 = 0, i1 = 0, i3 = 0, i4 = 0, i5 = 0, i6 = 0, i7 = 0, i8 = 0, i9 = 0, i10 = 0, i11 = 0, i12 = 0, i13 = 0, i14 = 0, i15 = 0, i16 = 0, i17 = 0, i18 = 0, i20 = 0;
        long l3 = 0L, l13 = 0L, l14 = 0L;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = arg2;
                    i1 = bits2;
                    o2 = arg4;
                    ((api.T4.JsonReader) arg2).l();
                    i3 = 0;
                    o3 = null;
                    i6 = 0;
                    o6 = null;
                    i7 = 0;
                    o7 = null;
                    i8 = 0;
                    o8 = null;
                    i9 = 0;
                    o9 = null;
                    i10 = 0;
                    o10 = null;
                    i11 = 0;
                    o11 = null;
                    i12 = 0;
                    o12 = null;
                    i13 = 0;
                    o13 = null;
                    i14 = 0;
                    o14 = null;
                    i15 = 0;
                    o15 = null;
                    i16 = 0;
                    o16 = null;
                case 1:
                    i17 = ((api.T4.JsonReader) arg2).o();
                    if (i17 == 0) { block = 55; continue; }
                case 2:
                    o4 = api.S4.KeyframeParser.c;
                    i4 = ((api.T4.JsonReader) o0).S(o4);
                    i5 = 1;
                    switch (i4) {
                        case 0: block = 54; continue;
                        case 1: block = 53; continue;
                        case 2: block = 52; continue;
                        case 3: block = 32; continue;
                        case 4: block = 9; continue;
                        case 5: block = 6; continue;
                        case 6: block = 5; continue;
                        case 7: block = 4; continue;
                    }
                case 3:
                    ((api.T4.JsonReader) arg2).w();
                    block = 1; continue;
                case 4:
                    o3 = api.S4.JsonUtils.e(arg2, Float.intBitsToFloat(bits2));
                    block = 1; continue;
                case 5:
                    o15 = api.S4.JsonUtils.e(arg2, Float.intBitsToFloat(bits2));
                    block = 1; continue;
                case 6:
                    i4 = ((api.T4.JsonReader) arg2).e0();
                    if (i4 != i5) { block = 8; continue; }
                case 7:
                    i6 = i5;
                    block = 1; continue;
                case 8:
                    i6 = 0;
                    o6 = null;
                    block = 1; continue;
                case 9:
                    o4 = ((api.T4.JsonReader) arg2).J();
                    o5 = api.T4.JsonReader$b.BEGIN_OBJECT;
                    if (o4 != o5) { block = 31; continue; }
                case 10:
                    ((api.T4.JsonReader) arg2).l();
                    i4 = 0;
                    o4 = null;
                    i5 = 0;
                    o5 = null;
                    i12 = 0;
                    o12 = null;
                    i13 = 0;
                    o13 = null;
                case 11:
                    i18 = ((api.T4.JsonReader) arg2).o();
                    if (i18 == 0) { block = 28; continue; }
                case 12:
                    o18 = o15;
                    o15 = api.S4.KeyframeParser.d;
                    i15 = ((api.T4.JsonReader) o0).S(o15);
                    if (i15 == 0) { block = 22; continue; }
                case 13:
                    o19 = o3;
                    i3 = 1;
                    if (i15 == i3) { block = 16; continue; }
                case 14:
                    ((api.T4.JsonReader) arg2).w();
                case 15:
                    o15 = o18;
                    o3 = o19;
                    block = 11; continue;
                case 16:
                    o3 = ((api.T4.JsonReader) arg2).J();
                    o5 = api.T4.JsonReader$b.NUMBER;
                    if (o3 != o5) { block = 18; continue; }
                case 17:
                    i3 = i14;
                    l13 = Double.doubleToRawLongBits(((api.T4.JsonReader) arg2).O());
                    i13 = Float.floatToRawIntBits((float) Double.longBitsToDouble(l13));
                    i14 = i3;
                    i5 = i13;
                    block = 15; continue;
                case 18:
                    i3 = i14;
                    ((api.T4.JsonReader) arg2).i();
                    l13 = Double.doubleToRawLongBits(((api.T4.JsonReader) arg2).O());
                    i13 = Float.floatToRawIntBits((float) Double.longBitsToDouble(l13));
                    o14 = ((api.T4.JsonReader) arg2).J();
                    if (o14 != o5) { block = 20; continue; }
                case 19:
                    l14 = Double.doubleToRawLongBits(((api.T4.JsonReader) arg2).O());
                    i5 = Float.floatToRawIntBits((float) Double.longBitsToDouble(l14));
                    block = 21; continue;
                case 20:
                    i5 = i13;
                case 21:
                    ((api.T4.JsonReader) arg2).m();
                    i14 = i3;
                    o15 = o18;
                    o3 = o19;
                    i20 = i13;
                    i13 = i5;
                    i5 = i20;
                    block = 11; continue;
                case 22:
                    o19 = o3;
                    i3 = i14;
                    o4 = ((api.T4.JsonReader) arg2).J();
                    o12 = api.T4.JsonReader$b.NUMBER;
                    if (o4 != o12) { block = 24; continue; }
                case 23:
                    l14 = Double.doubleToRawLongBits(((api.T4.JsonReader) arg2).O());
                    i12 = Float.floatToRawIntBits((float) Double.longBitsToDouble(l14));
                    i14 = i3;
                    i4 = i12;
                    block = 15; continue;
                case 24:
                    ((api.T4.JsonReader) arg2).i();
                    l14 = Double.doubleToRawLongBits(((api.T4.JsonReader) arg2).O());
                    i4 = Float.floatToRawIntBits((float) Double.longBitsToDouble(l14));
                    o14 = ((api.T4.JsonReader) arg2).J();
                    if (o14 != o12) { block = 26; continue; }
                case 25:
                    l14 = Double.doubleToRawLongBits(((api.T4.JsonReader) arg2).O());
                    i12 = Float.floatToRawIntBits((float) Double.longBitsToDouble(l14));
                    block = 27; continue;
                case 26:
                    i12 = i4;
                case 27:
                    ((api.T4.JsonReader) arg2).m();
                    i14 = i3;
                    block = 15; continue;
                case 28:
                    o19 = o3;
                    i3 = i14;
                    o18 = o15;
                    o14 = api.android.graphics.PointF.$allocate();
                    ((api.android.graphics.PointF) o14).$init(Float.intBitsToFloat(i4), Float.intBitsToFloat(i5));
                    o4 = api.android.graphics.PointF.$allocate();
                    ((api.android.graphics.PointF) o4).$init(Float.intBitsToFloat(i12), Float.intBitsToFloat(i13));
                    ((api.T4.JsonReader) arg2).j();
                    o13 = o4;
                    o12 = o14;
                case 29:
                    i14 = i3;
                case 30:
                    o3 = o19;
                    block = 1; continue;
                case 31:
                    o19 = o3;
                    i3 = i14;
                    o18 = o15;
                    o8 = api.S4.JsonUtils.e(arg2, Float.intBitsToFloat(bits2));
                    block = 30; continue;
                case 32:
                    o19 = o3;
                    i3 = i14;
                    o18 = o15;
                    o4 = ((api.T4.JsonReader) arg2).J();
                    o5 = api.T4.JsonReader$b.BEGIN_OBJECT;
                    if (o4 != o5) { block = 51; continue; }
                case 33:
                    ((api.T4.JsonReader) arg2).l();
                    i4 = 0;
                    o4 = null;
                    i5 = 0;
                    o5 = null;
                    i9 = 0;
                    o9 = null;
                    i11 = 0;
                    o11 = null;
                case 34:
                    i14 = ((api.T4.JsonReader) arg2).o();
                    if (i14 == 0) { block = 50; continue; }
                case 35:
                    o14 = api.S4.KeyframeParser.d;
                    i14 = ((api.T4.JsonReader) o0).S(o14);
                    if (i14 == 0) { block = 44; continue; }
                case 36:
                    i15 = 1;
                    if (i14 == i15) { block = 38; continue; }
                case 37:
                    ((api.T4.JsonReader) arg2).w();
                    block = 34; continue;
                case 38:
                    o5 = ((api.T4.JsonReader) arg2).J();
                    o11 = api.T4.JsonReader$b.NUMBER;
                    if (o5 != o11) { block = 40; continue; }
                case 39:
                    l14 = Double.doubleToRawLongBits(((api.T4.JsonReader) arg2).O());
                    i11 = Float.floatToRawIntBits((float) Double.longBitsToDouble(l14));
                    i5 = i11;
                    block = 34; continue;
                case 40:
                    ((api.T4.JsonReader) arg2).i();
                    l14 = Double.doubleToRawLongBits(((api.T4.JsonReader) arg2).O());
                    i5 = Float.floatToRawIntBits((float) Double.longBitsToDouble(l14));
                    o14 = ((api.T4.JsonReader) arg2).J();
                    if (o14 != o11) { block = 42; continue; }
                case 41:
                    l14 = Double.doubleToRawLongBits(((api.T4.JsonReader) arg2).O());
                    i11 = Float.floatToRawIntBits((float) Double.longBitsToDouble(l14));
                    block = 43; continue;
                case 42:
                    i11 = i5;
                case 43:
                    ((api.T4.JsonReader) arg2).m();
                    block = 34; continue;
                case 44:
                    o4 = ((api.T4.JsonReader) arg2).J();
                    o9 = api.T4.JsonReader$b.NUMBER;
                    if (o4 != o9) { block = 46; continue; }
                case 45:
                    l14 = Double.doubleToRawLongBits(((api.T4.JsonReader) arg2).O());
                    i9 = Float.floatToRawIntBits((float) Double.longBitsToDouble(l14));
                    i4 = i9;
                    block = 34; continue;
                case 46:
                    ((api.T4.JsonReader) arg2).i();
                    l14 = Double.doubleToRawLongBits(((api.T4.JsonReader) arg2).O());
                    i4 = Float.floatToRawIntBits((float) Double.longBitsToDouble(l14));
                    o14 = ((api.T4.JsonReader) arg2).J();
                    if (o14 != o9) { block = 48; continue; }
                case 47:
                    l14 = Double.doubleToRawLongBits(((api.T4.JsonReader) arg2).O());
                    i9 = Float.floatToRawIntBits((float) Double.longBitsToDouble(l14));
                    block = 49; continue;
                case 48:
                    i9 = i4;
                case 49:
                    ((api.T4.JsonReader) arg2).m();
                    block = 34; continue;
                case 50:
                    o14 = api.android.graphics.PointF.$allocate();
                    ((api.android.graphics.PointF) o14).$init(Float.intBitsToFloat(i4), Float.intBitsToFloat(i5));
                    o4 = api.android.graphics.PointF.$allocate();
                    ((api.android.graphics.PointF) o4).$init(Float.intBitsToFloat(i9), Float.intBitsToFloat(i11));
                    ((api.T4.JsonReader) arg2).j();
                    o11 = o4;
                    o9 = o14;
                    o15 = o18;
                    block = 29; continue;
                case 51:
                    o7 = api.S4.JsonUtils.e(arg2, Float.intBitsToFloat(bits2));
                    i14 = i3;
                    o15 = o18;
                    block = 30; continue;
                case 52:
                    o19 = o3;
                    i3 = i14;
                    o18 = o15;
                    o16 = ((api.S4.ValueParser) o2).a(o0, Float.intBitsToFloat(i1));
                    block = 30; continue;
                case 53:
                    o19 = o3;
                    i3 = i14;
                    o18 = o15;
                    o10 = ((api.S4.ValueParser) o2).a(o0, Float.intBitsToFloat(i1));
                    block = 30; continue;
                case 54:
                    o19 = o3;
                    o18 = o15;
                    l3 = Double.doubleToRawLongBits(((api.T4.JsonReader) arg2).O());
                    i14 = Float.floatToRawIntBits((float) Double.longBitsToDouble(l3));
                    block = 30; continue;
                case 55:
                    o19 = o3;
                    i3 = i14;
                    o18 = o15;
                    ((api.T4.JsonReader) arg2).j();
                    if (i6 == 0) { block = 58; continue; }
                case 56:
                    o0 = api.S4.KeyframeParser.a;
                    o11 = o10;
                case 57:
                    i12 = 0;
                    o12 = null;
                    i13 = 0;
                    o13 = null;
                    block = 68; continue;
                case 58:
                    if (o7 == null) { block = 62; continue; }
                case 59:
                    if (o8 == null) { block = 62; continue; }
                case 60:
                    o0 = api.S4.KeyframeParser.b(o7, o8);
                case 61:
                    o11 = o16;
                    block = 57; continue;
                case 62:
                    if (o9 == null) { block = 67; continue; }
                case 63:
                    if (o11 == null) { block = 67; continue; }
                case 64:
                    if (o12 == null) { block = 67; continue; }
                case 65:
                    if (o13 == null) { block = 67; continue; }
                case 66:
                    o0 = api.S4.KeyframeParser.b(o9, o12);
                    o1 = api.S4.KeyframeParser.b(o11, o13);
                    o12 = o0;
                    o13 = o1;
                    o11 = o16;
                    i0 = 0;
                    o0 = null;
                    block = 68; continue;
                case 67:
                    o0 = api.S4.KeyframeParser.a;
                    block = 61; continue;
                case 68:
                    if (o12 == null) { block = 71; continue; }
                case 69:
                    if (o13 == null) { block = 71; continue; }
                case 70:
                    o0 = api.V4.Keyframe.$allocate();
                    i15 = 0;
                    o15 = null;
                    o8 = o0;
                    o9 = arg1;
                    i14 = i3;
                    o1 = o18;
                    ((api.V4.Keyframe) o8).$init(o9, o10, o11, o12, o13, Float.intBitsToFloat(i14), o15);
                    block = 72; continue;
                case 71:
                    o1 = o18;
                    o2 = api.V4.Keyframe.$allocate();
                    i14 = 0;
                    o14 = null;
                    o8 = o2;
                    o9 = arg1;
                    o12 = o0;
                    i13 = i3;
                    ((api.V4.Keyframe) o8).$init(o9, o10, o11, o12, Float.intBitsToFloat(i13), o14);
                    o0 = o2;
                case 72:
                    ((api.V4.Keyframe) o0).o = o1;
                    o3 = o19;
                    ((api.V4.Keyframe) o0).p = o3;
                    return o0;
            }
        }
    }

    /** f(LT4/c;FLS4/N;)LV4/a; */
    public static Object f(Object arg1, float arg2, Object arg3) throws Throwable {
        int bits1 = Float.floatToRawIntBits(arg2);
        Object oA1 = null;
        arg1 = ((api.S4.ValueParser) arg3).a(arg1, Float.intBitsToFloat(bits1));
        oA1 = api.V4.Keyframe.$allocate();
        ((api.V4.Keyframe) oA1).$init(arg1);
        return oA1;
    }

    /** g()Landroidx/collection/SparseArrayCompat; */
    public static Object g() throws Throwable {
        Object o0 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.S4.KeyframeParser.b;
                    if (o0 != null) { block = 2; continue; }
                case 1:
                    o0 = api.androidx.collection.SparseArrayCompat.$allocate();
                    ((api.androidx.collection.SparseArrayCompat) o0).$init();
                    api.S4.KeyframeParser.b = o0;
                case 2:
                    o0 = api.S4.KeyframeParser.b;
                    return o0;
            }
        }
    }

    /** h(ILjava/lang/ref/WeakReference;)V */
    public static void h(int arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null, oA0 = null;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.S4.KeyframeParser.class;
                    bridge.Runtime.lock(o0);
                case 1:
                    try {
                        o1 = api.S4.KeyframeParser.b;
                        ((api.androidx.collection.SparseArrayCompat) o1).put(arg1, arg2);
                        bridge.Runtime.unlock(o0);
                        return;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 2; continue;
                    }
                case 2:
                    try {
                        oA0 = caughtError;
                        bridge.Runtime.unlock(o0);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 2; continue;
                    }
                case 3:
                    throw (Throwable) oA0;
            }
        }
    }
}
