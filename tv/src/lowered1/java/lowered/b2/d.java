package lowered.b2;

/** b2.d */
public final class d {
    /** Lcom/adguard/android/management/filtering/a; */
    public Object a;
    /** Lw/b; */
    public Object b;
    /** Landroid/os/Bundle; */
    public Object c;
    /** Lp2/K; */
    public Object d;

    /** <init>(Lcom/adguard/android/management/filtering/a;Lw/b;Lp2/M;)V */
    public static void initialize(Object self, Object arg1, Object arg2, Object arg3) throws Throwable {
        Object o0 = null;
        o0 = "filteringManager";
        api.kotlin.jvm.internal.p.f(arg1, o0);
        o0 = "dnsFilteringManager";
        api.kotlin.jvm.internal.p.f(arg2, o0);
        o0 = "threading";
        api.kotlin.jvm.internal.p.f(arg3, o0);
        ((api.androidx.lifecycle.ViewModel) self).$init();
        ((api.b2.d) self).a = arg1;
        ((api.b2.d) self).b = arg2;
        arg1 = "tv-add-user-rule-view-model";
        arg1 = ((api.p2.M) arg3).b(arg1);
        ((api.b2.d) self).d = arg1;
        return;
    }

    /** a(Lb2/d;Ljava/lang/String;Ljava/util/List;Lkotlin/jvm/functions/Function1;)Lb2/d$a; */
    public static Object a(Object arg1, Object arg2, Object arg3, Object arg4) throws Throwable {
        arg1 = ((api.b2.d) arg1).d(arg2, arg3, arg4);
        return arg1;
    }

    /** b(Lb2/d;)Lw/b; */
    public static Object b(Object arg1) throws Throwable {
        arg1 = ((api.b2.d) arg1).b;
        return arg1;
    }

    /** c(Lb2/d;)Lcom/adguard/android/management/filtering/a; */
    public static Object c(Object arg1) throws Throwable {
        arg1 = ((api.b2.d) arg1).a;
        return arg1;
    }

    /** d(Ljava/lang/String;Ljava/util/List;Lkotlin/jvm/functions/Function1;)Lb2/d$a; */
    public static Object d(Object self, Object arg1, Object arg2, Object arg3) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null;
        int i0 = 0, i3 = 0, iA2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    if (arg1 == null) { block = 10; continue; }
                case 1:
                    i0 = api.V7.o.y(arg1);
                    if (i0 == 0) { block = 3; continue; }
                case 2:
                    block = 10; continue;
                case 3:
                    o0 = api.java.util.Locale.ROOT;
                    o0 = ((api.java.lang.String) arg1).toLowerCase(o0);
                    o1 = "toLowerCase(...)";
                    api.kotlin.jvm.internal.p.e(o0, o1);
                    o2 = api.java.util.ArrayList.$allocate();
                    i3 = 10;
                    i3 = api.n6.q.x(arg2, i3);
                    ((api.java.util.ArrayList) o2).$init(i3);
                    arg2 = ((api.java.lang.Iterable) arg2).iterator();
                case 4:
                    i3 = ((api.java.util.Iterator) arg2).hasNext();
                    if (i3 == 0) { block = 6; continue; }
                case 5:
                    o3 = ((api.java.util.Iterator) arg2).next();
                    o3 = bridge.Runtime.cast(o3, api.java.lang.String.class);
                    o4 = api.java.util.Locale.ROOT;
                    o3 = ((api.java.lang.String) o3).toLowerCase(o4);
                    api.kotlin.jvm.internal.p.e(o3, o1);
                    ((api.java.util.Collection) o2).add(o3);
                    block = 4; continue;
                case 6:
                    iA2 = ((api.java.util.List) o2).contains(o0);
                    if (iA2 == 0) { block = 9; continue; }
                case 7:
                    iA2 = ((api.b2.d) self).h(arg1);
                    if (iA2 != 0) { block = 9; continue; }
                case 8:
                    arg1 = api.b2.d$a$a.$allocate();
                    arg2 = api.b2.d$a$a$a.Duplicate;
                    ((api.b2.d$a$a) arg1).$init(arg2);
                    return arg1;
                case 9:
                    ((api.kotlin.jvm.functions.Function1) arg3).invoke(arg1);
                    arg1 = api.b2.d$a$b.a;
                    return arg1;
                case 10:
                    arg1 = api.b2.d$a$a.$allocate();
                    arg2 = api.b2.d$a$a$a.Empty;
                    ((api.b2.d$a$a) arg1).$init(arg2);
                    return arg1;
            }
        }
    }

    /** e(Ljava/lang/String;Lc2/a;)Lb2/d$a; */
    public static Object e(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = "type";
        api.kotlin.jvm.internal.p.f(arg2, o0);
        o0 = ((api.b2.d) self).d;
        o1 = api.b2.d$b.$allocate();
        ((api.b2.d$b) o1).$init(arg2, self, arg1);
        arg1 = api.p2.P.a(o0, o1);
        arg1 = ((api.p2.r) arg1).c();
        arg1 = bridge.Runtime.cast(arg1, api.b2.d$a.class);
        return arg1;
    }

    /** f()V */
    public static void f(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        i0 = 0;
        o0 = null;
        ((api.b2.d) self).c = o0;
        return;
    }

    /** g()Landroid/os/Bundle; */
    public static Object g(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.b2.d) self).c;
        return o0;
    }

    /** h(Ljava/lang/String;)Z */
    public static int h(Object self, Object arg1) throws Throwable {
        Object o1 = null, o2 = null, o3 = null;
        int i0 = 0, i1 = 0, i3 = 0, iA1 = 0;
        i0 = 2;
        i1 = 0;
        o1 = null;
        o2 = "!";
        i3 = 0;
        o3 = null;
        iA1 = api.V7.o.K(arg1, o2, i3, i0, o1);
        return iA1;
    }

    /** i(Landroid/os/Bundle;)V */
    public static void i(Object self, Object arg1) throws Throwable {
        ((api.b2.d) self).c = arg1;
        return;
    }
}
