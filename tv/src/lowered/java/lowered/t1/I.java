package lowered.t1;

/** t1.I */
public final class I {
    /** Lt1/I$a; */
    public static Object h;
    /** LF2/n; */
    public static Object i;
    /** Lr3/b; */
    public Object a;
    /** La3/c; */
    public Object b;
    /** Ljava/util/HashMap; */
    public Object c;
    /** Ljava/lang/Object; */
    public Object d;
    /** Ljava/lang/Object; */
    public Object e;
    /** Ljava/lang/Integer; */
    public Object f;
    /** Ljava/lang/Integer; */
    public Object g;

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        Object o0 = null, o1 = null;
        int i1 = 0;
        o0 = api.t1.I$a.$allocate();
        i1 = 0;
        o1 = null;
        ((api.t1.I$a) o0).$init(o1);
        api.t1.I.h = o0;
        o0 = api.F2.q.a;
        o1 = api.t1.F.class;
        o1 = api.kotlin.jvm.internal.G.b(o1);
        o0 = ((api.F2.q) o0).b(o1);
        api.t1.I.i = o0;
        return;
    }

    /** <init>(Lr3/b;La3/c;)V */
    public static void initialize(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null;
        o0 = "prefsAdapter";
        api.kotlin.jvm.internal.p.f(arg1, o0);
        o0 = "jsonSerializer";
        api.kotlin.jvm.internal.p.f(arg2, o0);
        ((api.java.lang.Object) self).$init();
        ((api.t1.I) self).a = arg1;
        ((api.t1.I) self).b = arg2;
        arg1 = api.java.util.HashMap.$allocate();
        ((api.java.util.HashMap) arg1).$init();
        ((api.t1.I) self).c = arg1;
        arg1 = api.java.lang.Object.$allocate();
        ((api.java.lang.Object) arg1).$init();
        ((api.t1.I) self).d = arg1;
        arg1 = api.java.lang.Object.$allocate();
        ((api.java.lang.Object) arg1).$init();
        ((api.t1.I) self).e = arg1;
        return;
    }

    /** j(Lkotlin/jvm/functions/Function2;Ljava/lang/Object;Ljava/lang/Object;)V */
    public static void j(Object arg1, Object arg2, Object arg3) throws Throwable {
        api.t1.I.r(arg1, arg2, arg3);
        return;
    }

    /** k(Lkotlin/jvm/functions/Function2;Ljava/lang/Object;Ljava/lang/Object;)V */
    public static void k(Object arg1, Object arg2, Object arg3) throws Throwable {
        api.t1.I.s(arg1, arg2, arg3);
        return;
    }

    /** l(Lt1/I;)La3/c; */
    public static Object l(Object arg1) throws Throwable {
        arg1 = ((api.t1.I) arg1).b;
        return arg1;
    }

    /** m(Lt1/I;)Lr3/b; */
    public static Object m(Object arg1) throws Throwable {
        arg1 = ((api.t1.I) arg1).a;
        return arg1;
    }

    /** n(Lt1/I;)Ljava/util/HashMap; */
    public static Object n(Object arg1) throws Throwable {
        arg1 = ((api.t1.I) arg1).c;
        return arg1;
    }

    /** r(Lkotlin/jvm/functions/Function2;Ljava/lang/Object;Ljava/lang/Object;)V */
    public static void r(Object arg1, Object arg2, Object arg3) throws Throwable {
        Object o0 = null;
        o0 = "$tmp0";
        api.kotlin.jvm.internal.p.f(arg1, o0);
        ((api.kotlin.jvm.functions.Function2) arg1).invoke(arg2, arg3);
        return;
    }

    /** s(Lkotlin/jvm/functions/Function2;Ljava/lang/Object;Ljava/lang/Object;)V */
    public static void s(Object arg1, Object arg2, Object arg3) throws Throwable {
        Object o0 = null;
        o0 = "$tmp0";
        api.kotlin.jvm.internal.p.f(arg1, o0);
        ((api.kotlin.jvm.functions.Function2) arg1).invoke(arg2, arg3);
        return;
    }

    /** a()Ljava/util/Map; */
    public static Object a(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null;
        int i3 = 0, i4 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.t1.I) self).d;
                    bridge.Runtime.lock(o0);
                case 1:
                    try {
                        o1 = ((api.t1.I) self).p();
                        o2 = api.java.util.LinkedHashMap.$allocate();
                        i3 = 10;
                        i3 = api.n6.q.x(o1, i3);
                        i3 = api.n6.L.d(i3);
                        i4 = 16;
                        i3 = api.H6.l.c(i3, i4);
                        ((api.java.util.LinkedHashMap) o2).$init(i3);
                        o1 = ((api.java.lang.Iterable) o1).iterator();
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
                        o4 = o3;
                        o4 = bridge.Runtime.cast(o4, api.java.lang.Number.class);
                        i4 = ((api.java.lang.Number) o4).intValue();
                        o4 = ((api.t1.I) self).o(i4);
                        ((api.java.util.Map) o2).put(o3, o4);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 5; continue;
                    }
                case 4:
                    block = 2; continue;
                case 5:
                    o1 = caughtError;
                    block = 7; continue;
                case 6:
                    bridge.Runtime.unlock(o0);
                    return o2;
                case 7:
                    bridge.Runtime.unlock(o0);
                    throw (Throwable) o1;
            }
        }
    }

    /** b(Ljava/util/Map;)V */
    public static void b(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "newLocalizations";
                    api.kotlin.jvm.internal.p.f(arg1, o0);
                    o0 = ((api.t1.I) self).e;
                    bridge.Runtime.lock(o0);
                case 1:
                    try {
                        o1 = api.t1.I$e.$allocate();
                        ((api.t1.I$e) o1).$init(self);
                        o2 = api.t1.H.$allocate();
                        ((api.t1.H) o2).$init(o1);
                        ((api.java.util.Map) arg1).forEach(o2);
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

    /** c()Ljava/util/Map; */
    public static Object c(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null;
        int i3 = 0, i4 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.t1.I) self).e;
                    bridge.Runtime.lock(o0);
                case 1:
                    try {
                        o1 = ((api.t1.I) self).q();
                        o2 = api.java.util.LinkedHashMap.$allocate();
                        i3 = 10;
                        i3 = api.n6.q.x(o1, i3);
                        i3 = api.n6.L.d(i3);
                        i4 = 16;
                        i3 = api.H6.l.c(i3, i4);
                        ((api.java.util.LinkedHashMap) o2).$init(i3);
                        o1 = ((api.java.lang.Iterable) o1).iterator();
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
                        o4 = o3;
                        o4 = bridge.Runtime.cast(o4, api.java.lang.Number.class);
                        i4 = ((api.java.lang.Number) o4).intValue();
                        o4 = ((api.t1.I) self).o(i4);
                        ((api.java.util.Map) o2).put(o3, o4);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 5; continue;
                    }
                case 4:
                    block = 2; continue;
                case 5:
                    o1 = caughtError;
                    block = 7; continue;
                case 6:
                    bridge.Runtime.unlock(o0);
                    return o2;
                case 7:
                    bridge.Runtime.unlock(o0);
                    throw (Throwable) o1;
            }
        }
    }

    /** d(Ljava/lang/Integer;)V */
    public static void d(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = ((api.t1.I) self).a;
        o1 = api.o1.p.DnsLocalizationUpdateCounter;
        ((api.r3.b) o0).n(o1, arg1);
        return;
    }

    /** e(Ljava/util/Map;)V */
    public static void e(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "newLocalizations";
                    api.kotlin.jvm.internal.p.f(arg1, o0);
                    o0 = ((api.t1.I) self).e;
                    bridge.Runtime.lock(o0);
                case 1:
                    try {
                        o1 = api.t1.I$c.$allocate();
                        ((api.t1.I$c) o1).$init(self);
                        o2 = api.t1.G.$allocate();
                        ((api.t1.G) o2).$init(o1);
                        ((api.java.util.Map) arg1).forEach(o2);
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

    /** f()Ljava/lang/Integer; */
    public static Object f(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        o0 = ((api.t1.I) self).a;
        o1 = api.o1.p.DnsLocalizationUpdateCounter;
        o2 = ((api.t1.I) self).g;
        o0 = ((api.r3.b) o0).p(o1, o2);
        return o0;
    }

    /** g()Ljava/lang/Integer; */
    public static Object g(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        o0 = ((api.t1.I) self).a;
        o1 = api.o1.p.LocalizationUpdateCounter;
        o2 = ((api.t1.I) self).f;
        o0 = ((api.r3.b) o0).p(o1, o2);
        return o0;
    }

    /** h(Ljava/util/Map;)V */
    public static void h(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null, o7 = null, o8 = null, o9 = null, o11 = null;
        int i1 = 0, i2 = 0, i4 = 0, i9 = 0, i10 = 0, i11 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "newLocalizations";
                    api.kotlin.jvm.internal.p.f(arg1, o0);
                    o0 = ((api.t1.I) self).d;
                    bridge.Runtime.lock(o0);
                case 1:
                    try {
                        arg1 = ((api.java.util.Map) arg1).entrySet();
                        arg1 = ((api.java.util.Set) arg1).iterator();
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 6; continue;
                    }
                case 2:
                    try {
                        i1 = ((api.java.util.Iterator) arg1).hasNext();
                        if (i1 == 0) { block = 8; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 6; continue;
                    }
                case 3:
                    try {
                        o1 = ((api.java.util.Iterator) arg1).next();
                        o1 = bridge.Runtime.cast(o1, api.java.util.Map$Entry.class);
                        o2 = ((api.java.util.Map$Entry) o1).getKey();
                        o2 = bridge.Runtime.cast(o2, api.java.lang.Number.class);
                        i2 = ((api.java.lang.Number) o2).intValue();
                        o1 = ((api.java.util.Map$Entry) o1).getValue();
                        o1 = bridge.Runtime.cast(o1, api.java.util.Map.class);
                        o3 = api.java.util.LinkedHashMap.$allocate();
                        i4 = ((api.java.util.Map) o1).size();
                        i4 = api.n6.L.d(i4);
                        ((api.java.util.LinkedHashMap) o3).$init(i4);
                        o1 = ((api.java.util.Map) o1).entrySet();
                        o1 = ((api.java.lang.Iterable) o1).iterator();
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 6; continue;
                    }
                case 4:
                    try {
                        i4 = ((api.java.util.Iterator) o1).hasNext();
                        if (i4 == 0) { block = 7; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 6; continue;
                    }
                case 5:
                    try {
                        o4 = ((api.java.util.Iterator) o1).next();
                        o5 = o4;
                        o5 = bridge.Runtime.cast(o5, api.java.util.Map$Entry.class);
                        o5 = ((api.java.util.Map$Entry) o5).getKey();
                        o6 = o5;
                        o6 = bridge.Runtime.cast(o6, api.java.lang.String.class);
                        o7 = "_";
                        o8 = "-";
                        i10 = 4;
                        i11 = 0;
                        o11 = null;
                        i9 = 0;
                        o9 = null;
                        o5 = api.V7.o.E(o6, o7, o8, i9, i10, o11);
                        o4 = bridge.Runtime.cast(o4, api.java.util.Map$Entry.class);
                        o4 = ((api.java.util.Map$Entry) o4).getValue();
                        ((api.java.util.Map) o3).put(o5, o4);
                        block = 4; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 6; continue;
                    }
                case 6:
                    try {
                        arg1 = caughtError;
                        block = 10; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 6; continue;
                    }
                case 7:
                    try {
                        o1 = api.o1.h.$allocate();
                        ((api.o1.h) o1).$init(i2);
                        o2 = ((api.t1.I) self).a;
                        o4 = api.t1.I$d.$allocate();
                        ((api.t1.I$d) o4).$init(self);
                        ((api.r3.b) o2).s(o1, o3, o4);
                        o2 = ((api.t1.I) self).c;
                        o1 = ((api.o1.h) o1).getValue();
                        ((api.java.util.Map) o2).put(o1, o3);
                        block = 2; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 6; continue;
                    }
                case 8:
                    try {
                        arg1 = api.m6.E.a;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 6; continue;
                    }
                case 9:
                    bridge.Runtime.unlock(o0);
                    return;
                case 10:
                    bridge.Runtime.unlock(o0);
                    throw (Throwable) arg1;
            }
        }
    }

    /** i(Ljava/lang/Integer;)V */
    public static void i(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = ((api.t1.I) self).a;
        o1 = api.o1.p.LocalizationUpdateCounter;
        ((api.r3.b) o0).n(o1, arg1);
        return;
    }

    /** o(I)Ljava/util/Map; */
    public static Object o(Object self, int arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, oA1 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.o1.h.$allocate();
                    ((api.o1.h) o0).$init(arg1);
                    oA1 = ((api.t1.I) self).a;
                    o1 = ((api.t1.I) self).c;
                    o2 = ((api.o1.h) o0).getValue();
                    o1 = ((api.java.util.HashMap) o1).get(o2);
                    o2 = api.t1.I$b.$allocate();
                    ((api.t1.I$b) o2).$init(self);
                    oA1 = ((api.r3.b) oA1).o(o0, o1, o2);
                    oA1 = bridge.Runtime.cast(oA1, api.java.util.Map.class);
                    if (oA1 == null) { block = 2; continue; }
                case 1:
                    o1 = ((api.t1.I) self).c;
                    o0 = ((api.o1.h) o0).getValue();
                    ((api.java.util.Map) o1).put(o0, oA1);
                    block = 3; continue;
                case 2:
                    arg1 = 0;
                    oA1 = null;
                case 3:
                    return oA1;
            }
        }
    }

    /** p()Ljava/util/List; */
    public static Object p(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o4 = null, o5 = null, o6 = null, o7 = null;
        int i2 = 0, i3 = 0, i5 = 0, i7 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.t1.I) self).a;
                    o0 = ((api.r3.b) o0).l();
                    o1 = api.java.util.ArrayList.$allocate();
                    ((api.java.util.ArrayList) o1).$init();
                    o0 = ((api.java.lang.Iterable) o0).iterator();
                case 1:
                    i2 = ((api.java.util.Iterator) o0).hasNext();
                    i3 = 2;
                    o4 = "filter_";
                    i5 = 0;
                    o5 = null;
                    if (i2 == 0) { block = 4; continue; }
                case 2:
                    o2 = ((api.java.util.Iterator) o0).next();
                    o6 = o2;
                    o6 = bridge.Runtime.cast(o6, api.h3.c.class);
                    o6 = ((api.h3.c) o6).getValue();
                    i7 = 0;
                    o7 = null;
                    i3 = api.V7.o.K(o6, o4, i7, i3, o5);
                    if (i3 == 0) { block = 1; continue; }
                case 3:
                    ((api.java.util.Collection) o1).add(o2);
                    block = 1; continue;
                case 4:
                    o0 = api.java.util.ArrayList.$allocate();
                    ((api.java.util.ArrayList) o0).$init();
                    o1 = ((api.java.lang.Iterable) o1).iterator();
                case 5:
                    i2 = ((api.java.util.Iterator) o1).hasNext();
                    if (i2 == 0) { block = 8; continue; }
                case 6:
                    o2 = ((api.java.util.Iterator) o1).next();
                    o2 = bridge.Runtime.cast(o2, api.h3.c.class);
                    o2 = ((api.h3.c) o2).getValue();
                    o2 = api.V7.o.Q0(o2, o4, o5, i3, o5);
                    o2 = api.V7.o.m(o2);
                    if (o2 == null) { block = 5; continue; }
                case 7:
                    ((api.java.util.Collection) o0).add(o2);
                    block = 5; continue;
                case 8:
                    return o0;
            }
        }
    }

    /** q()Ljava/util/List; */
    public static Object q(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o4 = null, o5 = null, o6 = null, o7 = null;
        int i2 = 0, i3 = 0, i5 = 0, i7 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.t1.I) self).a;
                    o0 = ((api.r3.b) o0).l();
                    o1 = api.java.util.ArrayList.$allocate();
                    ((api.java.util.ArrayList) o1).$init();
                    o0 = ((api.java.lang.Iterable) o0).iterator();
                case 1:
                    i2 = ((api.java.util.Iterator) o0).hasNext();
                    i3 = 2;
                    o4 = "tag_";
                    i5 = 0;
                    o5 = null;
                    if (i2 == 0) { block = 4; continue; }
                case 2:
                    o2 = ((api.java.util.Iterator) o0).next();
                    o6 = o2;
                    o6 = bridge.Runtime.cast(o6, api.h3.c.class);
                    o6 = ((api.h3.c) o6).getValue();
                    i7 = 0;
                    o7 = null;
                    i3 = api.V7.o.K(o6, o4, i7, i3, o5);
                    if (i3 == 0) { block = 1; continue; }
                case 3:
                    ((api.java.util.Collection) o1).add(o2);
                    block = 1; continue;
                case 4:
                    o0 = api.java.util.ArrayList.$allocate();
                    ((api.java.util.ArrayList) o0).$init();
                    o1 = ((api.java.lang.Iterable) o1).iterator();
                case 5:
                    i2 = ((api.java.util.Iterator) o1).hasNext();
                    if (i2 == 0) { block = 8; continue; }
                case 6:
                    o2 = ((api.java.util.Iterator) o1).next();
                    o2 = bridge.Runtime.cast(o2, api.h3.c.class);
                    o2 = ((api.h3.c) o2).getValue();
                    o2 = api.V7.o.Q0(o2, o4, o5, i3, o5);
                    o2 = api.V7.o.m(o2);
                    if (o2 == null) { block = 5; continue; }
                case 7:
                    ((api.java.util.Collection) o0).add(o2);
                    block = 5; continue;
                case 8:
                    return o0;
            }
        }
    }
}
