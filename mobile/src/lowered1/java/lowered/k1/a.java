package lowered.k1;

/** k1.a */
public final class a {
    /** Lk1/a$a; */
    public static Object p;
    /** LC3/n; */
    public static Object q;
    /** Landroid/content/Context; */
    public Object a;
    /** LE/d; */
    public Object b;
    /** LE/f; */
    public Object c;
    /** Lp0/a; */
    public Object d;
    /** Lcom/adguard/android/management/filtering/a; */
    public Object e;
    /** Ly/c; */
    public Object f;
    /** Lm3/N; */
    public Object g;
    /** Lt7/a; */
    public Object h;
    /** Lt7/a; */
    public Object i;
    /** LM3/b; */
    public Object j;
    /** LM3/b; */
    public Object k;
    /** LM3/b; */
    public Object l;
    /** LM3/b; */
    public Object m;
    /** LM3/b; */
    public Object n;
    /** LM3/b; */
    public Object o;

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        Object o0 = null, o1 = null;
        int i1 = 0;
        o0 = api.k1.a$a.$allocate();
        i1 = 0;
        o1 = null;
        ((api.k1.a$a) o0).$init(o1);
        api.k1.a.p = o0;
        o0 = api.C3.q.a;
        o1 = api.k1.a.class;
        o1 = api.kotlin.jvm.internal.H.b(o1);
        o0 = ((api.C3.q) o0).b(o1);
        api.k1.a.q = o0;
        return;
    }

    /** <init>(Landroid/content/Context;LE/d;LE/f;Lp0/a;Lcom/adguard/android/management/filtering/a;Ly/c;Lm3/N;)V */
    public static void initialize(Object self, Object arg1, Object arg2, Object arg3, Object arg4, Object arg5, Object arg6, Object arg7) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o5 = null;
        int i3 = 0, i4 = 0, i5 = 0, iA3 = 0, iA4 = 0, iA5 = 0, iA6 = 0, iA7 = 0;
        o0 = "context";
        api.kotlin.jvm.internal.p.g(arg1, o0);
        o0 = "flmCrud";
        api.kotlin.jvm.internal.p.g(arg2, o0);
        o0 = "flmUpdate";
        api.kotlin.jvm.internal.p.g(arg3, o0);
        o0 = "localizationManager";
        api.kotlin.jvm.internal.p.g(arg4, o0);
        o0 = "filteringManager";
        api.kotlin.jvm.internal.p.g(arg5, o0);
        o0 = "dnsFilteringManager";
        api.kotlin.jvm.internal.p.g(arg6, o0);
        o0 = "threading";
        api.kotlin.jvm.internal.p.g(arg7, o0);
        ((api.java.lang.Object) self).$init();
        ((api.k1.a) self).a = arg1;
        ((api.k1.a) self).b = arg2;
        ((api.k1.a) self).c = arg3;
        ((api.k1.a) self).d = arg4;
        ((api.k1.a) self).e = arg5;
        ((api.k1.a) self).f = arg6;
        ((api.k1.a) self).g = arg7;
        arg7 = api.k1.a$b.$allocate();
        iA5 = 2;
        iA6 = 0;
        arg6 = null;
        arg3 = "dns-filters-with-locales";
        iA4 = 0;
        arg4 = null;
        arg1 = arg7;
        arg2 = self;
        ((api.k1.a$b) arg1).$init(arg2, arg3, iA4, iA5, arg6);
        ((api.k1.a) self).j = arg7;
        arg1 = api.k1.a$c.$allocate();
        i4 = 2;
        i5 = 0;
        o5 = null;
        o2 = "filters-with-locales";
        i3 = 0;
        o3 = null;
        o0 = arg1;
        o1 = self;
        ((api.k1.a$c) o0).$init(o1, o2, i3, i4, o5);
        ((api.k1.a) self).k = arg1;
        arg1 = api.k1.a$b.$allocate();
        arg2 = "dns-filters-forced-with-locales";
        iA3 = 1;
        ((api.k1.a$b) arg1).$init(self, arg2, iA3);
        ((api.k1.a) self).l = arg1;
        arg1 = api.k1.a$c.$allocate();
        arg2 = "filters-forced-with-locales";
        ((api.k1.a$c) arg1).$init(self, arg2, iA3);
        ((api.k1.a) self).m = arg1;
        arg1 = api.k1.a$b.$allocate();
        o2 = "dns-filters";
        o0 = arg1;
        ((api.k1.a$b) o0).$init(o1, o2, i3, i4, o5);
        ((api.k1.a) self).n = arg1;
        arg1 = api.k1.a$c.$allocate();
        iA6 = 2;
        iA7 = 0;
        arg7 = null;
        arg4 = "filters";
        iA5 = 0;
        arg5 = null;
        arg2 = arg1;
        arg3 = self;
        ((api.k1.a$c) arg2).$init(arg3, arg4, iA5, iA6, arg7);
        ((api.k1.a) self).o = arg1;
        return;
    }

    /** a(Lk1/a;)V */
    public static void a(Object arg1) throws Throwable {
        ((api.k1.a) arg1).i();
        return;
    }

    /** b(Lk1/a;)V */
    public static void b(Object arg1) throws Throwable {
        ((api.k1.a) arg1).j();
        return;
    }

    /** c(Lk1/a;)Ly/c; */
    public static Object c(Object arg1) throws Throwable {
        arg1 = ((api.k1.a) arg1).f;
        return arg1;
    }

    /** d(Lk1/a;)Lcom/adguard/android/management/filtering/a; */
    public static Object d(Object arg1) throws Throwable {
        arg1 = ((api.k1.a) arg1).e;
        return arg1;
    }

    /** e(Lk1/a;)LE/f; */
    public static Object e(Object arg1) throws Throwable {
        arg1 = ((api.k1.a) arg1).c;
        return arg1;
    }

    /** f()LC3/n; */
    public static Object f() throws Throwable {
        Object o0 = null;
        o0 = api.k1.a.q;
        return o0;
    }

    /** g(Lk1/a;)Lp0/a; */
    public static Object g(Object arg1) throws Throwable {
        arg1 = ((api.k1.a) arg1).d;
        return arg1;
    }

    /** h(Lk1/a;)Lm3/N; */
    public static Object h(Object arg1) throws Throwable {
        arg1 = ((api.k1.a) arg1).g;
        return arg1;
    }

    /** i()V */
    public static void i(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null, o7 = null;
        int i1 = 0, i2 = 0, i3 = 0, i4 = 0, i5 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.k1.a) self).a;
                    o1 = "flm_staged_filter_states";
                    i2 = 0;
                    o2 = null;
                    o0 = ((api.android.content.Context) o0).getSharedPreferences(o1, i2);
                    i1 = 0;
                    o1 = null;
                    o2 = "dns_enabled_ids";
                    o1 = ((api.android.content.SharedPreferences) o0).getStringSet(o2, o1);
                    if (o1 != null) { block = 2; continue; }
                case 1:
                    return;
                case 2:
                    i3 = ((api.java.util.Set) o1).isEmpty();
                    if (i3 == 0) { block = 4; continue; }
                case 3:
                    return;
                case 4:
                    o3 = api.java.util.ArrayList.$allocate();
                    ((api.java.util.ArrayList) o3).$init();
                    o1 = ((api.java.lang.Iterable) o1).iterator();
                case 5:
                    i4 = ((api.java.util.Iterator) o1).hasNext();
                    if (i4 == 0) { block = 8; continue; }
                case 6:
                    o4 = ((api.java.util.Iterator) o1).next();
                    o4 = bridge.Runtime.cast(o4, api.java.lang.String.class);
                    api.kotlin.jvm.internal.p.d(o4);
                    o4 = api.N8.o.m(o4);
                    if (o4 == null) { block = 5; continue; }
                case 7:
                    ((api.java.util.Collection) o3).add(o4);
                    block = 5; continue;
                case 8:
                    i1 = ((api.java.util.Collection) o3).isEmpty();
                    i4 = 1;
                    i1 = i1 ^ i4;
                    if (i1 == 0) { block = 10; continue; }
                case 9:
                    o1 = api.k1.a.q;
                    i5 = ((api.java.util.List) o3).size();
                    o6 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o6).$init();
                    o7 = "Applying staged DNS filter states for ";
                    ((api.java.lang.StringBuilder) o6).append(o7);
                    ((api.java.lang.StringBuilder) o6).append(i5);
                    o5 = " filters";
                    ((api.java.lang.StringBuilder) o6).append(o5);
                    o5 = ((api.java.lang.StringBuilder) o6).$toString();
                    ((api.C3.n) o1).debug(o5);
                    o1 = ((api.k1.a) self).b;
                    ((api.E.d) o1).c(o3, i4);
                case 10:
                    o0 = ((api.android.content.SharedPreferences) o0).edit();
                    o0 = ((api.android.content.SharedPreferences$Editor) o0).remove(o2);
                    ((api.android.content.SharedPreferences$Editor) o0).apply();
                    return;
            }
        }
    }

    /** j()V */
    public static void j(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null, o7 = null;
        int i1 = 0, i2 = 0, i3 = 0, i4 = 0, i5 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.k1.a) self).a;
                    o1 = "flm_staged_filter_states";
                    i2 = 0;
                    o2 = null;
                    o0 = ((api.android.content.Context) o0).getSharedPreferences(o1, i2);
                    i1 = 0;
                    o1 = null;
                    o2 = "enabled_ids";
                    o1 = ((api.android.content.SharedPreferences) o0).getStringSet(o2, o1);
                    if (o1 != null) { block = 2; continue; }
                case 1:
                    return;
                case 2:
                    i3 = ((api.java.util.Set) o1).isEmpty();
                    if (i3 == 0) { block = 4; continue; }
                case 3:
                    return;
                case 4:
                    o3 = api.java.util.ArrayList.$allocate();
                    ((api.java.util.ArrayList) o3).$init();
                    o1 = ((api.java.lang.Iterable) o1).iterator();
                case 5:
                    i4 = ((api.java.util.Iterator) o1).hasNext();
                    if (i4 == 0) { block = 8; continue; }
                case 6:
                    o4 = ((api.java.util.Iterator) o1).next();
                    o4 = bridge.Runtime.cast(o4, api.java.lang.String.class);
                    api.kotlin.jvm.internal.p.d(o4);
                    o4 = api.N8.o.m(o4);
                    if (o4 == null) { block = 5; continue; }
                case 7:
                    ((api.java.util.Collection) o3).add(o4);
                    block = 5; continue;
                case 8:
                    i1 = ((api.java.util.Collection) o3).isEmpty();
                    i4 = 1;
                    i1 = i1 ^ i4;
                    if (i1 == 0) { block = 10; continue; }
                case 9:
                    o1 = api.k1.a.q;
                    i5 = ((api.java.util.List) o3).size();
                    o6 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o6).$init();
                    o7 = "Applying staged filter states for ";
                    ((api.java.lang.StringBuilder) o6).append(o7);
                    ((api.java.lang.StringBuilder) o6).append(i5);
                    o5 = " filters";
                    ((api.java.lang.StringBuilder) o6).append(o5);
                    o5 = ((api.java.lang.StringBuilder) o6).$toString();
                    ((api.C3.n) o1).debug(o5);
                    o1 = ((api.k1.a) self).b;
                    ((api.E.d) o1).d(o3, i4);
                case 10:
                    o0 = ((api.android.content.SharedPreferences) o0).edit();
                    o0 = ((api.android.content.SharedPreferences$Editor) o0).remove(o2);
                    ((api.android.content.SharedPreferences$Editor) o0).apply();
                    return;
            }
        }
    }

    /** k()Lt7/a; */
    public static Object k(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.k1.a) self).h;
        return o0;
    }

    /** l()Lt7/a; */
    public static Object l(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.k1.a) self).i;
        return o0;
    }

    /** m()LM3/b; */
    public static Object m(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.k1.a) self).n;
        return o0;
    }

    /** n()LM3/b; */
    public static Object n(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.k1.a) self).j;
        return o0;
    }

    /** o()LM3/b; */
    public static Object o(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.k1.a) self).o;
        return o0;
    }

    /** p()LM3/b; */
    public static Object p(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.k1.a) self).k;
        return o0;
    }

    /** q()LM3/b; */
    public static Object q(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.k1.a) self).l;
        return o0;
    }

    /** r()LM3/b; */
    public static Object r(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.k1.a) self).m;
        return o0;
    }

    /** s(Lt7/a;)V */
    public static void s(Object self, Object arg1) throws Throwable {
        ((api.k1.a) self).h = arg1;
        return;
    }

    /** t(Lt7/a;)V */
    public static void t(Object self, Object arg1) throws Throwable {
        ((api.k1.a) self).i = arg1;
        return;
    }
}
