package lowered.q2;

/** q2.c */
public final class c {
    /** Lo2/k; */
    public Object a;
    public String b;
    public String c;
    /** Ljava/util/List; */
    public Object d;

    /** <init>(Lo2/k;Ljava/lang/String;Ljava/lang/String;Ljava/util/List;)V */
    public static void initialize(Object self, Object arg1, Object arg2, Object arg3, Object arg4) throws Throwable {
        Object o0 = null;
        o0 = "row";
        api.kotlin.jvm.internal.p.g(arg1, o0);
        o0 = "categoryTitle";
        api.kotlin.jvm.internal.p.g(arg2, o0);
        o0 = "searchableTexts";
        api.kotlin.jvm.internal.p.g(arg4, o0);
        ((api.java.lang.Object) self).$init();
        ((api.q2.c) self).a = arg1;
        ((api.q2.c) self).b = arg2;
        ((api.q2.c) self).c = arg3;
        ((api.q2.c) self).d = arg4;
        return;
    }

    /** a()Ljava/lang/String; */
    public static Object a(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.q2.c) self).c;
        return o0;
    }

    /** b()Ljava/lang/String; */
    public static Object b(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.q2.c) self).b;
        return o0;
    }

    /** c()Lo2/k; */
    public static Object c(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.q2.c) self).a;
        return o0;
    }

    /** d(Ljava/lang/String;)Z */
    public static int d(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "query";
                    api.kotlin.jvm.internal.p.g(arg1, o0);
                    arg1 = api.r2.c.b(arg1);
                    i0 = api.N8.o.y(arg1);
                    i1 = 0;
                    o1 = null;
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    return i1;
                case 2:
                    o0 = ((api.q2.c) self).d;
                    i2 = (o0 instanceof api.java.util.Collection ? 1 : 0);
                    if (i2 == 0) { block = 5; continue; }
                case 3:
                    i2 = ((api.java.util.Collection) o0).isEmpty();
                    if (i2 == 0) { block = 5; continue; }
                case 4:
                    block = 9; continue;
                case 5:
                    o0 = ((api.java.lang.Iterable) o0).iterator();
                case 6:
                    i2 = ((api.java.util.Iterator) o0).hasNext();
                    if (i2 == 0) { block = 9; continue; }
                case 7:
                    o2 = ((api.java.util.Iterator) o0).next();
                    o2 = bridge.Runtime.cast(o2, api.java.lang.String.class);
                    i3 = 1;
                    i2 = api.N8.o.N(o2, arg1, i3);
                    if (i2 == 0) { block = 6; continue; }
                case 8:
                    i1 = i3;
                case 9:
                    return i1;
            }
        }
    }

    /** equals(Ljava/lang/Object;)Z */
    public static int $equals(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = (arg1 instanceof api.q2.c ? 1 : 0);
                    if (i0 == 0) { block = 4; continue; }
                case 1:
                    o0 = ((api.q2.c) self).a;
                    o0 = ((api.o2.k) o0).a();
                    o0 = ((api.o2.y0) o0).e();
                    arg1 = bridge.Runtime.cast(arg1, api.q2.c.class);
                    o1 = ((api.q2.c) arg1).a;
                    o1 = ((api.o2.k) o1).a();
                    o1 = ((api.o2.y0) o1).e();
                    i0 = api.kotlin.jvm.internal.p.b(o0, o1);
                    if (i0 == 0) { block = 4; continue; }
                case 2:
                    o0 = ((api.q2.c) self).a;
                    o0 = ((api.o2.k) o0).b();
                    arg1 = ((api.q2.c) arg1).a;
                    arg1 = ((api.o2.k) arg1).b();
                    iA1 = api.kotlin.jvm.internal.p.b(o0, arg1);
                    if (iA1 == 0) { block = 4; continue; }
                case 3:
                    iA1 = 1;
                    block = 5; continue;
                case 4:
                    iA1 = 0;
                    arg1 = null;
                case 5:
                    return iA1;
            }
        }
    }

    /** hashCode()I */
    public static int $hashCode(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0, i1 = 0;
        o0 = ((api.q2.c) self).a;
        o0 = ((api.o2.k) o0).a();
        o0 = ((api.o2.y0) o0).e();
        i0 = ((api.java.lang.Object) o0).$hashCode();
        i0 = i0 * 31;
        o1 = ((api.q2.c) self).a;
        o1 = ((api.o2.k) o1).b();
        i1 = ((api.o2.s0) o1).$hashCode();
        i0 = i0 + i1;
        return i0;
    }
}
