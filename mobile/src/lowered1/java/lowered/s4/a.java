package lowered.s4;

/** s4.a */
public abstract class a {
    /** Lkotlin/jvm/functions/Function1; */
    public Object q;
    /** Le7/g; */
    public Object r;
    /** Lm3/b; */
    public Object s;
    /** Le7/g; */
    public Object t;
    public boolean u;

    /** L()V */
    public abstract void L();

    /** M()V */
    public abstract void M();

    /** N()V */
    public abstract void N();

    /** <init>(Ljava/lang/String;Lkotlin/jvm/functions/Function1;)V */
    public static void initialize(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null;
        int iA1 = 0;
        o0 = "threadName";
        api.kotlin.jvm.internal.p.g(arg1, o0);
        o0 = "layoutIdLambda";
        api.kotlin.jvm.internal.p.g(arg2, o0);
        ((api.T4.d) self).$init();
        ((api.s4.a) self).q = arg2;
        arg2 = api.s4.a$b.$allocate();
        ((api.s4.a$b) arg2).$init(arg1);
        arg1 = api.e7.h.b(arg2);
        ((api.s4.a) self).r = arg1;
        arg1 = api.m3.b.$allocate();
        arg2 = api.java.lang.Boolean.FALSE;
        ((api.m3.b) arg1).$init(arg2);
        ((api.s4.a) self).s = arg1;
        arg1 = api.s4.a$c.$allocate();
        ((api.s4.a$c) arg1).$init(self);
        arg1 = api.e7.h.b(arg1);
        ((api.s4.a) self).t = arg1;
        iA1 = 1;
        ((api.s4.a) self).u = iA1;
        return;
    }

    /** I(Ls4/a;)Lm3/b; */
    public static Object I(Object arg1) throws Throwable {
        arg1 = ((api.s4.a) arg1).s;
        return arg1;
    }

    /** E()Lg5/s; */
    public static Object E(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.s4.a) self).t;
        o0 = ((api.e7.g) o0).getValue();
        o0 = bridge.Runtime.cast(o0, api.g5.s.class);
        return o0;
    }

    /** J()Z */
    public static int J(Object self) throws Throwable {
        int i0 = 0;
        i0 = ((api.s4.a) self).u;
        return i0;
    }

    /** K()Lm3/L; */
    public static Object K(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.s4.a) self).r;
        o0 = ((api.e7.g) o0).getValue();
        o0 = bridge.Runtime.cast(o0, api.m3.L.class);
        return o0;
    }

    /** onCreate(Landroid/os/Bundle;)V */
    public static void onCreate(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.k3.a.a;
                    i0 = ((api.k3.a) o0).h();
                    if (i0 == 0) { block = 3; continue; }
                case 1:
                    i0 = ((api.s4.a) self).J();
                    if (i0 == 0) { block = 3; continue; }
                case 2:
                    o0 = api.androidx.core.splashscreen.SplashScreen.Companion;
                    ((api.androidx.core.splashscreen.SplashScreen$Companion) o0).installSplashScreen(self);
                case 3:
                    ((api.s4.a) self).M();
                    ((api.T4.d) self).$parent$onCreate(arg1);
                    return;
            }
        }
    }

    /** r(Landroid/os/Bundle;)V */
    public static void r(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    ((api.T4.d) self).$parent$r(arg1);
                    arg1 = api.k3.a.a;
                    iA1 = ((api.k3.a) arg1).h();
                    if (iA1 == 0) { block = 3; continue; }
                case 1:
                    iA1 = ((api.s4.a) self).J();
                    if (iA1 == 0) { block = 3; continue; }
                case 2:
                    arg1 = ((api.s4.a) self).E();
                    ((api.g5.s) arg1).c();
                    block = 4; continue;
                case 3:
                    arg1 = ((api.s4.a) self).q;
                    arg1 = ((api.kotlin.jvm.functions.Function1) arg1).invoke(self);
                    arg1 = bridge.Runtime.cast(arg1, api.java.lang.Number.class);
                    iA1 = ((api.java.lang.Number) arg1).intValue();
                    ((api.T4.d) self).setContentView(iA1);
                case 4:
                    arg1 = ((api.s4.a) self).K();
                    o0 = api.s4.a$a.$allocate();
                    ((api.s4.a$a) o0).$init(self);
                    ((api.m3.P) arg1).d(o0);
                    return;
            }
        }
    }
}
