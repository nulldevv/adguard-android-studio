package lowered.t1;

/** t1.b */
public final class b {
    /** Lt1/b$a; */
    public static Object l;
    public String e;
    /** Ljava/util/Map; */
    public Object i;
    /** Ljava/util/Map; */
    public Object j;
    /** Ljava/util/Map; */
    public Object k;

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        Object o0 = null, o1 = null;
        int i1 = 0;
        o0 = api.t1.b$a.$allocate();
        i1 = 0;
        o1 = null;
        ((api.t1.b$a) o0).$init(o1);
        api.t1.b.l = o0;
        return;
    }

    /** <init>(Ljava/lang/String;Ljava/util/Map;Ljava/util/Map;Ljava/util/Map;)V */
    public static void initialize(Object self, Object arg1, Object arg2, Object arg3, Object arg4) throws Throwable {
        Object o0 = null;
        o0 = "timeUpdated";
        api.kotlin.jvm.internal.p.g(arg1, o0);
        ((api.java.lang.Object) self).$init();
        ((api.t1.b) self).e = arg1;
        ((api.t1.b) self).i = arg2;
        ((api.t1.b) self).j = arg3;
        ((api.t1.b) self).k = arg4;
        return;
    }

    /** a()Ljava/util/Map; */
    public static Object a(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.t1.b) self).k;
        return o0;
    }

    /** b()Ljava/util/Map; */
    public static Object b(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.t1.b) self).j;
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
                    i1 = (arg1 instanceof api.t1.b ? 1 : 0);
                    i2 = 0;
                    o2 = null;
                    if (i1 != 0) { block = 4; continue; }
                case 3:
                    return i2;
                case 4:
                    arg1 = bridge.Runtime.cast(arg1, api.t1.b.class);
                    o1 = ((api.t1.b) self).e;
                    o3 = ((api.t1.b) arg1).e;
                    i1 = api.kotlin.jvm.internal.p.b(o1, o3);
                    if (i1 != 0) { block = 6; continue; }
                case 5:
                    return i2;
                case 6:
                    o1 = ((api.t1.b) self).i;
                    o3 = ((api.t1.b) arg1).i;
                    i1 = api.kotlin.jvm.internal.p.b(o1, o3);
                    if (i1 != 0) { block = 8; continue; }
                case 7:
                    return i2;
                case 8:
                    o1 = ((api.t1.b) self).j;
                    o3 = ((api.t1.b) arg1).j;
                    i1 = api.kotlin.jvm.internal.p.b(o1, o3);
                    if (i1 != 0) { block = 10; continue; }
                case 9:
                    return i2;
                case 10:
                    o1 = ((api.t1.b) self).k;
                    arg1 = ((api.t1.b) arg1).k;
                    iA1 = api.kotlin.jvm.internal.p.b(o1, arg1);
                    if (iA1 != 0) { block = 12; continue; }
                case 11:
                    return i2;
                case 12:
                    return i0;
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
                    o0 = ((api.t1.b) self).e;
                    i0 = ((api.java.lang.String) o0).$hashCode();
                    i0 = i0 * 31;
                    o1 = ((api.t1.b) self).i;
                    i2 = 0;
                    o2 = null;
                    if (o1 != null) { block = 2; continue; }
                case 1:
                    i1 = i2;
                    block = 3; continue;
                case 2:
                    i1 = ((api.java.lang.Object) o1).$hashCode();
                case 3:
                    i0 = i0 + i1;
                    i0 = i0 * 31;
                    o1 = ((api.t1.b) self).j;
                    if (o1 != null) { block = 5; continue; }
                case 4:
                    i1 = i2;
                    block = 6; continue;
                case 5:
                    i1 = ((api.java.lang.Object) o1).$hashCode();
                case 6:
                    i0 = i0 + i1;
                    i0 = i0 * 31;
                    o1 = ((api.t1.b) self).k;
                    if (o1 != null) { block = 8; continue; }
                case 7:
                    block = 9; continue;
                case 8:
                    i2 = ((api.java.lang.Object) o1).$hashCode();
                case 9:
                    i0 = i0 + i2;
                    return i0;
            }
        }
    }

    /** serialize(Lc4/b;)V */
    public static void serialize(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null;
        int i2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "view";
                    api.kotlin.jvm.internal.p.g(arg1, o0);
                    o0 = "timeUpdated";
                    o1 = ((api.t1.b) self).e;
                    ((api.c4.b) arg1).e(o0, o1);
                    o0 = ((api.t1.b) self).i;
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    o1 = api.b4.e.$allocate();
                    ((api.b4.e) o1).$init(o0);
                    o0 = "categories";
                    ((api.c4.b) arg1).c(o0, o1);
                case 2:
                    o0 = ((api.t1.b) self).j;
                    if (o0 == null) { block = 7; continue; }
                case 3:
                    o1 = api.java.util.LinkedHashMap.$allocate();
                    i2 = ((api.java.util.Map) o0).size();
                    i2 = api.f7.L.d(i2);
                    ((api.java.util.LinkedHashMap) o1).$init(i2);
                    o0 = ((api.java.util.Map) o0).entrySet();
                    o0 = ((api.java.lang.Iterable) o0).iterator();
                case 4:
                    i2 = ((api.java.util.Iterator) o0).hasNext();
                    if (i2 == 0) { block = 6; continue; }
                case 5:
                    o2 = ((api.java.util.Iterator) o0).next();
                    o2 = bridge.Runtime.cast(o2, api.java.util.Map$Entry.class);
                    o3 = ((api.java.util.Map$Entry) o2).getKey();
                    o2 = ((api.java.util.Map$Entry) o2).getValue();
                    o2 = bridge.Runtime.cast(o2, api.t1.b$b.class);
                    ((api.java.util.Map) o1).put(o3, o2);
                    block = 4; continue;
                case 6:
                    o0 = api.b4.e.$allocate();
                    ((api.b4.e) o0).$init(o1);
                    o1 = "trackers";
                    ((api.c4.b) arg1).c(o1, o0);
                case 7:
                    o0 = ((api.t1.b) self).k;
                    if (o0 == null) { block = 9; continue; }
                case 8:
                    o1 = api.b4.e.$allocate();
                    ((api.b4.e) o1).$init(o0);
                    o0 = "trackerDomains";
                    ((api.c4.b) arg1).c(o0, o1);
                case 9:
                    return;
            }
        }
    }

    /** toString()Ljava/lang/String; */
    public static Object $toString(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null;
        o0 = ((api.t1.b) self).e;
        o1 = ((api.t1.b) self).i;
        o2 = ((api.t1.b) self).j;
        o3 = ((api.t1.b) self).k;
        o4 = api.java.lang.StringBuilder.$allocate();
        ((api.java.lang.StringBuilder) o4).$init();
        o5 = "CompaniesJson(timeUpdated=";
        ((api.java.lang.StringBuilder) o4).append(o5);
        ((api.java.lang.StringBuilder) o4).append(o0);
        o0 = ", categories=";
        ((api.java.lang.StringBuilder) o4).append(o0);
        ((api.java.lang.StringBuilder) o4).append$2(o1);
        o0 = ", trackers=";
        ((api.java.lang.StringBuilder) o4).append(o0);
        ((api.java.lang.StringBuilder) o4).append$2(o2);
        o0 = ", trackerDomains=";
        ((api.java.lang.StringBuilder) o4).append(o0);
        ((api.java.lang.StringBuilder) o4).append$2(o3);
        o0 = ")";
        ((api.java.lang.StringBuilder) o4).append(o0);
        o0 = ((api.java.lang.StringBuilder) o4).$toString();
        return o0;
    }
}
