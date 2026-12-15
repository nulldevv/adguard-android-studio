package lowered.io.sentry;

/** Hint.java (io.sentry.C) */
public final class Hint {
    /** Ljava/util/Map; */
    public static Object g;
    /** Ljava/util/Map; */
    public Object a;
    /** Ljava/util/List; */
    public Object b;
    /** Lio/sentry/b; */
    public Object c;
    /** Lio/sentry/b; */
    public Object d;
    /** Lio/sentry/b; */
    public Object e;
    /** Lio/sentry/a1; */
    public Object f;

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        o0 = api.java.util.HashMap.$allocate();
        ((api.java.util.HashMap) o0).$init();
        api.io.sentry.Hint.g = o0;
        o1 = "boolean";
        o2 = api.java.lang.Boolean.class;
        ((api.java.util.Map) o0).put(o1, o2);
        o1 = "char";
        o2 = api.java.lang.Character.class;
        ((api.java.util.Map) o0).put(o1, o2);
        o1 = "byte";
        o2 = api.java.lang.Byte.class;
        ((api.java.util.Map) o0).put(o1, o2);
        o1 = "short";
        o2 = api.java.lang.Short.class;
        ((api.java.util.Map) o0).put(o1, o2);
        o1 = "int";
        o2 = api.java.lang.Integer.class;
        ((api.java.util.Map) o0).put(o1, o2);
        o1 = "long";
        o2 = api.java.lang.Long.class;
        ((api.java.util.Map) o0).put(o1, o2);
        o1 = "float";
        o2 = api.java.lang.Float.class;
        ((api.java.util.Map) o0).put(o1, o2);
        o1 = "double";
        o2 = api.java.lang.Double.class;
        ((api.java.util.Map) o0).put(o1, o2);
        return;
    }

    /** <init>()V */
    public static void initialize(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        ((api.java.lang.Object) self).$init();
        o0 = api.java.util.HashMap.$allocate();
        ((api.java.util.HashMap) o0).$init();
        ((api.io.sentry.Hint) self).a = o0;
        o0 = api.java.util.ArrayList.$allocate();
        ((api.java.util.ArrayList) o0).$init();
        ((api.io.sentry.Hint) self).b = o0;
        i0 = 0;
        o0 = null;
        ((api.io.sentry.Hint) self).c = o0;
        ((api.io.sentry.Hint) self).d = o0;
        ((api.io.sentry.Hint) self).e = o0;
        ((api.io.sentry.Hint) self).f = o0;
        return;
    }

    /** a(Ljava/util/List;)V */
    public static void a(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    if (arg1 == null) { block = 2; continue; }
                case 1:
                    o0 = ((api.io.sentry.Hint) self).b;
                    ((api.java.util.List) o0).addAll(arg1);
                case 2:
                    return;
            }
        }
    }

    /** b()V */
    public static void b(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i1 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    bridge.Runtime.lock(self);
                case 1:
                    try {
                        o0 = ((api.io.sentry.Hint) self).a;
                        o0 = ((api.java.util.Map) o0).entrySet();
                        o0 = ((api.java.util.Set) o0).iterator();
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 6; continue;
                    }
                case 2:
                    try {
                        i1 = ((api.java.util.Iterator) o0).hasNext();
                        if (i1 == 0) { block = 9; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 6; continue;
                    }
                case 3:
                    try {
                        o1 = ((api.java.util.Iterator) o0).next();
                        o1 = bridge.Runtime.cast(o1, api.java.util.Map$Entry.class);
                        o2 = ((api.java.util.Map$Entry) o1).getKey();
                        if (o2 == null) { block = 7; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 6; continue;
                    }
                case 4:
                    try {
                        o1 = ((api.java.util.Map$Entry) o1).getKey();
                        o1 = bridge.Runtime.cast(o1, api.java.lang.String.class);
                        o2 = "sentry:";
                        i1 = ((api.java.lang.String) o1).startsWith(o2);
                        if (i1 != 0) { block = 2; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 6; continue;
                    }
                case 5:
                    try {
                        block = 7; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 6; continue;
                    }
                case 6:
                    try {
                        o0 = caughtError;
                        block = 10; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 6; continue;
                    }
                case 7:
                    try {
                        ((api.java.util.Iterator) o0).remove();
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 6; continue;
                    }
                case 8:
                    block = 2; continue;
                case 9:
                    bridge.Runtime.unlock(self);
                    return;
                case 10:
                    bridge.Runtime.unlock(self);
                    throw (Throwable) o0;
            }
        }
    }

    /** c(Ljava/lang/String;)Ljava/lang/Object; */
    public static Object c(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    bridge.Runtime.lock(self);
                case 1:
                    try {
                        o0 = ((api.io.sentry.Hint) self).a;
                        arg1 = ((api.java.util.Map) o0).get(arg1);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 2:
                    bridge.Runtime.unlock(self);
                    return arg1;
                case 3:
                    arg1 = caughtError;
                    bridge.Runtime.unlock(self);
                    throw (Throwable) arg1;
            }
        }
    }

    /** d(Ljava/lang/String;Ljava/lang/Class;)Ljava/lang/Object; */
    public static Object d(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null;
        int i0 = 0, iA1 = 0, iA2 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    bridge.Runtime.lock(self);
                case 1:
                    try {
                        o0 = ((api.io.sentry.Hint) self).a;
                        arg1 = ((api.java.util.Map) o0).get(arg1);
                        i0 = ((api.java.lang.Class) arg2).isInstance(arg1);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 8; continue;
                    }
                case 2:
                    if (i0 == 0) { block = 4; continue; }
                case 3:
                    bridge.Runtime.unlock(self);
                    return arg1;
                case 4:
                    try {
                        iA2 = ((api.io.sentry.Hint) self).j(arg1, arg2);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 8; continue;
                    }
                case 5:
                    if (iA2 == 0) { block = 7; continue; }
                case 6:
                    bridge.Runtime.unlock(self);
                    return arg1;
                case 7:
                    bridge.Runtime.unlock(self);
                    iA1 = 0;
                    arg1 = null;
                    return arg1;
                case 8:
                    arg1 = caughtError;
                    bridge.Runtime.unlock(self);
                    throw (Throwable) arg1;
            }
        }
    }

    /** e()Ljava/util/List; */
    public static Object e(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = api.java.util.ArrayList.$allocate();
        o1 = ((api.io.sentry.Hint) self).b;
        ((api.java.util.ArrayList) o0).$init(o1);
        return o0;
    }

    /** f()Lio/sentry/a1; */
    public static Object f(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.io.sentry.Hint) self).f;
        return o0;
    }

    /** g()Lio/sentry/b; */
    public static Object g(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.io.sentry.Hint) self).c;
        return o0;
    }

    /** h()Lio/sentry/b; */
    public static Object h(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.io.sentry.Hint) self).e;
        return o0;
    }

    /** i()Lio/sentry/b; */
    public static Object i(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.io.sentry.Hint) self).d;
        return o0;
    }

    /** j(Ljava/lang/Object;Ljava/lang/Class;)Z */
    public static int j(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null;
        int iA1 = 0, iA2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.io.sentry.Hint.g;
                    o1 = ((api.java.lang.Class) arg2).getCanonicalName();
                    o0 = ((api.java.util.Map) o0).get(o1);
                    o0 = bridge.Runtime.cast(o0, api.java.lang.Class.class);
                    if (arg1 == null) { block = 5; continue; }
                case 1:
                    iA2 = ((api.java.lang.Class) arg2).isPrimitive();
                    if (iA2 == 0) { block = 5; continue; }
                case 2:
                    if (o0 == null) { block = 5; continue; }
                case 3:
                    iA1 = ((api.java.lang.Class) o0).isInstance(arg1);
                    if (iA1 == 0) { block = 5; continue; }
                case 4:
                    iA1 = 1;
                    block = 6; continue;
                case 5:
                    iA1 = 0;
                    arg1 = null;
                case 6:
                    return iA1;
            }
        }
    }

    /** k(Ljava/lang/String;Ljava/lang/Object;)V */
    public static void k(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    bridge.Runtime.lock(self);
                case 1:
                    try {
                        o0 = ((api.io.sentry.Hint) self).a;
                        ((api.java.util.Map) o0).put(arg1, arg2);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 2:
                    bridge.Runtime.unlock(self);
                    return;
                case 3:
                    arg1 = caughtError;
                    bridge.Runtime.unlock(self);
                    throw (Throwable) arg1;
            }
        }
    }

    /** l(Lio/sentry/a1;)V */
    public static void l(Object self, Object arg1) throws Throwable {
        ((api.io.sentry.Hint) self).f = arg1;
        return;
    }

    /** m(Lio/sentry/b;)V */
    public static void m(Object self, Object arg1) throws Throwable {
        ((api.io.sentry.Hint) self).c = arg1;
        return;
    }

    /** n(Lio/sentry/b;)V */
    public static void n(Object self, Object arg1) throws Throwable {
        ((api.io.sentry.Hint) self).e = arg1;
        return;
    }

    /** o(Lio/sentry/b;)V */
    public static void o(Object self, Object arg1) throws Throwable {
        ((api.io.sentry.Hint) self).d = arg1;
        return;
    }
}
