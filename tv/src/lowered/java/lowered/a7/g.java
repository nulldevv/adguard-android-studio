package lowered.a7;

/** a7.g */
public final class g {
    /** La7/g; */
    public static Object a;
    /** Ljava/util/Map; */
    public static Object b;
    /** Ljava/util/Map; */
    public static Object c;
    /** Ljava/util/Set; */
    public static Object d;
    /** Ljava/util/Set; */
    public static Object e;
    /** Ljava/util/Set; */
    public static Object f;

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null, o7 = null, o8 = null, o9 = null, o10 = null;
        int i2 = 0, i3 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.a7.g.$allocate();
                    ((api.a7.g) o0).$init();
                    api.a7.g.a = o0;
                    o0 = api.O6.k$a.s;
                    o1 = "name";
                    o1 = api.a7.h.b(o0, o1);
                    o2 = api.O6.k.k;
                    o3 = api.m6.t.a(o1, o2);
                    o1 = "ordinal";
                    o0 = api.a7.h.b(o0, o1);
                    o1 = api.q7.f.j(o1);
                    o4 = api.m6.t.a(o0, o1);
                    o0 = api.O6.k$a.V;
                    o1 = "size";
                    o0 = api.a7.h.a(o0, o1);
                    o2 = api.q7.f.j(o1);
                    o5 = api.m6.t.a(o0, o2);
                    o0 = api.O6.k$a.Z;
                    o2 = api.a7.h.a(o0, o1);
                    o1 = api.q7.f.j(o1);
                    o6 = api.m6.t.a(o2, o1);
                    o1 = api.O6.k$a.g;
                    o2 = "length";
                    o1 = api.a7.h.b(o1, o2);
                    o2 = api.q7.f.j(o2);
                    o7 = api.m6.t.a(o1, o2);
                    o1 = "keys";
                    o1 = api.a7.h.a(o0, o1);
                    o2 = "keySet";
                    o2 = api.q7.f.j(o2);
                    o8 = api.m6.t.a(o1, o2);
                    o1 = "values";
                    o2 = api.a7.h.a(o0, o1);
                    o1 = api.q7.f.j(o1);
                    o9 = api.m6.t.a(o2, o1);
                    o1 = "entries";
                    o0 = api.a7.h.a(o0, o1);
                    o1 = "entrySet";
                    o1 = api.q7.f.j(o1);
                    o10 = api.m6.t.a(o0, o1);
                    o0 = new api.m6.n[] {(api.m6.n) o3, (api.m6.n) o4, (api.m6.n) o5, (api.m6.n) o6, (api.m6.n) o7, (api.m6.n) o8, (api.m6.n) o9, (api.m6.n) o10};
                    o0 = api.n6.L.k(o0);
                    api.a7.g.b = o0;
                    o0 = ((api.java.util.Map) o0).entrySet();
                    o1 = api.java.util.ArrayList.$allocate();
                    i2 = 10;
                    i3 = api.n6.q.x(o0, i2);
                    ((api.java.util.ArrayList) o1).$init(i3);
                    o0 = ((api.java.lang.Iterable) o0).iterator();
                case 1:
                    i3 = ((api.java.util.Iterator) o0).hasNext();
                    if (i3 == 0) { block = 3; continue; }
                case 2:
                    o3 = ((api.java.util.Iterator) o0).next();
                    o3 = bridge.Runtime.cast(o3, api.java.util.Map$Entry.class);
                    o4 = api.m6.n.$allocate();
                    o5 = ((api.java.util.Map$Entry) o3).getKey();
                    o5 = bridge.Runtime.cast(o5, api.q7.c.class);
                    o5 = ((api.q7.c) o5).g();
                    o3 = ((api.java.util.Map$Entry) o3).getValue();
                    ((api.m6.n) o4).$init(o5, o3);
                    ((api.java.util.Collection) o1).add(o4);
                    block = 1; continue;
                case 3:
                    o0 = api.java.util.LinkedHashMap.$allocate();
                    ((api.java.util.LinkedHashMap) o0).$init();
                    o1 = ((api.java.lang.Iterable) o1).iterator();
                case 4:
                    i3 = ((api.java.util.Iterator) o1).hasNext();
                    if (i3 == 0) { block = 8; continue; }
                case 5:
                    o3 = ((api.java.util.Iterator) o1).next();
                    o3 = bridge.Runtime.cast(o3, api.m6.n.class);
                    o4 = ((api.m6.n) o3).d();
                    o4 = bridge.Runtime.cast(o4, api.q7.f.class);
                    o5 = ((api.java.util.Map) o0).get(o4);
                    if (o5 != null) { block = 7; continue; }
                case 6:
                    o5 = api.java.util.ArrayList.$allocate();
                    ((api.java.util.ArrayList) o5).$init();
                    ((api.java.util.Map) o0).put(o4, o5);
                case 7:
                    o5 = bridge.Runtime.cast(o5, api.java.util.List.class);
                    o3 = ((api.m6.n) o3).c();
                    o3 = bridge.Runtime.cast(o3, api.q7.f.class);
                    ((api.java.util.List) o5).add(o3);
                    block = 4; continue;
                case 8:
                    o1 = api.java.util.LinkedHashMap.$allocate();
                    i3 = ((api.java.util.Map) o0).size();
                    i3 = api.n6.L.d(i3);
                    ((api.java.util.LinkedHashMap) o1).$init(i3);
                    o0 = ((api.java.util.Map) o0).entrySet();
                    o0 = ((api.java.lang.Iterable) o0).iterator();
                case 9:
                    i3 = ((api.java.util.Iterator) o0).hasNext();
                    if (i3 == 0) { block = 11; continue; }
                case 10:
                    o3 = ((api.java.util.Iterator) o0).next();
                    o3 = bridge.Runtime.cast(o3, api.java.util.Map$Entry.class);
                    o4 = ((api.java.util.Map$Entry) o3).getKey();
                    o3 = ((api.java.util.Map$Entry) o3).getValue();
                    o3 = bridge.Runtime.cast(o3, api.java.lang.Iterable.class);
                    o3 = api.n6.q.c0(o3);
                    ((api.java.util.Map) o1).put(o4, o3);
                    block = 9; continue;
                case 11:
                    api.a7.g.c = o1;
                    o0 = api.a7.g.b;
                    o1 = api.java.util.LinkedHashSet.$allocate();
                    ((api.java.util.LinkedHashSet) o1).$init();
                    o0 = ((api.java.util.Map) o0).entrySet();
                    o0 = ((api.java.util.Set) o0).iterator();
                case 12:
                    i3 = ((api.java.util.Iterator) o0).hasNext();
                    if (i3 == 0) { block = 14; continue; }
                case 13:
                    o3 = ((api.java.util.Iterator) o0).next();
                    o3 = bridge.Runtime.cast(o3, api.java.util.Map$Entry.class);
                    o4 = api.Q6.c.a;
                    o5 = ((api.java.util.Map$Entry) o3).getKey();
                    o5 = bridge.Runtime.cast(o5, api.q7.c.class);
                    o5 = ((api.q7.c) o5).e();
                    o5 = ((api.q7.c) o5).j();
                    o6 = "toUnsafe(...)";
                    api.kotlin.jvm.internal.p.e(o5, o6);
                    o4 = ((api.Q6.c) o4).n(o5);
                    api.kotlin.jvm.internal.p.c(o4);
                    o4 = ((api.q7.b) o4).b();
                    o3 = ((api.java.util.Map$Entry) o3).getValue();
                    o3 = bridge.Runtime.cast(o3, api.q7.f.class);
                    o3 = ((api.q7.c) o4).c(o3);
                    ((api.java.util.Collection) o1).add(o3);
                    block = 12; continue;
                case 14:
                    api.a7.g.d = o1;
                    o0 = api.a7.g.b;
                    o0 = ((api.java.util.Map) o0).keySet();
                    api.a7.g.e = o0;
                    o1 = api.java.util.ArrayList.$allocate();
                    i2 = api.n6.q.x(o0, i2);
                    ((api.java.util.ArrayList) o1).$init(i2);
                    o0 = ((api.java.lang.Iterable) o0).iterator();
                case 15:
                    i2 = ((api.java.util.Iterator) o0).hasNext();
                    if (i2 == 0) { block = 17; continue; }
                case 16:
                    o2 = ((api.java.util.Iterator) o0).next();
                    o2 = bridge.Runtime.cast(o2, api.q7.c.class);
                    o2 = ((api.q7.c) o2).g();
                    ((api.java.util.Collection) o1).add(o2);
                    block = 15; continue;
                case 17:
                    o0 = api.n6.q.d1(o1);
                    api.a7.g.f = o0;
                    return;
            }
        }
    }

    /** <init>()V */
    public static void initialize(Object self) throws Throwable {
        ((api.java.lang.Object) self).$init();
        return;
    }

    /** a()Ljava/util/Map; */
    public static Object a(Object self) throws Throwable {
        Object o0 = null;
        o0 = api.a7.g.b;
        return o0;
    }

    /** b(Lq7/f;)Ljava/util/List; */
    public static Object b(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "name1";
                    api.kotlin.jvm.internal.p.f(arg1, o0);
                    o0 = api.a7.g.c;
                    arg1 = ((api.java.util.Map) o0).get(arg1);
                    arg1 = bridge.Runtime.cast(arg1, api.java.util.List.class);
                    if (arg1 != null) { block = 2; continue; }
                case 1:
                    arg1 = api.n6.q.m();
                case 2:
                    return arg1;
            }
        }
    }

    /** c()Ljava/util/Set; */
    public static Object c(Object self) throws Throwable {
        Object o0 = null;
        o0 = api.a7.g.e;
        return o0;
    }

    /** d()Ljava/util/Set; */
    public static Object d(Object self) throws Throwable {
        Object o0 = null;
        o0 = api.a7.g.f;
        return o0;
    }
}
