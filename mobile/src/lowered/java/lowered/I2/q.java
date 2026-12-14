package lowered.I2;

/** I2.q */
public final class q {
    /** LI2/q$a; */
    public static Object i;
    /** Lj1/c; */
    public Object c;
    /** La1/a; */
    public Object d;
    /** Lo/a; */
    public Object e;
    /** Lg5/l; */
    public Object f;
    public boolean g;
    /** LC5/b; */
    public Object h;

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        Object o0 = null, o1 = null;
        int i1 = 0;
        o0 = api.I2.q$a.$allocate();
        i1 = 0;
        o1 = null;
        ((api.I2.q$a) o0).$init(o1);
        api.I2.q.i = o0;
        return;
    }

    /** <init>(Lj1/c;La1/a;Lo/a;Lo2/O0;Lm3/e;LJ3/t;Lo2/l;Lm3/N;)V */
    public static void initialize(Object self, Object arg1, Object arg2, Object arg3, Object arg4, Object arg5, Object arg6, Object arg7, Object arg8) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null, o7 = null, o8 = null, o9 = null, o10 = null;
        int i1 = 0, i2 = 0;
        o7 = self;
        o8 = arg1;
        o9 = arg2;
        o10 = arg3;
        o0 = "uiSettingsManager";
        api.kotlin.jvm.internal.p.g(arg1, o0);
        o0 = "settingsManager";
        api.kotlin.jvm.internal.p.g(arg2, o0);
        o0 = "androidPermissionManager";
        api.kotlin.jvm.internal.p.g(arg3, o0);
        o0 = "catalog";
        o5 = arg4;
        api.kotlin.jvm.internal.p.g(arg4, o0);
        o0 = "bus";
        o2 = arg5;
        api.kotlin.jvm.internal.p.g(o2, o0);
        o0 = "eventsManager";
        o1 = arg6;
        api.kotlin.jvm.internal.p.g(o1, o0);
        o0 = "store";
        o3 = arg7;
        api.kotlin.jvm.internal.p.g(o3, o0);
        o0 = "threading";
        o6 = arg8;
        api.kotlin.jvm.internal.p.g(o6, o0);
        o4 = "configure-updates-view-model";
        o0 = self;
        ((api.I2.p) o0).$init$2(o1, o2, o3, o4, o5, o6);
        ((api.I2.q) o7).c = o8;
        ((api.I2.q) o7).d = o9;
        ((api.I2.q) o7).e = o10;
        o0 = api.g5.l.$allocate();
        ((api.g5.l) o0).$init();
        ((api.I2.q) o7).f = o0;
        o0 = api.C5.b.$allocate();
        i1 = 0;
        o1 = null;
        i2 = 1;
        ((api.C5.b) o0).$init(o1, i2, o1);
        ((api.I2.q) o7).h = o0;
        return;
    }

    /** g(LI2/q;)Lj1/c; */
    public static Object g(Object arg1) throws Throwable {
        arg1 = ((api.I2.q) arg1).c;
        return arg1;
    }

    /** e(Lo2/n;)V */
    public static void e(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o3 = null, o4 = null, o5 = null, o6 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, i4 = 0, i7 = 0, i8 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "updated";
                    api.kotlin.jvm.internal.p.g(arg1, o0);
                    o0 = ((api.I2.q) self).e;
                    i0 = ((api.o.a) o0).a();
                    i1 = 0;
                    o1 = null;
                    i2 = 1;
                    if (i0 == 0) { block = 3; continue; }
                case 1:
                    o0 = ((api.I2.q) self).e;
                    i0 = ((api.o.a) o0).b();
                    if (i0 == 0) { block = 3; continue; }
                case 2:
                    i0 = i2;
                    block = 4; continue;
                case 3:
                    i0 = i1;
                case 4:
                    o3 = ((api.I2.q) self).c;
                    o3 = ((api.j1.c) o3).X2();
                    o4 = "snack about updating filters";
                    i3 = ((api.java.util.Set) o3).contains(o4);
                    i3 = i3 ^ i2;
                    o4 = ((api.I2.q) self).d;
                    i4 = ((api.a1.a) o4).c1();
                    o5 = ((api.I2.q) self).h;
                    o6 = api.I2.q$b.$allocate();
                    arg1 = ((api.o2.n) arg1).b();
                    i7 = ((api.I2.q) self).g;
                    if (i7 != 0) { block = 8; continue; }
                case 5:
                    if (i0 != 0) { block = 8; continue; }
                case 6:
                    if (i3 == 0) { block = 8; continue; }
                case 7:
                    i8 = i2;
                    block = 9; continue;
                case 8:
                    i8 = i1;
                case 9:
                    if (i7 == 0) { block = 13; continue; }
                case 10:
                    if (i0 != 0) { block = 13; continue; }
                case 11:
                    if (i3 == 0) { block = 13; continue; }
                case 12:
                    i1 = i2;
                case 13:
                    o0 = api.X4.b.j(i4);
                    ((api.I2.q$b) o6).$init(arg1, i8, i1, o0);
                    ((api.C5.b) o5).e(o6);
                    arg1 = ((api.I2.q) self).f;
                    o0 = ((api.I2.q) self).h;
                    ((api.androidx.lifecycle.MutableLiveData) arg1).postValue(o0);
                    return;
            }
        }
    }

    /** h()Lg5/l; */
    public static Object h(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.I2.q) self).f;
        return o0;
    }

    /** i()V */
    public static void i(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = ((api.I2.p) self).d();
        o0 = ((api.o2.m) o0).s();
        o1 = api.I2.q$c.$allocate();
        ((api.I2.q$c) o1).$init(self);
        ((api.m3.P) o0).d(o1);
        return;
    }

    /** j(Z)V */
    public static void j(Object self, int arg1) throws Throwable {
        ((api.I2.q) self).g = arg1;
        return;
    }
}
