package lowered.P3;

/** P3.b */
public abstract class b {
    /** LP3/b$b; */
    public static Object k;
    /** Landroid/content/Context; */
    public Object a;
    /** Lt4/t; */
    public Object b;
    /** Lp2/K; */
    public Object c;
    /** Lkotlin/jvm/functions/Function1; */
    public Object d;
    /** Lm6/g; */
    public Object e;
    /** Landroid/content/Context; */
    public Object f;
    /** Lp2/j; */
    public Object g;
    /** Ljava/util/HashMap; */
    public Object h;
    /** Ljava/util/HashMap; */
    public Object i;
    /** Ljava/util/concurrent/atomic/AtomicInteger; */
    public Object j;

    /** h(LJ3/a;LP3/c;)V */
    public abstract void h(Object arg1, Object arg2);

    /** i()V */
    public abstract void i();

    /** q()Ljava/lang/String; */
    public abstract String q();

    /** r()Ljava/lang/String; */
    public abstract String r();

    /** z()V */
    public abstract void z();

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        Object o0 = null, o1 = null;
        int i1 = 0;
        o0 = api.P3.b$b.$allocate();
        i1 = 0;
        o1 = null;
        ((api.P3.b$b) o0).$init(o1);
        api.P3.b.k = o0;
        return;
    }

    /** <init>(Landroid/content/Context;Lt4/t;Lp2/K;Lkotlin/jvm/functions/Function1;)V */
    public static void initialize(Object self, Object arg1, Object arg2, Object arg3, Object arg4) throws Throwable {
        int iA2 = 0;
        ((api.java.lang.Object) self).$init();
        ((api.P3.b) self).a = arg1;
        ((api.P3.b) self).b = arg2;
        ((api.P3.b) self).c = arg3;
        ((api.P3.b) self).d = arg4;
        arg2 = api.P3.b$i.$allocate();
        ((api.P3.b$i) arg2).$init(self);
        arg2 = api.m6.h.a(arg2);
        ((api.P3.b) self).e = arg2;
        ((api.P3.b) self).f = arg1;
        arg1 = api.p2.j.$allocate();
        iA2 = 1;
        ((api.p2.j) arg1).$init(iA2);
        ((api.P3.b) self).g = arg1;
        arg1 = api.java.util.HashMap.$allocate();
        ((api.java.util.HashMap) arg1).$init();
        ((api.P3.b) self).h = arg1;
        arg1 = api.java.util.HashMap.$allocate();
        ((api.java.util.HashMap) arg1).$init();
        ((api.P3.b) self).i = arg1;
        arg1 = api.java.util.concurrent.atomic.AtomicInteger.$allocate();
        iA2 = 10000;
        ((api.java.util.concurrent.atomic.AtomicInteger) arg1).$init(iA2);
        ((api.P3.b) self).j = arg1;
        return;
    }

    /** <init>(Landroid/content/Context;Lt4/t;Lp2/M;)V */
    public static void initialize$2(Object self, Object arg1, Object arg2, Object arg3) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = "context";
        api.kotlin.jvm.internal.p.f(arg1, o0);
        o0 = "threader";
        api.kotlin.jvm.internal.p.f(arg2, o0);
        o0 = "threading";
        api.kotlin.jvm.internal.p.f(arg3, o0);
        o0 = "base-notification-manager-updates";
        o0 = ((api.p2.M) arg3).b(o0);
        o1 = api.P3.b$a.$allocate();
        ((api.P3.b$a) o1).$init(arg3);
        ((api.P3.b) self).$init(arg1, arg2, o0, o1);
        return;
    }

    /** d(LP3/b;)Ljava/util/HashMap; */
    public static Object d(Object arg1) throws Throwable {
        arg1 = ((api.P3.b) arg1).h;
        return arg1;
    }

    /** e(LP3/b;)Lp2/j; */
    public static Object e(Object arg1) throws Throwable {
        arg1 = ((api.P3.b) arg1).g;
        return arg1;
    }

    /** f(LP3/b;)Lt4/t; */
    public static Object f(Object arg1) throws Throwable {
        arg1 = ((api.P3.b) arg1).b;
        return arg1;
    }

    /** g(LP3/b;Landroidx/core/app/NotificationCompat$Builder;Landroid/content/Context;I)Landroidx/core/app/NotificationCompat$Builder; */
    public static Object g(Object arg1, Object arg2, Object arg3, int arg4) throws Throwable {
        arg1 = ((api.P3.b) arg1).x(arg2, arg3, arg4);
        return arg1;
    }

    /** A(LP3/e;)Z */
    public static int A(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i2 = 0, iA1 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "id";
                    api.kotlin.jvm.internal.p.f(arg1, o0);
                    o0 = ((api.P3.b) self).h;
                    bridge.Runtime.lock(o0);
                case 1:
                    try {
                        o1 = ((api.P3.b) self).h;
                        i2 = ((api.P3.e) arg1).a();
                        o2 = api.java.lang.Integer.valueOf(i2);
                        o1 = ((api.java.util.HashMap) o1).get(o2);
                        o1 = bridge.Runtime.cast(o1, api.kotlin.jvm.functions.Function1.class);
                        if (o1 == null) { block = 7; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 6; continue;
                    }
                case 2:
                    try {
                        o2 = api.P3.b$n.$allocate();
                        ((api.P3.b$n) o2).$init(o1, self);
                        o1 = ((api.P3.b) self).j(o2);
                        o1 = bridge.Runtime.cast(o1, api.androidx.core.app.NotificationCompat$Builder.class);
                        if (o1 == null) { block = 7; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 6; continue;
                    }
                case 3:
                    try {
                        o1 = ((api.androidx.core.app.NotificationCompat$Builder) o1).build();
                        if (o1 == null) { block = 7; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 6; continue;
                    }
                case 4:
                    try {
                        o2 = ((api.P3.b) self).s();
                        iA1 = ((api.P3.e) arg1).a();
                        ((api.androidx.core.app.NotificationManagerCompat) o2).$notify(iA1, o1);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 6; continue;
                    }
                case 5:
                    iA1 = 1;
                    block = 8; continue;
                case 6:
                    arg1 = caughtError;
                    block = 9; continue;
                case 7:
                    iA1 = 0;
                    arg1 = null;
                case 8:
                    bridge.Runtime.unlock(o0);
                    return iA1;
                case 9:
                    bridge.Runtime.unlock(o0);
                    throw (Throwable) arg1;
            }
        }
    }

    /** a(LP3/c;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;)LP3/e; */
    public static Object a(Object self, Object arg1, Object arg2, Object arg3) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null;
        int i2 = 0, i3 = 0, iA1 = 0, iA2 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "info";
                    api.kotlin.jvm.internal.p.f(arg1, o0);
                    o0 = "block";
                    api.kotlin.jvm.internal.p.f(arg2, o0);
                    o0 = ((api.P3.b) self).h;
                    bridge.Runtime.lock(o0);
                case 1:
                    try {
                        o1 = ((api.P3.b) self).n();
                        i2 = ((api.P3.e) o1).a();
                        arg2 = ((api.P3.b) self).m(arg1, i2, arg3, arg2);
                        arg3 = ((api.P3.b) self).h;
                        i2 = ((api.P3.e) o1).a();
                        o2 = api.java.lang.Integer.valueOf(i2);
                        ((api.java.util.Map) arg3).put(o2, arg2);
                        arg3 = api.P3.b$l.$allocate();
                        ((api.P3.b$l) arg3).$init(self, o1, arg2);
                        ((api.P3.b) self).j(arg3);
                        arg2 = ((api.P3.c) arg1).getGroup();
                        if (arg2 == null) { block = 12; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 7; continue;
                    }
                case 2:
                    try {
                        arg2 = ((api.P3.d) arg2).a();
                        if (arg2 == null) { block = 12; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 7; continue;
                    }
                case 3:
                    try {
                        arg3 = ((api.P3.b) self).i;
                        arg3 = ((api.java.util.HashMap) arg3).keySet();
                        o2 = "<get-keys>(...)";
                        api.kotlin.jvm.internal.p.e(arg3, o2);
                        arg3 = ((api.java.lang.Iterable) arg3).iterator();
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 7; continue;
                    }
                case 4:
                    try {
                        i2 = ((api.java.util.Iterator) arg3).hasNext();
                        if (i2 == 0) { block = 8; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 7; continue;
                    }
                case 5:
                    try {
                        o2 = ((api.java.util.Iterator) arg3).next();
                        o3 = o2;
                        o3 = bridge.Runtime.cast(o3, api.m6.n.class);
                        o3 = ((api.m6.n) o3).c();
                        i3 = api.kotlin.jvm.internal.p.a(o3, arg2);
                        if (i3 == 0) { block = 4; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 7; continue;
                    }
                case 6:
                    try {
                        block = 9; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 7; continue;
                    }
                case 7:
                    try {
                        arg1 = caughtError;
                        block = 13; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 7; continue;
                    }
                case 8:
                    try {
                        i2 = 0;
                        o2 = null;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 7; continue;
                    }
                case 9:
                    try {
                        o2 = bridge.Runtime.cast(o2, api.m6.n.class);
                        arg2 = ((api.P3.b) self).i;
                        arg2 = ((api.java.util.Map) arg2).get(o2);
                        arg2 = bridge.Runtime.cast(arg2, api.java.util.ArrayList.class);
                        if (arg2 == null) { block = 11; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 7; continue;
                    }
                case 10:
                    try {
                        iA1 = ((api.P3.e) o1).a();
                        arg1 = api.java.lang.Integer.valueOf(iA1);
                        ((api.java.util.ArrayList) arg2).add(arg1);
                        block = 12; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 7; continue;
                    }
                case 11:
                    try {
                        iA2 = ((api.P3.e) o1).a();
                        ((api.P3.b) self).l(arg1, iA2);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 7; continue;
                    }
                case 12:
                    bridge.Runtime.unlock(o0);
                    return o1;
                case 13:
                    bridge.Runtime.unlock(o0);
                    throw (Throwable) arg1;
            }
        }
    }

    /** b(LP3/c;LP3/e;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;)Landroidx/core/app/NotificationCompat$Builder; */
    public static Object b(Object self, Object arg1, Object arg2, Object arg3, Object arg4) throws Throwable {
        Object o0 = null;
        int i1 = 0, iA2 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "info";
                    api.kotlin.jvm.internal.p.f(arg1, o0);
                    o0 = "id";
                    api.kotlin.jvm.internal.p.f(arg2, o0);
                    o0 = "block";
                    api.kotlin.jvm.internal.p.f(arg3, o0);
                    o0 = ((api.P3.b) self).h;
                    bridge.Runtime.lock(o0);
                case 1:
                    try {
                        i1 = ((api.P3.e) arg2).a();
                        arg1 = ((api.P3.b) self).m(arg1, i1, arg4, arg3);
                        arg3 = ((api.P3.b) self).h;
                        iA2 = ((api.P3.e) arg2).a();
                        arg2 = api.java.lang.Integer.valueOf(iA2);
                        ((api.java.util.Map) arg3).put(arg2, arg1);
                        arg2 = api.P3.b$j.$allocate();
                        ((api.P3.b$j) arg2).$init(arg1, self);
                        arg1 = ((api.P3.b) self).j(arg2);
                        arg1 = bridge.Runtime.cast(arg1, api.androidx.core.app.NotificationCompat$Builder.class);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 2:
                    bridge.Runtime.unlock(o0);
                    return arg1;
                case 3:
                    arg1 = caughtError;
                    bridge.Runtime.unlock(o0);
                    throw (Throwable) arg1;
            }
        }
    }

    /** c(LP3/c;LP3/e;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;)V */
    public static void c(Object self, Object arg1, Object arg2, Object arg3, Object arg4) throws Throwable {
        Object o0 = null;
        int i1 = 0, iA4 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "info";
                    api.kotlin.jvm.internal.p.f(arg1, o0);
                    o0 = "id";
                    api.kotlin.jvm.internal.p.f(arg2, o0);
                    o0 = "block";
                    api.kotlin.jvm.internal.p.f(arg3, o0);
                    o0 = ((api.P3.b) self).h;
                    bridge.Runtime.lock(o0);
                case 1:
                    try {
                        i1 = ((api.P3.e) arg2).a();
                        arg1 = ((api.P3.b) self).m(arg1, i1, arg4, arg3);
                        arg3 = ((api.P3.b) self).h;
                        iA4 = ((api.P3.e) arg2).a();
                        arg4 = api.java.lang.Integer.valueOf(iA4);
                        ((api.java.util.Map) arg3).put(arg4, arg1);
                        arg3 = api.P3.b$m.$allocate();
                        ((api.P3.b$m) arg3).$init(self, arg2, arg1);
                        ((api.P3.b) self).j(arg3);
                        arg1 = api.m6.E.a;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 2:
                    bridge.Runtime.unlock(o0);
                    return;
                case 3:
                    arg1 = caughtError;
                    bridge.Runtime.unlock(o0);
                    throw (Throwable) arg1;
            }
        }
    }

    /** j(LB6/a;)Ljava/lang/Object; */
    public static Object j(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        o0 = "block";
        api.kotlin.jvm.internal.p.f(arg1, o0);
        o0 = ((api.P3.b) self).g;
        ((api.p2.j) o0).a();
        arg1 = ((api.B6.a) arg1).invoke();
        return arg1;
    }

    /** k(LP3/e;)V */
    public static void k(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        int i2 = 0, iA1 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "notificationId";
                    api.kotlin.jvm.internal.p.f(arg1, o0);
                    o0 = ((api.P3.b) self).h;
                    bridge.Runtime.lock(o0);
                case 1:
                    try {
                        o1 = ((api.P3.b) self).s();
                        i2 = ((api.P3.e) arg1).a();
                        ((api.androidx.core.app.NotificationManagerCompat) o1).cancel(i2);
                        iA1 = ((api.P3.e) arg1).a();
                        ((api.P3.b) self).v(iA1);
                        arg1 = api.m6.E.a;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 2:
                    bridge.Runtime.unlock(o0);
                    return;
                case 3:
                    arg1 = caughtError;
                    bridge.Runtime.unlock(o0);
                    throw (Throwable) arg1;
            }
        }
    }

    /** l(LP3/c;I)V */
    public static void l(Object self, Object arg1, int arg2) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, oA2 = null;
        int i3 = 0, i4 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.P3.b) self).h;
                    bridge.Runtime.lock(o0);
                case 1:
                    try {
                        o1 = ((api.P3.c) arg1).getGroup();
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 6; continue;
                    }
                case 2:
                    if (o1 != null) { block = 4; continue; }
                case 3:
                    bridge.Runtime.unlock(o0);
                    return;
                case 4:
                    try {
                        o2 = ((api.P3.b) self).n();
                        i3 = ((api.P3.e) o2).a();
                        o4 = api.P3.b$e.e;
                        o5 = api.P3.b$f.$allocate();
                        ((api.P3.b$f) o5).$init(o1);
                        arg1 = ((api.P3.b) self).m(arg1, i3, o4, o5);
                        o3 = ((api.P3.b) self).h;
                        i4 = ((api.P3.e) o2).a();
                        o4 = api.java.lang.Integer.valueOf(i4);
                        ((api.java.util.Map) o3).put(o4, arg1);
                        o3 = ((api.P3.b) self).i;
                        o1 = ((api.P3.d) o1).a();
                        i4 = ((api.P3.e) o2).a();
                        o4 = api.java.lang.Integer.valueOf(i4);
                        o1 = api.m6.t.a(o1, o4);
                        oA2 = api.java.lang.Integer.valueOf(arg2);
                        oA2 = new api.java.lang.Integer[] {(api.java.lang.Integer) oA2};
                        oA2 = api.n6.q.h(oA2);
                        ((api.java.util.Map) o3).put(o1, oA2);
                        oA2 = api.P3.b$d.$allocate();
                        ((api.P3.b$d) oA2).$init(self, o2, arg1);
                        ((api.P3.b) self).j(oA2);
                        arg1 = api.m6.E.a;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 6; continue;
                    }
                case 5:
                    bridge.Runtime.unlock(o0);
                    return;
                case 6:
                    arg1 = caughtError;
                    bridge.Runtime.unlock(o0);
                    throw (Throwable) arg1;
            }
        }
    }

    /** m(LP3/c;ILkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;)Lkotlin/jvm/functions/Function1; */
    public static Object m(Object self, Object arg1, int arg2, Object arg3, Object arg4) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o4 = null, o5 = null, o6 = null;
        int i3 = 0;
        o6 = api.P3.b$g.$allocate();
        o0 = o6;
        o1 = self;
        o2 = arg1;
        i3 = arg2;
        o4 = arg4;
        o5 = arg3;
        ((api.P3.b$g) o0).$init(o1, o2, i3, o4, o5);
        return o6;
    }

    /** n()LP3/e; */
    public static Object n(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        int i1 = 0;
        o0 = api.P3.b$c.$allocate();
        o1 = ((api.P3.b) self).j;
        i1 = ((api.java.util.concurrent.atomic.AtomicInteger) o1).getAndIncrement();
        ((api.P3.b$c) o0).$init(i1);
        return o0;
    }

    /** o()Landroid/content/Context; */
    public static Object o(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.P3.b) self).a;
        return o0;
    }

    /** p()Landroid/content/Context; */
    public static Object p(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.P3.b) self).f;
        return o0;
    }

    /** s()Landroidx/core/app/NotificationManagerCompat; */
    public static Object s(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.P3.b) self).e;
        o0 = ((api.m6.g) o0).getValue();
        o0 = bridge.Runtime.cast(o0, api.androidx.core.app.NotificationManagerCompat.class);
        return o0;
    }

    /** t()V */
    public static void t(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = ((api.P3.b) self).d;
        o1 = api.P3.b$h.$allocate();
        ((api.P3.b$h) o1).$init(self);
        ((api.kotlin.jvm.functions.Function1) o0).invoke(o1);
        ((api.P3.b) self).z();
        return;
    }

    /** u(LP3/e;)V */
    public static void u(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        o0 = "notificationId";
        api.kotlin.jvm.internal.p.f(arg1, o0);
        return;
    }

    /** v(I)V */
    public static void v(Object self, int arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, oA1 = null;
        int i2 = 0, i3 = 0, i4 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.P3.b) self).h;
                    bridge.Runtime.lock(o0);
                case 1:
                    try {
                        o1 = ((api.P3.b) self).h;
                        o2 = api.java.lang.Integer.valueOf(arg1);
                        ((api.java.util.HashMap) o1).remove(o2);
                        o1 = ((api.P3.b) self).i;
                        o2 = api.java.util.LinkedHashMap.$allocate();
                        ((api.java.util.LinkedHashMap) o2).$init();
                        o1 = ((api.java.util.Map) o1).entrySet();
                        o1 = ((api.java.util.Set) o1).iterator();
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 5; continue;
                    }
                case 2:
                    try {
                        i3 = ((api.java.util.Iterator) o1).hasNext();
                        if (i3 == 0) { block = 6; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 5; continue;
                    }
                case 3:
                    try {
                        o3 = ((api.java.util.Iterator) o1).next();
                        o3 = bridge.Runtime.cast(o3, api.java.util.Map$Entry.class);
                        o4 = ((api.java.util.Map$Entry) o3).getValue();
                        o4 = bridge.Runtime.cast(o4, api.java.util.ArrayList.class);
                        o5 = api.java.lang.Integer.valueOf(arg1);
                        i4 = ((api.java.util.ArrayList) o4).contains(o5);
                        if (i4 == 0) { block = 2; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 5; continue;
                    }
                case 4:
                    try {
                        o4 = ((api.java.util.Map$Entry) o3).getKey();
                        o3 = ((api.java.util.Map$Entry) o3).getValue();
                        ((api.java.util.Map) o2).put(o4, o3);
                        block = 2; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 5; continue;
                    }
                case 5:
                    try {
                        oA1 = caughtError;
                        block = 15; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 5; continue;
                    }
                case 6:
                    try {
                        o1 = ((api.java.util.Map) o2).entrySet();
                        o1 = ((api.java.util.Set) o1).iterator();
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 5; continue;
                    }
                case 7:
                    try {
                        i2 = ((api.java.util.Iterator) o1).hasNext();
                        if (i2 == 0) { block = 13; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 5; continue;
                    }
                case 8:
                    try {
                        o2 = ((api.java.util.Iterator) o1).next();
                        o2 = bridge.Runtime.cast(o2, api.java.util.Map$Entry.class);
                        o2 = ((api.java.util.Map$Entry) o2).getKey();
                        o2 = bridge.Runtime.cast(o2, api.m6.n.class);
                        o3 = ((api.P3.b) self).i;
                        o3 = ((api.java.util.HashMap) o3).get(o2);
                        o3 = bridge.Runtime.cast(o3, api.java.util.ArrayList.class);
                        if (o3 == null) { block = 10; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 5; continue;
                    }
                case 9:
                    try {
                        o4 = api.java.lang.Integer.valueOf(arg1);
                        ((api.java.util.ArrayList) o3).remove(o4);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 5; continue;
                    }
                case 10:
                    try {
                        o3 = ((api.P3.b) self).i;
                        o3 = ((api.java.util.HashMap) o3).get(o2);
                        o3 = bridge.Runtime.cast(o3, api.java.util.Collection.class);
                        if (o3 == null) { block = 12; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 5; continue;
                    }
                case 11:
                    try {
                        i3 = ((api.java.util.Collection) o3).isEmpty();
                        if (i3 == 0) { block = 7; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 5; continue;
                    }
                case 12:
                    try {
                        o3 = ((api.P3.b) self).s();
                        o4 = ((api.m6.n) o2).d();
                        o4 = bridge.Runtime.cast(o4, api.java.lang.Number.class);
                        i4 = ((api.java.lang.Number) o4).intValue();
                        ((api.androidx.core.app.NotificationManagerCompat) o3).cancel(i4);
                        o3 = ((api.P3.b) self).i;
                        ((api.java.util.HashMap) o3).remove(o2);
                        o3 = ((api.P3.b) self).h;
                        o2 = ((api.m6.n) o2).d();
                        ((api.java.util.HashMap) o3).remove(o2);
                        block = 7; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 5; continue;
                    }
                case 13:
                    try {
                        o1 = api.P3.b$c.$allocate();
                        ((api.P3.b$c) o1).$init(arg1);
                        ((api.P3.b) self).u(o1);
                        oA1 = api.m6.E.a;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 5; continue;
                    }
                case 14:
                    bridge.Runtime.unlock(o0);
                    return;
                case 15:
                    bridge.Runtime.unlock(o0);
                    throw (Throwable) oA1;
            }
        }
    }

    /** w()V */
    public static void w(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.P3.b) self).h;
                    bridge.Runtime.lock(o0);
                case 1:
                    try {
                        o1 = ((api.P3.b) self).h;
                        o1 = ((api.java.util.HashMap) o1).keySet();
                        o2 = "<get-keys>(...)";
                        api.kotlin.jvm.internal.p.e(o1, o2);
                        o1 = api.n6.q.Z0(o1);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 2:
                    bridge.Runtime.unlock(o0);
                    o0 = ((api.P3.b) self).c;
                    o2 = api.P3.b$k.$allocate();
                    ((api.P3.b$k) o2).$init(o1, self);
                    ((api.p2.O) o0).a(o2);
                    return;
                case 3:
                    o1 = caughtError;
                    bridge.Runtime.unlock(o0);
                    throw (Throwable) o1;
            }
        }
    }

    /** x(Landroidx/core/app/NotificationCompat$Builder;Landroid/content/Context;I)Landroidx/core/app/NotificationCompat$Builder; */
    public static Object x(Object self, Object arg1, Object arg2, int arg3) throws Throwable {
        Object o0 = null, o1 = null;
        int i1 = 0;
        o0 = api.android.content.Intent.$allocate();
        o1 = ((api.P3.b) self).q();
        ((api.android.content.Intent) o0).$init(o1);
        o1 = ((api.P3.b) self).r();
        o0 = ((api.android.content.Intent) o0).putExtra$2(o1, arg3);
        o1 = ((api.android.content.Context) arg2).getPackageName();
        o0 = ((api.android.content.Intent) o0).setPackage(o1);
        i1 = 0x40000000;
        i1 = api.A2.s.a(i1);
        arg2 = api.android.app.PendingIntent.getBroadcast(arg2, arg3, o0, i1);
        ((api.androidx.core.app.NotificationCompat$Builder) arg1).setDeleteIntent(arg2);
        return arg1;
    }

    /** y(Landroid/content/Context;)V */
    public static void y(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        o0 = "<set-?>";
        api.kotlin.jvm.internal.p.f(arg1, o0);
        ((api.P3.b) self).f = arg1;
        return;
    }
}
