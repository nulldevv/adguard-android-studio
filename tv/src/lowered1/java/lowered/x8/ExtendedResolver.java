package lowered.x8;

/** ExtendedResolver.java (x8.y) */
public final class ExtendedResolver {
    /** Ljava/util/List; */
    public Object a;
    public boolean b;
    public int c;
    public int d;

    /** <init>()V */
    public static void initialize(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    ((api.java.lang.Object) self).$init();
                    i0 = 0;
                    o0 = null;
                    ((api.x8.ExtendedResolver) self).b = i0;
                    ((api.x8.ExtendedResolver) self).c = i0;
                    i1 = 3;
                    ((api.x8.ExtendedResolver) self).d = i1;
                    ((api.x8.ExtendedResolver) self).k();
                    o1 = api.x8.ResolverConfig.p();
                    o1 = ((api.x8.ResolverConfig) o1).v();
                    if (o1 == null) { block = 3; continue; }
                case 1:
                    i2 = java.lang.reflect.Array.getLength(o1);
                    if (i0 >= i2) { block = 4; continue; }
                case 2:
                    o2 = api.x8.SimpleResolver.$allocate();
                    o3 = ((Object[]) o1)[i0];
                    ((api.x8.SimpleResolver) o2).$init(o3);
                    i3 = 5;
                    ((api.x8.Resolver) o2).a(i3);
                    o3 = ((api.x8.ExtendedResolver) self).a;
                    ((api.java.util.List) o3).add(o2);
                    i0 = i0 + 1;
                    block = 1; continue;
                case 3:
                    o0 = ((api.x8.ExtendedResolver) self).a;
                    o1 = api.x8.SimpleResolver.$allocate();
                    ((api.x8.SimpleResolver) o1).$init();
                    ((api.java.util.List) o0).add(o1);
                case 4:
                    return;
            }
        }
    }

    /** <init>([Ljava/lang/String;)V */
    public static void initialize$2(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i0 = 0, i1 = 0, i2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    ((api.java.lang.Object) self).$init();
                    i0 = 0;
                    o0 = null;
                    ((api.x8.ExtendedResolver) self).b = i0;
                    ((api.x8.ExtendedResolver) self).c = i0;
                    i1 = 3;
                    ((api.x8.ExtendedResolver) self).d = i1;
                    ((api.x8.ExtendedResolver) self).k();
                case 1:
                    i1 = java.lang.reflect.Array.getLength(arg1);
                    if (i0 >= i1) { block = 3; continue; }
                case 2:
                    o1 = api.x8.SimpleResolver.$allocate();
                    o2 = ((Object[]) arg1)[i0];
                    ((api.x8.SimpleResolver) o1).$init(o2);
                    i2 = 5;
                    ((api.x8.Resolver) o1).a(i2);
                    o2 = ((api.x8.ExtendedResolver) self).a;
                    ((api.java.util.List) o2).add(o1);
                    i0 = i0 + 1;
                    block = 1; continue;
                case 3:
                    return;
            }
        }
    }

    /** e(Lx8/y;)Ljava/util/List; */
    public static Object e(Object arg1) throws Throwable {
        arg1 = ((api.x8.ExtendedResolver) arg1).a;
        return arg1;
    }

    /** f(Lx8/y;)Z */
    public static int f(Object arg1) throws Throwable {
        int iA0 = 0;
        iA0 = ((api.x8.ExtendedResolver) arg1).b;
        return iA0;
    }

    /** g(Lx8/y;)I */
    public static int g(Object arg1) throws Throwable {
        int iA0 = 0;
        iA0 = ((api.x8.ExtendedResolver) arg1).c;
        return iA0;
    }

    /** h(Lx8/y;)I */
    public static int h(Object arg1) throws Throwable {
        int i0 = 0, i1 = 0;
        i0 = ((api.x8.ExtendedResolver) arg1).c;
        i1 = i0 + 1;
        ((api.x8.ExtendedResolver) arg1).c = i1;
        return i0;
    }

    /** i(Lx8/y;I)I */
    public static int i(Object arg1, int arg2) throws Throwable {
        int i0 = 0;
        i0 = ((api.x8.ExtendedResolver) arg1).c;
        i0 = i0 % arg2;
        ((api.x8.ExtendedResolver) arg1).c = i0;
        return i0;
    }

    /** j(Lx8/y;)I */
    public static int j(Object arg1) throws Throwable {
        int iA0 = 0;
        iA0 = ((api.x8.ExtendedResolver) arg1).d;
        return iA0;
    }

    /** a(I)V */
    public static void a(Object self, int arg1) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        i0 = 0;
        o0 = null;
        ((api.x8.ExtendedResolver) self).c(arg1, i0);
        return;
    }

    /** b(Lx8/X;)Lx8/X; */
    public static Object b(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        o0 = api.x8.ExtendedResolver$a.$allocate();
        ((api.x8.ExtendedResolver$a) o0).$init(self, arg1);
        arg1 = ((api.x8.ExtendedResolver$a) o0).d();
        return arg1;
    }

    /** c(II)V */
    public static void c(Object self, int arg1, int arg2) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = 0;
                    o0 = null;
                case 1:
                    o1 = ((api.x8.ExtendedResolver) self).a;
                    i1 = ((api.java.util.List) o1).size();
                    if (i0 >= i1) { block = 3; continue; }
                case 2:
                    o1 = ((api.x8.ExtendedResolver) self).a;
                    o1 = ((api.java.util.List) o1).get(i0);
                    o1 = bridge.Runtime.cast(o1, api.x8.Resolver.class);
                    ((api.x8.Resolver) o1).c(arg1, arg2);
                    i0 = i0 + 1;
                    block = 1; continue;
                case 3:
                    return;
            }
        }
    }

    /** d(Lx8/X;Lx8/A0;)Ljava/lang/Object; */
    public static Object d(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null;
        o0 = api.x8.ExtendedResolver$a.$allocate();
        ((api.x8.ExtendedResolver$a) o0).$init(self, arg1);
        ((api.x8.ExtendedResolver$a) o0).e(arg2);
        return o0;
    }

    /** k()V */
    public static void k(Object self) throws Throwable {
        Object o0 = null;
        o0 = api.java.util.ArrayList.$allocate();
        ((api.java.util.ArrayList) o0).$init();
        ((api.x8.ExtendedResolver) self).a = o0;
        return;
    }
}
