package lowered.D;

/** D.a */
public final class a {
    /** LD/a$a; */
    public static Object g;
    public String a;
    public String b;
    public String c;
    public String d;
    public String e;
    public String f;

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        Object o0 = null, o1 = null;
        int i1 = 0;
        o0 = api.D.a$a.$allocate();
        i1 = 0;
        o1 = null;
        ((api.D.a$a) o0).$init(o1);
        api.D.a.g = o0;
        return;
    }

    /** <init>(Lcom/adguard/corelibs/proxy/FilterlistProcessor$Metadata;Ljava/lang/String;Ljava/lang/String;)V */
    public static void initialize(Object self, Object arg1, Object arg2, Object arg3) throws Throwable {
        Object o0 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "content";
                    api.kotlin.jvm.internal.p.g(arg2, o0);
                    o0 = "url";
                    api.kotlin.jvm.internal.p.g(arg3, o0);
                    ((api.java.lang.Object) self).$init();
                    ((api.D.a) self).a = arg2;
                    ((api.D.a) self).b = arg3;
                    arg3 = "";
                    ((api.D.a) self).c = arg3;
                    ((api.D.a) self).d = arg3;
                    ((api.D.a) self).e = arg3;
                    ((api.D.a) self).f = arg3;
                    arg2 = ((api.D.a) self).f(arg2);
                    if (arg1 == null) { block = 2; continue; }
                case 1:
                    o0 = ((api.com.adguard.corelibs.proxy.FilterlistProcessor$Metadata) arg1).title;
                    if (o0 != null) { block = 4; continue; }
                case 2:
                    o0 = ((api.D.a$b) arg2).c();
                    if (o0 != null) { block = 4; continue; }
                case 3:
                    o0 = arg3;
                case 4:
                    ((api.D.a) self).c = o0;
                    if (arg1 == null) { block = 6; continue; }
                case 5:
                    o0 = ((api.com.adguard.corelibs.proxy.FilterlistProcessor$Metadata) arg1).description;
                    if (o0 != null) { block = 8; continue; }
                case 6:
                    o0 = ((api.D.a$b) arg2).a();
                    if (o0 != null) { block = 8; continue; }
                case 7:
                    o0 = arg3;
                case 8:
                    ((api.D.a) self).d = o0;
                    if (arg1 == null) { block = 10; continue; }
                case 9:
                    o0 = ((api.com.adguard.corelibs.proxy.FilterlistProcessor$Metadata) arg1).homepage;
                    if (o0 != null) { block = 12; continue; }
                case 10:
                    o0 = ((api.D.a$b) arg2).b();
                    if (o0 != null) { block = 12; continue; }
                case 11:
                    o0 = arg3;
                case 12:
                    ((api.D.a) self).e = o0;
                    if (arg1 == null) { block = 16; continue; }
                case 13:
                    arg1 = ((api.com.adguard.corelibs.proxy.FilterlistProcessor$Metadata) arg1).version;
                    if (arg1 != null) { block = 15; continue; }
                case 14:
                    block = 16; continue;
                case 15:
                    arg3 = arg1;
                    block = 17; continue;
                case 16:
                    arg1 = ((api.D.a$b) arg2).d();
                    if (arg1 != null) { block = 15; continue; }
                case 17:
                    ((api.D.a) self).f = arg3;
                    return;
            }
        }
    }

    /** a()Ljava/lang/String; */
    public static Object a(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.D.a) self).a;
        return o0;
    }

    /** b()Ljava/lang/String; */
    public static Object b(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.D.a) self).d;
        return o0;
    }

    /** c()Ljava/lang/String; */
    public static Object c(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.D.a) self).c;
        return o0;
    }

    /** d()Ljava/lang/String; */
    public static Object d(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.D.a) self).b;
        return o0;
    }

    /** e()Ljava/lang/String; */
    public static Object e(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.x5.y.a;
                    o1 = ((api.D.a) self).b;
                    i0 = ((api.x5.y) o0).h(o1);
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    i0 = 0;
                    o0 = null;
                    block = 3; continue;
                case 2:
                    o0 = ((api.D.a) self).b;
                case 3:
                    return o0;
            }
        }
    }

    /** f(Ljava/lang/String;)LD/a$b; */
    public static Object f(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null, o7 = null, o8 = null, o10 = null, o11 = null;
        int i0 = 0, i1 = 0, i3 = 0, i4 = 0, i5 = 0, i6 = 0, i7 = 0, i8 = 0, i9 = 0, i10 = 0, i11 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = 0;
                    o0 = null;
                    i1 = 1;
                    o2 = api.java.util.LinkedHashMap.$allocate();
                    ((api.java.util.LinkedHashMap) o2).$init();
                    o3 = "\r\n";
                    o4 = "\r";
                    o5 = "\n";
                    o7 = new api.java.lang.String[] {(api.java.lang.String) o5, (api.java.lang.String) o3, (api.java.lang.String) o4};
                    i10 = 2;
                    i11 = 0;
                    o11 = null;
                    i8 = 0;
                    o8 = null;
                    i9 = 20;
                    o6 = arg1;
                    arg1 = api.N8.o.D0(o6, o7, i8, i9, i10, o11);
                    o3 = api.java.util.ArrayList.$allocate();
                    ((api.java.util.ArrayList) o3).$init();
                    arg1 = ((api.java.lang.Iterable) arg1).iterator();
                case 1:
                    i4 = ((api.java.util.Iterator) arg1).hasNext();
                    if (i4 == 0) { block = 7; continue; }
                case 2:
                    o4 = ((api.java.util.Iterator) arg1).next();
                    o5 = o4;
                    o5 = bridge.Runtime.cast(o5, api.java.lang.String.class);
                    o6 = new char[i1];
                    i4 = 58;
                    ((char[]) o6)[i0] = (char) i4;
                    i9 = 2;
                    i10 = 0;
                    o10 = null;
                    i7 = 0;
                    o7 = null;
                    i8 = 2;
                    o4 = api.N8.o.C0(o5, o6, i7, i8, i9, o10);
                    i5 = ((api.java.util.List) o4).size();
                    i6 = 2;
                    if (i5 == i6) { block = 4; continue; }
                case 3:
                    i4 = 0;
                    o4 = null;
                    block = 5; continue;
                case 4:
                    o5 = api.e7.n.$allocate();
                    o6 = ((api.java.util.List) o4).get(i0);
                    o6 = bridge.Runtime.cast(o6, api.java.lang.String.class);
                    o6 = api.N8.o.c1(o6);
                    o6 = ((api.java.lang.Object) o6).$toString();
                    o4 = ((api.java.util.List) o4).get(i1);
                    o4 = bridge.Runtime.cast(o4, api.java.lang.String.class);
                    o4 = api.N8.o.c1(o4);
                    o4 = ((api.java.lang.Object) o4).$toString();
                    ((api.e7.n) o5).$init(o6, o4);
                    o4 = o5;
                case 5:
                    if (o4 == null) { block = 1; continue; }
                case 6:
                    ((api.java.util.Collection) o3).add(o4);
                    block = 1; continue;
                case 7:
                    arg1 = ((api.java.lang.Iterable) o3).iterator();
                case 8:
                    i0 = ((api.java.util.Iterator) arg1).hasNext();
                    o1 = "version";
                    o3 = "description";
                    o4 = "homepage";
                    o5 = "title";
                    if (i0 == 0) { block = 27; continue; }
                case 9:
                    o0 = ((api.java.util.Iterator) arg1).next();
                    o0 = bridge.Runtime.cast(o0, api.e7.n.class);
                    o6 = ((api.e7.n) o0).a();
                    o6 = bridge.Runtime.cast(o6, api.java.lang.String.class);
                    o0 = ((api.e7.n) o0).b();
                    o0 = bridge.Runtime.cast(o0, api.java.lang.String.class);
                    i7 = ((api.java.lang.String) o6).$hashCode();
                    switch (i7) {
                        case -1859805255: block = 24; continue;
                        case -1313362339: block = 21; continue;
                        case -319706835: block = 18; continue;
                        case 219801977: block = 15; continue;
                        case 1033993352: block = 13; continue;
                        case 1994809339: block = 11; continue;
                    }
                case 10:
                    block = 8; continue;
                case 11:
                    o1 = "# Title";
                    i1 = ((api.java.lang.String) o6).$equals(o1);
                    if (i1 == 0) { block = 8; continue; }
                case 12:
                    block = 17; continue;
                case 13:
                    o1 = "# Name";
                    i1 = ((api.java.lang.String) o6).$equals(o1);
                    if (i1 != 0) { block = 17; continue; }
                case 14:
                    block = 8; continue;
                case 15:
                    o1 = "! Title";
                    i1 = ((api.java.lang.String) o6).$equals(o1);
                    if (i1 != 0) { block = 17; continue; }
                case 16:
                    block = 8; continue;
                case 17:
                    ((api.java.util.Map) o2).put(o5, o0);
                    block = 8; continue;
                case 18:
                    o1 = "! Homepage";
                    i1 = ((api.java.lang.String) o6).$equals(o1);
                    if (i1 != 0) { block = 20; continue; }
                case 19:
                    block = 8; continue;
                case 20:
                    ((api.java.util.Map) o2).put(o4, o0);
                    block = 8; continue;
                case 21:
                    o1 = "! Description";
                    i1 = ((api.java.lang.String) o6).$equals(o1);
                    if (i1 != 0) { block = 23; continue; }
                case 22:
                    block = 8; continue;
                case 23:
                    ((api.java.util.Map) o2).put(o3, o0);
                    block = 8; continue;
                case 24:
                    o3 = "! Version";
                    i3 = ((api.java.lang.String) o6).$equals(o3);
                    if (i3 != 0) { block = 26; continue; }
                case 25:
                    block = 8; continue;
                case 26:
                    ((api.java.util.Map) o2).put(o1, o0);
                    block = 8; continue;
                case 27:
                    arg1 = api.D.a$b.$allocate();
                    o0 = ((api.java.util.Map) o2).get(o5);
                    o0 = bridge.Runtime.cast(o0, api.java.lang.String.class);
                    o3 = ((api.java.util.Map) o2).get(o3);
                    o3 = bridge.Runtime.cast(o3, api.java.lang.String.class);
                    o4 = ((api.java.util.Map) o2).get(o4);
                    o4 = bridge.Runtime.cast(o4, api.java.lang.String.class);
                    o1 = ((api.java.util.Map) o2).get(o1);
                    o1 = bridge.Runtime.cast(o1, api.java.lang.String.class);
                    ((api.D.a$b) arg1).$init(o0, o3, o4, o1);
                    return arg1;
            }
        }
    }

    /** g(Ljava/lang/String;)V */
    public static void g(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        o0 = "<set-?>";
        api.kotlin.jvm.internal.p.g(arg1, o0);
        ((api.D.a) self).d = arg1;
        return;
    }

    /** h(Ljava/lang/String;)V */
    public static void h(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        o0 = "<set-?>";
        api.kotlin.jvm.internal.p.g(arg1, o0);
        ((api.D.a) self).e = arg1;
        return;
    }

    /** i(Ljava/lang/String;)V */
    public static void i(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        o0 = "<set-?>";
        api.kotlin.jvm.internal.p.g(arg1, o0);
        ((api.D.a) self).c = arg1;
        return;
    }

    /** j(Ljava/lang/String;)V */
    public static void j(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        o0 = "<set-?>";
        api.kotlin.jvm.internal.p.g(arg1, o0);
        ((api.D.a) self).f = arg1;
        return;
    }
}
