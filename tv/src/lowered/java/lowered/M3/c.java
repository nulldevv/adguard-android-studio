package lowered.M3;

/** M3.c */
public final class c {
    /** LM3/c$a; */
    public static Object f;
    /** LF2/a; */
    public static Object g;
    /** LB6/a; */
    public Object a;
    /** LM3/a; */
    public Object b;
    /** Ljava/util/List; */
    public Object c;
    /** LM3/d; */
    public Object d;
    /** Ljava/util/ArrayList; */
    public Object e;

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i1 = 0;
        o0 = api.M3.c$a.$allocate();
        i1 = 0;
        o1 = null;
        ((api.M3.c$a) o0).$init(o1);
        api.M3.c.f = o0;
        o0 = api.F2.a.$allocate();
        o1 = api.F2.q.a;
        o2 = api.M3.c.class;
        o2 = api.kotlin.jvm.internal.G.b(o2);
        o1 = ((api.F2.q) o1).b(o2);
        ((api.F2.a) o0).$init(o1);
        api.M3.c.g = o0;
        return;
    }

    /** <init>(LB6/a;Ljava/util/List;LB6/a;)V */
    public static void initialize(Object self, Object arg1, Object arg2, Object arg3) throws Throwable {
        Object o0 = null;
        o0 = "getUserEntities";
        api.kotlin.jvm.internal.p.f(arg1, o0);
        o0 = "spaceSettingsList";
        api.kotlin.jvm.internal.p.f(arg2, o0);
        o0 = "chooseActiveSpaceId";
        api.kotlin.jvm.internal.p.f(arg3, o0);
        ((api.java.lang.Object) self).$init();
        ((api.M3.c) self).a = arg3;
        arg3 = api.M3.a.$allocate();
        ((api.M3.a) arg3).$init(arg1);
        ((api.M3.c) self).b = arg3;
        arg1 = ((api.M3.c) self).d(arg2);
        ((api.M3.c) self).c = arg1;
        arg1 = api.java.util.ArrayList.$allocate();
        ((api.java.util.ArrayList) arg1).$init();
        ((api.M3.c) self).e = arg1;
        return;
    }

    /** a(LM3/c;)LM3/d; */
    public static Object a(Object arg1) throws Throwable {
        arg1 = ((api.M3.c) arg1).d;
        return arg1;
    }

    /** b(LB6/a;)V */
    public static void b(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        o0 = "listener";
        api.kotlin.jvm.internal.p.f(arg1, o0);
        o0 = ((api.M3.c) self).e;
        ((api.java.util.ArrayList) o0).add(arg1);
        return;
    }

    /** c()Z */
    public static int c(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    bridge.Runtime.lock(self);
                case 1:
                    try {
                        o0 = api.M3.c.g;
                        o1 = api.M3.c$b.e;
                        ((api.F2.a) o0).v(o1);
                        o0 = ((api.M3.c) self).a;
                        o0 = ((api.B6.a) o0).invoke();
                        o0 = bridge.Runtime.cast(o0, api.M3.e.class);
                        o1 = ((api.M3.c) self).c;
                        o1 = ((api.java.lang.Iterable) o1).iterator();
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 5; continue;
                    }
                case 2:
                    try {
                        i2 = ((api.java.util.Iterator) o1).hasNext();
                        if (i2 == 0) { block = 6; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 5; continue;
                    }
                case 3:
                    try {
                        o2 = ((api.java.util.Iterator) o1).next();
                        o3 = o2;
                        o3 = bridge.Runtime.cast(o3, api.M3.d.class);
                        o3 = ((api.M3.d) o3).e();
                        i3 = api.kotlin.jvm.internal.p.a(o3, o0);
                        if (i3 == 0) { block = 2; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 5; continue;
                    }
                case 4:
                    try {
                        block = 7; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 5; continue;
                    }
                case 5:
                    try {
                        o0 = caughtError;
                        block = 20; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 5; continue;
                    }
                case 6:
                    try {
                        i2 = 0;
                        o2 = null;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 5; continue;
                    }
                case 7:
                    try {
                        o2 = bridge.Runtime.cast(o2, api.M3.d.class);
                        i0 = 0;
                        o0 = null;
                        if (o2 != null) { block = 10; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 5; continue;
                    }
                case 8:
                    try {
                        o1 = api.M3.c.g;
                        o2 = "Active recycler state not found by ID";
                        ((api.F2.a) o1).l(o2);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 5; continue;
                    }
                case 9:
                    bridge.Runtime.unlock(self);
                    return i0;
                case 10:
                    try {
                        o1 = ((api.M3.c) self).d;
                        i1 = api.kotlin.jvm.internal.p.a(o1, o2);
                        if (i1 != 0) { block = 16; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 5; continue;
                    }
                case 11:
                    try {
                        o1 = api.M3.c.g;
                        o3 = api.M3.c$c.$allocate();
                        ((api.M3.c$c) o3).$init(o2, self);
                        ((api.F2.a) o1).v(o3);
                        o1 = ((api.M3.c) self).d;
                        if (o1 == null) { block = 13; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 5; continue;
                    }
                case 12:
                    try {
                        ((api.M3.d) o1).f(i0);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 5; continue;
                    }
                case 13:
                    try {
                        ((api.M3.c) self).d = o2;
                        o1 = ((api.M3.c) self).e;
                        o1 = ((api.java.lang.Iterable) o1).iterator();
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 5; continue;
                    }
                case 14:
                    try {
                        i2 = ((api.java.util.Iterator) o1).hasNext();
                        if (i2 == 0) { block = 16; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 5; continue;
                    }
                case 15:
                    try {
                        o2 = ((api.java.util.Iterator) o1).next();
                        o2 = bridge.Runtime.cast(o2, api.B6.a.class);
                        ((api.B6.a) o2).invoke();
                        block = 14; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 5; continue;
                    }
                case 16:
                    try {
                        o1 = ((api.M3.c) self).d;
                        if (o1 == null) { block = 18; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 5; continue;
                    }
                case 17:
                    try {
                        i0 = ((api.M3.d) o1).c();
                        block = 19; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 5; continue;
                    }
                case 18:
                    try {
                        o1 = api.M3.c.g;
                        o2 = "Active recycler state doesn\'t exist, return false";
                        ((api.F2.a) o1).l(o2);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 5; continue;
                    }
                case 19:
                    bridge.Runtime.unlock(self);
                    return i0;
                case 20:
                    bridge.Runtime.unlock(self);
                    throw (Throwable) o0;
            }
        }
    }

    /** d(Ljava/util/List;)Ljava/util/List; */
    public static Object d(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null, o7 = null, o9 = null;
        int i1 = 0, i6 = 0, i8 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.java.util.ArrayList.$allocate();
                    i1 = 10;
                    i1 = api.n6.q.x(arg1, i1);
                    ((api.java.util.ArrayList) o0).$init(i1);
                    arg1 = ((api.java.lang.Iterable) arg1).iterator();
                case 1:
                    i1 = ((api.java.util.Iterator) arg1).hasNext();
                    if (i1 == 0) { block = 3; continue; }
                case 2:
                    o1 = ((api.java.util.Iterator) arg1).next();
                    o1 = bridge.Runtime.cast(o1, api.M3.g.class);
                    o9 = api.M3.d.$allocate();
                    o3 = ((api.M3.g) o1).b();
                    o4 = ((api.M3.g) o1).c();
                    o2 = ((api.M3.c) self).b;
                    o5 = ((api.M3.g) o1).d();
                    i6 = ((api.M3.g) o1).g();
                    o5 = ((api.M3.a) o2).i(o5, i6);
                    o6 = ((api.M3.g) o1).a();
                    o7 = ((api.M3.g) o1).f();
                    i8 = ((api.M3.g) o1).e();
                    o2 = o9;
                    ((api.M3.d) o2).$init(o3, o4, o5, o6, o7, i8);
                    ((api.java.util.Collection) o0).add(o9);
                    block = 1; continue;
                case 3:
                    return o0;
            }
        }
    }

    /** e()Ljava/util/List; */
    public static Object e(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    bridge.Runtime.lock(self);
                case 1:
                    try {
                        o0 = api.M3.c.g;
                        o1 = api.M3.c$d.e;
                        ((api.F2.a) o0).v(o1);
                        o1 = ((api.M3.c) self).d;
                        if (o1 == null) { block = 5; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 4; continue;
                    }
                case 2:
                    try {
                        o1 = ((api.M3.d) o1).d();
                        if (o1 == null) { block = 5; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 4; continue;
                    }
                case 3:
                    try {
                        block = 6; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 4; continue;
                    }
                case 4:
                    try {
                        o0 = caughtError;
                        block = 7; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 4; continue;
                    }
                case 5:
                    try {
                        o1 = api.n6.q.m();
                        o2 = "The active recycler state doesn\'t exist";
                        ((api.F2.a) o0).l(o2);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 4; continue;
                    }
                case 6:
                    bridge.Runtime.unlock(self);
                    return o1;
                case 7:
                    bridge.Runtime.unlock(self);
                    throw (Throwable) o0;
            }
        }
    }

    /** f()V */
    public static void f(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        int i1 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    bridge.Runtime.lock(self);
                case 1:
                    try {
                        o0 = ((api.M3.c) self).b;
                        ((api.M3.a) o0).l();
                        o0 = ((api.M3.c) self).c;
                        o0 = ((api.java.lang.Iterable) o0).iterator();
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 4; continue;
                    }
                case 2:
                    try {
                        i1 = ((api.java.util.Iterator) o0).hasNext();
                        if (i1 == 0) { block = 5; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 4; continue;
                    }
                case 3:
                    try {
                        o1 = ((api.java.util.Iterator) o0).next();
                        o1 = bridge.Runtime.cast(o1, api.M3.d.class);
                        ((api.M3.d) o1).g();
                        block = 2; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 4; continue;
                    }
                case 4:
                    try {
                        o0 = caughtError;
                        block = 7; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 4; continue;
                    }
                case 5:
                    try {
                        o0 = api.m6.E.a;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 4; continue;
                    }
                case 6:
                    bridge.Runtime.unlock(self);
                    return;
                case 7:
                    bridge.Runtime.unlock(self);
                    throw (Throwable) o0;
            }
        }
    }
}
