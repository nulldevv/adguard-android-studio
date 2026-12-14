package lowered.n4;

/** n4.m */
public final class m {
    /** Ljava/util/List; */
    public Object a;
    /** Ln4/n; */
    public Object b;

    /** <init>(Ljava/util/List;)V */
    public static void initialize(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        int i1 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "entries";
                    api.kotlin.jvm.internal.p.g(arg1, o0);
                    ((api.java.lang.Object) self).$init();
                    ((api.n4.m) self).a = arg1;
                    o0 = api.java.util.ArrayList.$allocate();
                    i1 = 10;
                    i1 = api.f7.q.x(arg1, i1);
                    ((api.java.util.ArrayList) o0).$init(i1);
                    arg1 = ((api.java.lang.Iterable) arg1).iterator();
                case 1:
                    i1 = ((api.java.util.Iterator) arg1).hasNext();
                    if (i1 == 0) { block = 3; continue; }
                case 2:
                    o1 = ((api.java.util.Iterator) arg1).next();
                    o1 = bridge.Runtime.cast(o1, api.e7.n.class);
                    o1 = ((api.e7.n) o1).c();
                    o1 = bridge.Runtime.cast(o1, api.n4.n.class);
                    i1 = ((api.n4.n) o1).b();
                    o1 = api.java.lang.Integer.valueOf(i1);
                    ((api.java.util.Collection) o0).add(o1);
                    block = 1; continue;
                case 3:
                    arg1 = api.f7.q.c0(o0);
                    iA1 = api.kotlin.jvm.internal.p.b(o0, arg1);
                    if (iA1 == 0) { block = 10; continue; }
                case 4:
                    arg1 = api.f7.q.R0(o0);
                    iA1 = api.kotlin.jvm.internal.p.b(o0, arg1);
                    if (iA1 == 0) { block = 9; continue; }
                case 5:
                    arg1 = ((api.n4.m) self).a;
                    arg1 = api.f7.q.n0(arg1);
                    arg1 = bridge.Runtime.cast(arg1, api.e7.n.class);
                    if (arg1 == null) { block = 7; continue; }
                case 6:
                    arg1 = ((api.e7.n) arg1).c();
                    arg1 = bridge.Runtime.cast(arg1, api.n4.n.class);
                    block = 8; continue;
                case 7:
                    iA1 = 0;
                    arg1 = null;
                case 8:
                    ((api.n4.m) self).b = arg1;
                    return;
                case 9:
                    arg1 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) arg1).$init();
                    o1 = "Timeline points must be declared newest first, got ";
                    ((api.java.lang.StringBuilder) arg1).append(o1);
                    ((api.java.lang.StringBuilder) arg1).append$2(o0);
                    arg1 = ((api.java.lang.StringBuilder) arg1).$toString();
                    o0 = api.java.lang.IllegalArgumentException.$allocate();
                    arg1 = ((api.java.lang.Object) arg1).$toString();
                    ((api.java.lang.IllegalArgumentException) o0).$init(arg1);
                    throw (Throwable) o0;
                case 10:
                    arg1 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) arg1).$init();
                    o1 = "Timeline point ids must be unique, got ";
                    ((api.java.lang.StringBuilder) arg1).append(o1);
                    ((api.java.lang.StringBuilder) arg1).append$2(o0);
                    arg1 = ((api.java.lang.StringBuilder) arg1).$toString();
                    o0 = api.java.lang.IllegalArgumentException.$allocate();
                    arg1 = ((api.java.lang.Object) arg1).$toString();
                    ((api.java.lang.IllegalArgumentException) o0).$init(arg1);
                    throw (Throwable) o0;
            }
        }
    }

    /** <init>([Le7/n;)V */
    public static void initialize$2(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        o0 = "entries";
        api.kotlin.jvm.internal.p.g(arg1, o0);
        arg1 = api.f7.i.y0(arg1);
        ((api.n4.m) self).$init(arg1);
        return;
    }

    /** a()Ln4/n; */
    public static Object a(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.n4.m) self).b;
        return o0;
    }

    /** b(I)Ljava/util/List; */
    public static Object b(Object self, int arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, oA1 = null;
        int i0 = 0, i2 = 0, i3 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.n4.m) self).a;
                    o1 = api.java.util.ArrayList.$allocate();
                    ((api.java.util.ArrayList) o1).$init();
                    o0 = ((api.java.lang.Iterable) o0).iterator();
                case 1:
                    i2 = ((api.java.util.Iterator) o0).hasNext();
                    if (i2 == 0) { block = 4; continue; }
                case 2:
                    o2 = ((api.java.util.Iterator) o0).next();
                    o3 = o2;
                    o3 = bridge.Runtime.cast(o3, api.e7.n.class);
                    o3 = ((api.e7.n) o3).c();
                    o3 = bridge.Runtime.cast(o3, api.n4.n.class);
                    i3 = ((api.n4.n) o3).b();
                    if (arg1 > i3) { block = 4; continue; }
                case 3:
                    ((api.java.util.ArrayList) o1).add(o2);
                    block = 1; continue;
                case 4:
                    o0 = api.f7.q.y0(o1);
                    o0 = bridge.Runtime.cast(o0, api.e7.n.class);
                    if (o0 == null) { block = 8; continue; }
                case 5:
                    o0 = ((api.e7.n) o0).c();
                    o0 = bridge.Runtime.cast(o0, api.n4.n.class);
                    if (o0 == null) { block = 8; continue; }
                case 6:
                    i0 = ((api.n4.n) o0).b();
                    if (i0 != arg1) { block = 8; continue; }
                case 7:
                    arg1 = 1;
                    oA1 = api.f7.q.e0(o1, arg1);
                    oA1 = api.f7.q.K0(oA1);
                    return oA1;
                case 8:
                    arg1 = 0;
                    oA1 = null;
                    return oA1;
            }
        }
    }

    /** c(I)Ln4/n; */
    public static Object c(Object self, int arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, oA1 = null;
        int i1 = 0, i2 = 0, i3 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.n4.m) self).a;
                    o0 = ((api.java.lang.Iterable) o0).iterator();
                case 1:
                    i1 = ((api.java.util.Iterator) o0).hasNext();
                    i2 = 0;
                    o2 = null;
                    if (i1 == 0) { block = 4; continue; }
                case 2:
                    o1 = ((api.java.util.Iterator) o0).next();
                    o3 = o1;
                    o3 = bridge.Runtime.cast(o3, api.e7.n.class);
                    o3 = ((api.e7.n) o3).c();
                    o3 = bridge.Runtime.cast(o3, api.n4.n.class);
                    i3 = ((api.n4.n) o3).b();
                    if (i3 != arg1) { block = 1; continue; }
                case 3:
                    block = 5; continue;
                case 4:
                    o1 = o2;
                case 5:
                    o1 = bridge.Runtime.cast(o1, api.e7.n.class);
                    if (o1 == null) { block = 7; continue; }
                case 6:
                    oA1 = ((api.e7.n) o1).c();
                    o2 = oA1;
                    o2 = bridge.Runtime.cast(o2, api.n4.n.class);
                case 7:
                    return o2;
            }
        }
    }
}
