package lowered.io.sentry;

/** JsonObjectDeserializer.java (io.sentry.m0) */
public final class JsonObjectDeserializer {
    /** Ljava/util/ArrayList; */
    public Object a;

    /** <init>()V */
    public static void initialize(Object self) throws Throwable {
        Object o0 = null;
        ((api.java.lang.Object) self).$init();
        o0 = api.java.util.ArrayList.$allocate();
        ((api.java.util.ArrayList) o0).$init();
        ((api.io.sentry.JsonObjectDeserializer) self).a = o0;
        return;
    }

    /** a()Ljava/lang/Object; */
    public static Object a() throws Throwable {
        Object o0 = null;
        o0 = api.io.sentry.JsonObjectDeserializer.m();
        return o0;
    }

    /** b(Lio/sentry/n0;)Ljava/lang/Object; */
    public static Object b(Object arg1) throws Throwable {
        arg1 = api.io.sentry.JsonObjectDeserializer.l(arg1);
        return arg1;
    }

    /** c(Lio/sentry/m0;Lio/sentry/n0;)Ljava/lang/Object; */
    public static Object c(Object arg1, Object arg2) throws Throwable {
        arg1 = ((api.io.sentry.JsonObjectDeserializer) arg1).k(arg2);
        return arg1;
    }

    /** d(Lio/sentry/n0;)Ljava/lang/Object; */
    public static Object d(Object arg1) throws Throwable {
        arg1 = api.io.sentry.JsonObjectDeserializer.j(arg1);
        return arg1;
    }

    /** j(Lio/sentry/n0;)Ljava/lang/Object; */
    public static Object j(Object arg1) throws Throwable {
        arg1 = ((api.io.sentry.JsonObjectReader) arg1).s();
        return arg1;
    }

    /** l(Lio/sentry/n0;)Ljava/lang/Object; */
    public static Object l(Object arg1) throws Throwable {
        int iA0 = 0;
        iA0 = ((api.io.sentry.JsonObjectReader) arg1).p();
        arg1 = api.java.lang.Boolean.valueOf(iA0);
        return arg1;
    }

    /** m()Ljava/lang/Object; */
    public static Object m() throws Throwable {
        Object o0 = null;
        int i0 = 0;
        i0 = 0;
        o0 = null;
        return o0;
    }

    /** e(Lio/sentry/n0;)Ljava/lang/Object; */
    public static Object e(Object self, Object arg1) throws Throwable {
        int iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    ((api.io.sentry.JsonObjectDeserializer) self).o(arg1);
                    arg1 = ((api.io.sentry.JsonObjectDeserializer) self).f();
                    if (arg1 == null) { block = 2; continue; }
                case 1:
                    arg1 = ((api.io.sentry.JsonObjectDeserializer$c) arg1).getValue();
                    return arg1;
                case 2:
                    iA1 = 0;
                    arg1 = null;
                    return arg1;
            }
        }
    }

    /** f()Lio/sentry/m0$c; */
    public static Object f(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.io.sentry.JsonObjectDeserializer) self).a;
                    i0 = ((api.java.util.ArrayList) o0).isEmpty();
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    i0 = 0;
                    o0 = null;
                    return o0;
                case 2:
                    o0 = ((api.io.sentry.JsonObjectDeserializer) self).a;
                    i1 = ((api.java.util.ArrayList) o0).size();
                    i1 = i1 + -1;
                    o0 = ((api.java.util.ArrayList) o0).get(i1);
                    o0 = bridge.Runtime.cast(o0, api.io.sentry.JsonObjectDeserializer$c.class);
                    return o0;
            }
        }
    }

    /** g()Z */
    public static int g(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.io.sentry.JsonObjectDeserializer) self).i();
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    i0 = 1;
                    return i0;
                case 2:
                    o0 = ((api.io.sentry.JsonObjectDeserializer) self).f();
                    ((api.io.sentry.JsonObjectDeserializer) self).p();
                    o1 = ((api.io.sentry.JsonObjectDeserializer) self).f();
                    i1 = (o1 instanceof api.io.sentry.JsonObjectDeserializer$f ? 1 : 0);
                    if (i1 == 0) { block = 7; continue; }
                case 3:
                    o1 = ((api.io.sentry.JsonObjectDeserializer) self).f();
                    o1 = bridge.Runtime.cast(o1, api.io.sentry.JsonObjectDeserializer$f.class);
                    ((api.io.sentry.JsonObjectDeserializer) self).p();
                    o2 = ((api.io.sentry.JsonObjectDeserializer) self).f();
                    o2 = bridge.Runtime.cast(o2, api.io.sentry.JsonObjectDeserializer$e.class);
                    if (o1 == null) { block = 11; continue; }
                case 4:
                    if (o0 == null) { block = 11; continue; }
                case 5:
                    if (o2 == null) { block = 11; continue; }
                case 6:
                    o2 = ((api.io.sentry.JsonObjectDeserializer$e) o2).a;
                    o1 = ((api.io.sentry.JsonObjectDeserializer$f) o1).a;
                    o0 = ((api.io.sentry.JsonObjectDeserializer$c) o0).getValue();
                    ((api.java.util.HashMap) o2).put(o1, o0);
                    block = 11; continue;
                case 7:
                    o1 = ((api.io.sentry.JsonObjectDeserializer) self).f();
                    i1 = (o1 instanceof api.io.sentry.JsonObjectDeserializer$d ? 1 : 0);
                    if (i1 == 0) { block = 11; continue; }
                case 8:
                    o1 = ((api.io.sentry.JsonObjectDeserializer) self).f();
                    o1 = bridge.Runtime.cast(o1, api.io.sentry.JsonObjectDeserializer$d.class);
                    if (o0 == null) { block = 11; continue; }
                case 9:
                    if (o1 == null) { block = 11; continue; }
                case 10:
                    o1 = ((api.io.sentry.JsonObjectDeserializer$d) o1).a;
                    o0 = ((api.io.sentry.JsonObjectDeserializer$c) o0).getValue();
                    ((api.java.util.ArrayList) o1).add(o0);
                case 11:
                    i0 = 0;
                    o0 = null;
                    return i0;
            }
        }
    }

    /** h(Lio/sentry/m0$b;)Z */
    public static int h(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    arg1 = ((api.io.sentry.JsonObjectDeserializer$b) arg1).a();
                    o0 = ((api.io.sentry.JsonObjectDeserializer) self).f();
                    if (o0 != null) { block = 3; continue; }
                case 1:
                    if (arg1 == null) { block = 3; continue; }
                case 2:
                    o0 = api.io.sentry.JsonObjectDeserializer$g.$allocate();
                    ((api.io.sentry.JsonObjectDeserializer$g) o0).$init(arg1);
                    ((api.io.sentry.JsonObjectDeserializer) self).q(o0);
                    iA1 = 1;
                    return iA1;
                case 3:
                    o0 = ((api.io.sentry.JsonObjectDeserializer) self).f();
                    i0 = (o0 instanceof api.io.sentry.JsonObjectDeserializer$f ? 1 : 0);
                    if (i0 == 0) { block = 5; continue; }
                case 4:
                    o0 = ((api.io.sentry.JsonObjectDeserializer) self).f();
                    o0 = bridge.Runtime.cast(o0, api.io.sentry.JsonObjectDeserializer$f.class);
                    ((api.io.sentry.JsonObjectDeserializer) self).p();
                    o1 = ((api.io.sentry.JsonObjectDeserializer) self).f();
                    o1 = bridge.Runtime.cast(o1, api.io.sentry.JsonObjectDeserializer$e.class);
                    o1 = ((api.io.sentry.JsonObjectDeserializer$e) o1).a;
                    o0 = ((api.io.sentry.JsonObjectDeserializer$f) o0).a;
                    ((api.java.util.HashMap) o1).put(o0, arg1);
                    block = 7; continue;
                case 5:
                    o0 = ((api.io.sentry.JsonObjectDeserializer) self).f();
                    i0 = (o0 instanceof api.io.sentry.JsonObjectDeserializer$d ? 1 : 0);
                    if (i0 == 0) { block = 7; continue; }
                case 6:
                    o0 = ((api.io.sentry.JsonObjectDeserializer) self).f();
                    o0 = bridge.Runtime.cast(o0, api.io.sentry.JsonObjectDeserializer$d.class);
                    o0 = ((api.io.sentry.JsonObjectDeserializer$d) o0).a;
                    ((api.java.util.ArrayList) o0).add(arg1);
                case 7:
                    iA1 = 0;
                    arg1 = null;
                    return iA1;
            }
        }
    }

    /** i()Z */
    public static int i(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.io.sentry.JsonObjectDeserializer) self).a;
                    i0 = ((api.java.util.ArrayList) o0).size();
                    i1 = 1;
                    if (i0 != i1) { block = 2; continue; }
                case 1:
                    block = 3; continue;
                case 2:
                    i1 = 0;
                    o1 = null;
                case 3:
                    return i1;
            }
        }
    }

    /** k(Lio/sentry/n0;)Ljava/lang/Object; */
    public static Object k(Object self, Object arg1) throws Throwable {
        arg1 = ((api.io.sentry.JsonObjectDeserializer) self).n(arg1);
        return arg1;
    }

    /** n(Lio/sentry/n0;)Ljava/lang/Object; */
    public static Object n(Object self, Object arg1) throws Throwable {
        int i0 = 0;
        long l0 = 0L;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    try {
                        i0 = ((api.io.sentry.JsonObjectReader) arg1).e0();
                        arg1 = api.java.lang.Integer.valueOf(i0);
                    } catch (caught.api.java.lang.Exception error) {
                        caughtError = error;
                        block = 2; continue;
                    }
                case 1:
                    return arg1;
                case 2:
                    try {
                        l0 = Double.doubleToRawLongBits(((api.io.sentry.JsonObjectReader) arg1).O());
                        arg1 = api.java.lang.Double.valueOf(Double.longBitsToDouble(l0));
                    } catch (caught.api.java.lang.Exception error) {
                        caughtError = error;
                        block = 4; continue;
                    }
                case 3:
                    return arg1;
                case 4:
                    l0 = ((api.io.sentry.JsonObjectReader) arg1).B0();
                    arg1 = api.java.lang.Long.valueOf(l0);
                    return arg1;
            }
        }
    }

    /** o(Lio/sentry/n0;)V */
    public static void o(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.io.sentry.JsonObjectDeserializer$a.a;
                    o1 = ((api.io.sentry.JsonObjectReader) arg1).peek();
                    i1 = ((api.java.lang.Enum) o1).ordinal();
                    i0 = ((int[]) o0)[i1];
                    i1 = 0;
                    o1 = null;
                    switch (i0) {
                        case 1: block = 12; continue;
                        case 2: block = 9; continue;
                        case 3: block = 8; continue;
                        case 4: block = 7; continue;
                        case 5: block = 6; continue;
                        case 6: block = 5; continue;
                        case 7: block = 4; continue;
                        case 8: block = 3; continue;
                        case 9: block = 2; continue;
                        case 10: block = 14; continue;
                    }
                case 1:
                    block = 13; continue;
                case 2:
                    ((api.io.sentry.JsonObjectReader) arg1).v();
                    o0 = api.io.sentry.l0.$allocate();
                    ((api.io.sentry.l0) o0).$init();
                    i0 = ((api.io.sentry.JsonObjectDeserializer) self).h(o0);
                    block = 10; continue;
                case 3:
                    o0 = api.io.sentry.k0.$allocate();
                    ((api.io.sentry.k0) o0).$init(arg1);
                    i0 = ((api.io.sentry.JsonObjectDeserializer) self).h(o0);
                    block = 10; continue;
                case 4:
                    o0 = api.io.sentry.j0.$allocate();
                    ((api.io.sentry.j0) o0).$init(self, arg1);
                    i0 = ((api.io.sentry.JsonObjectDeserializer) self).h(o0);
                    block = 10; continue;
                case 5:
                    o0 = api.io.sentry.i0.$allocate();
                    ((api.io.sentry.i0) o0).$init(arg1);
                    i0 = ((api.io.sentry.JsonObjectDeserializer) self).h(o0);
                    block = 10; continue;
                case 6:
                    o0 = api.io.sentry.JsonObjectDeserializer$f.$allocate();
                    o1 = ((api.io.sentry.JsonObjectReader) arg1).a0();
                    ((api.io.sentry.JsonObjectDeserializer$f) o0).$init(o1);
                    ((api.io.sentry.JsonObjectDeserializer) self).q(o0);
                    block = 13; continue;
                case 7:
                    ((api.io.sentry.JsonObjectReader) arg1).k();
                    i0 = ((api.io.sentry.JsonObjectDeserializer) self).g();
                    block = 10; continue;
                case 8:
                    ((api.io.sentry.JsonObjectReader) arg1).m();
                    o0 = api.io.sentry.JsonObjectDeserializer$e.$allocate();
                    ((api.io.sentry.JsonObjectDeserializer$e) o0).$init(o1);
                    ((api.io.sentry.JsonObjectDeserializer) self).q(o0);
                    block = 13; continue;
                case 9:
                    ((api.io.sentry.JsonObjectReader) arg1).i();
                    i0 = ((api.io.sentry.JsonObjectDeserializer) self).g();
                case 10:
                    if (i0 != 0) { block = 14; continue; }
                case 11:
                    block = 13; continue;
                case 12:
                    ((api.io.sentry.JsonObjectReader) arg1).f();
                    o0 = api.io.sentry.JsonObjectDeserializer$d.$allocate();
                    ((api.io.sentry.JsonObjectDeserializer$d) o0).$init(o1);
                    ((api.io.sentry.JsonObjectDeserializer) self).q(o0);
                case 13:
                    ((api.io.sentry.JsonObjectDeserializer) self).o(arg1);
                case 14:
                    return;
            }
        }
    }

    /** p()V */
    public static void p(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.io.sentry.JsonObjectDeserializer) self).a;
                    i0 = ((api.java.util.ArrayList) o0).isEmpty();
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    return;
                case 2:
                    o0 = ((api.io.sentry.JsonObjectDeserializer) self).a;
                    i1 = ((api.java.util.ArrayList) o0).size();
                    i1 = i1 + -1;
                    ((api.java.util.ArrayList) o0).remove(i1);
                    return;
            }
        }
    }

    /** q(Lio/sentry/m0$c;)V */
    public static void q(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        o0 = ((api.io.sentry.JsonObjectDeserializer) self).a;
        ((api.java.util.ArrayList) o0).add(arg1);
        return;
    }
}
