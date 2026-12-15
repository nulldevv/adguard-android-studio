package lowered.O5;

/** ShapeContent.java (O5.r) */
public final class ShapeContent {
    /** Landroid/graphics/Path; */
    public Object a;
    public String b;
    public boolean c;
    /** Lcom/airbnb/lottie/D; */
    public Object d;
    /** LP5/m; */
    public Object e;
    public boolean f;
    /** LO5/b; */
    public Object g;

    /** <init>(Lcom/airbnb/lottie/D;LU5/b;LT5/q;)V */
    public static void initialize(Object self, Object arg1, Object arg2, Object arg3) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        ((api.java.lang.Object) self).$init();
        o0 = api.android.graphics.Path.$allocate();
        ((api.android.graphics.Path) o0).$init();
        ((api.O5.ShapeContent) self).a = o0;
        o0 = api.O5.CompoundTrimPathContent.$allocate();
        ((api.O5.CompoundTrimPathContent) o0).$init();
        ((api.O5.ShapeContent) self).g = o0;
        o0 = ((api.T5.ShapePath) arg3).b();
        ((api.O5.ShapeContent) self).b = o0;
        i0 = ((api.T5.ShapePath) arg3).d();
        ((api.O5.ShapeContent) self).c = i0;
        ((api.O5.ShapeContent) self).d = arg1;
        arg1 = ((api.T5.ShapePath) arg3).c();
        arg1 = ((api.S5.AnimatableShapeValue) arg1).a();
        ((api.O5.ShapeContent) self).e = arg1;
        ((api.U5.BaseLayer) arg2).i(arg1);
        ((api.P5.BaseKeyframeAnimation) arg1).a(self);
        return;
    }

    /** c()V */
    public static void c(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        i0 = 0;
        o0 = null;
        ((api.O5.ShapeContent) self).f = i0;
        o0 = ((api.O5.ShapeContent) self).d;
        ((api.com.airbnb.lottie.LottieDrawable) o0).invalidateSelf();
        return;
    }

    /** a()V */
    public static void a(Object self) throws Throwable {
        ((api.O5.ShapeContent) self).c();
        return;
    }

    /** b(Ljava/util/List;Ljava/util/List;)V */
    public static void b(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null;
        int i0 = 0, i1 = 0, i2 = 0, iA2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    iA2 = 0;
                    arg2 = null;
                    i0 = 0;
                    o0 = null;
                case 1:
                    i1 = ((api.java.util.List) arg1).size();
                    if (i0 >= i1) { block = 10; continue; }
                case 2:
                    o1 = ((api.java.util.List) arg1).get(i0);
                    o1 = bridge.Runtime.cast(o1, api.O5.Content.class);
                    i2 = (o1 instanceof api.O5.TrimPathContent ? 1 : 0);
                    if (i2 == 0) { block = 5; continue; }
                case 3:
                    o2 = o1;
                    o2 = bridge.Runtime.cast(o2, api.O5.TrimPathContent.class);
                    o3 = ((api.O5.TrimPathContent) o2).j();
                    o4 = api.T5.ShapeTrimPath$a.SIMULTANEOUSLY;
                    if (o3 != o4) { block = 5; continue; }
                case 4:
                    o1 = ((api.O5.ShapeContent) self).g;
                    ((api.O5.CompoundTrimPathContent) o1).a(o2);
                    ((api.O5.TrimPathContent) o2).c(self);
                    block = 9; continue;
                case 5:
                    i2 = (o1 instanceof api.O5.ShapeModifierContent ? 1 : 0);
                    if (i2 == 0) { block = 9; continue; }
                case 6:
                    if (arg2 != null) { block = 8; continue; }
                case 7:
                    arg2 = api.java.util.ArrayList.$allocate();
                    ((api.java.util.ArrayList) arg2).$init();
                case 8:
                    o1 = bridge.Runtime.cast(o1, api.O5.ShapeModifierContent.class);
                    ((api.java.util.List) arg2).add(o1);
                case 9:
                    i0 = i0 + 1;
                    block = 1; continue;
                case 10:
                    arg1 = ((api.O5.ShapeContent) self).e;
                    ((api.P5.ShapeKeyframeAnimation) arg1).q(arg2);
                    return;
            }
        }
    }

    /** getPath()Landroid/graphics/Path; */
    public static Object getPath(Object self) throws Throwable {
        Object o0 = null, o2 = null;
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.O5.ShapeContent) self).f;
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    o0 = ((api.O5.ShapeContent) self).a;
                    return o0;
                case 2:
                    o0 = ((api.O5.ShapeContent) self).a;
                    ((api.android.graphics.Path) o0).reset();
                    i0 = ((api.O5.ShapeContent) self).c;
                    i1 = 1;
                    if (i0 == 0) { block = 4; continue; }
                case 3:
                    ((api.O5.ShapeContent) self).f = i1;
                    o0 = ((api.O5.ShapeContent) self).a;
                    return o0;
                case 4:
                    o0 = ((api.O5.ShapeContent) self).e;
                    o0 = ((api.P5.BaseKeyframeAnimation) o0).h();
                    o0 = bridge.Runtime.cast(o0, api.android.graphics.Path.class);
                    if (o0 != null) { block = 6; continue; }
                case 5:
                    o0 = ((api.O5.ShapeContent) self).a;
                    return o0;
                case 6:
                    o2 = ((api.O5.ShapeContent) self).a;
                    ((api.android.graphics.Path) o2).set(o0);
                    o0 = ((api.O5.ShapeContent) self).a;
                    o2 = api.android.graphics.Path$FillType.EVEN_ODD;
                    ((api.android.graphics.Path) o0).setFillType(o2);
                    o0 = ((api.O5.ShapeContent) self).g;
                    o2 = ((api.O5.ShapeContent) self).a;
                    ((api.O5.CompoundTrimPathContent) o0).b(o2);
                    ((api.O5.ShapeContent) self).f = i1;
                    o0 = ((api.O5.ShapeContent) self).a;
                    return o0;
            }
        }
    }
}
