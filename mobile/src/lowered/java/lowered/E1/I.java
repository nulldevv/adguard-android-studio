package lowered.E1;

/** E1.I */
public final class I {
    /** LE1/I$a; */
    public static Object h;
    /** LC3/n; */
    public static Object i;
    /** Lo4/b; */
    public Object a;
    /** LX3/c; */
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
        o0 = api.E1.I$a.$allocate();
        i1 = 0;
        o1 = null;
        ((api.E1.I$a) o0).$init(o1);
        api.E1.I.h = o0;
        o0 = api.C3.q.a;
        o1 = api.E1.F.class;
        o1 = api.kotlin.jvm.internal.H.b(o1);
        o0 = ((api.C3.q) o0).b(o1);
        api.E1.I.i = o0;
        return;
    }

    /** <init>(Lo4/b;LX3/c;)V */
    public static void initialize(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null;
        o0 = "prefsAdapter";
        api.kotlin.jvm.internal.p.g(arg1, o0);
        o0 = "jsonSerializer";
        api.kotlin.jvm.internal.p.g(arg2, o0);
        ((api.java.lang.Object) self).$init();
        ((api.E1.I) self).a = arg1;
        ((api.E1.I) self).b = arg2;
        arg1 = api.java.util.HashMap.$allocate();
        ((api.java.util.HashMap) arg1).$init();
        ((api.E1.I) self).c = arg1;
        arg1 = api.java.lang.Object.$allocate();
        ((api.java.lang.Object) arg1).$init();
        ((api.E1.I) self).d = arg1;
        arg1 = api.java.lang.Object.$allocate();
        ((api.java.lang.Object) arg1).$init();
        ((api.E1.I) self).e = arg1;
        return;
    }

    /** a(Lkotlin/jvm/functions/Function2;Ljava/lang/Object;Ljava/lang/Object;)V */
    public static void a(Object arg1, Object arg2, Object arg3) throws Throwable {
        api.E1.I.h(arg1, arg2, arg3);
        return;
    }

    /** b(Lkotlin/jvm/functions/Function2;Ljava/lang/Object;Ljava/lang/Object;)V */
    public static void b(Object arg1, Object arg2, Object arg3) throws Throwable {
        api.E1.I.i(arg1, arg2, arg3);
        return;
    }

    /** c(LE1/I;)LX3/c; */
    public static Object c(Object arg1) throws Throwable {
        arg1 = ((api.E1.I) arg1).b;
        return arg1;
    }

    /** d(LE1/I;)Lo4/b; */
    public static Object d(Object arg1) throws Throwable {
        arg1 = ((api.E1.I) arg1).a;
        return arg1;
    }

    /** e(LE1/I;)Ljava/util/HashMap; */
    public static Object e(Object arg1) throws Throwable {
        arg1 = ((api.E1.I) arg1).c;
        return arg1;
    }

    /** h(Lkotlin/jvm/functions/Function2;Ljava/lang/Object;Ljava/lang/Object;)V */
    public static void h(Object arg1, Object arg2, Object arg3) throws Throwable {
        Object o0 = null;
        o0 = "$tmp0";
        api.kotlin.jvm.internal.p.g(arg1, o0);
        ((api.kotlin.jvm.functions.Function2) arg1).invoke(arg2, arg3);
        return;
    }

    /** i(Lkotlin/jvm/functions/Function2;Ljava/lang/Object;Ljava/lang/Object;)V */
    public static void i(Object arg1, Object arg2, Object arg3) throws Throwable {
        Object o0 = null;
        o0 = "$tmp0";
        api.kotlin.jvm.internal.p.g(arg1, o0);
        ((api.kotlin.jvm.functions.Function2) arg1).invoke(arg2, arg3);
        return;
    }

    /** P0(I)Ljava/util/Map; */
    public static Object P0(Object self, int arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, oA1 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.z1.h.$allocate();
                    ((api.z1.h) o0).$init(arg1);
                    oA1 = ((api.E1.I) self).a;
                    o1 = ((api.E1.I) self).c;
                    o2 = ((api.z1.h) o0).getValue();
                    o1 = ((api.java.util.HashMap) o1).get(o2);
                    o2 = api.E1.I$c.$allocate();
                    ((api.E1.I$c) o2).$init(self);
                    oA1 = ((api.o4.b) oA1).c(o0, o1, o2);
                    oA1 = bridge.Runtime.cast(oA1, api.java.util.Map.class);
                    if (oA1 == null) { block = 2; continue; }
                case 1:
                    o1 = ((api.E1.I) self).c;
                    o0 = ((api.z1.h) o0).getValue();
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

    /** W2(I)Ljava/util/Map; */
    public static Object W2(Object self, int arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, oA1 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.z1.f.$allocate();
                    ((api.z1.f) o0).$init(arg1);
                    oA1 = ((api.E1.I) self).a;
                    o1 = ((api.E1.I) self).c;
                    o2 = ((api.z1.f) o0).getValue();
                    o1 = ((api.java.util.HashMap) o1).get(o2);
                    o2 = api.E1.I$b.$allocate();
                    ((api.E1.I$b) o2).$init(self);
                    oA1 = ((api.o4.b) oA1).c(o0, o1, o2);
                    oA1 = bridge.Runtime.cast(oA1, api.java.util.Map.class);
                    if (oA1 == null) { block = 2; continue; }
                case 1:
                    o1 = ((api.E1.I) self).c;
                    o0 = ((api.z1.f) o0).getValue();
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

    /** X2()Ljava/util/Map; */
    public static Object X2(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o4 = null, o5 = null, o6 = null, o7 = null, o8 = null;
        int i2 = 0, i3 = 0, i5 = 0, i7 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.E1.I) self).a;
                    o0 = ((api.o4.b) o0).f();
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
                    o6 = bridge.Runtime.cast(o6, api.e4.c.class);
                    o6 = ((api.e4.c) o6).getValue();
                    i7 = 0;
                    o7 = null;
                    i3 = api.N8.o.K(o6, o4, i7, i3, o5);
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
                    if (i2 == 0) { block = 14; continue; }
                case 6:
                    o2 = ((api.java.util.Iterator) o1).next();
                    o2 = bridge.Runtime.cast(o2, api.e4.c.class);
                    o6 = ((api.e4.c) o2).getValue();
                    o6 = api.N8.o.Q0(o6, o4, o5, i3, o5);
                    o6 = api.N8.o.m(o6);
                    if (o6 == null) { block = 11; continue; }
                case 7:
                    o7 = ((api.E1.I) self).a;
                    o8 = api.E1.I$d.$allocate();
                    ((api.E1.I$d) o8).$init(self);
                    o7 = ((api.o4.b) o7).c(o2, o5, o8);
                    o7 = bridge.Runtime.cast(o7, api.java.util.Map.class);
                    if (o7 != null) { block = 10; continue; }
                case 8:
                    o6 = api.E1.I.i;
                    o7 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o7).$init();
                    o8 = "Failed to get filters language localization info ";
                    ((api.java.lang.StringBuilder) o7).append(o8);
                    ((api.java.lang.StringBuilder) o7).append$2(o2);
                    o2 = ((api.java.lang.StringBuilder) o7).$toString();
                    ((api.C3.n) o6).error(o2);
                case 9:
                    o2 = o5;
                    block = 12; continue;
                case 10:
                    o2 = api.e7.t.a(o6, o7);
                    block = 12; continue;
                case 11:
                    o6 = api.E1.I.i;
                    o7 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o7).$init();
                    o8 = "Failed to get filters localization info ID ";
                    ((api.java.lang.StringBuilder) o7).append(o8);
                    ((api.java.lang.StringBuilder) o7).append$2(o2);
                    o2 = ((api.java.lang.StringBuilder) o7).$toString();
                    ((api.C3.n) o6).error(o2);
                    block = 9; continue;
                case 12:
                    if (o2 == null) { block = 5; continue; }
                case 13:
                    ((api.java.util.Collection) o0).add(o2);
                    block = 5; continue;
                case 14:
                    o0 = api.f7.L.s(o0);
                    o0 = api.x3.o.b(o0);
                    return o0;
            }
        }
    }

    /** Y2()Ljava/util/Map; */
    public static Object Y2(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null;
        int i3 = 0, i4 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.E1.I) self).d;
                    bridge.Runtime.lock(o0);
                case 1:
                    try {
                        o1 = ((api.E1.I) self).f();
                        o2 = api.java.util.LinkedHashMap.$allocate();
                        i3 = 10;
                        i3 = api.f7.q.x(o1, i3);
                        i3 = api.f7.L.d(i3);
                        i4 = 16;
                        i3 = api.z7.l.c(i3, i4);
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
                        o4 = ((api.E1.I) self).P0(i4);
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

    /** Z2(Ljava/util/Map;)V */
    public static void Z2(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "newLocalizations";
                    api.kotlin.jvm.internal.p.g(arg1, o0);
                    o0 = ((api.E1.I) self).e;
                    bridge.Runtime.lock(o0);
                case 1:
                    try {
                        o1 = api.E1.I$i.$allocate();
                        ((api.E1.I$i) o1).$init(self);
                        o2 = api.E1.H.$allocate();
                        ((api.E1.H) o2).$init(o1);
                        ((api.java.util.Map) arg1).forEach(o2);
                        arg1 = api.e7.E.a;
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

    /** a3()Ljava/util/Map; */
    public static Object a3(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null;
        int i3 = 0, i4 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.E1.I) self).e;
                    bridge.Runtime.lock(o0);
                case 1:
                    try {
                        o1 = ((api.E1.I) self).g();
                        o2 = api.java.util.LinkedHashMap.$allocate();
                        i3 = 10;
                        i3 = api.f7.q.x(o1, i3);
                        i3 = api.f7.L.d(i3);
                        i4 = 16;
                        i3 = api.z7.l.c(i3, i4);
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
                        o4 = ((api.E1.I) self).P0(i4);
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

    /** b3()Ljava/util/Map; */
    public static Object b3(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o4 = null, o5 = null, o6 = null, o7 = null, o8 = null;
        int i2 = 0, i3 = 0, i5 = 0, i7 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.E1.I) self).a;
                    o0 = ((api.o4.b) o0).f();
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
                    o6 = bridge.Runtime.cast(o6, api.e4.c.class);
                    o6 = ((api.e4.c) o6).getValue();
                    i7 = 0;
                    o7 = null;
                    i3 = api.N8.o.K(o6, o4, i7, i3, o5);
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
                    if (i2 == 0) { block = 14; continue; }
                case 6:
                    o2 = ((api.java.util.Iterator) o1).next();
                    o2 = bridge.Runtime.cast(o2, api.e4.c.class);
                    o6 = ((api.e4.c) o2).getValue();
                    o6 = api.N8.o.Q0(o6, o4, o5, i3, o5);
                    o6 = api.N8.o.m(o6);
                    if (o6 == null) { block = 11; continue; }
                case 7:
                    o7 = ((api.E1.I) self).a;
                    o8 = api.E1.I$e.$allocate();
                    ((api.E1.I$e) o8).$init(self);
                    o7 = ((api.o4.b) o7).c(o2, o5, o8);
                    o7 = bridge.Runtime.cast(o7, api.java.util.Map.class);
                    if (o7 != null) { block = 10; continue; }
                case 8:
                    o6 = api.E1.I.i;
                    o7 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o7).$init();
                    o8 = "Failed to get tags localization info ";
                    ((api.java.lang.StringBuilder) o7).append(o8);
                    ((api.java.lang.StringBuilder) o7).append$2(o2);
                    o2 = ((api.java.lang.StringBuilder) o7).$toString();
                    ((api.C3.n) o6).error(o2);
                case 9:
                    o2 = o5;
                    block = 12; continue;
                case 10:
                    o2 = api.e7.t.a(o6, o7);
                    block = 12; continue;
                case 11:
                    o6 = api.E1.I.i;
                    o7 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o7).$init();
                    o8 = "Failed to get tags localization info ID ";
                    ((api.java.lang.StringBuilder) o7).append(o8);
                    ((api.java.lang.StringBuilder) o7).append$2(o2);
                    o2 = ((api.java.lang.StringBuilder) o7).$toString();
                    ((api.C3.n) o6).error(o2);
                    block = 9; continue;
                case 12:
                    if (o2 == null) { block = 5; continue; }
                case 13:
                    ((api.java.util.Collection) o0).add(o2);
                    block = 5; continue;
                case 14:
                    o0 = api.f7.L.s(o0);
                    o0 = api.x3.o.b(o0);
                    return o0;
            }
        }
    }

    /** c3(Ljava/lang/Integer;)V */
    public static void c3(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = ((api.E1.I) self).a;
        o1 = api.z1.p.DnsLocalizationUpdateCounter;
        ((api.o4.b) o0).t(o1, arg1);
        return;
    }

    /** d3(Ljava/util/Map;)V */
    public static void d3(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "newLocalizations";
                    api.kotlin.jvm.internal.p.g(arg1, o0);
                    o0 = ((api.E1.I) self).e;
                    bridge.Runtime.lock(o0);
                case 1:
                    try {
                        o1 = api.E1.I$g.$allocate();
                        ((api.E1.I$g) o1).$init(self);
                        o2 = api.E1.G.$allocate();
                        ((api.E1.G) o2).$init(o1);
                        ((api.java.util.Map) arg1).forEach(o2);
                        arg1 = api.e7.E.a;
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

    /** e3()Ljava/lang/Integer; */
    public static Object e3(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        o0 = ((api.E1.I) self).a;
        o1 = api.z1.p.DnsLocalizationUpdateCounter;
        o2 = ((api.E1.I) self).g;
        o0 = ((api.o4.b) o0).h(o1, o2);
        return o0;
    }

    /** f()Ljava/util/List; */
    public static Object f(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o4 = null, o5 = null, o6 = null, o7 = null;
        int i2 = 0, i3 = 0, i5 = 0, i7 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.E1.I) self).a;
                    o0 = ((api.o4.b) o0).f();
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
                    o6 = bridge.Runtime.cast(o6, api.e4.c.class);
                    o6 = ((api.e4.c) o6).getValue();
                    i7 = 0;
                    o7 = null;
                    i3 = api.N8.o.K(o6, o4, i7, i3, o5);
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
                    o2 = bridge.Runtime.cast(o2, api.e4.c.class);
                    o2 = ((api.e4.c) o2).getValue();
                    o2 = api.N8.o.Q0(o2, o4, o5, i3, o5);
                    o2 = api.N8.o.m(o2);
                    if (o2 == null) { block = 5; continue; }
                case 7:
                    ((api.java.util.Collection) o0).add(o2);
                    block = 5; continue;
                case 8:
                    return o0;
            }
        }
    }

    /** f3(Ljava/util/Map;)V */
    public static void f3(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null;
        int i2 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "newLocalizations";
                    api.kotlin.jvm.internal.p.g(arg1, o0);
                    o0 = ((api.E1.I) self).d;
                    bridge.Runtime.lock(o0);
                case 1:
                    try {
                        o1 = ((api.E1.I) self).f();
                        o1 = ((api.java.lang.Iterable) o1).iterator();
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 4; continue;
                    }
                case 2:
                    try {
                        i2 = ((api.java.util.Iterator) o1).hasNext();
                        if (i2 == 0) { block = 5; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 4; continue;
                    }
                case 3:
                    try {
                        o2 = ((api.java.util.Iterator) o1).next();
                        o2 = bridge.Runtime.cast(o2, api.java.lang.Number.class);
                        i2 = ((api.java.lang.Number) o2).intValue();
                        o3 = ((api.E1.I) self).c;
                        o4 = api.z1.h.$allocate();
                        ((api.z1.h) o4).$init(i2);
                        o2 = ((api.z1.h) o4).getValue();
                        ((api.java.util.HashMap) o3).remove(o2);
                        block = 2; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 4; continue;
                    }
                case 4:
                    try {
                        arg1 = caughtError;
                        block = 7; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 4; continue;
                    }
                case 5:
                    try {
                        ((api.E1.I) self).i3(arg1);
                        arg1 = api.e7.E.a;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 4; continue;
                    }
                case 6:
                    bridge.Runtime.unlock(o0);
                    return;
                case 7:
                    bridge.Runtime.unlock(o0);
                    throw (Throwable) arg1;
            }
        }
    }

    /** g()Ljava/util/List; */
    public static Object g(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o4 = null, o5 = null, o6 = null, o7 = null;
        int i2 = 0, i3 = 0, i5 = 0, i7 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.E1.I) self).a;
                    o0 = ((api.o4.b) o0).f();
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
                    o6 = bridge.Runtime.cast(o6, api.e4.c.class);
                    o6 = ((api.e4.c) o6).getValue();
                    i7 = 0;
                    o7 = null;
                    i3 = api.N8.o.K(o6, o4, i7, i3, o5);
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
                    o2 = bridge.Runtime.cast(o2, api.e4.c.class);
                    o2 = ((api.e4.c) o2).getValue();
                    o2 = api.N8.o.Q0(o2, o4, o5, i3, o5);
                    o2 = api.N8.o.m(o2);
                    if (o2 == null) { block = 5; continue; }
                case 7:
                    ((api.java.util.Collection) o0).add(o2);
                    block = 5; continue;
                case 8:
                    return o0;
            }
        }
    }

    /** g3(Ljava/util/Map;)V */
    public static void g3(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null;
        int i2 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "newLocalizations";
                    api.kotlin.jvm.internal.p.g(arg1, o0);
                    o0 = ((api.E1.I) self).e;
                    bridge.Runtime.lock(o0);
                case 1:
                    try {
                        o1 = ((api.E1.I) self).g();
                        if (o1 == null) { block = 6; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 5; continue;
                    }
                case 2:
                    try {
                        o1 = ((api.java.lang.Iterable) o1).iterator();
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 5; continue;
                    }
                case 3:
                    try {
                        i2 = ((api.java.util.Iterator) o1).hasNext();
                        if (i2 == 0) { block = 6; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 5; continue;
                    }
                case 4:
                    try {
                        o2 = ((api.java.util.Iterator) o1).next();
                        o2 = bridge.Runtime.cast(o2, api.java.lang.Number.class);
                        i2 = ((api.java.lang.Number) o2).intValue();
                        o3 = ((api.E1.I) self).c;
                        o4 = api.z1.q.$allocate();
                        ((api.z1.q) o4).$init(i2);
                        o2 = ((api.z1.q) o4).getValue();
                        ((api.java.util.HashMap) o3).remove(o2);
                        block = 3; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 5; continue;
                    }
                case 5:
                    try {
                        arg1 = caughtError;
                        block = 8; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 5; continue;
                    }
                case 6:
                    try {
                        ((api.E1.I) self).Z2(arg1);
                        arg1 = api.e7.E.a;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 5; continue;
                    }
                case 7:
                    bridge.Runtime.unlock(o0);
                    return;
                case 8:
                    bridge.Runtime.unlock(o0);
                    throw (Throwable) arg1;
            }
        }
    }

    /** h3()Ljava/lang/Integer; */
    public static Object h3(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        o0 = ((api.E1.I) self).a;
        o1 = api.z1.p.LocalizationUpdateCounter;
        o2 = ((api.E1.I) self).f;
        o0 = ((api.o4.b) o0).h(o1, o2);
        return o0;
    }

    /** i3(Ljava/util/Map;)V */
    public static void i3(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null, o7 = null, o8 = null, o9 = null, o11 = null;
        int i1 = 0, i2 = 0, i4 = 0, i9 = 0, i10 = 0, i11 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "newLocalizations";
                    api.kotlin.jvm.internal.p.g(arg1, o0);
                    o0 = ((api.E1.I) self).d;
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
                        i4 = api.f7.L.d(i4);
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
                        o5 = api.N8.o.E(o6, o7, o8, i9, i10, o11);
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
                        o1 = api.z1.h.$allocate();
                        ((api.z1.h) o1).$init(i2);
                        o2 = ((api.E1.I) self).a;
                        o4 = api.E1.I$h.$allocate();
                        ((api.E1.I$h) o4).$init(self);
                        ((api.o4.b) o2).i(o1, o3, o4);
                        o2 = ((api.E1.I) self).c;
                        o1 = ((api.z1.h) o1).getValue();
                        ((api.java.util.Map) o2).put(o1, o3);
                        block = 2; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 6; continue;
                    }
                case 8:
                    try {
                        arg1 = api.e7.E.a;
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

    /** j0(I)Ljava/util/Map; */
    public static Object j0(Object self, int arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, oA1 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.z1.q.$allocate();
                    ((api.z1.q) o0).$init(arg1);
                    oA1 = ((api.E1.I) self).a;
                    o1 = ((api.E1.I) self).c;
                    o2 = ((api.z1.q) o0).getValue();
                    o1 = ((api.java.util.HashMap) o1).get(o2);
                    o2 = api.E1.I$f.$allocate();
                    ((api.E1.I$f) o2).$init(self);
                    oA1 = ((api.o4.b) oA1).c(o0, o1, o2);
                    oA1 = bridge.Runtime.cast(oA1, api.java.util.Map.class);
                    if (oA1 == null) { block = 2; continue; }
                case 1:
                    o1 = ((api.E1.I) self).c;
                    o0 = ((api.z1.q) o0).getValue();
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

    /** j3(Ljava/lang/Integer;)V */
    public static void j3(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = ((api.E1.I) self).a;
        o1 = api.z1.p.LocalizationUpdateCounter;
        ((api.o4.b) o0).t(o1, arg1);
        return;
    }
}
