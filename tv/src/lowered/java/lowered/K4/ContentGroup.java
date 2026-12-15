package lowered.K4;

/** ContentGroup.java (K4.d) */
public final class ContentGroup {
    /** Landroid/graphics/Paint; */
    public Object a;
    /** Landroid/graphics/RectF; */
    public Object b;
    /** Landroid/graphics/Matrix; */
    public Object c;
    /** Landroid/graphics/Path; */
    public Object d;
    /** Landroid/graphics/RectF; */
    public Object e;
    public String f;
    public boolean g;
    /** Ljava/util/List; */
    public Object h;
    /** Lcom/airbnb/lottie/D; */
    public Object i;
    /** Ljava/util/List; */
    public Object j;
    /** LL4/p; */
    public Object k;

    /** <init>(Lcom/airbnb/lottie/D;LQ4/b;LP4/p;)V */
    public static void initialize(Object self, Object arg1, Object arg2, Object arg3) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o5 = null, o6 = null;
        int i4 = 0;
        o3 = ((api.P4.ShapeGroup) arg3).c();
        i4 = ((api.P4.ShapeGroup) arg3).d();
        o0 = ((api.P4.ShapeGroup) arg3).b();
        o5 = api.K4.ContentGroup.f(arg1, arg2, o0);
        arg3 = ((api.P4.ShapeGroup) arg3).b();
        o6 = api.K4.ContentGroup.i(arg3);
        o0 = self;
        o1 = arg1;
        o2 = arg2;
        ((api.K4.ContentGroup) o0).$init(o1, o2, o3, i4, o5, o6);
        return;
    }

    /** <init>(Lcom/airbnb/lottie/D;LQ4/b;Ljava/lang/String;ZLjava/util/List;LO4/l;)V */
    public static void initialize$2(Object self, Object arg1, Object arg2, Object arg3, int arg4, Object arg5, Object arg6) throws Throwable {
        Object o0 = null, oA4 = null;
        int iA2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    ((api.java.lang.Object) self).$init();
                    o0 = api.J4.LPaint.$allocate();
                    ((api.J4.LPaint) o0).$init();
                    ((api.K4.ContentGroup) self).a = o0;
                    o0 = api.android.graphics.RectF.$allocate();
                    ((api.android.graphics.RectF) o0).$init();
                    ((api.K4.ContentGroup) self).b = o0;
                    o0 = api.android.graphics.Matrix.$allocate();
                    ((api.android.graphics.Matrix) o0).$init();
                    ((api.K4.ContentGroup) self).c = o0;
                    o0 = api.android.graphics.Path.$allocate();
                    ((api.android.graphics.Path) o0).$init();
                    ((api.K4.ContentGroup) self).d = o0;
                    o0 = api.android.graphics.RectF.$allocate();
                    ((api.android.graphics.RectF) o0).$init();
                    ((api.K4.ContentGroup) self).e = o0;
                    ((api.K4.ContentGroup) self).f = arg3;
                    ((api.K4.ContentGroup) self).i = arg1;
                    ((api.K4.ContentGroup) self).g = arg4;
                    ((api.K4.ContentGroup) self).h = arg5;
                    if (arg6 == null) { block = 2; continue; }
                case 1:
                    arg1 = ((api.O4.AnimatableTransform) arg6).b();
                    ((api.K4.ContentGroup) self).k = arg1;
                    ((api.L4.TransformKeyframeAnimation) arg1).a(arg2);
                    arg1 = ((api.K4.ContentGroup) self).k;
                    ((api.L4.TransformKeyframeAnimation) arg1).b(self);
                case 2:
                    arg1 = api.java.util.ArrayList.$allocate();
                    ((api.java.util.ArrayList) arg1).$init();
                    iA2 = ((api.java.util.List) arg5).size();
                    iA2 = iA2 + -1;
                case 3:
                    if (iA2 < 0) { block = 7; continue; }
                case 4:
                    arg3 = ((api.java.util.List) arg5).get(iA2);
                    arg3 = bridge.Runtime.cast(arg3, api.K4.Content.class);
                    arg4 = (arg3 instanceof api.K4.GreedyContent ? 1 : 0);
                    if (arg4 == 0) { block = 6; continue; }
                case 5:
                    arg3 = bridge.Runtime.cast(arg3, api.K4.GreedyContent.class);
                    ((api.java.util.List) arg1).add(arg3);
                case 6:
                    iA2 = iA2 + -1;
                    block = 3; continue;
                case 7:
                    iA2 = ((api.java.util.List) arg1).size();
                    iA2 = iA2 + -1;
                case 8:
                    if (iA2 < 0) { block = 10; continue; }
                case 9:
                    arg3 = ((api.java.util.List) arg1).get(iA2);
                    arg3 = bridge.Runtime.cast(arg3, api.K4.GreedyContent.class);
                    arg4 = ((api.java.util.List) arg5).size();
                    oA4 = ((api.java.util.List) arg5).listIterator(arg4);
                    ((api.K4.GreedyContent) arg3).f(oA4);
                    iA2 = iA2 + -1;
                    block = 8; continue;
                case 10:
                    return;
            }
        }
    }

    /** f(Lcom/airbnb/lottie/D;LQ4/b;Ljava/util/List;)Ljava/util/List; */
    public static Object f(Object arg1, Object arg2, Object arg3) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i1 = 0, i2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.java.util.ArrayList.$allocate();
                    i1 = ((api.java.util.List) arg3).size();
                    ((api.java.util.ArrayList) o0).$init(i1);
                    i1 = 0;
                    o1 = null;
                case 1:
                    i2 = ((api.java.util.List) arg3).size();
                    if (i1 >= i2) { block = 5; continue; }
                case 2:
                    o2 = ((api.java.util.List) arg3).get(i1);
                    o2 = bridge.Runtime.cast(o2, api.P4.ContentModel.class);
                    o2 = ((api.P4.ContentModel) o2).a(arg1, arg2);
                    if (o2 == null) { block = 4; continue; }
                case 3:
                    ((api.java.util.List) o0).add(o2);
                case 4:
                    i1 = i1 + 1;
                    block = 1; continue;
                case 5:
                    return o0;
            }
        }
    }

    /** i(Ljava/util/List;)LO4/l; */
    public static Object i(Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0, i1 = 0, i2 = 0, iA0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = 0;
                    o0 = null;
                case 1:
                    i1 = ((api.java.util.List) arg1).size();
                    if (i0 >= i1) { block = 5; continue; }
                case 2:
                    o1 = ((api.java.util.List) arg1).get(i0);
                    o1 = bridge.Runtime.cast(o1, api.P4.ContentModel.class);
                    i2 = (o1 instanceof api.O4.AnimatableTransform ? 1 : 0);
                    if (i2 == 0) { block = 4; continue; }
                case 3:
                    o1 = bridge.Runtime.cast(o1, api.O4.AnimatableTransform.class);
                    return o1;
                case 4:
                    i0 = i0 + 1;
                    block = 1; continue;
                case 5:
                    iA0 = 0;
                    arg1 = null;
                    return arg1;
            }
        }
    }

    /** a()V */
    public static void a(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.K4.ContentGroup) self).i;
        ((api.com.airbnb.lottie.LottieDrawable) o0).invalidateSelf();
        return;
    }

    /** b(Ljava/util/List;Ljava/util/List;)V */
    public static void b(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i0 = 0, i1 = 0, i2 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    arg2 = api.java.util.ArrayList.$allocate();
                    i0 = ((api.java.util.List) arg1).size();
                    o1 = ((api.K4.ContentGroup) self).h;
                    i1 = ((api.java.util.List) o1).size();
                    i0 = i0 + i1;
                    ((api.java.util.ArrayList) arg2).$init(i0);
                    ((api.java.util.List) arg2).addAll(arg1);
                    arg1 = ((api.K4.ContentGroup) self).h;
                    iA1 = ((api.java.util.List) arg1).size();
                    iA1 = iA1 + -1;
                case 1:
                    if (iA1 < 0) { block = 3; continue; }
                case 2:
                    o0 = ((api.K4.ContentGroup) self).h;
                    o0 = ((api.java.util.List) o0).get(iA1);
                    o0 = bridge.Runtime.cast(o0, api.K4.Content.class);
                    o1 = ((api.K4.ContentGroup) self).h;
                    i2 = 0;
                    o2 = null;
                    o1 = ((api.java.util.List) o1).subList(i2, iA1);
                    ((api.K4.Content) o0).b(arg2, o1);
                    ((api.java.util.List) arg2).add(o0);
                    iA1 = iA1 + -1;
                    block = 1; continue;
                case 3:
                    return;
            }
        }
    }

    /** c(LN4/e;ILjava/util/List;LN4/e;)V */
    public static void c(Object self, Object arg1, int arg2, Object arg3, Object arg4) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0, i1 = 0, i2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.K4.ContentGroup) self).getName();
                    i0 = ((api.N4.KeyPath) arg1).g(o0, arg2);
                    o1 = "__container";
                    if (i0 != 0) { block = 3; continue; }
                case 1:
                    o0 = ((api.K4.ContentGroup) self).getName();
                    i0 = ((api.java.lang.String) o1).$equals(o0);
                    if (i0 != 0) { block = 3; continue; }
                case 2:
                    return;
                case 3:
                    o0 = ((api.K4.ContentGroup) self).getName();
                    i0 = ((api.java.lang.String) o1).$equals(o0);
                    if (i0 != 0) { block = 6; continue; }
                case 4:
                    o0 = ((api.K4.ContentGroup) self).getName();
                    arg4 = ((api.N4.KeyPath) arg4).a(o0);
                    o0 = ((api.K4.ContentGroup) self).getName();
                    i0 = ((api.N4.KeyPath) arg1).c(o0, arg2);
                    if (i0 == 0) { block = 6; continue; }
                case 5:
                    o0 = ((api.N4.KeyPath) arg4).i(self);
                    ((api.java.util.List) arg3).add(o0);
                case 6:
                    o0 = ((api.K4.ContentGroup) self).getName();
                    i0 = ((api.N4.KeyPath) arg1).h(o0, arg2);
                    if (i0 == 0) { block = 12; continue; }
                case 7:
                    o0 = ((api.K4.ContentGroup) self).getName();
                    i0 = ((api.N4.KeyPath) arg1).e(o0, arg2);
                    arg2 = arg2 + i0;
                    i0 = 0;
                    o0 = null;
                case 8:
                    o1 = ((api.K4.ContentGroup) self).h;
                    i1 = ((api.java.util.List) o1).size();
                    if (i0 >= i1) { block = 12; continue; }
                case 9:
                    o1 = ((api.K4.ContentGroup) self).h;
                    o1 = ((api.java.util.List) o1).get(i0);
                    o1 = bridge.Runtime.cast(o1, api.K4.Content.class);
                    i2 = (o1 instanceof api.N4.KeyPathElement ? 1 : 0);
                    if (i2 == 0) { block = 11; continue; }
                case 10:
                    o1 = bridge.Runtime.cast(o1, api.N4.KeyPathElement.class);
                    ((api.N4.KeyPathElement) o1).c(arg1, arg2, arg3, arg4);
                case 11:
                    i0 = i0 + 1;
                    block = 8; continue;
                case 12:
                    return;
            }
        }
    }

    /** e(Landroid/graphics/RectF;Landroid/graphics/Matrix;Z)V */
    public static void e(Object self, Object arg1, Object arg2, int arg3) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i0 = 0, i1 = 0, iA2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.K4.ContentGroup) self).c;
                    ((api.android.graphics.Matrix) o0).set(arg2);
                    arg2 = ((api.K4.ContentGroup) self).k;
                    if (arg2 == null) { block = 2; continue; }
                case 1:
                    o0 = ((api.K4.ContentGroup) self).c;
                    arg2 = ((api.L4.TransformKeyframeAnimation) arg2).f();
                    ((api.android.graphics.Matrix) o0).preConcat(arg2);
                case 2:
                    arg2 = ((api.K4.ContentGroup) self).e;
                    i0 = 0;
                    o0 = null;
                    ((api.android.graphics.RectF) arg2).set(Float.intBitsToFloat(i0), Float.intBitsToFloat(i0), Float.intBitsToFloat(i0), Float.intBitsToFloat(i0));
                    arg2 = ((api.K4.ContentGroup) self).h;
                    iA2 = ((api.java.util.List) arg2).size();
                    iA2 = iA2 + -1;
                case 3:
                    if (iA2 < 0) { block = 7; continue; }
                case 4:
                    o0 = ((api.K4.ContentGroup) self).h;
                    o0 = ((api.java.util.List) o0).get(iA2);
                    o0 = bridge.Runtime.cast(o0, api.K4.Content.class);
                    i1 = (o0 instanceof api.K4.DrawingContent ? 1 : 0);
                    if (i1 == 0) { block = 6; continue; }
                case 5:
                    o0 = bridge.Runtime.cast(o0, api.K4.DrawingContent.class);
                    o1 = ((api.K4.ContentGroup) self).e;
                    o2 = ((api.K4.ContentGroup) self).c;
                    ((api.K4.DrawingContent) o0).e(o1, o2, arg3);
                    o0 = ((api.K4.ContentGroup) self).e;
                    ((api.android.graphics.RectF) arg1).union(o0);
                case 6:
                    iA2 = iA2 + -1;
                    block = 3; continue;
                case 7:
                    return;
            }
        }
    }

    /** g(Ljava/lang/Object;LV4/c;)V */
    public static void g(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.K4.ContentGroup) self).k;
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    ((api.L4.TransformKeyframeAnimation) o0).c(arg1, arg2);
                case 2:
                    return;
            }
        }
    }

    /** getName()Ljava/lang/String; */
    public static Object getName(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.K4.ContentGroup) self).f;
        return o0;
    }

    /** getPath()Landroid/graphics/Path; */
    public static Object getPath(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null;
        int i0 = 0, i2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.K4.ContentGroup) self).c;
                    ((api.android.graphics.Matrix) o0).reset();
                    o0 = ((api.K4.ContentGroup) self).k;
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    o1 = ((api.K4.ContentGroup) self).c;
                    o0 = ((api.L4.TransformKeyframeAnimation) o0).f();
                    ((api.android.graphics.Matrix) o1).set(o0);
                case 2:
                    o0 = ((api.K4.ContentGroup) self).d;
                    ((api.android.graphics.Path) o0).reset();
                    i0 = ((api.K4.ContentGroup) self).g;
                    if (i0 == 0) { block = 4; continue; }
                case 3:
                    o0 = ((api.K4.ContentGroup) self).d;
                    return o0;
                case 4:
                    o0 = ((api.K4.ContentGroup) self).h;
                    i0 = ((api.java.util.List) o0).size();
                    i0 = i0 + -1;
                case 5:
                    if (i0 < 0) { block = 9; continue; }
                case 6:
                    o1 = ((api.K4.ContentGroup) self).h;
                    o1 = ((api.java.util.List) o1).get(i0);
                    o1 = bridge.Runtime.cast(o1, api.K4.Content.class);
                    i2 = (o1 instanceof api.K4.PathContent ? 1 : 0);
                    if (i2 == 0) { block = 8; continue; }
                case 7:
                    o2 = ((api.K4.ContentGroup) self).d;
                    o1 = bridge.Runtime.cast(o1, api.K4.PathContent.class);
                    o1 = ((api.K4.PathContent) o1).getPath();
                    o3 = ((api.K4.ContentGroup) self).c;
                    ((api.android.graphics.Path) o2).addPath(o1, o3);
                case 8:
                    i0 = i0 + -1;
                    block = 5; continue;
                case 9:
                    o0 = ((api.K4.ContentGroup) self).d;
                    return o0;
            }
        }
    }

    /** h(Landroid/graphics/Canvas;Landroid/graphics/Matrix;I)V */
    public static void h(Object self, Object arg1, Object arg2, int arg3) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, iA2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.K4.ContentGroup) self).g;
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    return;
                case 2:
                    o0 = ((api.K4.ContentGroup) self).c;
                    ((api.android.graphics.Matrix) o0).set(arg2);
                    arg2 = ((api.K4.ContentGroup) self).k;
                    if (arg2 == null) { block = 7; continue; }
                case 3:
                    o0 = ((api.K4.ContentGroup) self).c;
                    arg2 = ((api.L4.TransformKeyframeAnimation) arg2).f();
                    ((api.android.graphics.Matrix) o0).preConcat(arg2);
                    arg2 = ((api.K4.ContentGroup) self).k;
                    arg2 = ((api.L4.TransformKeyframeAnimation) arg2).h();
                    if (arg2 != null) { block = 5; continue; }
                case 4:
                    iA2 = 100;
                    block = 6; continue;
                case 5:
                    arg2 = ((api.K4.ContentGroup) self).k;
                    arg2 = ((api.L4.TransformKeyframeAnimation) arg2).h();
                    arg2 = ((api.L4.BaseKeyframeAnimation) arg2).h();
                    arg2 = bridge.Runtime.cast(arg2, api.java.lang.Integer.class);
                    iA2 = ((api.java.lang.Integer) arg2).intValue();
                case 6:
                    iA2 = Float.floatToRawIntBits((float) iA2);
                    i0 = 0x42c80000;
                    iA2 = Float.floatToRawIntBits(Float.intBitsToFloat(iA2) / Float.intBitsToFloat(i0));
                    arg3 = Float.floatToRawIntBits((float) arg3);
                    iA2 = Float.floatToRawIntBits(Float.intBitsToFloat(iA2) * Float.intBitsToFloat(arg3));
                    arg3 = 0x437f0000;
                    iA2 = Float.floatToRawIntBits(Float.intBitsToFloat(iA2) / Float.intBitsToFloat(arg3));
                    iA2 = Float.floatToRawIntBits(Float.intBitsToFloat(iA2) * Float.intBitsToFloat(arg3));
                    arg3 = (int) Float.intBitsToFloat(iA2);
                case 7:
                    arg2 = ((api.K4.ContentGroup) self).i;
                    iA2 = ((api.com.airbnb.lottie.LottieDrawable) arg2).b0();
                    i0 = 255;
                    i1 = 1;
                    if (iA2 == 0) { block = 11; continue; }
                case 8:
                    iA2 = ((api.K4.ContentGroup) self).l();
                    if (iA2 == 0) { block = 11; continue; }
                case 9:
                    if (arg3 == i0) { block = 11; continue; }
                case 10:
                    iA2 = i1;
                    block = 12; continue;
                case 11:
                    iA2 = 0;
                    arg2 = null;
                case 12:
                    if (iA2 == 0) { block = 14; continue; }
                case 13:
                    o2 = ((api.K4.ContentGroup) self).b;
                    i3 = 0;
                    o3 = null;
                    ((api.android.graphics.RectF) o2).set(Float.intBitsToFloat(i3), Float.intBitsToFloat(i3), Float.intBitsToFloat(i3), Float.intBitsToFloat(i3));
                    o2 = ((api.K4.ContentGroup) self).b;
                    o3 = ((api.K4.ContentGroup) self).c;
                    ((api.K4.ContentGroup) self).e(o2, o3, i1);
                    o2 = ((api.K4.ContentGroup) self).a;
                    ((api.android.graphics.Paint) o2).setAlpha(arg3);
                    o2 = ((api.K4.ContentGroup) self).b;
                    o3 = ((api.K4.ContentGroup) self).a;
                    api.U4.Utils.m(arg1, o2, o3);
                case 14:
                    if (iA2 == 0) { block = 16; continue; }
                case 15:
                    arg3 = i0;
                case 16:
                    o0 = ((api.K4.ContentGroup) self).h;
                    i0 = ((api.java.util.List) o0).size();
                    i0 = i0 - i1;
                case 17:
                    if (i0 < 0) { block = 21; continue; }
                case 18:
                    o1 = ((api.K4.ContentGroup) self).h;
                    o1 = ((api.java.util.List) o1).get(i0);
                    i2 = (o1 instanceof api.K4.DrawingContent ? 1 : 0);
                    if (i2 == 0) { block = 20; continue; }
                case 19:
                    o1 = bridge.Runtime.cast(o1, api.K4.DrawingContent.class);
                    o2 = ((api.K4.ContentGroup) self).c;
                    ((api.K4.DrawingContent) o1).h(arg1, o2, arg3);
                case 20:
                    i0 = i0 + -1;
                    block = 17; continue;
                case 21:
                    if (iA2 == 0) { block = 23; continue; }
                case 22:
                    ((api.android.graphics.Canvas) arg1).restore();
                case 23:
                    return;
            }
        }
    }

    /** j()Ljava/util/List; */
    public static Object j(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i0 = 0, i1 = 0, i2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.K4.ContentGroup) self).j;
                    if (o0 != null) { block = 6; continue; }
                case 1:
                    o0 = api.java.util.ArrayList.$allocate();
                    ((api.java.util.ArrayList) o0).$init();
                    ((api.K4.ContentGroup) self).j = o0;
                    i0 = 0;
                    o0 = null;
                case 2:
                    o1 = ((api.K4.ContentGroup) self).h;
                    i1 = ((api.java.util.List) o1).size();
                    if (i0 >= i1) { block = 6; continue; }
                case 3:
                    o1 = ((api.K4.ContentGroup) self).h;
                    o1 = ((api.java.util.List) o1).get(i0);
                    o1 = bridge.Runtime.cast(o1, api.K4.Content.class);
                    i2 = (o1 instanceof api.K4.PathContent ? 1 : 0);
                    if (i2 == 0) { block = 5; continue; }
                case 4:
                    o2 = ((api.K4.ContentGroup) self).j;
                    o1 = bridge.Runtime.cast(o1, api.K4.PathContent.class);
                    ((api.java.util.List) o2).add(o1);
                case 5:
                    i0 = i0 + 1;
                    block = 2; continue;
                case 6:
                    o0 = ((api.K4.ContentGroup) self).j;
                    return o0;
            }
        }
    }

    /** k()Landroid/graphics/Matrix; */
    public static Object k(Object self) throws Throwable {
        Object o0 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.K4.ContentGroup) self).k;
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    o0 = ((api.L4.TransformKeyframeAnimation) o0).f();
                    return o0;
                case 2:
                    o0 = ((api.K4.ContentGroup) self).c;
                    ((api.android.graphics.Matrix) o0).reset();
                    o0 = ((api.K4.ContentGroup) self).c;
                    return o0;
            }
        }
    }

    /** l()Z */
    public static int l(Object self) throws Throwable {
        Object o0 = null, o3 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = 0;
                    o0 = null;
                    i1 = i0;
                    i2 = i1;
                case 1:
                    o3 = ((api.K4.ContentGroup) self).h;
                    i3 = ((api.java.util.List) o3).size();
                    if (i1 >= i3) { block = 6; continue; }
                case 2:
                    o3 = ((api.K4.ContentGroup) self).h;
                    o3 = ((api.java.util.List) o3).get(i1);
                    i3 = (o3 instanceof api.K4.DrawingContent ? 1 : 0);
                    if (i3 == 0) { block = 5; continue; }
                case 3:
                    i2 = i2 + 1;
                    i3 = 2;
                    if (i2 < i3) { block = 5; continue; }
                case 4:
                    i0 = 1;
                    return i0;
                case 5:
                    i1 = i1 + 1;
                    block = 1; continue;
                case 6:
                    return i0;
            }
        }
    }
}
