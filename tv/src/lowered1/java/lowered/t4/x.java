package lowered.t4;

/** t4.x */
public final class x {
    /** Lt4/x; */
    public static Object a;
    /** LF2/n; */
    public static Object b;
    /** LV7/k; */
    public static Object c;

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        o0 = api.t4.x.$allocate();
        ((api.t4.x) o0).$init();
        api.t4.x.a = o0;
        o0 = api.F2.q.a;
        o1 = api.t4.x.class;
        o1 = api.kotlin.jvm.internal.G.b(o1);
        o0 = ((api.F2.q) o0).b(o1);
        api.t4.x.b = o0;
        o0 = api.V7.k.$allocate();
        o1 = "(license_key|purchase_token|access_token|refresh_token|token|email|key|app_id)=[^&]+";
        o2 = api.V7.m.IGNORE_CASE;
        ((api.V7.k) o0).$init(o1, o2);
        api.t4.x.c = o0;
        return;
    }

    /** <init>()V */
    public static void initialize(Object self) throws Throwable {
        ((api.java.lang.Object) self).$init();
        return;
    }

    /** a(Ljava/util/List;LG4/b;)LG4/b; */
    public static Object a(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null;
        int i1 = 0, i2 = 0, i3 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "parameters";
                    api.kotlin.jvm.internal.p.f(arg1, o0);
                    o0 = "sb";
                    api.kotlin.jvm.internal.p.f(arg2, o0);
                    o0 = ((api.java.lang.Iterable) arg1).iterator();
                    i1 = 0;
                    o1 = null;
                case 1:
                    i2 = ((api.java.util.Iterator) o0).hasNext();
                    if (i2 == 0) { block = 8; continue; }
                case 2:
                    o2 = ((api.java.util.Iterator) o0).next();
                    o2 = bridge.Runtime.cast(o2, api.m6.n.class);
                    i1 = i1 + 1;
                    o3 = api.t4.x.a;
                    o4 = ((api.m6.n) o2).d();
                    o4 = bridge.Runtime.cast(o4, api.java.lang.String.class);
                    o3 = ((api.t4.x) o3).f(o4);
                    if (o3 != null) { block = 4; continue; }
                case 3:
                    o3 = ((api.m6.n) o2).d();
                    o3 = bridge.Runtime.cast(o3, api.java.lang.String.class);
                case 4:
                    o2 = ((api.m6.n) o2).c();
                    o2 = ((api.G4.b) arg2).e(o2);
                    o4 = "=";
                    o2 = ((api.G4.b) o2).e(o4);
                    o2 = ((api.G4.b) o2).e(o3);
                    i3 = ((api.java.util.List) arg1).size();
                    if (i1 == i3) { block = 6; continue; }
                case 5:
                    o3 = "&";
                    block = 7; continue;
                case 6:
                    o3 = "";
                case 7:
                    ((api.G4.b) o2).e(o3);
                    block = 1; continue;
                case 8:
                    return arg2;
            }
        }
    }

    /** b(Ljava/util/Map;LG4/b;)LG4/b; */
    public static Object b(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null;
        o0 = "parameters";
        api.kotlin.jvm.internal.p.f(arg1, o0);
        o0 = "sb";
        api.kotlin.jvm.internal.p.f(arg2, o0);
        arg1 = api.n6.L.y(arg1);
        arg1 = ((api.t4.x) self).a(arg1, arg2);
        return arg1;
    }

    /** c(Ljava/lang/String;Ljava/util/List;)Ljava/lang/String; */
    public static Object c(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o2 = null, o4 = null;
        int i1 = 0, i2 = 0, i3 = 0, i4 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "baseUrl";
                    api.kotlin.jvm.internal.p.f(arg1, o0);
                    o0 = "parameters";
                    api.kotlin.jvm.internal.p.f(arg2, o0);
                    o0 = api.G4.b.$allocate();
                    ((api.G4.b) o0).$init(arg1);
                    i1 = ((api.java.util.Collection) arg2).isEmpty();
                    i1 = i1 ^ 1;
                    if (i1 == 0) { block = 6; continue; }
                case 1:
                    i1 = 2;
                    i2 = 0;
                    o2 = null;
                    i3 = 63;
                    i4 = 0;
                    o4 = null;
                    i1 = api.V7.o.O(arg1, i3, i4, i1, o2);
                    if (i1 != 0) { block = 3; continue; }
                case 2:
                    arg1 = "?";
                    ((api.G4.b) o0).e(arg1);
                    block = 5; continue;
                case 3:
                    iA1 = api.V7.o.j1(arg1);
                    if (iA1 == i3) { block = 5; continue; }
                case 4:
                    arg1 = "&";
                    ((api.G4.b) o0).e(arg1);
                case 5:
                    arg1 = ((api.t4.x) self).a(arg2, o0);
                    arg1 = ((api.G4.c) arg1).$toString();
                    block = 7; continue;
                case 6:
                    arg1 = ((api.G4.c) o0).c();
                case 7:
                    return arg1;
            }
        }
    }

    /** d(Ljava/lang/String;Ljava/util/Map;)Ljava/lang/String; */
    public static Object d(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null;
        o0 = "baseUrl";
        api.kotlin.jvm.internal.p.f(arg1, o0);
        o0 = "parameters";
        api.kotlin.jvm.internal.p.f(arg2, o0);
        arg2 = api.n6.L.y(arg2);
        arg1 = ((api.t4.x) self).c(arg1, arg2);
        return arg1;
    }

    /** e(Ljava/lang/String;)Ljava/lang/String; */
    public static Object e(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "text";
                    api.kotlin.jvm.internal.p.f(arg1, o0);
                case 1:
                    try {
                        arg1 = api.t4.y.a(self, arg1);
                    } catch (caught.api.java.lang.Exception error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 2:
                    block = 4; continue;
                case 3:
                    o0 = caughtError;
                    o1 = api.t4.x.b;
                    o2 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o2).$init();
                    o3 = "Error decoding ";
                    ((api.java.lang.StringBuilder) o2).append(o3);
                    ((api.java.lang.StringBuilder) o2).append(arg1);
                    o2 = ((api.java.lang.StringBuilder) o2).$toString();
                    ((api.F2.n) o1).error(o2, o0);
                case 4:
                    return arg1;
            }
        }
    }

    /** f(Ljava/lang/String;)Ljava/lang/String; */
    public static Object f(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "text";
                    api.kotlin.jvm.internal.p.f(arg1, o0);
                case 1:
                    try {
                        arg1 = api.t4.y.b(self, arg1);
                    } catch (caught.api.java.lang.Exception error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 2:
                    block = 4; continue;
                case 3:
                    o0 = caughtError;
                    o1 = api.t4.x.b;
                    o2 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o2).$init();
                    o3 = "Error encoding ";
                    ((api.java.lang.StringBuilder) o2).append(o3);
                    ((api.java.lang.StringBuilder) o2).append(arg1);
                    o2 = ((api.java.lang.StringBuilder) o2).$toString();
                    ((api.F2.n) o1).error(o2, o0);
                case 4:
                    return arg1;
            }
        }
    }

    /** g(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String; */
    public static Object g(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null, o7 = null;
        int i0 = 0, i1 = 0, i3 = 0, i4 = 0, i5 = 0, i6 = 0, i7 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = 0;
                    o0 = null;
                    if (arg2 == null) { block = 9; continue; }
                case 1:
                    if (arg1 != null) { block = 3; continue; }
                case 2:
                    block = 9; continue;
                case 3:
                    i5 = 6;
                    i6 = 0;
                    o6 = null;
                    i3 = 0;
                    o3 = null;
                    i4 = 0;
                    o4 = null;
                    o1 = arg2;
                    o2 = arg1;
                    i1 = api.V7.o.c0(o1, o2, i3, i4, i5, o6);
                    if (i1 > 0) { block = 5; continue; }
                case 4:
                    return o0;
                case 5:
                    i0 = ((api.java.lang.String) arg1).length();
                    i4 = i1 + i0;
                    i6 = 4;
                    i7 = 0;
                    o7 = null;
                    o3 = "&";
                    i5 = 0;
                    o5 = null;
                    o2 = arg2;
                    i0 = api.V7.o.c0(o2, o3, i4, i5, i6, o7);
                    o2 = "substring(...)";
                    if (i0 <= 0) { block = 7; continue; }
                case 6:
                    iA1 = ((api.java.lang.String) arg1).length();
                    i1 = i1 + iA1;
                    arg1 = ((api.java.lang.String) arg2).substring(i1, i0);
                    api.kotlin.jvm.internal.p.e(arg1, o2);
                    block = 8; continue;
                case 7:
                    iA1 = ((api.java.lang.String) arg1).length();
                    i1 = i1 + iA1;
                    arg1 = ((api.java.lang.String) arg2).substring(i1);
                    api.kotlin.jvm.internal.p.e(arg1, o2);
                case 8:
                    arg1 = ((api.t4.x) self).e(arg1);
                    return arg1;
                case 9:
                    return o0;
            }
        }
    }

    /** h(Ljava/lang/String;)Z */
    public static int h(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o3 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "url";
                    api.kotlin.jvm.internal.p.f(arg1, o0);
                    o0 = "content://";
                    i1 = 0;
                    o1 = null;
                    i2 = 2;
                    i3 = 0;
                    o3 = null;
                    i0 = api.V7.o.K(arg1, o0, i1, i2, o3);
                    if (i0 != 0) { block = 3; continue; }
                case 1:
                    o0 = "file://";
                    i0 = api.V7.o.K(arg1, o0, i1, i2, o3);
                    if (i0 != 0) { block = 3; continue; }
                case 2:
                    o0 = "storage";
                    iA1 = api.V7.o.K(arg1, o0, i1, i2, o3);
                    if (iA1 == 0) { block = 4; continue; }
                case 3:
                    i1 = 1;
                case 4:
                    return i1;
            }
        }
    }

    /** i(Ljava/lang/String;)Ljava/lang/String; */
    public static Object i(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        int i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "url";
                    api.kotlin.jvm.internal.p.f(arg1, o0);
                    o0 = api.t4.x.c;
                    i1 = ((api.V7.k) o0).a(arg1);
                    if (i1 != 0) { block = 2; continue; }
                case 1:
                    return arg1;
                case 2:
                    o1 = api.t4.x$a.e;
                    arg1 = ((api.V7.k) o0).g(arg1, o1);
                    return arg1;
            }
        }
    }
}
