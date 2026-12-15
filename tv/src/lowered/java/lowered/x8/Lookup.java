package lowered.x8;

/** Lookup.java (x8.O) */
public final class Lookup {
    /** Ljava/util/Map; */
    public static Object A;
    public static int B;
    /** [Lx8/j0; */
    public static Object[] C;
    /** Ljava/lang/Class; */
    public static Object D;
    /** Lx8/y0; */
    public static Object y;
    /** [Lx8/j0; */
    public static Object[] z;
    /** Lx8/y0; */
    public Object a;
    /** [Lx8/j0; */
    public Object[] b;
    /** Lx8/j; */
    public Object c;
    public boolean d;
    public int e;
    /** Lx8/j0; */
    public Object f;
    public int g;
    public int h;
    public boolean i;
    public int j;
    public boolean k;
    public boolean l;
    public boolean m;
    /** Ljava/util/List; */
    public Object n;
    /** [Lx8/v0; */
    public Object[] o;
    public int p;
    public String q;
    public boolean r;
    public boolean s;
    public String t;
    public boolean u;
    public boolean v;
    public boolean w;
    public boolean x;

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        Object o0 = null;
        int i0 = 0;
        i0 = 0;
        o0 = null;
        o0 = new api.x8.Name[i0];
        api.x8.Lookup.C = o0;
        api.x8.Lookup.h();
        return;
    }

    /** <init>(Lx8/j0;I)V */
    public static void initialize(Object self, Object arg1, int arg2) throws Throwable {
        int i0 = 0;
        i0 = 1;
        ((api.x8.Lookup) self).$init(arg1, arg2, i0);
        return;
    }

    /** <init>(Lx8/j0;II)V */
    public static void initialize$2(Object self, Object arg1, int arg2, int arg3) throws Throwable {
        Object oA2 = null;
        int i0 = 0, iA1 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    ((api.java.lang.Object) self).$init();
                    api.x8.Type.a(arg2);
                    api.x8.DClass.a(arg3);
                    i0 = api.x8.Type.c(arg2);
                    if (i0 != 0) { block = 4; continue; }
                case 1:
                    i0 = 255;
                    if (arg2 != i0) { block = 3; continue; }
                case 2:
                    block = 4; continue;
                case 3:
                    arg1 = api.java.lang.IllegalArgumentException.$allocate();
                    oA2 = "Cannot query for meta-types other than ANY";
                    ((api.java.lang.IllegalArgumentException) arg1).$init(oA2);
                    throw (Throwable) arg1;
                case 4:
                    ((api.x8.Lookup) self).f = arg1;
                    ((api.x8.Lookup) self).g = arg2;
                    ((api.x8.Lookup) self).h = arg3;
                    arg1 = api.x8.Lookup.D;
                    if (arg1 != null) { block = 6; continue; }
                case 5:
                    arg1 = "org.xbill.DNS.Lookup";
                    arg1 = api.x8.Lookup.a(arg1);
                    api.x8.Lookup.D = arg1;
                case 6:
                    bridge.Runtime.lock(arg1);
                case 7:
                    try {
                        oA2 = api.x8.Lookup.d();
                        ((api.x8.Lookup) self).a = oA2;
                        oA2 = api.x8.Lookup.e();
                        ((api.x8.Lookup) self).b = oA2;
                        oA2 = api.x8.Lookup.c(arg3);
                        ((api.x8.Lookup) self).c = oA2;
                        bridge.Runtime.unlock(arg1);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 9; continue;
                    }
                case 8:
                    iA1 = 3;
                    ((api.x8.Lookup) self).e = iA1;
                    arg1 = "verbose";
                    iA1 = api.x8.Options.a(arg1);
                    ((api.x8.Lookup) self).i = iA1;
                    iA1 = -1;
                    ((api.x8.Lookup) self).p = iA1;
                    return;
                case 9:
                    oA2 = caughtError;
                case 10:
                    try {
                        bridge.Runtime.unlock(arg1);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 9; continue;
                    }
                case 11:
                    throw (Throwable) oA2;
            }
        }
    }

    /** a(Ljava/lang/String;)Ljava/lang/Class; */
    public static Object a(Object arg1) throws Throwable {
        Object o0 = null;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    try {
                        arg1 = api.java.lang.Class.forName(arg1);
                    } catch (caught.api.java.lang.ClassNotFoundException error) {
                        caughtError = error;
                        block = 2; continue;
                    }
                case 1:
                    return arg1;
                case 2:
                    arg1 = caughtError;
                    o0 = api.java.lang.NoClassDefFoundError.$allocate();
                    ((api.java.lang.NoClassDefFoundError) o0).$init();
                    arg1 = ((api.java.lang.Throwable) o0).initCause(arg1);
                    throw (Throwable) arg1;
            }
        }
    }

    /** c(I)Lx8/j; */
    public static Object c(int arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, oA0 = null;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.x8.Lookup.class;
                    bridge.Runtime.lock(o0);
                case 1:
                    try {
                        api.x8.DClass.a(arg1);
                        o1 = api.x8.Lookup.A;
                        o2 = api.x8.Mnemonic.j(arg1);
                        o1 = ((api.java.util.Map) o1).get(o2);
                        o1 = bridge.Runtime.cast(o1, api.x8.Cache.class);
                        if (o1 != null) { block = 5; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 4; continue;
                    }
                case 2:
                    try {
                        o1 = api.x8.Cache.$allocate();
                        ((api.x8.Cache) o1).$init(arg1);
                        o2 = api.x8.Lookup.A;
                        oA0 = api.x8.Mnemonic.j(arg1);
                        ((api.java.util.Map) o2).put(oA0, o1);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 4; continue;
                    }
                case 3:
                    block = 5; continue;
                case 4:
                    oA0 = caughtError;
                    block = 6; continue;
                case 5:
                    bridge.Runtime.unlock(o0);
                    return o1;
                case 6:
                    bridge.Runtime.unlock(o0);
                    throw (Throwable) oA0;
            }
        }
    }

    /** d()Lx8/y0; */
    public static Object d() throws Throwable {
        Object o0 = null, o1 = null;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.x8.Lookup.class;
                    bridge.Runtime.lock(o0);
                case 1:
                    try {
                        o1 = api.x8.Lookup.y;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 2:
                    bridge.Runtime.unlock(o0);
                    return o1;
                case 3:
                    o1 = caughtError;
                    bridge.Runtime.unlock(o0);
                    throw (Throwable) o1;
            }
        }
    }

    /** e()[Lx8/j0; */
    public static Object e() throws Throwable {
        Object o0 = null, o1 = null;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.x8.Lookup.class;
                    bridge.Runtime.lock(o0);
                case 1:
                    try {
                        o1 = api.x8.Lookup.z;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 2:
                    bridge.Runtime.unlock(o0);
                    return o1;
                case 3:
                    o1 = caughtError;
                    bridge.Runtime.unlock(o0);
                    throw (Throwable) o1;
            }
        }
    }

    /** h()V */
    public static void h() throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i1 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.x8.Lookup.class;
                    bridge.Runtime.lock(o0);
                case 1:
                    try {
                        o1 = api.x8.ExtendedResolver.$allocate();
                        ((api.x8.ExtendedResolver) o1).$init();
                        api.x8.Lookup.y = o1;
                    } catch (caught.api.java.net.UnknownHostException error) {
                        caughtError = error;
                        block = 5; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 4; continue;
                    }
                case 2:
                    try {
                        o1 = api.x8.ResolverConfig.p();
                        o1 = ((api.x8.ResolverConfig) o1).t();
                        api.x8.Lookup.z = o1;
                        o1 = api.java.util.HashMap.$allocate();
                        ((api.java.util.HashMap) o1).$init();
                        api.x8.Lookup.A = o1;
                        o1 = api.x8.ResolverConfig.p();
                        i1 = ((api.x8.ResolverConfig) o1).q();
                        api.x8.Lookup.B = i1;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 4; continue;
                    }
                case 3:
                    bridge.Runtime.unlock(o0);
                    return;
                case 4:
                    o1 = caughtError;
                    block = 6; continue;
                case 5:
                    try {
                        o1 = api.java.lang.RuntimeException.$allocate();
                        o2 = "Failed to initialize resolver";
                        ((api.java.lang.RuntimeException) o1).$init(o2);
                        throw (Throwable) o1;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 4; continue;
                    }
                case 6:
                    bridge.Runtime.unlock(o0);
                    throw (Throwable) o1;
            }
        }
    }

    /** l(Lx8/y0;)V */
    public static void l(Object arg1) throws Throwable {
        Object o0 = null;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.x8.Lookup.class;
                    bridge.Runtime.lock(o0);
                case 1:
                    try {
                        api.x8.Lookup.y = arg1;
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

    /** m([Ljava/lang/String;)V */
    public static void m(Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null;
        int i1 = 0, i2 = 0, i3 = 0, iA0 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.x8.Lookup.class;
                    bridge.Runtime.lock(o0);
                    if (arg1 != null) { block = 5; continue; }
                case 1:
                    iA0 = 0;
                    arg1 = null;
                case 2:
                    try {
                        api.x8.Lookup.z = arg1;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 4; continue;
                    }
                case 3:
                    bridge.Runtime.unlock(o0);
                    return;
                case 4:
                    arg1 = caughtError;
                    block = 10; continue;
                case 5:
                    try {
                        i1 = java.lang.reflect.Array.getLength(arg1);
                        o1 = new api.x8.Name[i1];
                        i2 = 0;
                        o2 = null;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 4; continue;
                    }
                case 6:
                    try {
                        i3 = java.lang.reflect.Array.getLength(arg1);
                        if (i2 >= i3) { block = 8; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 4; continue;
                    }
                case 7:
                    try {
                        o3 = ((Object[]) arg1)[i2];
                        o4 = api.x8.Name.m;
                        o3 = api.x8.Name.o(o3, o4);
                        ((Object[]) o1)[i2] = o3;
                        i2 = i2 + 1;
                        block = 6; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 4; continue;
                    }
                case 8:
                    try {
                        api.x8.Lookup.z = o1;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 4; continue;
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

    /** b(Lx8/j0;Lx8/j0;)V */
    public static void b(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0, i1 = 0, i2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = 1;
                    ((api.x8.Lookup) self).k = i0;
                    i1 = 0;
                    o1 = null;
                    ((api.x8.Lookup) self).s = i1;
                    ((api.x8.Lookup) self).u = i1;
                    ((api.x8.Lookup) self).v = i1;
                    ((api.x8.Lookup) self).r = i1;
                    ((api.x8.Lookup) self).x = i1;
                    i1 = ((api.x8.Lookup) self).j;
                    i1 = i1 + i0;
                    ((api.x8.Lookup) self).j = i1;
                    i2 = 6;
                    if (i1 >= i2) { block = 6; continue; }
                case 1:
                    i1 = ((api.x8.Name) arg1).$equals(arg2);
                    if (i1 == 0) { block = 3; continue; }
                case 2:
                    block = 6; continue;
                case 3:
                    o0 = ((api.x8.Lookup) self).n;
                    if (o0 != null) { block = 5; continue; }
                case 4:
                    o0 = api.java.util.ArrayList.$allocate();
                    ((api.java.util.ArrayList) o0).$init();
                    ((api.x8.Lookup) self).n = o0;
                case 5:
                    o0 = ((api.x8.Lookup) self).n;
                    ((api.java.util.List) o0).add(arg2);
                    ((api.x8.Lookup) self).f(arg1);
                    return;
                case 6:
                    ((api.x8.Lookup) self).p = i0;
                    arg1 = "CNAME loop";
                    ((api.x8.Lookup) self).q = arg1;
                    ((api.x8.Lookup) self).l = i0;
                    return;
            }
        }
    }

    /** f(Lx8/j0;)V */
    public static void f(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, i4 = 0, i5 = 0, iA1 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.x8.Lookup) self).c;
                    i1 = ((api.x8.Lookup) self).g;
                    i2 = ((api.x8.Lookup) self).e;
                    o0 = ((api.x8.Cache) o0).m(arg1, i1, i2);
                    i1 = ((api.x8.Lookup) self).i;
                    o2 = " ";
                    if (i1 == 0) { block = 2; continue; }
                case 1:
                    o1 = api.java.lang.System.err;
                    o3 = api.java.lang.StringBuffer.$allocate();
                    ((api.java.lang.StringBuffer) o3).$init();
                    o4 = "lookup ";
                    ((api.java.lang.StringBuffer) o3).append(o4);
                    ((api.java.lang.StringBuffer) o3).append$2(arg1);
                    ((api.java.lang.StringBuffer) o3).append(o2);
                    i4 = ((api.x8.Lookup) self).g;
                    o4 = api.x8.Type.d(i4);
                    ((api.java.lang.StringBuffer) o3).append(o4);
                    o3 = ((api.java.lang.StringBuffer) o3).$toString();
                    ((api.java.io.PrintStream) o1).println(o3);
                    ((api.java.io.PrintStream) o1).println$2(o0);
                case 2:
                    ((api.x8.Lookup) self).g(arg1, o0);
                    i0 = ((api.x8.Lookup) self).l;
                    if (i0 != 0) { block = 20; continue; }
                case 3:
                    i0 = ((api.x8.Lookup) self).m;
                    if (i0 == 0) { block = 5; continue; }
                case 4:
                    block = 20; continue;
                case 5:
                    i0 = ((api.x8.Lookup) self).g;
                    i1 = ((api.x8.Lookup) self).h;
                    o0 = api.x8.Record.t(arg1, i0, i1);
                    o0 = api.x8.Message.k(o0);
                    i1 = 1;
                case 6:
                    try {
                        o3 = ((api.x8.Lookup) self).a;
                        o3 = ((api.x8.Resolver) o3).b(o0);
                    } catch (caught.api.java.io.IOException error) {
                        caughtError = error;
                        block = 17; continue;
                    }
                case 7:
                    o4 = ((api.x8.Message) o3).b();
                    i4 = ((api.x8.Header) o4).g();
                    if (i4 == 0) { block = 10; continue; }
                case 8:
                    i5 = 3;
                    if (i4 == i5) { block = 10; continue; }
                case 9:
                    ((api.x8.Lookup) self).s = i1;
                    arg1 = api.x8.Rcode.b(i4);
                    ((api.x8.Lookup) self).t = arg1;
                    return;
                case 10:
                    o0 = ((api.x8.Message) o0).d();
                    o4 = ((api.x8.Message) o3).d();
                    i0 = ((api.x8.Record) o0).$equals(o4);
                    if (i0 != 0) { block = 12; continue; }
                case 11:
                    ((api.x8.Lookup) self).s = i1;
                    arg1 = "response does not match query";
                    ((api.x8.Lookup) self).t = arg1;
                    return;
                case 12:
                    o0 = ((api.x8.Lookup) self).c;
                    o0 = ((api.x8.Cache) o0).c(o3);
                    if (o0 != null) { block = 14; continue; }
                case 13:
                    o0 = ((api.x8.Lookup) self).c;
                    i1 = ((api.x8.Lookup) self).g;
                    i3 = ((api.x8.Lookup) self).e;
                    o0 = ((api.x8.Cache) o0).m(arg1, i1, i3);
                case 14:
                    i1 = ((api.x8.Lookup) self).i;
                    if (i1 == 0) { block = 16; continue; }
                case 15:
                    o1 = api.java.lang.System.err;
                    o3 = api.java.lang.StringBuffer.$allocate();
                    ((api.java.lang.StringBuffer) o3).$init();
                    o4 = "queried ";
                    ((api.java.lang.StringBuffer) o3).append(o4);
                    ((api.java.lang.StringBuffer) o3).append$2(arg1);
                    ((api.java.lang.StringBuffer) o3).append(o2);
                    i2 = ((api.x8.Lookup) self).g;
                    o2 = api.x8.Type.d(i2);
                    ((api.java.lang.StringBuffer) o3).append(o2);
                    o2 = ((api.java.lang.StringBuffer) o3).$toString();
                    ((api.java.io.PrintStream) o1).println(o2);
                    ((api.java.io.PrintStream) o1).println$2(o0);
                case 16:
                    ((api.x8.Lookup) self).g(arg1, o0);
                    return;
                case 17:
                    arg1 = caughtError;
                    iA1 = (arg1 instanceof api.java.io.InterruptedIOException ? 1 : 0);
                    if (iA1 == 0) { block = 19; continue; }
                case 18:
                    ((api.x8.Lookup) self).v = i1;
                    block = 20; continue;
                case 19:
                    ((api.x8.Lookup) self).u = i1;
                case 20:
                    return;
            }
        }
    }

    /** g(Lx8/j0;Lx8/K0;)V */
    public static void g(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o3 = null, o4 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, i4 = 0, iA1 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.x8.SetResponse) arg2).j();
                    i1 = 1;
                    if (i0 == 0) { block = 8; continue; }
                case 1:
                    arg1 = ((api.x8.SetResponse) arg2).b();
                    arg2 = api.java.util.ArrayList.$allocate();
                    ((api.java.util.ArrayList) arg2).$init();
                    i0 = 0;
                    o0 = null;
                    i2 = i0;
                case 2:
                    i3 = java.lang.reflect.Array.getLength(arg1);
                    if (i2 >= i3) { block = 7; continue; }
                case 3:
                    o3 = ((Object[]) arg1)[i2];
                    o3 = ((api.x8.RRset) o3).j();
                case 4:
                    i4 = ((api.java.util.Iterator) o3).hasNext();
                    if (i4 == 0) { block = 6; continue; }
                case 5:
                    o4 = ((api.java.util.Iterator) o3).next();
                    ((api.java.util.List) arg2).add(o4);
                    block = 4; continue;
                case 6:
                    i2 = i2 + 1;
                    block = 2; continue;
                case 7:
                    ((api.x8.Lookup) self).p = i0;
                    iA1 = ((api.java.util.List) arg2).size();
                    arg1 = new api.x8.Record[iA1];
                    arg1 = ((api.java.util.List) arg2).toArray(arg1);
                    arg1 = bridge.Runtime.cast(arg1, api.x8.Record[].class);
                    ((api.x8.Lookup) self).o = arg1;
                    ((api.x8.Lookup) self).l = i1;
                    block = 22; continue;
                case 8:
                    i0 = ((api.x8.SetResponse) arg2).h();
                    if (i0 == 0) { block = 11; continue; }
                case 9:
                    ((api.x8.Lookup) self).r = i1;
                    ((api.x8.Lookup) self).m = i1;
                    iA1 = ((api.x8.Lookup) self).j;
                    if (iA1 <= 0) { block = 22; continue; }
                case 10:
                    iA1 = 3;
                    ((api.x8.Lookup) self).p = iA1;
                    ((api.x8.Lookup) self).l = i1;
                    block = 22; continue;
                case 11:
                    i0 = ((api.x8.SetResponse) arg2).i();
                    if (i0 == 0) { block = 13; continue; }
                case 12:
                    iA1 = 4;
                    ((api.x8.Lookup) self).p = iA1;
                    iA1 = 0;
                    arg1 = null;
                    ((api.x8.Lookup) self).o = arg1;
                    ((api.x8.Lookup) self).l = i1;
                    block = 22; continue;
                case 13:
                    i0 = ((api.x8.SetResponse) arg2).e();
                    if (i0 == 0) { block = 15; continue; }
                case 14:
                    arg2 = ((api.x8.SetResponse) arg2).c();
                    arg2 = ((api.x8.CNAMERecord) arg2).J();
                    ((api.x8.Lookup) self).b(arg2, arg1);
                    block = 22; continue;
                case 15:
                    i0 = ((api.x8.SetResponse) arg2).f();
                    if (i0 == 0) { block = 20; continue; }
                case 16:
                    arg2 = ((api.x8.SetResponse) arg2).d();
                case 17:
                    try {
                        arg2 = ((api.x8.Name) arg1).m(arg2);
                        ((api.x8.Lookup) self).b(arg2, arg1);
                    } catch (caught.x8.NameTooLongException error) {
                        caughtError = error;
                        block = 19; continue;
                    }
                case 18:
                    block = 22; continue;
                case 19:
                    ((api.x8.Lookup) self).p = i1;
                    arg1 = "Invalid DNAME target";
                    ((api.x8.Lookup) self).q = arg1;
                    ((api.x8.Lookup) self).l = i1;
                    block = 22; continue;
                case 20:
                    iA1 = ((api.x8.SetResponse) arg2).g();
                    if (iA1 == 0) { block = 22; continue; }
                case 21:
                    ((api.x8.Lookup) self).x = i1;
                case 22:
                    return;
            }
        }
    }

    /** i()V */
    public static void i(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0, i1 = 0, i2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = 0;
                    o0 = null;
                    ((api.x8.Lookup) self).j = i0;
                    ((api.x8.Lookup) self).k = i0;
                    ((api.x8.Lookup) self).l = i0;
                    ((api.x8.Lookup) self).m = i0;
                    i1 = 0;
                    o1 = null;
                    ((api.x8.Lookup) self).n = o1;
                    ((api.x8.Lookup) self).o = o1;
                    i2 = -1;
                    ((api.x8.Lookup) self).p = i2;
                    ((api.x8.Lookup) self).q = o1;
                    ((api.x8.Lookup) self).r = i0;
                    ((api.x8.Lookup) self).s = i0;
                    ((api.x8.Lookup) self).t = o1;
                    ((api.x8.Lookup) self).u = i0;
                    ((api.x8.Lookup) self).v = i0;
                    ((api.x8.Lookup) self).w = i0;
                    ((api.x8.Lookup) self).x = i0;
                    i0 = ((api.x8.Lookup) self).d;
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    o0 = ((api.x8.Lookup) self).c;
                    ((api.x8.Cache) o0).g();
                case 2:
                    return;
            }
        }
    }

    /** j(Lx8/j0;Lx8/j0;)V */
    public static void j(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null;
        int i0 = 0, iA1 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = 0;
                    o0 = null;
                    ((api.x8.Lookup) self).m = i0;
                    if (arg2 != null) { block = 2; continue; }
                case 1:
                    block = 3; continue;
                case 2:
                    try {
                        arg1 = api.x8.Name.i(arg1, arg2);
                    } catch (caught.x8.NameTooLongException error) {
                        caughtError = error;
                        block = 4; continue;
                    }
                case 3:
                    ((api.x8.Lookup) self).f(arg1);
                    return;
                case 4:
                    iA1 = 1;
                    ((api.x8.Lookup) self).w = iA1;
                    return;
            }
        }
    }

    /** k()[Lx8/v0; */
    public static Object k(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i0 = 0, i1 = 0, i2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.x8.Lookup) self).l;
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    ((api.x8.Lookup) self).i();
                case 2:
                    o0 = ((api.x8.Lookup) self).f;
                    i0 = ((api.x8.Name) o0).q();
                    if (i0 == 0) { block = 4; continue; }
                case 3:
                    o0 = ((api.x8.Lookup) self).f;
                    i1 = 0;
                    o1 = null;
                    ((api.x8.Lookup) self).j(o0, o1);
                    block = 17; continue;
                case 4:
                    o0 = ((api.x8.Lookup) self).b;
                    if (o0 != null) { block = 6; continue; }
                case 5:
                    o0 = ((api.x8.Lookup) self).f;
                    o1 = api.x8.Name.m;
                    ((api.x8.Lookup) self).j(o0, o1);
                    block = 17; continue;
                case 6:
                    o0 = ((api.x8.Lookup) self).f;
                    i0 = ((api.x8.Name) o0).r();
                    i1 = api.x8.Lookup.B;
                    if (i0 <= i1) { block = 8; continue; }
                case 7:
                    o0 = ((api.x8.Lookup) self).f;
                    o1 = api.x8.Name.m;
                    ((api.x8.Lookup) self).j(o0, o1);
                case 8:
                    i0 = ((api.x8.Lookup) self).l;
                    if (i0 == 0) { block = 10; continue; }
                case 9:
                    o0 = ((api.x8.Lookup) self).o;
                    return o0;
                case 10:
                    i0 = 0;
                    o0 = null;
                case 11:
                    o1 = ((api.x8.Lookup) self).b;
                    i2 = java.lang.reflect.Array.getLength(o1);
                    if (i0 >= i2) { block = 17; continue; }
                case 12:
                    o2 = ((api.x8.Lookup) self).f;
                    o1 = ((Object[]) o1)[i0];
                    ((api.x8.Lookup) self).j(o2, o1);
                    i1 = ((api.x8.Lookup) self).l;
                    if (i1 == 0) { block = 14; continue; }
                case 13:
                    o0 = ((api.x8.Lookup) self).o;
                    return o0;
                case 14:
                    i1 = ((api.x8.Lookup) self).k;
                    if (i1 == 0) { block = 16; continue; }
                case 15:
                    block = 17; continue;
                case 16:
                    i0 = i0 + 1;
                    block = 11; continue;
                case 17:
                    i0 = ((api.x8.Lookup) self).l;
                    if (i0 != 0) { block = 30; continue; }
                case 18:
                    i0 = ((api.x8.Lookup) self).s;
                    i1 = 2;
                    i2 = 1;
                    if (i0 == 0) { block = 20; continue; }
                case 19:
                    ((api.x8.Lookup) self).p = i1;
                    o0 = ((api.x8.Lookup) self).t;
                    ((api.x8.Lookup) self).q = o0;
                    ((api.x8.Lookup) self).l = i2;
                    block = 30; continue;
                case 20:
                    i0 = ((api.x8.Lookup) self).v;
                    if (i0 == 0) { block = 22; continue; }
                case 21:
                    ((api.x8.Lookup) self).p = i1;
                    o0 = "timed out";
                    ((api.x8.Lookup) self).q = o0;
                    ((api.x8.Lookup) self).l = i2;
                    block = 30; continue;
                case 22:
                    i0 = ((api.x8.Lookup) self).u;
                    if (i0 == 0) { block = 24; continue; }
                case 23:
                    ((api.x8.Lookup) self).p = i1;
                    o0 = "network error";
                    ((api.x8.Lookup) self).q = o0;
                    ((api.x8.Lookup) self).l = i2;
                    block = 30; continue;
                case 24:
                    i0 = ((api.x8.Lookup) self).r;
                    if (i0 == 0) { block = 26; continue; }
                case 25:
                    i0 = 3;
                    ((api.x8.Lookup) self).p = i0;
                    ((api.x8.Lookup) self).l = i2;
                    block = 30; continue;
                case 26:
                    i0 = ((api.x8.Lookup) self).x;
                    if (i0 == 0) { block = 28; continue; }
                case 27:
                    ((api.x8.Lookup) self).p = i2;
                    o0 = "referral";
                    ((api.x8.Lookup) self).q = o0;
                    ((api.x8.Lookup) self).l = i2;
                    block = 30; continue;
                case 28:
                    i0 = ((api.x8.Lookup) self).w;
                    if (i0 == 0) { block = 30; continue; }
                case 29:
                    ((api.x8.Lookup) self).p = i2;
                    o0 = "name too long";
                    ((api.x8.Lookup) self).q = o0;
                    ((api.x8.Lookup) self).l = i2;
                case 30:
                    o0 = ((api.x8.Lookup) self).o;
                    return o0;
            }
        }
    }
}
