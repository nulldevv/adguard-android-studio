package lowered.D;

/** D.b$h */
public final class b$h {
    /** [LD/b$e; */
    public Object[] e;
    /** LD/b; */
    public Object i;
    /** Ljava/util/Map; */
    public Object j;
    /** Ljava/util/Map; */
    public Object k;

    /** <init>([LD/b$e;LD/b;Ljava/util/Map;Ljava/util/Map;)V */
    public static void initialize(Object self, Object arg1, Object arg2, Object arg3, Object arg4) throws Throwable {
        int iA1 = 0;
        ((api.D.b$h) self).e = arg1;
        ((api.D.b$h) self).i = arg2;
        ((api.D.b$h) self).j = arg3;
        ((api.D.b$h) self).k = arg4;
        iA1 = 1;
        ((api.kotlin.jvm.internal.r) self).$init(iA1);
        return;
    }

    /** invoke(Ljava/lang/Object;)Ljava/lang/Object; */
    public static Object invoke(Object self, Object arg1) throws Throwable {
        arg1 = bridge.Runtime.cast(arg1, api.java.util.List.class);
        ((api.D.b$h) self).invoke(arg1);
        arg1 = api.m6.E.a;
        return arg1;
    }

    /** invoke(Ljava/util/List;)V */
    public static void invoke$2(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null, o7 = null;
        int i0 = 0, i2 = 0, i8 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "list";
                    api.kotlin.jvm.internal.p.f(arg1, o0);
                    o0 = ((api.D.b$h) self).e;
                    o1 = api.D.b$e.TrafficFiltering;
                    i0 = api.n6.i.D(o0, o1);
                    i8 = 10;
                    if (i0 == 0) { block = 5; continue; }
                case 1:
                    o1 = ((api.D.b$h) self).i;
                    o0 = ((api.D.b) o1).o();
                    o3 = api.java.util.ArrayList.$allocate();
                    i2 = api.n6.q.x(o0, i8);
                    ((api.java.util.ArrayList) o3).$init(i2);
                    o0 = ((api.java.lang.Iterable) o0).iterator();
                case 2:
                    i2 = ((api.java.util.Iterator) o0).hasNext();
                    if (i2 == 0) { block = 4; continue; }
                case 3:
                    o2 = ((api.java.util.Iterator) o0).next();
                    o2 = bridge.Runtime.cast(o2, api.s1.g.class);
                    o2 = ((api.s1.g) o2).a();
                    ((api.java.util.Collection) o3).add(o2);
                    block = 2; continue;
                case 4:
                    o4 = ((api.D.b$h) self).j;
                    o5 = ((api.D.b$h) self).k;
                    o6 = api.D.b$h$c.e;
                    o7 = api.D.b$h$d.e;
                    o2 = arg1;
                    api.D.b.a(o1, o2, o3, o4, o5, o6, o7);
                case 5:
                    o0 = ((api.D.b$h) self).e;
                    o1 = api.D.b$e.AdBlocking;
                    i0 = api.n6.i.D(o0, o1);
                    if (i0 == 0) { block = 10; continue; }
                case 6:
                    o1 = ((api.D.b$h) self).i;
                    o0 = ((api.D.b) o1).j();
                    o3 = api.java.util.ArrayList.$allocate();
                    i2 = api.n6.q.x(o0, i8);
                    ((api.java.util.ArrayList) o3).$init(i2);
                    o0 = ((api.java.lang.Iterable) o0).iterator();
                case 7:
                    i2 = ((api.java.util.Iterator) o0).hasNext();
                    if (i2 == 0) { block = 9; continue; }
                case 8:
                    o2 = ((api.java.util.Iterator) o0).next();
                    o2 = bridge.Runtime.cast(o2, api.s1.g.class);
                    o2 = ((api.s1.g) o2).a();
                    ((api.java.util.Collection) o3).add(o2);
                    block = 7; continue;
                case 9:
                    o4 = ((api.D.b$h) self).j;
                    o5 = ((api.D.b$h) self).k;
                    o6 = api.D.b$h$e.e;
                    o7 = api.D.b$h$f.e;
                    o2 = arg1;
                    api.D.b.a(o1, o2, o3, o4, o5, o6, o7);
                case 10:
                    o0 = ((api.D.b$h) self).e;
                    o1 = api.D.b$e.HttpsFiltering;
                    i0 = api.n6.i.D(o0, o1);
                    if (i0 == 0) { block = 15; continue; }
                case 11:
                    o1 = ((api.D.b$h) self).i;
                    o0 = ((api.D.b) o1).k();
                    o3 = api.java.util.ArrayList.$allocate();
                    i2 = api.n6.q.x(o0, i8);
                    ((api.java.util.ArrayList) o3).$init(i2);
                    o0 = ((api.java.lang.Iterable) o0).iterator();
                case 12:
                    i2 = ((api.java.util.Iterator) o0).hasNext();
                    if (i2 == 0) { block = 14; continue; }
                case 13:
                    o2 = ((api.java.util.Iterator) o0).next();
                    o2 = bridge.Runtime.cast(o2, api.s1.g.class);
                    o2 = ((api.s1.g) o2).a();
                    ((api.java.util.Collection) o3).add(o2);
                    block = 12; continue;
                case 14:
                    o4 = ((api.D.b$h) self).j;
                    o5 = ((api.D.b$h) self).k;
                    o6 = api.D.b$h$g.e;
                    o7 = api.D.b$h$h.e;
                    o2 = arg1;
                    api.D.b.a(o1, o2, o3, o4, o5, o6, o7);
                    o1 = ((api.D.b$h) self).i;
                    o3 = ((api.D.b) o1).l();
                    o4 = ((api.D.b$h) self).j;
                    o5 = ((api.D.b$h) self).k;
                    o6 = api.D.b$h$a.e;
                    o7 = api.D.b$h$b.e;
                    api.D.b.a(o1, o2, o3, o4, o5, o6, o7);
                case 15:
                    return;
            }
        }
    }
}
