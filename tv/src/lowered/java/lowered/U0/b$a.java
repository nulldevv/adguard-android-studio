package lowered.U0;

/** U0.b$a */
public final class b$a {
    public boolean a;
    public boolean b;
    public boolean c;
    public boolean d;
    public boolean e;
    public String f;
    public boolean g;
    public boolean h;
    /** Lcom/adguard/android/storage/Theme; */
    public Object i;
    /** Lcom/adguard/android/storage/TVTheme; */
    public Object j;
    public int k;
    public boolean l;
    public boolean m;
    public String n;
    /** Lcom/adguard/android/storage/AutoUpdatePeriod; */
    public Object o;
    public boolean p;
    public boolean q;
    /** Lcom/adguard/android/storage/UpdateChannel; */
    public Object r;
    /** Lcom/adguard/android/storage/UpdateChannel; */
    public Object s;
    public int t;
    public String u;
    /** Lcom/adguard/android/storage/LogLevel; */
    public Object v;
    /** Lcom/adguard/android/management/protection/PauseDuration; */
    public Object w;

    /** <init>(Ls1/a;)V */
    public static void initialize(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "configurations";
                    api.kotlin.jvm.internal.p.f(arg1, o0);
                    ((api.java.lang.Object) self).$init();
                    i0 = 1;
                    ((api.U0.b$a) self).g = i0;
                    o1 = api.n2.a.a;
                    i1 = ((api.n2.a) o1).e();
                    if (i1 == 0) { block = 2; continue; }
                case 1:
                    o1 = api.com.adguard.android.storage.Theme.System;
                    block = 3; continue;
                case 2:
                    o1 = api.com.adguard.android.storage.Theme.Light;
                case 3:
                    ((api.U0.b$a) self).i = o1;
                    o1 = api.com.adguard.android.storage.TVTheme.Dark;
                    ((api.U0.b$a) self).j = o1;
                    i1 = 15;
                    ((api.U0.b$a) self).k = i1;
                    o1 = "system";
                    ((api.U0.b$a) self).n = o1;
                    o1 = api.com.adguard.android.storage.AutoUpdatePeriod.Day;
                    ((api.U0.b$a) self).o = o1;
                    ((api.U0.b$a) self).p = i0;
                    arg1 = ((api.s1.a) arg1).l();
                    ((api.U0.b$a) self).r = arg1;
                    arg1 = api.com.adguard.android.storage.UpdateChannel.Release;
                    ((api.U0.b$a) self).s = arg1;
                    arg1 = api.com.adguard.android.storage.LogLevel.Default;
                    ((api.U0.b$a) self).v = arg1;
                    arg1 = api.com.adguard.android.management.protection.PauseDuration.Minutes_2;
                    ((api.U0.b$a) self).w = arg1;
                    return;
            }
        }
    }

    /** a()Z */
    public static int a(Object self) throws Throwable {
        int i0 = 0;
        i0 = ((api.U0.b$a) self).g;
        return i0;
    }

    /** b()Z */
    public static int b(Object self) throws Throwable {
        int i0 = 0;
        i0 = ((api.U0.b$a) self).p;
        return i0;
    }

    /** c()Lcom/adguard/android/storage/AutoUpdatePeriod; */
    public static Object c(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.U0.b$a) self).o;
        return o0;
    }

    /** d()Z */
    public static int d(Object self) throws Throwable {
        int i0 = 0;
        i0 = ((api.U0.b$a) self).b;
        return i0;
    }

    /** e()Z */
    public static int e(Object self) throws Throwable {
        int i0 = 0;
        i0 = ((api.U0.b$a) self).h;
        return i0;
    }

    /** f()Ljava/lang/String; */
    public static Object f(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.U0.b$a) self).n;
        return o0;
    }

    /** g()Ljava/lang/String; */
    public static Object g(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.U0.b$a) self).u;
        return o0;
    }

    /** h()Lcom/adguard/android/storage/LogLevel; */
    public static Object h(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.U0.b$a) self).v;
        return o0;
    }

    /** i()Z */
    public static int i(Object self) throws Throwable {
        int i0 = 0;
        i0 = ((api.U0.b$a) self).d;
        return i0;
    }

    /** j()Z */
    public static int j(Object self) throws Throwable {
        int i0 = 0;
        i0 = ((api.U0.b$a) self).e;
        return i0;
    }

    /** k()Lcom/adguard/android/management/protection/PauseDuration; */
    public static Object k(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.U0.b$a) self).w;
        return o0;
    }

    /** l()Z */
    public static int l(Object self) throws Throwable {
        int i0 = 0;
        i0 = ((api.U0.b$a) self).a;
        return i0;
    }

    /** m()Z */
    public static int m(Object self) throws Throwable {
        int i0 = 0;
        i0 = ((api.U0.b$a) self).m;
        return i0;
    }

    /** n()Z */
    public static int n(Object self) throws Throwable {
        int i0 = 0;
        i0 = ((api.U0.b$a) self).c;
        return i0;
    }

    /** o()Lcom/adguard/android/storage/Theme; */
    public static Object o(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.U0.b$a) self).i;
        return o0;
    }

    /** p()Lcom/adguard/android/storage/TVTheme; */
    public static Object p(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.U0.b$a) self).j;
        return o0;
    }

    /** q()Lcom/adguard/android/storage/UpdateChannel; */
    public static Object q(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.U0.b$a) self).r;
        return o0;
    }

    /** r()I */
    public static int r(Object self) throws Throwable {
        int i0 = 0;
        i0 = ((api.U0.b$a) self).t;
        return i0;
    }

    /** s()Z */
    public static int s(Object self) throws Throwable {
        int i0 = 0;
        i0 = ((api.U0.b$a) self).q;
        return i0;
    }

    /** t()Ljava/lang/String; */
    public static Object t(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.U0.b$a) self).f;
        return o0;
    }

    /** u()Z */
    public static int u(Object self) throws Throwable {
        int i0 = 0;
        i0 = ((api.U0.b$a) self).l;
        return i0;
    }

    /** v()I */
    public static int v(Object self) throws Throwable {
        int i0 = 0;
        i0 = ((api.U0.b$a) self).k;
        return i0;
    }

    /** w()Lcom/adguard/android/storage/UpdateChannel; */
    public static Object w(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.U0.b$a) self).s;
        return o0;
    }
}
