package lowered.G7;

/** G7.c */
public final class c {
    /** LG7/c; */
    public static Object a;
    /** Ljava/util/Set; */
    public static Object b;

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.G7.c.$allocate();
                    ((api.G7.c) o0).$init();
                    api.G7.c.a = o0;
                    o0 = api.G7.i.NUMBER_TYPES;
                    o1 = api.java.util.ArrayList.$allocate();
                    i2 = 10;
                    i2 = api.f7.q.x(o0, i2);
                    ((api.java.util.ArrayList) o1).$init(i2);
                    o0 = ((api.java.lang.Iterable) o0).iterator();
                case 1:
                    i2 = ((api.java.util.Iterator) o0).hasNext();
                    if (i2 == 0) { block = 3; continue; }
                case 2:
                    o2 = ((api.java.util.Iterator) o0).next();
                    o2 = bridge.Runtime.cast(o2, api.G7.i.class);
                    o2 = api.G7.k.c(o2);
                    ((api.java.util.Collection) o1).add(o2);
                    block = 1; continue;
                case 3:
                    o0 = api.G7.k$a.h;
                    o0 = ((api.i8.d) o0).l();
                    o2 = "toSafe(...)";
                    api.kotlin.jvm.internal.p.f(o0, o2);
                    o0 = api.f7.q.I0(o1, o0);
                    o1 = api.G7.k$a.j;
                    o1 = ((api.i8.d) o1).l();
                    api.kotlin.jvm.internal.p.f(o1, o2);
                    o0 = api.f7.q.I0(o0, o1);
                    o1 = api.G7.k$a.s;
                    o1 = ((api.i8.d) o1).l();
                    api.kotlin.jvm.internal.p.f(o1, o2);
                    o0 = api.f7.q.I0(o0, o1);
                    o1 = api.java.util.LinkedHashSet.$allocate();
                    ((api.java.util.LinkedHashSet) o1).$init();
                    o0 = ((api.java.lang.Iterable) o0).iterator();
                case 4:
                    i2 = ((api.java.util.Iterator) o0).hasNext();
                    if (i2 == 0) { block = 6; continue; }
                case 5:
                    o2 = ((api.java.util.Iterator) o0).next();
                    o2 = bridge.Runtime.cast(o2, api.i8.c.class);
                    o2 = api.i8.b.m(o2);
                    ((api.java.util.Collection) o1).add(o2);
                    block = 4; continue;
                case 6:
                    api.G7.c.b = o1;
                    return;
            }
        }
    }

    /** <init>()V */
    public static void initialize(Object self) throws Throwable {
        ((api.java.lang.Object) self).$init();
        return;
    }

    /** a()Ljava/util/Set; */
    public static Object a(Object self) throws Throwable {
        Object o0 = null;
        o0 = api.G7.c.b;
        return o0;
    }

    /** b()Ljava/util/Set; */
    public static Object b(Object self) throws Throwable {
        Object o0 = null;
        o0 = api.G7.c.b;
        return o0;
    }
}
