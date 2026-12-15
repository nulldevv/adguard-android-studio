package lowered.Q4;

/** TextLayer.java (Q4.i) */
public final class TextLayer {
    /** Ljava/lang/StringBuilder; */
    public Object D;
    /** Landroid/graphics/RectF; */
    public Object E;
    /** Landroid/graphics/Matrix; */
    public Object F;
    /** Landroid/graphics/Paint; */
    public Object G;
    /** Landroid/graphics/Paint; */
    public Object H;
    /** Ljava/util/Map; */
    public Object I;
    /** Landroidx/collection/LongSparseArray; */
    public Object J;
    /** LL4/o; */
    public Object K;
    /** Lcom/airbnb/lottie/D; */
    public Object L;
    /** Lcom/airbnb/lottie/h; */
    public Object M;
    /** LL4/a; */
    public Object N;
    /** LL4/a; */
    public Object O;
    /** LL4/a; */
    public Object P;
    /** LL4/a; */
    public Object Q;
    /** LL4/a; */
    public Object R;
    /** LL4/a; */
    public Object S;
    /** LL4/a; */
    public Object T;
    /** LL4/a; */
    public Object U;
    /** LL4/a; */
    public Object V;
    /** LL4/a; */
    public Object W;

    /** <init>(Lcom/airbnb/lottie/D;LQ4/e;)V */
    public static void initialize(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null;
        int i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    ((api.Q4.BaseLayer) self).$init(arg1, arg2);
                    o0 = api.java.lang.StringBuilder.$allocate();
                    i1 = 2;
                    ((api.java.lang.StringBuilder) o0).$init(i1);
                    ((api.Q4.TextLayer) self).D = o0;
                    o0 = api.android.graphics.RectF.$allocate();
                    ((api.android.graphics.RectF) o0).$init();
                    ((api.Q4.TextLayer) self).E = o0;
                    o0 = api.android.graphics.Matrix.$allocate();
                    ((api.android.graphics.Matrix) o0).$init();
                    ((api.Q4.TextLayer) self).F = o0;
                    o0 = api.Q4.TextLayer$a.$allocate();
                    i1 = 1;
                    ((api.Q4.TextLayer$a) o0).$init(self, i1);
                    ((api.Q4.TextLayer) self).G = o0;
                    o0 = api.Q4.TextLayer$b.$allocate();
                    ((api.Q4.TextLayer$b) o0).$init(self, i1);
                    ((api.Q4.TextLayer) self).H = o0;
                    o0 = api.java.util.HashMap.$allocate();
                    ((api.java.util.HashMap) o0).$init();
                    ((api.Q4.TextLayer) self).I = o0;
                    o0 = api.androidx.collection.LongSparseArray.$allocate();
                    ((api.androidx.collection.LongSparseArray) o0).$init();
                    ((api.Q4.TextLayer) self).J = o0;
                    ((api.Q4.TextLayer) self).L = arg1;
                    arg1 = ((api.Q4.Layer) arg2).b();
                    ((api.Q4.TextLayer) self).M = arg1;
                    arg1 = ((api.Q4.Layer) arg2).s();
                    arg1 = ((api.O4.AnimatableTextFrame) arg1).a();
                    ((api.Q4.TextLayer) self).K = arg1;
                    ((api.L4.BaseKeyframeAnimation) arg1).a(self);
                    ((api.Q4.BaseLayer) self).i(arg1);
                    arg1 = ((api.Q4.Layer) arg2).t();
                    if (arg1 == null) { block = 3; continue; }
                case 1:
                    arg2 = ((api.O4.AnimatableTextProperties) arg1).a;
                    if (arg2 == null) { block = 3; continue; }
                case 2:
                    arg2 = ((api.O4.AnimatableColorValue) arg2).m();
                    ((api.Q4.TextLayer) self).N = arg2;
                    ((api.L4.BaseKeyframeAnimation) arg2).a(self);
                    arg2 = ((api.Q4.TextLayer) self).N;
                    ((api.Q4.BaseLayer) self).i(arg2);
                case 3:
                    if (arg1 == null) { block = 6; continue; }
                case 4:
                    arg2 = ((api.O4.AnimatableTextProperties) arg1).b;
                    if (arg2 == null) { block = 6; continue; }
                case 5:
                    arg2 = ((api.O4.AnimatableColorValue) arg2).m();
                    ((api.Q4.TextLayer) self).P = arg2;
                    ((api.L4.BaseKeyframeAnimation) arg2).a(self);
                    arg2 = ((api.Q4.TextLayer) self).P;
                    ((api.Q4.BaseLayer) self).i(arg2);
                case 6:
                    if (arg1 == null) { block = 9; continue; }
                case 7:
                    arg2 = ((api.O4.AnimatableTextProperties) arg1).c;
                    if (arg2 == null) { block = 9; continue; }
                case 8:
                    arg2 = ((api.O4.AnimatableFloatValue) arg2).m();
                    ((api.Q4.TextLayer) self).R = arg2;
                    ((api.L4.BaseKeyframeAnimation) arg2).a(self);
                    arg2 = ((api.Q4.TextLayer) self).R;
                    ((api.Q4.BaseLayer) self).i(arg2);
                case 9:
                    if (arg1 == null) { block = 12; continue; }
                case 10:
                    arg1 = ((api.O4.AnimatableTextProperties) arg1).d;
                    if (arg1 == null) { block = 12; continue; }
                case 11:
                    arg1 = ((api.O4.AnimatableFloatValue) arg1).m();
                    ((api.Q4.TextLayer) self).T = arg1;
                    ((api.L4.BaseKeyframeAnimation) arg1).a(self);
                    arg1 = ((api.Q4.TextLayer) self).T;
                    ((api.Q4.BaseLayer) self).i(arg1);
                case 12:
                    return;
            }
        }
    }

    /** O(LN4/b$a;Landroid/graphics/Canvas;F)V */
    public static void O(Object self, Object arg1, Object arg2, float arg3) throws Throwable {
        int bits3 = Float.floatToRawIntBits(arg3);
        Object o0 = null, o1 = null;
        int i0 = 0, i1 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.Q4.TextLayer$c.a;
                    iA1 = ((api.java.lang.Enum) arg1).ordinal();
                    iA1 = ((int[]) o0)[iA1];
                    i0 = 2;
                    i1 = 0;
                    o1 = null;
                    if (iA1 == i0) { block = 4; continue; }
                case 1:
                    i0 = 3;
                    if (iA1 == i0) { block = 3; continue; }
                case 2:
                    block = 5; continue;
                case 3:
                    iA1 = Float.floatToRawIntBits(-Float.intBitsToFloat(bits3));
                    bits3 = 0x40000000;
                    iA1 = Float.floatToRawIntBits(Float.intBitsToFloat(iA1) / Float.intBitsToFloat(bits3));
                    ((api.android.graphics.Canvas) arg2).translate(Float.intBitsToFloat(iA1), Float.intBitsToFloat(i1));
                    block = 5; continue;
                case 4:
                    iA1 = Float.floatToRawIntBits(-Float.intBitsToFloat(bits3));
                    ((api.android.graphics.Canvas) arg2).translate(Float.intBitsToFloat(iA1), Float.intBitsToFloat(i1));
                case 5:
                    return;
            }
        }
    }

    /** P(Ljava/lang/String;I)Ljava/lang/String; */
    public static Object P(Object self, Object arg1, int arg2) throws Throwable {
        Object o0 = null, o2 = null, oA2 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0;
        long l3 = 0L;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.java.lang.String) arg1).codePointAt(arg2);
                    i1 = api.java.lang.Character.charCount(i0);
                    i1 = i1 + arg2;
                case 1:
                    i2 = ((api.java.lang.String) arg1).length();
                    if (i1 >= i2) { block = 5; continue; }
                case 2:
                    i2 = ((api.java.lang.String) arg1).codePointAt(i1);
                    i3 = ((api.Q4.TextLayer) self).c0(i2);
                    if (i3 != 0) { block = 4; continue; }
                case 3:
                    block = 5; continue;
                case 4:
                    i3 = api.java.lang.Character.charCount(i2);
                    i1 = i1 + i3;
                    i0 = i0 * 31;
                    i0 = i0 + i2;
                    block = 1; continue;
                case 5:
                    o2 = ((api.Q4.TextLayer) self).J;
                    l3 = (long) i0;
                    i0 = ((api.androidx.collection.LongSparseArray) o2).containsKey(l3);
                    if (i0 == 0) { block = 7; continue; }
                case 6:
                    arg1 = ((api.Q4.TextLayer) self).J;
                    arg1 = ((api.androidx.collection.LongSparseArray) arg1).get(l3);
                    arg1 = bridge.Runtime.cast(arg1, api.java.lang.String.class);
                    return arg1;
                case 7:
                    o0 = ((api.Q4.TextLayer) self).D;
                    i2 = 0;
                    o2 = null;
                    ((api.java.lang.StringBuilder) o0).setLength(i2);
                case 8:
                    if (arg2 >= i1) { block = 10; continue; }
                case 9:
                    i0 = ((api.java.lang.String) arg1).codePointAt(arg2);
                    o2 = ((api.Q4.TextLayer) self).D;
                    ((api.java.lang.StringBuilder) o2).appendCodePoint(i0);
                    i0 = api.java.lang.Character.charCount(i0);
                    arg2 = arg2 + i0;
                    block = 8; continue;
                case 10:
                    arg1 = ((api.Q4.TextLayer) self).D;
                    arg1 = ((api.java.lang.StringBuilder) arg1).$toString();
                    oA2 = ((api.Q4.TextLayer) self).J;
                    ((api.androidx.collection.LongSparseArray) oA2).put(l3, arg1);
                    return arg1;
            }
        }
    }

    /** Q(Ljava/lang/String;Landroid/graphics/Paint;Landroid/graphics/Canvas;)V */
    public static void Q(Object self, Object arg1, Object arg2, Object arg3) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o5 = null, o6 = null, o7 = null;
        int i0 = 0, i1 = 0, i3 = 0, i4 = 0, i5 = 0, i6 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.android.graphics.Paint) arg2).getColor();
                    if (i0 != 0) { block = 2; continue; }
                case 1:
                    return;
                case 2:
                    o0 = ((api.android.graphics.Paint) arg2).getStyle();
                    o1 = api.android.graphics.Paint$Style.STROKE;
                    if (o0 != o1) { block = 5; continue; }
                case 3:
                    i0 = Float.floatToRawIntBits(((api.android.graphics.Paint) arg2).getStrokeWidth());
                    i1 = 0;
                    o1 = null;
                    i0 = bridge.Runtime.cmpl(Float.intBitsToFloat(i0), Float.intBitsToFloat(i1));
                    if (i0 != 0) { block = 5; continue; }
                case 4:
                    return;
                case 5:
                    i4 = ((api.java.lang.String) arg1).length();
                    i5 = 0;
                    o5 = null;
                    i6 = 0;
                    o6 = null;
                    i3 = 0;
                    o3 = null;
                    o1 = arg3;
                    o2 = arg1;
                    o7 = arg2;
                    ((api.android.graphics.Canvas) o1).drawText(o2, i3, i4, Float.intBitsToFloat(i5), Float.intBitsToFloat(i6), o7);
                    return;
            }
        }
    }

    /** R(LN4/d;Landroid/graphics/Matrix;FLN4/b;Landroid/graphics/Canvas;)V */
    public static void R(Object self, Object arg1, Object arg2, float arg3, Object arg4, Object arg5) throws Throwable {
        int bits3 = Float.floatToRawIntBits(arg3);
        Object o0 = null, o2 = null, o3 = null, o5 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, i4 = 0, i5 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    arg1 = ((api.Q4.TextLayer) self).Y(arg1);
                    i0 = 0;
                    o0 = null;
                    i1 = i0;
                case 1:
                    i2 = ((api.java.util.List) arg1).size();
                    if (i1 >= i2) { block = 6; continue; }
                case 2:
                    o2 = ((api.java.util.List) arg1).get(i1);
                    o2 = bridge.Runtime.cast(o2, api.K4.ContentGroup.class);
                    o2 = ((api.K4.ContentGroup) o2).getPath();
                    o3 = ((api.Q4.TextLayer) self).E;
                    ((api.android.graphics.Path) o2).computeBounds(o3, i0);
                    o3 = ((api.Q4.TextLayer) self).F;
                    ((api.android.graphics.Matrix) o3).set(arg2);
                    o3 = ((api.Q4.TextLayer) self).F;
                    i4 = Float.floatToRawIntBits(((api.N4.DocumentData) arg4).g);
                    i4 = Float.floatToRawIntBits(-Float.intBitsToFloat(i4));
                    i5 = Float.floatToRawIntBits(api.U4.Utils.e());
                    i4 = Float.floatToRawIntBits(Float.intBitsToFloat(i4) * Float.intBitsToFloat(i5));
                    i5 = 0;
                    o5 = null;
                    ((api.android.graphics.Matrix) o3).preTranslate(Float.intBitsToFloat(i5), Float.intBitsToFloat(i4));
                    o3 = ((api.Q4.TextLayer) self).F;
                    ((api.android.graphics.Matrix) o3).preScale(Float.intBitsToFloat(bits3), Float.intBitsToFloat(bits3));
                    o3 = ((api.Q4.TextLayer) self).F;
                    ((api.android.graphics.Path) o2).transform(o3);
                    i3 = ((api.N4.DocumentData) arg4).k;
                    if (i3 == 0) { block = 4; continue; }
                case 3:
                    o3 = ((api.Q4.TextLayer) self).G;
                    ((api.Q4.TextLayer) self).U(o2, o3, arg5);
                    o3 = ((api.Q4.TextLayer) self).H;
                    ((api.Q4.TextLayer) self).U(o2, o3, arg5);
                    block = 5; continue;
                case 4:
                    o3 = ((api.Q4.TextLayer) self).H;
                    ((api.Q4.TextLayer) self).U(o2, o3, arg5);
                    o3 = ((api.Q4.TextLayer) self).G;
                    ((api.Q4.TextLayer) self).U(o2, o3, arg5);
                case 5:
                    i1 = i1 + 1;
                    block = 1; continue;
                case 6:
                    return;
            }
        }
    }

    /** S(Ljava/lang/String;LN4/b;Landroid/graphics/Canvas;)V */
    public static void S(Object self, Object arg1, Object arg2, Object arg3) throws Throwable {
        int iA2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    iA2 = ((api.N4.DocumentData) arg2).k;
                    if (iA2 == 0) { block = 2; continue; }
                case 1:
                    arg2 = ((api.Q4.TextLayer) self).G;
                    ((api.Q4.TextLayer) self).Q(arg1, arg2, arg3);
                    arg2 = ((api.Q4.TextLayer) self).H;
                    ((api.Q4.TextLayer) self).Q(arg1, arg2, arg3);
                    block = 3; continue;
                case 2:
                    arg2 = ((api.Q4.TextLayer) self).H;
                    ((api.Q4.TextLayer) self).Q(arg1, arg2, arg3);
                    arg2 = ((api.Q4.TextLayer) self).G;
                    ((api.Q4.TextLayer) self).Q(arg1, arg2, arg3);
                case 3:
                    return;
            }
        }
    }

    /** T(Ljava/lang/String;LN4/b;Landroid/graphics/Canvas;F)V */
    public static void T(Object self, Object arg1, Object arg2, Object arg3, float arg4) throws Throwable {
        int bits4 = Float.floatToRawIntBits(arg4);
        Object o0 = null, o1 = null, o2 = null;
        int i0 = 0, i1 = 0, i2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = 0;
                    o0 = null;
                case 1:
                    i1 = ((api.java.lang.String) arg1).length();
                    if (i0 >= i1) { block = 3; continue; }
                case 2:
                    o1 = ((api.Q4.TextLayer) self).P(arg1, i0);
                    i2 = ((api.java.lang.String) o1).length();
                    i0 = i0 + i2;
                    ((api.Q4.TextLayer) self).S(o1, arg2, arg3);
                    o2 = ((api.Q4.TextLayer) self).G;
                    i1 = Float.floatToRawIntBits(((api.android.graphics.Paint) o2).measureText(o1));
                    i1 = Float.floatToRawIntBits(Float.intBitsToFloat(i1) + Float.intBitsToFloat(bits4));
                    i2 = 0;
                    o2 = null;
                    ((api.android.graphics.Canvas) arg3).translate(Float.intBitsToFloat(i1), Float.intBitsToFloat(i2));
                    block = 1; continue;
                case 3:
                    return;
            }
        }
    }

    /** U(Landroid/graphics/Path;Landroid/graphics/Paint;Landroid/graphics/Canvas;)V */
    public static void U(Object self, Object arg1, Object arg2, Object arg3) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.android.graphics.Paint) arg2).getColor();
                    if (i0 != 0) { block = 2; continue; }
                case 1:
                    return;
                case 2:
                    o0 = ((api.android.graphics.Paint) arg2).getStyle();
                    o1 = api.android.graphics.Paint$Style.STROKE;
                    if (o0 != o1) { block = 5; continue; }
                case 3:
                    i0 = Float.floatToRawIntBits(((api.android.graphics.Paint) arg2).getStrokeWidth());
                    i1 = 0;
                    o1 = null;
                    i0 = bridge.Runtime.cmpl(Float.intBitsToFloat(i0), Float.intBitsToFloat(i1));
                    if (i0 != 0) { block = 5; continue; }
                case 4:
                    return;
                case 5:
                    ((api.android.graphics.Canvas) arg3).drawPath(arg1, arg2);
                    return;
            }
        }
    }

    /** V(Ljava/lang/String;LN4/b;Landroid/graphics/Matrix;LN4/c;Landroid/graphics/Canvas;FF)V */
    public static void V(Object self, Object arg1, Object arg2, Object arg3, Object arg4, Object arg5, float arg6, float arg7) throws Throwable {
        int bits6 = Float.floatToRawIntBits(arg6);
        int bits7 = Float.floatToRawIntBits(arg7);
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o6 = null, o7 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, i5 = 0;
        long l1 = 0L;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = 0;
                    o0 = null;
                case 1:
                    i1 = ((api.java.lang.String) arg1).length();
                    if (i0 >= i1) { block = 11; continue; }
                case 2:
                    i1 = ((api.java.lang.String) arg1).charAt(i0);
                    o2 = ((api.N4.Font) arg4).a();
                    o3 = ((api.N4.Font) arg4).c();
                    i1 = api.N4.FontCharacter.c(i1, o2, o3);
                    o2 = ((api.Q4.TextLayer) self).M;
                    o2 = ((api.com.airbnb.lottie.LottieComposition) o2).c();
                    o1 = ((api.androidx.collection.SparseArrayCompat) o2).get(i1);
                    o1 = bridge.Runtime.cast(o1, api.N4.FontCharacter.class);
                    if (o1 != null) { block = 4; continue; }
                case 3:
                    block = 10; continue;
                case 4:
                    o2 = self;
                    o3 = o1;
                    o4 = arg3;
                    i5 = bits7;
                    o6 = arg2;
                    o7 = arg5;
                    ((api.Q4.TextLayer) o2).R(o3, o4, Float.intBitsToFloat(i5), o6, o7);
                    l1 = Double.doubleToRawLongBits(((api.N4.FontCharacter) o1).b());
                    i1 = Float.floatToRawIntBits((float) Double.longBitsToDouble(l1));
                    i1 = Float.floatToRawIntBits(Float.intBitsToFloat(i1) * Float.intBitsToFloat(bits7));
                    i2 = Float.floatToRawIntBits(api.U4.Utils.e());
                    i1 = Float.floatToRawIntBits(Float.intBitsToFloat(i1) * Float.intBitsToFloat(i2));
                    i1 = Float.floatToRawIntBits(Float.intBitsToFloat(i1) * Float.intBitsToFloat(bits6));
                    i2 = ((api.N4.DocumentData) arg2).e;
                    i2 = Float.floatToRawIntBits((float) i2);
                    i3 = 0x41200000;
                    i2 = Float.floatToRawIntBits(Float.intBitsToFloat(i2) / Float.intBitsToFloat(i3));
                    o3 = ((api.Q4.TextLayer) self).U;
                    if (o3 == null) { block = 7; continue; }
                case 5:
                    o3 = ((api.L4.BaseKeyframeAnimation) o3).h();
                    o3 = bridge.Runtime.cast(o3, api.java.lang.Float.class);
                    i3 = Float.floatToRawIntBits(((api.java.lang.Float) o3).floatValue());
                case 6:
                    i2 = Float.floatToRawIntBits(Float.intBitsToFloat(i2) + Float.intBitsToFloat(i3));
                    block = 9; continue;
                case 7:
                    o3 = ((api.Q4.TextLayer) self).T;
                    if (o3 == null) { block = 9; continue; }
                case 8:
                    o3 = ((api.L4.BaseKeyframeAnimation) o3).h();
                    o3 = bridge.Runtime.cast(o3, api.java.lang.Float.class);
                    i3 = Float.floatToRawIntBits(((api.java.lang.Float) o3).floatValue());
                    block = 6; continue;
                case 9:
                    i2 = Float.floatToRawIntBits(Float.intBitsToFloat(i2) * Float.intBitsToFloat(bits6));
                    i1 = Float.floatToRawIntBits(Float.intBitsToFloat(i1) + Float.intBitsToFloat(i2));
                    i2 = 0;
                    o2 = null;
                    ((api.android.graphics.Canvas) arg5).translate(Float.intBitsToFloat(i1), Float.intBitsToFloat(i2));
                case 10:
                    i0 = i0 + 1;
                    block = 1; continue;
                case 11:
                    return;
            }
        }
    }

    /** W(LN4/b;Landroid/graphics/Matrix;LN4/c;Landroid/graphics/Canvas;)V */
    public static void W(Object self, Object arg1, Object arg2, Object arg3, Object arg4) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null, o8 = null, o9 = null, o10 = null, o14 = null;
        int i0 = 0, i1 = 0, i2 = 0, i6 = 0, i7 = 0, i11 = 0, i12 = 0, i13 = 0, i15 = 0, i16 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o8 = self;
                    o9 = arg1;
                    o10 = arg4;
                    o0 = ((api.Q4.TextLayer) o8).V;
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    o0 = ((api.L4.BaseKeyframeAnimation) o0).h();
                    o0 = bridge.Runtime.cast(o0, api.java.lang.Float.class);
                    i0 = Float.floatToRawIntBits(((api.java.lang.Float) o0).floatValue());
                    block = 3; continue;
                case 2:
                    i0 = Float.floatToRawIntBits(((api.N4.DocumentData) o9).c);
                case 3:
                    i1 = 0x42c80000;
                    i11 = Float.floatToRawIntBits(Float.intBitsToFloat(i0) / Float.intBitsToFloat(i1));
                    i12 = Float.floatToRawIntBits(api.U4.Utils.g(arg2));
                    o0 = ((api.N4.DocumentData) o9).a;
                    i1 = Float.floatToRawIntBits(((api.N4.DocumentData) o9).f);
                    i2 = Float.floatToRawIntBits(api.U4.Utils.e());
                    i13 = Float.floatToRawIntBits(Float.intBitsToFloat(i1) * Float.intBitsToFloat(i2));
                    o14 = ((api.Q4.TextLayer) o8).a0(o0);
                    i15 = ((api.java.util.List) o14).size();
                    i0 = 0;
                    o0 = null;
                    i7 = i0;
                case 4:
                    if (i7 >= i15) { block = 6; continue; }
                case 5:
                    o0 = ((api.java.util.List) o14).get(i7);
                    o1 = o0;
                    o1 = bridge.Runtime.cast(o1, api.java.lang.String.class);
                    o6 = arg3;
                    i0 = Float.floatToRawIntBits(((api.Q4.TextLayer) o8).Z(o1, o6, Float.intBitsToFloat(i11), Float.intBitsToFloat(i12)));
                    ((api.android.graphics.Canvas) arg4).save();
                    o2 = ((api.N4.DocumentData) o9).d;
                    ((api.Q4.TextLayer) o8).O(o2, o10, Float.intBitsToFloat(i0));
                    i0 = i15 + -1;
                    i0 = Float.floatToRawIntBits((float) i0);
                    i0 = Float.floatToRawIntBits(Float.intBitsToFloat(i0) * Float.intBitsToFloat(i13));
                    i2 = 0x40000000;
                    i0 = Float.floatToRawIntBits(Float.intBitsToFloat(i0) / Float.intBitsToFloat(i2));
                    i2 = Float.floatToRawIntBits((float) i7);
                    i2 = Float.floatToRawIntBits(Float.intBitsToFloat(i2) * Float.intBitsToFloat(i13));
                    i2 = Float.floatToRawIntBits(Float.intBitsToFloat(i2) - Float.intBitsToFloat(i0));
                    i0 = 0;
                    o0 = null;
                    ((api.android.graphics.Canvas) o10).translate(Float.intBitsToFloat(i0), Float.intBitsToFloat(i2));
                    o0 = self;
                    o2 = arg1;
                    o3 = arg2;
                    o4 = arg3;
                    o5 = arg4;
                    i6 = i12;
                    i16 = i7;
                    i7 = i11;
                    ((api.Q4.TextLayer) o0).V(o1, o2, o3, o4, o5, Float.intBitsToFloat(i6), Float.intBitsToFloat(i7));
                    ((api.android.graphics.Canvas) arg4).restore();
                    i7 = i16 + 1;
                    block = 4; continue;
                case 6:
                    return;
            }
        }
    }

    /** X(LN4/b;LN4/c;Landroid/graphics/Canvas;)V */
    public static void X(Object self, Object arg1, Object arg2, Object arg3) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, i5 = 0, i6 = 0, iA2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    arg2 = ((api.Q4.TextLayer) self).b0(arg2);
                    if (arg2 != null) { block = 2; continue; }
                case 1:
                    return;
                case 2:
                    o0 = ((api.N4.DocumentData) arg1).a;
                    o1 = ((api.Q4.TextLayer) self).L;
                    ((api.com.airbnb.lottie.LottieDrawable) o1).W();
                    o1 = ((api.Q4.TextLayer) self).G;
                    ((api.android.graphics.Paint) o1).setTypeface(arg2);
                    arg2 = ((api.Q4.TextLayer) self).V;
                    if (arg2 == null) { block = 4; continue; }
                case 3:
                    arg2 = ((api.L4.BaseKeyframeAnimation) arg2).h();
                    arg2 = bridge.Runtime.cast(arg2, api.java.lang.Float.class);
                    iA2 = Float.floatToRawIntBits(((api.java.lang.Float) arg2).floatValue());
                    block = 5; continue;
                case 4:
                    iA2 = Float.floatToRawIntBits(((api.N4.DocumentData) arg1).c);
                case 5:
                    o1 = ((api.Q4.TextLayer) self).G;
                    i2 = Float.floatToRawIntBits(api.U4.Utils.e());
                    i2 = Float.floatToRawIntBits(Float.intBitsToFloat(i2) * Float.intBitsToFloat(iA2));
                    ((api.android.graphics.Paint) o1).setTextSize(Float.intBitsToFloat(i2));
                    o1 = ((api.Q4.TextLayer) self).H;
                    o2 = ((api.Q4.TextLayer) self).G;
                    o2 = ((api.android.graphics.Paint) o2).getTypeface();
                    ((api.android.graphics.Paint) o1).setTypeface(o2);
                    o1 = ((api.Q4.TextLayer) self).H;
                    o2 = ((api.Q4.TextLayer) self).G;
                    i2 = Float.floatToRawIntBits(((api.android.graphics.Paint) o2).getTextSize());
                    ((api.android.graphics.Paint) o1).setTextSize(Float.intBitsToFloat(i2));
                    i1 = Float.floatToRawIntBits(((api.N4.DocumentData) arg1).f);
                    i2 = Float.floatToRawIntBits(api.U4.Utils.e());
                    i1 = Float.floatToRawIntBits(Float.intBitsToFloat(i1) * Float.intBitsToFloat(i2));
                    i2 = ((api.N4.DocumentData) arg1).e;
                    i2 = Float.floatToRawIntBits((float) i2);
                    i3 = 0x41200000;
                    i2 = Float.floatToRawIntBits(Float.intBitsToFloat(i2) / Float.intBitsToFloat(i3));
                    o3 = ((api.Q4.TextLayer) self).U;
                    if (o3 == null) { block = 8; continue; }
                case 6:
                    o3 = ((api.L4.BaseKeyframeAnimation) o3).h();
                    o3 = bridge.Runtime.cast(o3, api.java.lang.Float.class);
                    i3 = Float.floatToRawIntBits(((api.java.lang.Float) o3).floatValue());
                case 7:
                    i2 = Float.floatToRawIntBits(Float.intBitsToFloat(i2) + Float.intBitsToFloat(i3));
                    block = 10; continue;
                case 8:
                    o3 = ((api.Q4.TextLayer) self).T;
                    if (o3 == null) { block = 10; continue; }
                case 9:
                    o3 = ((api.L4.BaseKeyframeAnimation) o3).h();
                    o3 = bridge.Runtime.cast(o3, api.java.lang.Float.class);
                    i3 = Float.floatToRawIntBits(((api.java.lang.Float) o3).floatValue());
                    block = 7; continue;
                case 10:
                    i3 = Float.floatToRawIntBits(api.U4.Utils.e());
                    i2 = Float.floatToRawIntBits(Float.intBitsToFloat(i2) * Float.intBitsToFloat(i3));
                    i2 = Float.floatToRawIntBits(Float.intBitsToFloat(i2) * Float.intBitsToFloat(iA2));
                    iA2 = 0x42c80000;
                    i2 = Float.floatToRawIntBits(Float.intBitsToFloat(i2) / Float.intBitsToFloat(iA2));
                    arg2 = ((api.Q4.TextLayer) self).a0(o0);
                    i0 = ((api.java.util.List) arg2).size();
                    i3 = 0;
                    o3 = null;
                case 11:
                    if (i3 >= i0) { block = 13; continue; }
                case 12:
                    o4 = ((api.java.util.List) arg2).get(i3);
                    o4 = bridge.Runtime.cast(o4, api.java.lang.String.class);
                    o5 = ((api.Q4.TextLayer) self).H;
                    i5 = Float.floatToRawIntBits(((api.android.graphics.Paint) o5).measureText(o4));
                    i6 = ((api.java.lang.String) o4).length();
                    i6 = i6 + -1;
                    i6 = Float.floatToRawIntBits((float) i6);
                    i6 = Float.floatToRawIntBits(Float.intBitsToFloat(i6) * Float.intBitsToFloat(i2));
                    i5 = Float.floatToRawIntBits(Float.intBitsToFloat(i5) + Float.intBitsToFloat(i6));
                    ((api.android.graphics.Canvas) arg3).save();
                    o6 = ((api.N4.DocumentData) arg1).d;
                    ((api.Q4.TextLayer) self).O(o6, arg3, Float.intBitsToFloat(i5));
                    i5 = i0 + -1;
                    i5 = Float.floatToRawIntBits((float) i5);
                    i5 = Float.floatToRawIntBits(Float.intBitsToFloat(i5) * Float.intBitsToFloat(i1));
                    i6 = 0x40000000;
                    i5 = Float.floatToRawIntBits(Float.intBitsToFloat(i5) / Float.intBitsToFloat(i6));
                    i6 = Float.floatToRawIntBits((float) i3);
                    i6 = Float.floatToRawIntBits(Float.intBitsToFloat(i6) * Float.intBitsToFloat(i1));
                    i6 = Float.floatToRawIntBits(Float.intBitsToFloat(i6) - Float.intBitsToFloat(i5));
                    i5 = 0;
                    o5 = null;
                    ((api.android.graphics.Canvas) arg3).translate(Float.intBitsToFloat(i5), Float.intBitsToFloat(i6));
                    ((api.Q4.TextLayer) self).T(o4, arg1, arg3, Float.intBitsToFloat(i2));
                    ((api.android.graphics.Canvas) arg3).restore();
                    i3 = i3 + 1;
                    block = 11; continue;
                case 13:
                    return;
            }
        }
    }

    /** Y(LN4/d;)Ljava/util/List; */
    public static Object Y(Object self, Object arg1) throws Throwable {
        Object o0 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null;
        int i0 = 0, i1 = 0, i3 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.Q4.TextLayer) self).I;
                    i0 = ((api.java.util.Map) o0).containsKey(arg1);
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    o0 = ((api.Q4.TextLayer) self).I;
                    arg1 = ((api.java.util.Map) o0).get(arg1);
                    arg1 = bridge.Runtime.cast(arg1, api.java.util.List.class);
                    return arg1;
                case 2:
                    o0 = ((api.N4.FontCharacter) arg1).a();
                    i1 = ((api.java.util.List) o0).size();
                    o2 = api.java.util.ArrayList.$allocate();
                    ((api.java.util.ArrayList) o2).$init(i1);
                    i3 = 0;
                    o3 = null;
                case 3:
                    if (i3 >= i1) { block = 5; continue; }
                case 4:
                    o4 = ((api.java.util.List) o0).get(i3);
                    o4 = bridge.Runtime.cast(o4, api.P4.ShapeGroup.class);
                    o5 = api.K4.ContentGroup.$allocate();
                    o6 = ((api.Q4.TextLayer) self).L;
                    ((api.K4.ContentGroup) o5).$init(o6, self, o4);
                    ((api.java.util.List) o2).add(o5);
                    i3 = i3 + 1;
                    block = 3; continue;
                case 5:
                    o0 = ((api.Q4.TextLayer) self).I;
                    ((api.java.util.Map) o0).put(arg1, o2);
                    return o2;
            }
        }
    }

    /** Z(Ljava/lang/String;LN4/c;FF)F */
    public static float Z(Object self, Object arg1, Object arg2, float arg3, float arg4) throws Throwable {
        int bits3 = Float.floatToRawIntBits(arg3);
        int bits4 = Float.floatToRawIntBits(arg4);
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null;
        int i0 = 0, i1 = 0, i2 = 0;
        long l3 = 0L, l5 = 0L, l7 = 0L;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = 0;
                    o0 = null;
                    i1 = 0;
                    o1 = null;
                case 1:
                    i2 = ((api.java.lang.String) arg1).length();
                    if (i1 >= i2) { block = 6; continue; }
                case 2:
                    i2 = ((api.java.lang.String) arg1).charAt(i1);
                    o3 = ((api.N4.Font) arg2).a();
                    o4 = ((api.N4.Font) arg2).c();
                    i2 = api.N4.FontCharacter.c(i2, o3, o4);
                    o3 = ((api.Q4.TextLayer) self).M;
                    o3 = ((api.com.airbnb.lottie.LottieComposition) o3).c();
                    o2 = ((api.androidx.collection.SparseArrayCompat) o3).get(i2);
                    o2 = bridge.Runtime.cast(o2, api.N4.FontCharacter.class);
                    if (o2 != null) { block = 4; continue; }
                case 3:
                    block = 5; continue;
                case 4:
                    l3 = Double.doubleToRawLongBits((double) Float.intBitsToFloat(i0));
                    l5 = Double.doubleToRawLongBits(((api.N4.FontCharacter) o2).b());
                    l7 = Double.doubleToRawLongBits((double) Float.intBitsToFloat(bits3));
                    l5 = Double.doubleToRawLongBits(Double.longBitsToDouble(l5) * Double.longBitsToDouble(l7));
                    i0 = Float.floatToRawIntBits(api.U4.Utils.e());
                    l7 = Double.doubleToRawLongBits((double) Float.intBitsToFloat(i0));
                    l5 = Double.doubleToRawLongBits(Double.longBitsToDouble(l5) * Double.longBitsToDouble(l7));
                    l7 = Double.doubleToRawLongBits((double) Float.intBitsToFloat(bits4));
                    l5 = Double.doubleToRawLongBits(Double.longBitsToDouble(l5) * Double.longBitsToDouble(l7));
                    l3 = Double.doubleToRawLongBits(Double.longBitsToDouble(l3) + Double.longBitsToDouble(l5));
                    i0 = Float.floatToRawIntBits((float) Double.longBitsToDouble(l3));
                case 5:
                    i1 = i1 + 1;
                    block = 1; continue;
                case 6:
                    return Float.intBitsToFloat(i0);
            }
        }
    }

    /** a0(Ljava/lang/String;)Ljava/util/List; */
    public static Object a0(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = "\r\n";
        o1 = "\r";
        arg1 = ((api.java.lang.String) arg1).replaceAll(o0, o1);
        o0 = "\n";
        arg1 = ((api.java.lang.String) arg1).replaceAll(o0, o1);
        arg1 = ((api.java.lang.String) arg1).split(o1);
        arg1 = api.java.util.Arrays.asList(arg1);
        return arg1;
    }

    /** b0(LN4/c;)Landroid/graphics/Typeface; */
    public static Object b0(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.Q4.TextLayer) self).W;
                    if (o0 == null) { block = 3; continue; }
                case 1:
                    o0 = ((api.L4.BaseKeyframeAnimation) o0).h();
                    o0 = bridge.Runtime.cast(o0, api.android.graphics.Typeface.class);
                    if (o0 == null) { block = 3; continue; }
                case 2:
                    return o0;
                case 3:
                    o0 = ((api.Q4.TextLayer) self).L;
                    o1 = ((api.N4.Font) arg1).a();
                    o2 = ((api.N4.Font) arg1).c();
                    o0 = ((api.com.airbnb.lottie.LottieDrawable) o0).X(o1, o2);
                    if (o0 == null) { block = 5; continue; }
                case 4:
                    return o0;
                case 5:
                    arg1 = ((api.N4.Font) arg1).d();
                    return arg1;
            }
        }
    }

    /** c0(I)Z */
    public static int c0(Object self, int arg1) throws Throwable {
        Object oA1 = null;
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = api.java.lang.Character.getType(arg1);
                    i1 = 16;
                    if (i0 == i1) { block = 8; continue; }
                case 1:
                    i0 = api.java.lang.Character.getType(arg1);
                    i1 = 27;
                    if (i0 == i1) { block = 8; continue; }
                case 2:
                    i0 = api.java.lang.Character.getType(arg1);
                    i1 = 6;
                    if (i0 == i1) { block = 8; continue; }
                case 3:
                    i0 = api.java.lang.Character.getType(arg1);
                    i1 = 28;
                    if (i0 == i1) { block = 8; continue; }
                case 4:
                    i0 = api.java.lang.Character.getType(arg1);
                    i1 = 8;
                    if (i0 == i1) { block = 8; continue; }
                case 5:
                    arg1 = api.java.lang.Character.getType(arg1);
                    i0 = 19;
                    if (arg1 != i0) { block = 7; continue; }
                case 6:
                    block = 8; continue;
                case 7:
                    arg1 = 0;
                    oA1 = null;
                    block = 9; continue;
                case 8:
                    arg1 = 1;
                case 9:
                    return arg1;
            }
        }
    }

    /** e(Landroid/graphics/RectF;Landroid/graphics/Matrix;Z)V */
    public static void e(Object self, Object arg1, Object arg2, int arg3) throws Throwable {
        Object o0 = null, oA3 = null;
        int i0 = 0, iA2 = 0;
        ((api.Q4.BaseLayer) self).$parent$e(arg1, arg2, arg3);
        arg2 = ((api.Q4.TextLayer) self).M;
        arg2 = ((api.com.airbnb.lottie.LottieComposition) arg2).b();
        iA2 = ((api.android.graphics.Rect) arg2).width();
        iA2 = Float.floatToRawIntBits((float) iA2);
        oA3 = ((api.Q4.TextLayer) self).M;
        oA3 = ((api.com.airbnb.lottie.LottieComposition) oA3).b();
        arg3 = ((api.android.graphics.Rect) oA3).height();
        arg3 = Float.floatToRawIntBits((float) arg3);
        i0 = 0;
        o0 = null;
        ((api.android.graphics.RectF) arg1).set(Float.intBitsToFloat(i0), Float.intBitsToFloat(i0), Float.intBitsToFloat(iA2), Float.intBitsToFloat(arg3));
        return;
    }

    /** g(Ljava/lang/Object;LV4/c;)V */
    public static void g(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null;
        int i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    ((api.Q4.BaseLayer) self).$parent$g(arg1, arg2);
                    o0 = api.com.airbnb.lottie.LottieProperty.a;
                    i1 = 0;
                    o1 = null;
                    if (arg1 != o0) { block = 6; continue; }
                case 1:
                    arg1 = ((api.Q4.TextLayer) self).O;
                    if (arg1 == null) { block = 3; continue; }
                case 2:
                    ((api.Q4.BaseLayer) self).G(arg1);
                case 3:
                    if (arg2 != null) { block = 5; continue; }
                case 4:
                    ((api.Q4.TextLayer) self).O = o1;
                    block = 38; continue;
                case 5:
                    arg1 = api.L4.ValueCallbackKeyframeAnimation.$allocate();
                    ((api.L4.ValueCallbackKeyframeAnimation) arg1).$init(arg2);
                    ((api.Q4.TextLayer) self).O = arg1;
                    ((api.L4.BaseKeyframeAnimation) arg1).a(self);
                    arg1 = ((api.Q4.TextLayer) self).O;
                    ((api.Q4.BaseLayer) self).i(arg1);
                    block = 38; continue;
                case 6:
                    o0 = api.com.airbnb.lottie.LottieProperty.b;
                    if (arg1 != o0) { block = 12; continue; }
                case 7:
                    arg1 = ((api.Q4.TextLayer) self).Q;
                    if (arg1 == null) { block = 9; continue; }
                case 8:
                    ((api.Q4.BaseLayer) self).G(arg1);
                case 9:
                    if (arg2 != null) { block = 11; continue; }
                case 10:
                    ((api.Q4.TextLayer) self).Q = o1;
                    block = 38; continue;
                case 11:
                    arg1 = api.L4.ValueCallbackKeyframeAnimation.$allocate();
                    ((api.L4.ValueCallbackKeyframeAnimation) arg1).$init(arg2);
                    ((api.Q4.TextLayer) self).Q = arg1;
                    ((api.L4.BaseKeyframeAnimation) arg1).a(self);
                    arg1 = ((api.Q4.TextLayer) self).Q;
                    ((api.Q4.BaseLayer) self).i(arg1);
                    block = 38; continue;
                case 12:
                    o0 = api.com.airbnb.lottie.LottieProperty.s;
                    if (arg1 != o0) { block = 18; continue; }
                case 13:
                    arg1 = ((api.Q4.TextLayer) self).S;
                    if (arg1 == null) { block = 15; continue; }
                case 14:
                    ((api.Q4.BaseLayer) self).G(arg1);
                case 15:
                    if (arg2 != null) { block = 17; continue; }
                case 16:
                    ((api.Q4.TextLayer) self).S = o1;
                    block = 38; continue;
                case 17:
                    arg1 = api.L4.ValueCallbackKeyframeAnimation.$allocate();
                    ((api.L4.ValueCallbackKeyframeAnimation) arg1).$init(arg2);
                    ((api.Q4.TextLayer) self).S = arg1;
                    ((api.L4.BaseKeyframeAnimation) arg1).a(self);
                    arg1 = ((api.Q4.TextLayer) self).S;
                    ((api.Q4.BaseLayer) self).i(arg1);
                    block = 38; continue;
                case 18:
                    o0 = api.com.airbnb.lottie.LottieProperty.t;
                    if (arg1 != o0) { block = 24; continue; }
                case 19:
                    arg1 = ((api.Q4.TextLayer) self).U;
                    if (arg1 == null) { block = 21; continue; }
                case 20:
                    ((api.Q4.BaseLayer) self).G(arg1);
                case 21:
                    if (arg2 != null) { block = 23; continue; }
                case 22:
                    ((api.Q4.TextLayer) self).U = o1;
                    block = 38; continue;
                case 23:
                    arg1 = api.L4.ValueCallbackKeyframeAnimation.$allocate();
                    ((api.L4.ValueCallbackKeyframeAnimation) arg1).$init(arg2);
                    ((api.Q4.TextLayer) self).U = arg1;
                    ((api.L4.BaseKeyframeAnimation) arg1).a(self);
                    arg1 = ((api.Q4.TextLayer) self).U;
                    ((api.Q4.BaseLayer) self).i(arg1);
                    block = 38; continue;
                case 24:
                    o0 = api.com.airbnb.lottie.LottieProperty.F;
                    if (arg1 != o0) { block = 30; continue; }
                case 25:
                    arg1 = ((api.Q4.TextLayer) self).V;
                    if (arg1 == null) { block = 27; continue; }
                case 26:
                    ((api.Q4.BaseLayer) self).G(arg1);
                case 27:
                    if (arg2 != null) { block = 29; continue; }
                case 28:
                    ((api.Q4.TextLayer) self).V = o1;
                    block = 38; continue;
                case 29:
                    arg1 = api.L4.ValueCallbackKeyframeAnimation.$allocate();
                    ((api.L4.ValueCallbackKeyframeAnimation) arg1).$init(arg2);
                    ((api.Q4.TextLayer) self).V = arg1;
                    ((api.L4.BaseKeyframeAnimation) arg1).a(self);
                    arg1 = ((api.Q4.TextLayer) self).V;
                    ((api.Q4.BaseLayer) self).i(arg1);
                    block = 38; continue;
                case 30:
                    o0 = api.com.airbnb.lottie.LottieProperty.M;
                    if (arg1 != o0) { block = 36; continue; }
                case 31:
                    arg1 = ((api.Q4.TextLayer) self).W;
                    if (arg1 == null) { block = 33; continue; }
                case 32:
                    ((api.Q4.BaseLayer) self).G(arg1);
                case 33:
                    if (arg2 != null) { block = 35; continue; }
                case 34:
                    ((api.Q4.TextLayer) self).W = o1;
                    block = 38; continue;
                case 35:
                    arg1 = api.L4.ValueCallbackKeyframeAnimation.$allocate();
                    ((api.L4.ValueCallbackKeyframeAnimation) arg1).$init(arg2);
                    ((api.Q4.TextLayer) self).W = arg1;
                    ((api.L4.BaseKeyframeAnimation) arg1).a(self);
                    arg1 = ((api.Q4.TextLayer) self).W;
                    ((api.Q4.BaseLayer) self).i(arg1);
                    block = 38; continue;
                case 36:
                    o0 = api.com.airbnb.lottie.LottieProperty.O;
                    if (arg1 != o0) { block = 38; continue; }
                case 37:
                    arg1 = ((api.Q4.TextLayer) self).K;
                    ((api.L4.TextKeyframeAnimation) arg1).q(arg2);
                case 38:
                    return;
            }
        }
    }

    /** t(Landroid/graphics/Canvas;Landroid/graphics/Matrix;I)V */
    public static void t(Object self, Object arg1, Object arg2, int arg3) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, oA3 = null;
        int i1 = 0, i2 = 0, i3 = 0, i4 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    ((api.android.graphics.Canvas) arg1).save();
                    oA3 = ((api.Q4.TextLayer) self).L;
                    arg3 = ((api.com.airbnb.lottie.LottieDrawable) oA3).W0();
                    if (arg3 != 0) { block = 2; continue; }
                case 1:
                    ((api.android.graphics.Canvas) arg1).concat(arg2);
                case 2:
                    oA3 = ((api.Q4.TextLayer) self).K;
                    oA3 = ((api.L4.BaseKeyframeAnimation) oA3).h();
                    oA3 = bridge.Runtime.cast(oA3, api.N4.DocumentData.class);
                    o0 = ((api.Q4.TextLayer) self).M;
                    o0 = ((api.com.airbnb.lottie.LottieComposition) o0).g();
                    o1 = ((api.N4.DocumentData) oA3).b;
                    o0 = ((api.java.util.Map) o0).get(o1);
                    o0 = bridge.Runtime.cast(o0, api.N4.Font.class);
                    if (o0 != null) { block = 4; continue; }
                case 3:
                    ((api.android.graphics.Canvas) arg1).restore();
                    return;
                case 4:
                    o1 = ((api.Q4.TextLayer) self).O;
                    if (o1 == null) { block = 6; continue; }
                case 5:
                    o2 = ((api.Q4.TextLayer) self).G;
                    o1 = ((api.L4.BaseKeyframeAnimation) o1).h();
                    o1 = bridge.Runtime.cast(o1, api.java.lang.Integer.class);
                    i1 = ((api.java.lang.Integer) o1).intValue();
                    ((api.android.graphics.Paint) o2).setColor(i1);
                    block = 9; continue;
                case 6:
                    o1 = ((api.Q4.TextLayer) self).N;
                    if (o1 == null) { block = 8; continue; }
                case 7:
                    o2 = ((api.Q4.TextLayer) self).G;
                    o1 = ((api.L4.BaseKeyframeAnimation) o1).h();
                    o1 = bridge.Runtime.cast(o1, api.java.lang.Integer.class);
                    i1 = ((api.java.lang.Integer) o1).intValue();
                    ((api.android.graphics.Paint) o2).setColor(i1);
                    block = 9; continue;
                case 8:
                    o1 = ((api.Q4.TextLayer) self).G;
                    i2 = ((api.N4.DocumentData) oA3).h;
                    ((api.android.graphics.Paint) o1).setColor(i2);
                case 9:
                    o1 = ((api.Q4.TextLayer) self).Q;
                    if (o1 == null) { block = 11; continue; }
                case 10:
                    o2 = ((api.Q4.TextLayer) self).H;
                    o1 = ((api.L4.BaseKeyframeAnimation) o1).h();
                    o1 = bridge.Runtime.cast(o1, api.java.lang.Integer.class);
                    i1 = ((api.java.lang.Integer) o1).intValue();
                    ((api.android.graphics.Paint) o2).setColor(i1);
                    block = 14; continue;
                case 11:
                    o1 = ((api.Q4.TextLayer) self).P;
                    if (o1 == null) { block = 13; continue; }
                case 12:
                    o2 = ((api.Q4.TextLayer) self).H;
                    o1 = ((api.L4.BaseKeyframeAnimation) o1).h();
                    o1 = bridge.Runtime.cast(o1, api.java.lang.Integer.class);
                    i1 = ((api.java.lang.Integer) o1).intValue();
                    ((api.android.graphics.Paint) o2).setColor(i1);
                    block = 14; continue;
                case 13:
                    o1 = ((api.Q4.TextLayer) self).H;
                    i2 = ((api.N4.DocumentData) oA3).i;
                    ((api.android.graphics.Paint) o1).setColor(i2);
                case 14:
                    o1 = ((api.Q4.BaseLayer) self).x;
                    o1 = ((api.L4.TransformKeyframeAnimation) o1).h();
                    i2 = 100;
                    if (o1 != null) { block = 16; continue; }
                case 15:
                    i1 = i2;
                    block = 17; continue;
                case 16:
                    o1 = ((api.Q4.BaseLayer) self).x;
                    o1 = ((api.L4.TransformKeyframeAnimation) o1).h();
                    o1 = ((api.L4.BaseKeyframeAnimation) o1).h();
                    o1 = bridge.Runtime.cast(o1, api.java.lang.Integer.class);
                    i1 = ((api.java.lang.Integer) o1).intValue();
                case 17:
                    i1 = i1 * 255;
                    i1 = i1 / i2;
                    o2 = ((api.Q4.TextLayer) self).G;
                    ((api.android.graphics.Paint) o2).setAlpha(i1);
                    o2 = ((api.Q4.TextLayer) self).H;
                    ((api.android.graphics.Paint) o2).setAlpha(i1);
                    o1 = ((api.Q4.TextLayer) self).S;
                    if (o1 == null) { block = 19; continue; }
                case 18:
                    o2 = ((api.Q4.TextLayer) self).H;
                    o1 = ((api.L4.BaseKeyframeAnimation) o1).h();
                    o1 = bridge.Runtime.cast(o1, api.java.lang.Float.class);
                    i1 = Float.floatToRawIntBits(((api.java.lang.Float) o1).floatValue());
                    ((api.android.graphics.Paint) o2).setStrokeWidth(Float.intBitsToFloat(i1));
                    block = 22; continue;
                case 19:
                    o1 = ((api.Q4.TextLayer) self).R;
                    if (o1 == null) { block = 21; continue; }
                case 20:
                    o2 = ((api.Q4.TextLayer) self).H;
                    o1 = ((api.L4.BaseKeyframeAnimation) o1).h();
                    o1 = bridge.Runtime.cast(o1, api.java.lang.Float.class);
                    i1 = Float.floatToRawIntBits(((api.java.lang.Float) o1).floatValue());
                    ((api.android.graphics.Paint) o2).setStrokeWidth(Float.intBitsToFloat(i1));
                    block = 22; continue;
                case 21:
                    i1 = Float.floatToRawIntBits(api.U4.Utils.g(arg2));
                    o2 = ((api.Q4.TextLayer) self).H;
                    i3 = Float.floatToRawIntBits(((api.N4.DocumentData) oA3).j);
                    i4 = Float.floatToRawIntBits(api.U4.Utils.e());
                    i3 = Float.floatToRawIntBits(Float.intBitsToFloat(i3) * Float.intBitsToFloat(i4));
                    i3 = Float.floatToRawIntBits(Float.intBitsToFloat(i3) * Float.intBitsToFloat(i1));
                    ((api.android.graphics.Paint) o2).setStrokeWidth(Float.intBitsToFloat(i3));
                case 22:
                    o1 = ((api.Q4.TextLayer) self).L;
                    i1 = ((api.com.airbnb.lottie.LottieDrawable) o1).W0();
                    if (i1 == 0) { block = 24; continue; }
                case 23:
                    ((api.Q4.TextLayer) self).W(oA3, arg2, o0, arg1);
                    block = 25; continue;
                case 24:
                    ((api.Q4.TextLayer) self).X(oA3, o0, arg1);
                case 25:
                    ((api.android.graphics.Canvas) arg1).restore();
                    return;
            }
        }
    }
}
