package lowered.W5;

/** AnimatableTransformParser.java (W5.c) */
public final class AnimatableTransformParser {
    /** LX5/c$a; */
    public static Object a;
    /** LX5/c$a; */
    public static Object b;

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null, o7 = null, o8 = null, o9 = null;
        o8 = "sk";
        o9 = "sa";
        o0 = "a";
        o1 = "p";
        o2 = "s";
        o3 = "rz";
        o4 = "r";
        o5 = "o";
        o6 = "so";
        o7 = "eo";
        o0 = new api.java.lang.String[] {(api.java.lang.String) o0, (api.java.lang.String) o1, (api.java.lang.String) o2, (api.java.lang.String) o3, (api.java.lang.String) o4, (api.java.lang.String) o5, (api.java.lang.String) o6, (api.java.lang.String) o7, (api.java.lang.String) o8, (api.java.lang.String) o9};
        o0 = api.X5.JsonReader$a.a(o0);
        api.W5.AnimatableTransformParser.a = o0;
        o0 = "k";
        o0 = new api.java.lang.String[] {(api.java.lang.String) o0};
        o0 = api.X5.JsonReader$a.a(o0);
        api.W5.AnimatableTransformParser.b = o0;
        return;
    }

    /** a(LS5/e;)Z */
    public static int a(Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0, i1 = 0, iA0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    if (arg1 == null) { block = 3; continue; }
                case 1:
                    i0 = ((api.S5.AnimatablePathValue) arg1).l();
                    i1 = 0;
                    o1 = null;
                    if (i0 == 0) { block = 4; continue; }
                case 2:
                    arg1 = ((api.S5.AnimatablePathValue) arg1).n();
                    arg1 = ((api.java.util.List) arg1).get(i1);
                    arg1 = bridge.Runtime.cast(arg1, api.Z5.Keyframe.class);
                    arg1 = ((api.Z5.Keyframe) arg1).b;
                    arg1 = bridge.Runtime.cast(arg1, api.android.graphics.PointF.class);
                    i0 = 0;
                    o0 = null;
                    iA0 = ((api.android.graphics.PointF) arg1).$equals(Float.intBitsToFloat(i0), Float.intBitsToFloat(i0));
                    if (iA0 == 0) { block = 4; continue; }
                case 3:
                    i1 = 1;
                case 4:
                    return i1;
            }
        }
    }

    /** b(LS5/m;)Z */
    public static int b(Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0, i1 = 0, iA0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    if (arg1 == null) { block = 4; continue; }
                case 1:
                    i0 = (arg1 instanceof api.S5.AnimatableSplitDimensionPathValue ? 1 : 0);
                    i1 = 0;
                    o1 = null;
                    if (i0 != 0) { block = 5; continue; }
                case 2:
                    i0 = ((api.S5.AnimatableValue) arg1).l();
                    if (i0 == 0) { block = 5; continue; }
                case 3:
                    arg1 = ((api.S5.AnimatableValue) arg1).n();
                    arg1 = ((api.java.util.List) arg1).get(i1);
                    arg1 = bridge.Runtime.cast(arg1, api.Z5.Keyframe.class);
                    arg1 = ((api.Z5.Keyframe) arg1).b;
                    arg1 = bridge.Runtime.cast(arg1, api.android.graphics.PointF.class);
                    i0 = 0;
                    o0 = null;
                    iA0 = ((api.android.graphics.PointF) arg1).$equals(Float.intBitsToFloat(i0), Float.intBitsToFloat(i0));
                    if (iA0 == 0) { block = 5; continue; }
                case 4:
                    i1 = 1;
                case 5:
                    return i1;
            }
        }
    }

    /** c(LS5/b;)Z */
    public static int c(Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0, i1 = 0, iA0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    if (arg1 == null) { block = 3; continue; }
                case 1:
                    i0 = ((api.S5.AnimatableFloatValue) arg1).l();
                    i1 = 0;
                    o1 = null;
                    if (i0 == 0) { block = 4; continue; }
                case 2:
                    arg1 = ((api.S5.AnimatableFloatValue) arg1).n();
                    arg1 = ((api.java.util.List) arg1).get(i1);
                    arg1 = bridge.Runtime.cast(arg1, api.Z5.Keyframe.class);
                    arg1 = ((api.Z5.Keyframe) arg1).b;
                    arg1 = bridge.Runtime.cast(arg1, api.java.lang.Float.class);
                    iA0 = Float.floatToRawIntBits(((api.java.lang.Float) arg1).floatValue());
                    i0 = 0;
                    o0 = null;
                    iA0 = bridge.Runtime.cmpl(Float.intBitsToFloat(iA0), Float.intBitsToFloat(i0));
                    if (iA0 != 0) { block = 4; continue; }
                case 3:
                    i1 = 1;
                case 4:
                    return i1;
            }
        }
    }

    /** d(LS5/g;)Z */
    public static int d(Object arg1) throws Throwable {
        Object o1 = null;
        int i0 = 0, i1 = 0, iA0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    if (arg1 == null) { block = 3; continue; }
                case 1:
                    i0 = ((api.S5.AnimatableScaleValue) arg1).l();
                    i1 = 0;
                    o1 = null;
                    if (i0 == 0) { block = 4; continue; }
                case 2:
                    arg1 = ((api.S5.AnimatableScaleValue) arg1).n();
                    arg1 = ((api.java.util.List) arg1).get(i1);
                    arg1 = bridge.Runtime.cast(arg1, api.Z5.Keyframe.class);
                    arg1 = ((api.Z5.Keyframe) arg1).b;
                    arg1 = bridge.Runtime.cast(arg1, api.Z5.ScaleXY.class);
                    i0 = 0x3f800000;
                    iA0 = ((api.Z5.ScaleXY) arg1).a(Float.intBitsToFloat(i0), Float.intBitsToFloat(i0));
                    if (iA0 == 0) { block = 4; continue; }
                case 3:
                    i1 = 1;
                case 4:
                    return i1;
            }
        }
    }

    /** e(LS5/b;)Z */
    public static int e(Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0, i1 = 0, iA0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    if (arg1 == null) { block = 3; continue; }
                case 1:
                    i0 = ((api.S5.AnimatableFloatValue) arg1).l();
                    i1 = 0;
                    o1 = null;
                    if (i0 == 0) { block = 4; continue; }
                case 2:
                    arg1 = ((api.S5.AnimatableFloatValue) arg1).n();
                    arg1 = ((api.java.util.List) arg1).get(i1);
                    arg1 = bridge.Runtime.cast(arg1, api.Z5.Keyframe.class);
                    arg1 = ((api.Z5.Keyframe) arg1).b;
                    arg1 = bridge.Runtime.cast(arg1, api.java.lang.Float.class);
                    iA0 = Float.floatToRawIntBits(((api.java.lang.Float) arg1).floatValue());
                    i0 = 0;
                    o0 = null;
                    iA0 = bridge.Runtime.cmpl(Float.intBitsToFloat(iA0), Float.intBitsToFloat(i0));
                    if (iA0 != 0) { block = 4; continue; }
                case 3:
                    i1 = 1;
                case 4:
                    return i1;
            }
        }
    }

    /** f(LS5/b;)Z */
    public static int f(Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0, i1 = 0, iA0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    if (arg1 == null) { block = 3; continue; }
                case 1:
                    i0 = ((api.S5.AnimatableFloatValue) arg1).l();
                    i1 = 0;
                    o1 = null;
                    if (i0 == 0) { block = 4; continue; }
                case 2:
                    arg1 = ((api.S5.AnimatableFloatValue) arg1).n();
                    arg1 = ((api.java.util.List) arg1).get(i1);
                    arg1 = bridge.Runtime.cast(arg1, api.Z5.Keyframe.class);
                    arg1 = ((api.Z5.Keyframe) arg1).b;
                    arg1 = bridge.Runtime.cast(arg1, api.java.lang.Float.class);
                    iA0 = Float.floatToRawIntBits(((api.java.lang.Float) arg1).floatValue());
                    i0 = 0;
                    o0 = null;
                    iA0 = bridge.Runtime.cmpl(Float.intBitsToFloat(iA0), Float.intBitsToFloat(i0));
                    if (iA0 != 0) { block = 4; continue; }
                case 3:
                    i1 = 1;
                case 4:
                    return i1;
            }
        }
    }

    /** g(LX5/c;Lcom/airbnb/lottie/h;)LS5/l; */
    public static Object g(Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null, o7 = null, o8 = null, o9 = null, o11 = null, o12 = null, o13 = null, o14 = null, o15 = null, o16 = null, o17 = null, o18 = null, o19 = null, o20 = null, o21 = null, o22 = null, o23 = null, o24 = null, o25 = null, o26 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, i5 = 0, i6 = 0, i9 = 0, i10 = 0, i12 = 0, i13 = 0, i14 = 0, i15 = 0, i16 = 0, i18 = 0, i19 = 0, i21 = 0, i22 = 0, i23 = 0, i24 = 0, i25 = 0, i26 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = arg1;
                    o8 = arg2;
                    o1 = ((api.X5.JsonReader) arg1).K();
                    o2 = api.X5.JsonReader$b.BEGIN_OBJECT;
                    i9 = 0;
                    o9 = null;
                    if (o1 != o2) { block = 2; continue; }
                case 1:
                    i1 = 1;
                    i10 = i1;
                    block = 3; continue;
                case 2:
                    i10 = i9;
                case 3:
                    if (i10 == 0) { block = 5; continue; }
                case 4:
                    ((api.X5.JsonReader) arg1).m();
                case 5:
                    i1 = 0;
                    o1 = null;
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
                    i22 = 0;
                    o22 = null;
                    i23 = 0;
                    o23 = null;
                    i24 = 0;
                    o24 = null;
                case 6:
                    i2 = ((api.X5.JsonReader) arg1).p();
                    if (i2 == 0) { block = 29; continue; }
                case 7:
                    o2 = api.W5.AnimatableTransformParser.a;
                    i2 = ((api.X5.JsonReader) o0).R(o2);
                    switch (i2) {
                        case 0: block = 23; continue;
                        case 1: block = 22; continue;
                        case 2: block = 21; continue;
                        case 3: block = 14; continue;
                        case 4: block = 15; continue;
                        case 5: block = 13; continue;
                        case 6: block = 12; continue;
                        case 7: block = 11; continue;
                        case 8: block = 10; continue;
                        case 9: block = 9; continue;
                    }
                case 8:
                    ((api.X5.JsonReader) arg1).X();
                    ((api.X5.JsonReader) arg1).x();
                    block = 6; continue;
                case 9:
                    o16 = api.W5.AnimatableValueParser.f(o0, o8, i9);
                    block = 6; continue;
                case 10:
                    o15 = api.W5.AnimatableValueParser.f(o0, o8, i9);
                    block = 6; continue;
                case 11:
                    o24 = api.W5.AnimatableValueParser.f(o0, o8, i9);
                    block = 6; continue;
                case 12:
                    o23 = api.W5.AnimatableValueParser.f(o0, o8, i9);
                    block = 6; continue;
                case 13:
                    o22 = api.W5.AnimatableValueParser.h(arg1, arg2);
                    block = 6; continue;
                case 14:
                    o1 = "Lottie doesn\'t support 3D layers.";
                    ((api.com.airbnb.lottie.LottieComposition) o8).a(o1);
                case 15:
                    o17 = api.W5.AnimatableValueParser.f(o0, o8, i9);
                    o1 = ((api.S5.AnimatableFloatValue) o17).n();
                    i1 = ((api.java.util.List) o1).isEmpty();
                    i2 = 0;
                    o2 = null;
                    if (i1 == 0) { block = 18; continue; }
                case 16:
                    o7 = ((api.S5.AnimatableFloatValue) o17).n();
                    o6 = api.Z5.Keyframe.$allocate();
                    o3 = api.java.lang.Float.valueOf(Float.intBitsToFloat(i2));
                    o4 = api.java.lang.Float.valueOf(Float.intBitsToFloat(i2));
                    i1 = Float.floatToRawIntBits(((api.com.airbnb.lottie.LottieComposition) arg2).f());
                    o18 = api.java.lang.Float.valueOf(Float.intBitsToFloat(i1));
                    i5 = 0;
                    o5 = null;
                    i19 = 0;
                    o19 = null;
                    o1 = o6;
                    o2 = arg2;
                    o11 = o6;
                    i6 = i19;
                    o9 = o7;
                    o7 = o18;
                    ((api.Z5.Keyframe) o1).$init(o2, o3, o4, o5, Float.intBitsToFloat(i6), o7);
                    ((api.java.util.List) o9).add(o11);
                case 17:
                    i2 = 0;
                    o2 = null;
                    block = 20; continue;
                case 18:
                    o1 = ((api.S5.AnimatableFloatValue) o17).n();
                    i3 = 0;
                    o3 = null;
                    o1 = ((api.java.util.List) o1).get(i3);
                    o1 = bridge.Runtime.cast(o1, api.Z5.Keyframe.class);
                    o1 = ((api.Z5.Keyframe) o1).b;
                    if (o1 != null) { block = 17; continue; }
                case 19:
                    o9 = ((api.S5.AnimatableFloatValue) o17).n();
                    o11 = api.Z5.Keyframe.$allocate();
                    o3 = api.java.lang.Float.valueOf(Float.intBitsToFloat(i2));
                    o4 = api.java.lang.Float.valueOf(Float.intBitsToFloat(i2));
                    i1 = Float.floatToRawIntBits(((api.com.airbnb.lottie.LottieComposition) arg2).f());
                    o7 = api.java.lang.Float.valueOf(Float.intBitsToFloat(i1));
                    i5 = 0;
                    o5 = null;
                    i6 = 0;
                    o6 = null;
                    o1 = o11;
                    o2 = arg2;
                    ((api.Z5.Keyframe) o1).$init(o2, o3, o4, o5, Float.intBitsToFloat(i6), o7);
                    i2 = 0;
                    o2 = null;
                    ((api.java.util.List) o9).set(i2, o11);
                case 20:
                    i9 = i2;
                    o1 = o17;
                    block = 6; continue;
                case 21:
                    i2 = i9;
                    o14 = api.W5.AnimatableValueParser.j(arg1, arg2);
                    block = 6; continue;
                case 22:
                    i2 = i9;
                    o13 = api.W5.AnimatablePathValueParser.b(arg1, arg2);
                    block = 6; continue;
                case 23:
                    i2 = i9;
                    ((api.X5.JsonReader) arg1).m();
                case 24:
                    i3 = ((api.X5.JsonReader) arg1).p();
                    if (i3 == 0) { block = 28; continue; }
                case 25:
                    o3 = api.W5.AnimatableTransformParser.b;
                    i3 = ((api.X5.JsonReader) o0).R(o3);
                    if (i3 == 0) { block = 27; continue; }
                case 26:
                    ((api.X5.JsonReader) arg1).X();
                    ((api.X5.JsonReader) arg1).x();
                    block = 24; continue;
                case 27:
                    o12 = api.W5.AnimatablePathValueParser.a(arg1, arg2);
                    block = 24; continue;
                case 28:
                    ((api.X5.JsonReader) arg1).k();
                    i9 = i2;
                    block = 6; continue;
                case 29:
                    if (i10 == 0) { block = 31; continue; }
                case 30:
                    ((api.X5.JsonReader) arg1).k();
                case 31:
                    i0 = api.W5.AnimatableTransformParser.a(o12);
                    if (i0 == 0) { block = 33; continue; }
                case 32:
                    i18 = 0;
                    o18 = null;
                    block = 34; continue;
                case 33:
                    o18 = o12;
                case 34:
                    i0 = api.W5.AnimatableTransformParser.b(o13);
                    if (i0 == 0) { block = 36; continue; }
                case 35:
                    i19 = 0;
                    o19 = null;
                    block = 37; continue;
                case 36:
                    o19 = o13;
                case 37:
                    i0 = api.W5.AnimatableTransformParser.c(o1);
                    if (i0 == 0) { block = 39; continue; }
                case 38:
                    i21 = 0;
                    o21 = null;
                    block = 40; continue;
                case 39:
                    o21 = o1;
                case 40:
                    i0 = api.W5.AnimatableTransformParser.d(o14);
                    if (i0 == 0) { block = 42; continue; }
                case 41:
                    i14 = 0;
                    o14 = null;
                case 42:
                    i0 = api.W5.AnimatableTransformParser.f(o15);
                    if (i0 == 0) { block = 44; continue; }
                case 43:
                    i25 = 0;
                    o25 = null;
                    block = 45; continue;
                case 44:
                    o25 = o15;
                case 45:
                    i0 = api.W5.AnimatableTransformParser.e(o16);
                    if (i0 == 0) { block = 47; continue; }
                case 46:
                    i26 = 0;
                    o26 = null;
                    block = 48; continue;
                case 47:
                    o26 = o16;
                case 48:
                    o0 = api.S5.AnimatableTransform.$allocate();
                    o17 = o0;
                    o20 = o14;
                    ((api.S5.AnimatableTransform) o17).$init(o18, o19, o20, o21, o22, o23, o24, o25, o26);
                    return o0;
            }
        }
    }
}
