package lowered.C;

/** C.c */
public final class c {
    /** LC/c$a; */
    public static Object u;
    public String e;
    public String i;
    public String j;
    /** Ljava/util/List; */
    public Object k;
    /** Ljava/util/List; */
    public Object l;
    /** Ljava/util/List; */
    public Object m;
    public String n;
    public String o;
    public String p;
    /** Ljava/lang/Boolean; */
    public Object q;
    /** Ljava/lang/Boolean; */
    public Object r;
    /** Ljava/util/Map; */
    public Object s;
    /** Ljava/util/Map; */
    public Object t;

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        Object o0 = null, o1 = null;
        int i1 = 0;
        o0 = api.C.c$a.$allocate();
        i1 = 0;
        o1 = null;
        ((api.C.c$a) o0).$init(o1);
        api.C.c.u = o0;
        return;
    }

    /** <init>(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/util/List;Ljava/util/List;Ljava/util/List;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Boolean;Ljava/lang/Boolean;)V */
    public static void initialize(Object self, Object arg1, Object arg2, Object arg3, Object arg4, Object arg5, Object arg6, Object arg7, Object arg8, Object arg9, Object arg10, Object arg11) throws Throwable {
        ((api.java.lang.Object) self).$init();
        ((api.C.c) self).e = arg1;
        ((api.C.c) self).i = arg2;
        ((api.C.c) self).j = arg3;
        ((api.C.c) self).k = arg4;
        ((api.C.c) self).l = arg5;
        ((api.C.c) self).m = arg6;
        ((api.C.c) self).n = arg7;
        ((api.C.c) self).o = arg8;
        ((api.C.c) self).p = arg9;
        ((api.C.c) self).q = arg10;
        ((api.C.c) self).r = arg11;
        arg1 = api.java.util.HashMap.$allocate();
        ((api.java.util.HashMap) arg1).$init();
        ((api.C.c) self).s = arg1;
        arg1 = api.java.util.HashMap.$allocate();
        ((api.java.util.HashMap) arg1).$init();
        ((api.C.c) self).t = arg1;
        return;
    }

    /** a(LC/c;)Ljava/util/Map; */
    public static Object a(Object arg1) throws Throwable {
        arg1 = ((api.C.c) arg1).t;
        return arg1;
    }

    /** b(LC/c;)Ljava/util/Map; */
    public static Object b(Object arg1) throws Throwable {
        arg1 = ((api.C.c) arg1).s;
        return arg1;
    }

    /** c()Ljava/lang/String; */
    public static Object c(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.C.c) self).n;
        return o0;
    }

    /** d()Ljava/lang/String; */
    public static Object d(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.C.c) self).p;
        return o0;
    }

    /** e()Ljava/util/List; */
    public static Object e(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.C.c) self).l;
        return o0;
    }

    /** equals(Ljava/lang/Object;)Z */
    public static int $equals(Object self, Object arg1) throws Throwable {
        Object o1 = null, o2 = null, o3 = null;
        int i0 = 0, i1 = 0, i2 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = 1;
                    if (self != arg1) { block = 2; continue; }
                case 1:
                    return i0;
                case 2:
                    i1 = (arg1 instanceof api.C.c ? 1 : 0);
                    i2 = 0;
                    o2 = null;
                    if (i1 != 0) { block = 4; continue; }
                case 3:
                    return i2;
                case 4:
                    arg1 = bridge.Runtime.cast(arg1, api.C.c.class);
                    o1 = ((api.C.c) self).e;
                    o3 = ((api.C.c) arg1).e;
                    i1 = api.kotlin.jvm.internal.p.b(o1, o3);
                    if (i1 != 0) { block = 6; continue; }
                case 5:
                    return i2;
                case 6:
                    o1 = ((api.C.c) self).i;
                    o3 = ((api.C.c) arg1).i;
                    i1 = api.kotlin.jvm.internal.p.b(o1, o3);
                    if (i1 != 0) { block = 8; continue; }
                case 7:
                    return i2;
                case 8:
                    o1 = ((api.C.c) self).j;
                    o3 = ((api.C.c) arg1).j;
                    i1 = api.kotlin.jvm.internal.p.b(o1, o3);
                    if (i1 != 0) { block = 10; continue; }
                case 9:
                    return i2;
                case 10:
                    o1 = ((api.C.c) self).k;
                    o3 = ((api.C.c) arg1).k;
                    i1 = api.kotlin.jvm.internal.p.b(o1, o3);
                    if (i1 != 0) { block = 12; continue; }
                case 11:
                    return i2;
                case 12:
                    o1 = ((api.C.c) self).l;
                    o3 = ((api.C.c) arg1).l;
                    i1 = api.kotlin.jvm.internal.p.b(o1, o3);
                    if (i1 != 0) { block = 14; continue; }
                case 13:
                    return i2;
                case 14:
                    o1 = ((api.C.c) self).m;
                    o3 = ((api.C.c) arg1).m;
                    i1 = api.kotlin.jvm.internal.p.b(o1, o3);
                    if (i1 != 0) { block = 16; continue; }
                case 15:
                    return i2;
                case 16:
                    o1 = ((api.C.c) self).n;
                    o3 = ((api.C.c) arg1).n;
                    i1 = api.kotlin.jvm.internal.p.b(o1, o3);
                    if (i1 != 0) { block = 18; continue; }
                case 17:
                    return i2;
                case 18:
                    o1 = ((api.C.c) self).o;
                    o3 = ((api.C.c) arg1).o;
                    i1 = api.kotlin.jvm.internal.p.b(o1, o3);
                    if (i1 != 0) { block = 20; continue; }
                case 19:
                    return i2;
                case 20:
                    o1 = ((api.C.c) self).p;
                    o3 = ((api.C.c) arg1).p;
                    i1 = api.kotlin.jvm.internal.p.b(o1, o3);
                    if (i1 != 0) { block = 22; continue; }
                case 21:
                    return i2;
                case 22:
                    o1 = ((api.C.c) self).q;
                    o3 = ((api.C.c) arg1).q;
                    i1 = api.kotlin.jvm.internal.p.b(o1, o3);
                    if (i1 != 0) { block = 24; continue; }
                case 23:
                    return i2;
                case 24:
                    o1 = ((api.C.c) self).r;
                    arg1 = ((api.C.c) arg1).r;
                    iA1 = api.kotlin.jvm.internal.p.b(o1, arg1);
                    if (iA1 != 0) { block = 26; continue; }
                case 25:
                    return i2;
                case 26:
                    return i0;
            }
        }
    }

    /** f(LF5/f;)Ljava/lang/String; */
    public static Object f(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = "localization";
        api.kotlin.jvm.internal.p.g(arg1, o0);
        o0 = ((api.C.c) self).t;
        o1 = ((api.C.c) self).i;
        arg1 = ((api.C.c) self).h(o0, o1, arg1);
        return arg1;
    }

    /** g(LF5/f;)Ljava/lang/String; */
    public static Object g(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = "localization";
        api.kotlin.jvm.internal.p.g(arg1, o0);
        o0 = ((api.C.c) self).s;
        o1 = ((api.C.c) self).e;
        arg1 = ((api.C.c) self).h(o0, o1, arg1);
        return arg1;
    }

    /** h(Ljava/util/Map;Ljava/lang/String;LF5/f;)Ljava/lang/String; */
    public static Object h(Object self, Object arg1, Object arg2, Object arg3) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, i4 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.java.util.Map) arg1).isEmpty();
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    return arg2;
                case 2:
                    o0 = ((api.F5.f) arg3).a();
                    o0 = ((api.F5.e) o0).c();
                    arg3 = ((api.F5.f) arg3).a();
                    arg3 = ((api.F5.e) arg3).a();
                    arg1 = ((api.java.util.Map) arg1).entrySet();
                    arg1 = ((api.java.util.Set) arg1).iterator();
                    i1 = 0;
                    o1 = null;
                case 3:
                    i2 = ((api.java.util.Iterator) arg1).hasNext();
                    if (i2 == 0) { block = 8; continue; }
                case 4:
                    o2 = ((api.java.util.Iterator) arg1).next();
                    o2 = bridge.Runtime.cast(o2, api.java.util.Map$Entry.class);
                    o3 = ((api.java.util.Map$Entry) o2).getKey();
                    o3 = bridge.Runtime.cast(o3, api.java.lang.String.class);
                    o2 = ((api.java.util.Map$Entry) o2).getValue();
                    o2 = bridge.Runtime.cast(o2, api.java.lang.String.class);
                    i4 = api.kotlin.jvm.internal.p.b(o3, o0);
                    if (i4 == 0) { block = 6; continue; }
                case 5:
                    return o2;
                case 6:
                    i3 = api.kotlin.jvm.internal.p.b(o3, arg3);
                    if (i3 == 0) { block = 3; continue; }
                case 7:
                    o1 = o2;
                    block = 3; continue;
                case 8:
                    if (o1 != null) { block = 10; continue; }
                case 9:
                    block = 11; continue;
                case 10:
                    arg2 = o1;
                case 11:
                    return arg2;
            }
        }
    }

    /** hashCode()I */
    public static int $hashCode(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i0 = 0, i1 = 0, i2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.C.c) self).e;
                    i1 = 0;
                    o1 = null;
                    if (o0 != null) { block = 2; continue; }
                case 1:
                    i0 = i1;
                    block = 3; continue;
                case 2:
                    i0 = ((api.java.lang.String) o0).$hashCode();
                case 3:
                    i0 = i0 * 31;
                    o2 = ((api.C.c) self).i;
                    if (o2 != null) { block = 5; continue; }
                case 4:
                    i2 = i1;
                    block = 6; continue;
                case 5:
                    i2 = ((api.java.lang.String) o2).$hashCode();
                case 6:
                    i0 = i0 + i2;
                    i0 = i0 * 31;
                    o2 = ((api.C.c) self).j;
                    if (o2 != null) { block = 8; continue; }
                case 7:
                    i2 = i1;
                    block = 9; continue;
                case 8:
                    i2 = ((api.java.lang.String) o2).$hashCode();
                case 9:
                    i0 = i0 + i2;
                    i0 = i0 * 31;
                    o2 = ((api.C.c) self).k;
                    if (o2 != null) { block = 11; continue; }
                case 10:
                    i2 = i1;
                    block = 12; continue;
                case 11:
                    i2 = ((api.java.lang.Object) o2).$hashCode();
                case 12:
                    i0 = i0 + i2;
                    i0 = i0 * 31;
                    o2 = ((api.C.c) self).l;
                    if (o2 != null) { block = 14; continue; }
                case 13:
                    i2 = i1;
                    block = 15; continue;
                case 14:
                    i2 = ((api.java.lang.Object) o2).$hashCode();
                case 15:
                    i0 = i0 + i2;
                    i0 = i0 * 31;
                    o2 = ((api.C.c) self).m;
                    if (o2 != null) { block = 17; continue; }
                case 16:
                    i2 = i1;
                    block = 18; continue;
                case 17:
                    i2 = ((api.java.lang.Object) o2).$hashCode();
                case 18:
                    i0 = i0 + i2;
                    i0 = i0 * 31;
                    o2 = ((api.C.c) self).n;
                    if (o2 != null) { block = 20; continue; }
                case 19:
                    i2 = i1;
                    block = 21; continue;
                case 20:
                    i2 = ((api.java.lang.String) o2).$hashCode();
                case 21:
                    i0 = i0 + i2;
                    i0 = i0 * 31;
                    o2 = ((api.C.c) self).o;
                    if (o2 != null) { block = 23; continue; }
                case 22:
                    i2 = i1;
                    block = 24; continue;
                case 23:
                    i2 = ((api.java.lang.String) o2).$hashCode();
                case 24:
                    i0 = i0 + i2;
                    i0 = i0 * 31;
                    o2 = ((api.C.c) self).p;
                    if (o2 != null) { block = 26; continue; }
                case 25:
                    i2 = i1;
                    block = 27; continue;
                case 26:
                    i2 = ((api.java.lang.String) o2).$hashCode();
                case 27:
                    i0 = i0 + i2;
                    i0 = i0 * 31;
                    o2 = ((api.C.c) self).q;
                    if (o2 != null) { block = 29; continue; }
                case 28:
                    i2 = i1;
                    block = 30; continue;
                case 29:
                    i2 = ((api.java.lang.Object) o2).$hashCode();
                case 30:
                    i0 = i0 + i2;
                    i0 = i0 * 31;
                    o2 = ((api.C.c) self).r;
                    if (o2 != null) { block = 32; continue; }
                case 31:
                    block = 33; continue;
                case 32:
                    i1 = ((api.java.lang.Object) o2).$hashCode();
                case 33:
                    i0 = i0 + i1;
                    return i0;
            }
        }
    }

    /** i()Ljava/util/List; */
    public static Object i(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.C.c) self).k;
        return o0;
    }

    /** j()Ljava/lang/String; */
    public static Object j(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.C.c) self).e;
        return o0;
    }

    /** k()Ljava/lang/Boolean; */
    public static Object k(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.C.c) self).r;
        return o0;
    }

    /** l()Ljava/lang/String; */
    public static Object l(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.C.c) self).o;
        return o0;
    }

    /** m()Ljava/lang/String; */
    public static Object m(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.C.c) self).o;
                    i0 = ((api.C.c) self).p(o0);
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    o0 = ((api.C.c) self).o;
                    return o0;
                case 2:
                    o0 = ((api.C.c) self).n;
                    i0 = ((api.C.c) self).p(o0);
                    if (i0 == 0) { block = 4; continue; }
                case 3:
                    o0 = ((api.C.c) self).n;
                    return o0;
                case 4:
                    i0 = 0;
                    o0 = null;
                    return o0;
            }
        }
    }

    /** n()Ljava/lang/String; */
    public static Object n(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.C.c) self).j;
        return o0;
    }

    /** o()Ljava/lang/Boolean; */
    public static Object o(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.C.c) self).q;
        return o0;
    }

    /** p(Ljava/lang/String;)Z */
    public static int p(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int i0 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    if (arg1 == null) { block = 5; continue; }
                case 1:
                    i0 = api.N8.o.y(arg1);
                    if (i0 == 0) { block = 3; continue; }
                case 2:
                    block = 5; continue;
                case 3:
                    o0 = api.x5.y.a;
                    iA1 = ((api.x5.y) o0).h(arg1);
                    if (iA1 != 0) { block = 5; continue; }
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

    /** q(Ljava/lang/Boolean;)V */
    public static void q(Object self, Object arg1) throws Throwable {
        ((api.C.c) self).q = arg1;
        return;
    }

    /** serialize(Lc4/b;)V */
    public static void serialize(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null;
        int i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "view";
                    api.kotlin.jvm.internal.p.g(arg1, o0);
                    o0 = "name";
                    o1 = ((api.C.c) self).e;
                    ((api.c4.b) arg1).e(o0, o1);
                    o0 = "description";
                    o1 = ((api.C.c) self).i;
                    ((api.c4.b) arg1).e(o0, o1);
                    o0 = "version";
                    o1 = ((api.C.c) self).j;
                    ((api.c4.b) arg1).e(o0, o1);
                    o0 = ((api.C.c) self).n;
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    o1 = "downloadURL";
                    ((api.c4.b) arg1).e(o1, o0);
                case 2:
                    o0 = ((api.C.c) self).o;
                    if (o0 == null) { block = 4; continue; }
                case 3:
                    o1 = "updateURL";
                    ((api.c4.b) arg1).e(o1, o0);
                case 4:
                    o0 = ((api.C.c) self).p;
                    if (o0 == null) { block = 6; continue; }
                case 5:
                    o1 = "homepageURL";
                    ((api.c4.b) arg1).e(o1, o0);
                case 6:
                    o0 = ((api.C.c) self).q;
                    if (o0 == null) { block = 8; continue; }
                case 7:
                    o1 = "is_style";
                    ((api.c4.b) arg1).o(o1, o0);
                case 8:
                    o0 = ((api.C.c) self).r;
                    if (o0 == null) { block = 10; continue; }
                case 9:
                    o1 = "unsafe_csp_required";
                    ((api.c4.b) arg1).o(o1, o0);
                case 10:
                    o0 = ((api.C.c) self).k;
                    if (o0 == null) { block = 12; continue; }
                case 11:
                    o1 = "match";
                    o2 = api.C.c$b.e;
                    ((api.c4.b) arg1).h(o1, o0, o2);
                case 12:
                    o0 = ((api.C.c) self).l;
                    if (o0 == null) { block = 14; continue; }
                case 13:
                    o1 = "include";
                    o2 = api.C.c$c.e;
                    ((api.c4.b) arg1).h(o1, o0, o2);
                case 14:
                    o0 = ((api.C.c) self).m;
                    if (o0 == null) { block = 16; continue; }
                case 15:
                    o1 = "exclude";
                    o2 = api.C.c$d.e;
                    ((api.c4.b) arg1).h(o1, o0, o2);
                case 16:
                    o0 = ((api.C.c) self).s;
                    o0 = ((api.java.util.Map) o0).entrySet();
                    o0 = ((api.java.util.Set) o0).iterator();
                case 17:
                    i1 = ((api.java.util.Iterator) o0).hasNext();
                    if (i1 == 0) { block = 19; continue; }
                case 18:
                    o1 = ((api.java.util.Iterator) o0).next();
                    o1 = bridge.Runtime.cast(o1, api.java.util.Map$Entry.class);
                    o2 = ((api.java.util.Map$Entry) o1).getKey();
                    o2 = bridge.Runtime.cast(o2, api.java.lang.String.class);
                    o1 = ((api.java.util.Map$Entry) o1).getValue();
                    o1 = bridge.Runtime.cast(o1, api.java.lang.String.class);
                    o3 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o3).$init();
                    o4 = "name:";
                    ((api.java.lang.StringBuilder) o3).append(o4);
                    ((api.java.lang.StringBuilder) o3).append(o2);
                    o2 = ((api.java.lang.StringBuilder) o3).$toString();
                    ((api.c4.b) arg1).e(o2, o1);
                    block = 17; continue;
                case 19:
                    o0 = ((api.C.c) self).t;
                    o0 = ((api.java.util.Map) o0).entrySet();
                    o0 = ((api.java.util.Set) o0).iterator();
                case 20:
                    i1 = ((api.java.util.Iterator) o0).hasNext();
                    if (i1 == 0) { block = 22; continue; }
                case 21:
                    o1 = ((api.java.util.Iterator) o0).next();
                    o1 = bridge.Runtime.cast(o1, api.java.util.Map$Entry.class);
                    o2 = ((api.java.util.Map$Entry) o1).getKey();
                    o2 = bridge.Runtime.cast(o2, api.java.lang.String.class);
                    o1 = ((api.java.util.Map$Entry) o1).getValue();
                    o1 = bridge.Runtime.cast(o1, api.java.lang.String.class);
                    o3 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o3).$init();
                    o4 = "description:";
                    ((api.java.lang.StringBuilder) o3).append(o4);
                    ((api.java.lang.StringBuilder) o3).append(o2);
                    o2 = ((api.java.lang.StringBuilder) o3).$toString();
                    ((api.c4.b) arg1).e(o2, o1);
                    block = 20; continue;
                case 22:
                    return;
            }
        }
    }

    /** toString()Ljava/lang/String; */
    public static Object $toString(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null, o7 = null, o8 = null, o9 = null, o10 = null, o11 = null, o12 = null;
        o0 = ((api.C.c) self).e;
        o1 = ((api.C.c) self).i;
        o2 = ((api.C.c) self).j;
        o3 = ((api.C.c) self).k;
        o4 = ((api.C.c) self).l;
        o5 = ((api.C.c) self).m;
        o6 = ((api.C.c) self).n;
        o7 = ((api.C.c) self).o;
        o8 = ((api.C.c) self).p;
        o9 = ((api.C.c) self).q;
        o10 = ((api.C.c) self).r;
        o11 = api.java.lang.StringBuilder.$allocate();
        ((api.java.lang.StringBuilder) o11).$init();
        o12 = "ExtensionMeta(name=";
        ((api.java.lang.StringBuilder) o11).append(o12);
        ((api.java.lang.StringBuilder) o11).append(o0);
        o0 = ", description=";
        ((api.java.lang.StringBuilder) o11).append(o0);
        ((api.java.lang.StringBuilder) o11).append(o1);
        o0 = ", version=";
        ((api.java.lang.StringBuilder) o11).append(o0);
        ((api.java.lang.StringBuilder) o11).append(o2);
        o0 = ", match=";
        ((api.java.lang.StringBuilder) o11).append(o0);
        ((api.java.lang.StringBuilder) o11).append$2(o3);
        o0 = ", include=";
        ((api.java.lang.StringBuilder) o11).append(o0);
        ((api.java.lang.StringBuilder) o11).append$2(o4);
        o0 = ", exclude=";
        ((api.java.lang.StringBuilder) o11).append(o0);
        ((api.java.lang.StringBuilder) o11).append$2(o5);
        o0 = ", downloadUrl=";
        ((api.java.lang.StringBuilder) o11).append(o0);
        ((api.java.lang.StringBuilder) o11).append(o6);
        o0 = ", updateUrl=";
        ((api.java.lang.StringBuilder) o11).append(o0);
        ((api.java.lang.StringBuilder) o11).append(o7);
        o0 = ", homepageUrl=";
        ((api.java.lang.StringBuilder) o11).append(o0);
        ((api.java.lang.StringBuilder) o11).append(o8);
        o0 = ", isStyle=";
        ((api.java.lang.StringBuilder) o11).append(o0);
        ((api.java.lang.StringBuilder) o11).append$2(o9);
        o0 = ", unsafeCspRequired=";
        ((api.java.lang.StringBuilder) o11).append(o0);
        ((api.java.lang.StringBuilder) o11).append$2(o10);
        o0 = ")";
        ((api.java.lang.StringBuilder) o11).append(o0);
        o0 = ((api.java.lang.StringBuilder) o11).$toString();
        return o0;
    }
}
