package lowered.s2;

/** s2.w */
public final class w {
    /** Ls2/w$a; */
    public static Object n;
    /** Le7/g; */
    public Object j;
    /** Le7/g; */
    public Object k;
    /** Le7/g; */
    public Object l;
    /** Lz/e; */
    public Object m;

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        Object o0 = null, o1 = null;
        int i1 = 0;
        o0 = api.s2.w$a.$allocate();
        i1 = 0;
        o1 = null;
        ((api.s2.w$a) o0).$init(o1);
        api.s2.w.n = o0;
        return;
    }

    /** <init>()V */
    public static void initialize(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        int i1 = 0;
        ((api.Z4.k) self).$init();
        o0 = api.v3.d.a;
        o0 = api.s2.w$c.$allocate();
        i1 = 0;
        o1 = null;
        ((api.s2.w$c) o0).$init(o1);
        o0 = api.e7.h.b(o0);
        ((api.s2.w) self).j = o0;
        o0 = api.s2.w$d.$allocate();
        ((api.s2.w$d) o0).$init(o1);
        o0 = api.e7.h.b(o0);
        ((api.s2.w) self).k = o0;
        o0 = api.s2.w$e.$allocate();
        ((api.s2.w$e) o0).$init(o1);
        o0 = api.e7.h.b(o0);
        ((api.s2.w) self).l = o0;
        o0 = api.z.e.UnlockAdvancedFeaturesStory;
        ((api.s2.w) self).m = o0;
        return;
    }

    /** A()LD1/h; */
    public static Object A(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.s2.w) self).j;
        o0 = ((api.e7.g) o0).getValue();
        o0 = bridge.Runtime.cast(o0, api.D1.h.class);
        return o0;
    }

    /** D()La1/a; */
    public static Object D(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.s2.w) self).l;
        o0 = ((api.e7.g) o0).getValue();
        o0 = bridge.Runtime.cast(o0, api.a1.a.class);
        return o0;
    }

    /** w(Ls2/w;Ls2/x;Landroid/view/View;)V */
    public static void w(Object arg1, Object arg2, Object arg3) throws Throwable {
        api.s2.w.y(arg1, arg2, arg3);
        return;
    }

    /** y(Ls2/w;Ls2/x;Landroid/view/View;)V */
    public static void y(Object arg1, Object arg2, Object arg3) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o7 = null;
        int i4 = 0, i5 = 0, i6 = 0, i7 = 0;
        o0 = "this$0";
        api.kotlin.jvm.internal.p.g(arg1, o0);
        o0 = "$variant";
        api.kotlin.jvm.internal.p.g(arg2, o0);
        o1 = api.g5.k.a;
        o2 = ((api.android.view.View) arg3).getContext();
        arg3 = "getContext(...)";
        api.kotlin.jvm.internal.p.f(o2, arg3);
        o3 = ((api.s2.w) arg1).E(arg2);
        i6 = 12;
        i7 = 0;
        o7 = null;
        i4 = 0;
        o4 = null;
        i5 = 0;
        o5 = null;
        api.g5.k.F(o1, o2, o3, o4, i5, i6, o7);
        return;
    }

    /** B()Lz/e; */
    public static Object B(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.s2.w) self).m;
        return o0;
    }

    /** C()LK0/a; */
    public static Object C(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.s2.w) self).k;
        o0 = ((api.e7.g) o0).getValue();
        o0 = bridge.Runtime.cast(o0, api.K0.a.class);
        return o0;
    }

    /** E(Ls2/x;)Ljava/lang/String; */
    public static Object E(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i0 = 0, i2 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.s2.w$b.a;
                    iA1 = ((api.java.lang.Enum) arg1).ordinal();
                    iA1 = ((int[]) o0)[iA1];
                    i0 = 1;
                    if (iA1 == i0) { block = 4; continue; }
                case 1:
                    i0 = 2;
                    if (iA1 != i0) { block = 3; continue; }
                case 2:
                    arg1 = ((api.s2.w) self).A();
                    o0 = ((api.s2.w) self).C();
                    o0 = ((api.K0.a) o0).cb();
                    o0 = api.g.k.a(o0);
                    o1 = ((api.s2.w) self).D();
                    o1 = ((api.a1.a) o1).I4();
                    o2 = ((api.s2.w) self).D();
                    i2 = ((api.a1.a) o2).P3();
                    arg1 = ((api.D1.h) arg1).F(o0, o1, i2);
                    block = 5; continue;
                case 3:
                    arg1 = api.e7.l.$allocate();
                    ((api.e7.l) arg1).$init();
                    throw (Throwable) arg1;
                case 4:
                    arg1 = ((api.s2.w) self).A();
                    o0 = ((api.s2.w) self).D();
                    o0 = ((api.a1.a) o0).I4();
                    o1 = "promo";
                    arg1 = ((api.D1.h) arg1).r(o0, o1);
                case 5:
                    return arg1;
            }
        }
    }

    /** b(Landroidx/lifecycle/LifecycleOwner;Lm3/e;LJ3/k;)V */
    public static void b(Object self, Object arg1, Object arg2, Object arg3) throws Throwable {
        api.s2.t$a.c(self, arg1, arg2, arg3);
        return;
    }

    /** c()LJ3/k; */
    public static Object c(Object self) throws Throwable {
        Object o0 = null;
        o0 = api.s2.t$a.a(self);
        return o0;
    }

    /** d()LJ3/k; */
    public static Object d(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.s2.w) self).B();
        return o0;
    }

    /** i(LM5/a;LJ3/k;)V */
    public static void i(Object self, Object arg1, Object arg2) throws Throwable {
        api.s2.t$a.b(self, arg1, arg2);
        return;
    }

    /** onCreateView(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;Landroid/os/Bundle;)Landroid/view/View; */
    public static Object onCreateView(Object self, Object arg1, Object arg2, Object arg3) throws Throwable {
        Object o0 = null;
        int i0 = 0, iA3 = 0;
        arg3 = "inflater";
        api.kotlin.jvm.internal.p.g(arg1, arg3);
        iA3 = api.e.g.n2;
        i0 = 0;
        o0 = null;
        arg1 = ((api.android.view.LayoutInflater) arg1).inflate(iA3, arg2, i0);
        arg2 = "inflate(...)";
        api.kotlin.jvm.internal.p.f(arg1, arg2);
        return arg1;
    }

    /** onViewCreated(Landroid/view/View;Landroid/os/Bundle;)V */
    public static void onViewCreated(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null;
        int iA2 = 0;
        o0 = "page";
        api.kotlin.jvm.internal.p.g(arg1, o0);
        ((api.androidx.fragment.app.Fragment) self).$parent$onViewCreated(arg1, arg2);
        iA2 = api.e.f.e9;
        arg1 = ((api.android.view.View) arg1).findViewById(iA2);
        arg2 = "findViewById(...)";
        api.kotlin.jvm.internal.p.f(arg1, arg2);
        arg1 = bridge.Runtime.cast(arg1, api.android.widget.Button.class);
        arg2 = ((api.s2.w) self).z();
        ((api.s2.w) self).x(arg1, arg2);
        return;
    }

    /** x(Landroid/widget/Button;Ls2/x;)V */
    public static void x(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        i0 = ((api.s2.x) arg2).getTitleRes();
        ((api.android.widget.TextView) arg1).setText(i0);
        o0 = api.s2.v.$allocate();
        ((api.s2.v) o0).$init(self, arg2);
        ((api.android.view.View) arg1).setOnClickListener(o0);
        return;
    }

    /** z()Ls2/x; */
    public static Object z(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i1 = 0, i2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.fragment.app.Fragment) self).getArguments();
                    i1 = 0;
                    o1 = null;
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    o2 = "arg_unlock_button_variant";
                    o0 = ((api.android.os.Bundle) o0).getSerializable(o2);
                    block = 3; continue;
                case 2:
                    o0 = o1;
                case 3:
                    i2 = (o0 instanceof api.s2.x ? 1 : 0);
                    if (i2 == 0) { block = 5; continue; }
                case 4:
                    o1 = o0;
                    o1 = bridge.Runtime.cast(o1, api.s2.x.class);
                case 5:
                    if (o1 != null) { block = 7; continue; }
                case 6:
                    o1 = api.s2.x.Buy;
                case 7:
                    return o1;
            }
        }
    }
}
