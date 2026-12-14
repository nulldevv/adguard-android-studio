package lowered.T4;

/** T4.d$b */
public final class d$b {
    /** Lkotlin/jvm/internal/D; */
    public Object a;
    /** Landroid/view/View; */
    public Object b;
    /** LT4/d; */
    public Object c;
    /** Lkotlin/jvm/internal/G; */
    public Object d;

    /** <init>(Lkotlin/jvm/internal/D;Landroid/view/View;LT4/d;Lkotlin/jvm/internal/G;)V */
    public static void initialize(Object self, Object arg1, Object arg2, Object arg3, Object arg4) throws Throwable {
        int iA1 = 0;
        ((api.T4.d$b) self).a = arg1;
        ((api.T4.d$b) self).b = arg2;
        ((api.T4.d$b) self).c = arg3;
        ((api.T4.d$b) self).d = arg4;
        iA1 = 0;
        arg1 = null;
        ((api.androidx.core.view.WindowInsetsAnimationCompat$Callback) self).$init(iA1);
        return;
    }

    /** onEnd(Landroidx/core/view/WindowInsetsAnimationCompat;)V */
    public static void onEnd(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int i0 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "animation";
                    api.kotlin.jvm.internal.p.g(arg1, o0);
                    iA1 = ((api.androidx.core.view.WindowInsetsAnimationCompat) arg1).getTypeMask();
                    i0 = api.androidx.core.view.WindowInsetsCompat$Type.ime();
                    iA1 = iA1 & i0;
                    if (iA1 == 0) { block = 2; continue; }
                case 1:
                    arg1 = ((api.T4.d$b) self).a;
                    i0 = 0;
                    o0 = null;
                    ((api.kotlin.jvm.internal.D) arg1).e = i0;
                case 2:
                    return;
            }
        }
    }

    /** onPrepare(Landroidx/core/view/WindowInsetsAnimationCompat;)V */
    public static void onPrepare(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int i0 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "animation";
                    api.kotlin.jvm.internal.p.g(arg1, o0);
                    iA1 = ((api.androidx.core.view.WindowInsetsAnimationCompat) arg1).getTypeMask();
                    i0 = api.androidx.core.view.WindowInsetsCompat$Type.ime();
                    iA1 = iA1 & i0;
                    if (iA1 == 0) { block = 2; continue; }
                case 1:
                    arg1 = ((api.T4.d$b) self).a;
                    i0 = 1;
                    ((api.kotlin.jvm.internal.D) arg1).e = i0;
                case 2:
                    return;
            }
        }
    }

    /** onProgress(Landroidx/core/view/WindowInsetsCompat;Ljava/util/List;)Landroidx/core/view/WindowInsetsCompat; */
    public static Object onProgress(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null;
        int i1 = 0, i2 = 0, i3 = 0, i4 = 0, i5 = 0, iA2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "insets";
                    api.kotlin.jvm.internal.p.g(arg1, o0);
                    o0 = "runningAnimations";
                    api.kotlin.jvm.internal.p.g(arg2, o0);
                    iA2 = api.androidx.core.view.WindowInsetsCompat$Type.ime();
                    arg2 = ((api.androidx.core.view.WindowInsetsCompat) arg1).getInsets(iA2);
                    o0 = "getInsets(...)";
                    api.kotlin.jvm.internal.p.f(arg2, o0);
                    o0 = ((api.T4.d$b) self).b;
                    o1 = ((api.T4.d$b) self).c;
                    o1 = ((api.T4.d) o1).C();
                    i1 = ((api.T4.d$a) o1).b();
                    i2 = 0;
                    o2 = null;
                    if (i1 == 0) { block = 2; continue; }
                case 1:
                    o1 = ((api.T4.d$b) self).d;
                    o1 = ((api.kotlin.jvm.internal.G) o1).e;
                    o1 = bridge.Runtime.cast(o1, api.androidx.core.graphics.Insets.class);
                    i1 = ((api.androidx.core.graphics.Insets) o1).left;
                    block = 3; continue;
                case 2:
                    i1 = i2;
                case 3:
                    o3 = ((api.T4.d$b) self).c;
                    o3 = ((api.T4.d) o3).C();
                    i3 = ((api.T4.d$a) o3).d();
                    if (i3 == 0) { block = 5; continue; }
                case 4:
                    o3 = ((api.T4.d$b) self).d;
                    o3 = ((api.kotlin.jvm.internal.G) o3).e;
                    o3 = bridge.Runtime.cast(o3, api.androidx.core.graphics.Insets.class);
                    i3 = ((api.androidx.core.graphics.Insets) o3).top;
                    block = 6; continue;
                case 5:
                    i3 = i2;
                case 6:
                    o4 = ((api.T4.d$b) self).c;
                    o4 = ((api.T4.d) o4).C();
                    i4 = ((api.T4.d$a) o4).c();
                    if (i4 == 0) { block = 8; continue; }
                case 7:
                    o4 = ((api.T4.d$b) self).d;
                    o4 = ((api.kotlin.jvm.internal.G) o4).e;
                    o4 = bridge.Runtime.cast(o4, api.androidx.core.graphics.Insets.class);
                    i4 = ((api.androidx.core.graphics.Insets) o4).right;
                    block = 9; continue;
                case 8:
                    i4 = i2;
                case 9:
                    o5 = ((api.T4.d$b) self).c;
                    o5 = ((api.T4.d) o5).C();
                    i5 = ((api.T4.d$a) o5).a();
                    if (i5 == 0) { block = 11; continue; }
                case 10:
                    o2 = ((api.T4.d$b) self).d;
                    o2 = ((api.kotlin.jvm.internal.G) o2).e;
                    o2 = bridge.Runtime.cast(o2, api.androidx.core.graphics.Insets.class);
                    i2 = ((api.androidx.core.graphics.Insets) o2).bottom;
                    iA2 = ((api.androidx.core.graphics.Insets) arg2).bottom;
                    i2 = api.java.lang.Math.max(i2, iA2);
                case 11:
                    ((api.android.view.View) o0).setPadding(i1, i3, i4, i2);
                    return arg1;
            }
        }
    }
}
