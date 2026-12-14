package lowered.m5;

/** m5.k */
public final class k {
    /** Lm5/k; */
    public static Object b;
    /** Lm5/k; */
    public static Object c;
    /** Lm5/k; */
    public static Object d;
    /** Lm5/k; */
    public static Object e;
    /** Lm5/k; */
    public static Object f;
    /** Lm5/k; */
    public static Object g;
    /** Lm5/k; */
    public static Object h;
    /** Lm5/k$e; */
    public Object a;

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        Object o0 = null, o1 = null;
        o0 = api.m5.k.$allocate();
        o1 = api.m5.l$a.$allocate();
        ((api.m5.l$a) o1).$init();
        ((api.m5.k) o0).$init(o1);
        api.m5.k.b = o0;
        o0 = api.m5.k.$allocate();
        o1 = api.m5.l$e.$allocate();
        ((api.m5.l$e) o1).$init();
        ((api.m5.k) o0).$init(o1);
        api.m5.k.c = o0;
        o0 = api.m5.k.$allocate();
        o1 = api.m5.l$g.$allocate();
        ((api.m5.l$g) o1).$init();
        ((api.m5.k) o0).$init(o1);
        api.m5.k.d = o0;
        o0 = api.m5.k.$allocate();
        o1 = api.m5.l$f.$allocate();
        ((api.m5.l$f) o1).$init();
        ((api.m5.k) o0).$init(o1);
        api.m5.k.e = o0;
        o0 = api.m5.k.$allocate();
        o1 = api.m5.l$b.$allocate();
        ((api.m5.l$b) o1).$init();
        ((api.m5.k) o0).$init(o1);
        api.m5.k.f = o0;
        o0 = api.m5.k.$allocate();
        o1 = api.m5.l$d.$allocate();
        ((api.m5.l$d) o1).$init();
        ((api.m5.k) o0).$init(o1);
        api.m5.k.g = o0;
        o0 = api.m5.k.$allocate();
        o1 = api.m5.l$c.$allocate();
        ((api.m5.l$c) o1).$init();
        ((api.m5.k) o0).$init(o1);
        api.m5.k.h = o0;
        return;
    }

    /** <init>(Lm5/l;)V */
    public static void initialize(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    ((api.java.lang.Object) self).$init();
                    i0 = api.c5.b.c();
                    i1 = 0;
                    o1 = null;
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    o0 = api.m5.k$d.$allocate();
                    ((api.m5.k$d) o0).$init(arg1, o1);
                    ((api.m5.k) self).a = o0;
                    block = 5; continue;
                case 2:
                    i0 = api.m5.y.b();
                    if (i0 == 0) { block = 4; continue; }
                case 3:
                    o0 = api.m5.k$b.$allocate();
                    ((api.m5.k$b) o0).$init(arg1, o1);
                    ((api.m5.k) self).a = o0;
                    block = 5; continue;
                case 4:
                    o0 = api.m5.k$c.$allocate();
                    ((api.m5.k$c) o0).$init(arg1, o1);
                    ((api.m5.k) self).a = o0;
                case 5:
                    return;
            }
        }
    }

    /** b([Ljava/lang/String;)Ljava/util/List; */
    public static Object b(Object arg1) throws Throwable {
        Object o0 = null, o2 = null, o3 = null;
        int i1 = 0, i2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.java.util.ArrayList.$allocate();
                    ((api.java.util.ArrayList) o0).$init();
                    i1 = java.lang.reflect.Array.getLength(arg1);
                    i2 = 0;
                    o2 = null;
                case 1:
                    if (i2 >= i1) { block = 5; continue; }
                case 2:
                    o3 = ((Object[]) arg1)[i2];
                    o3 = api.java.security.Security.getProvider(o3);
                    if (o3 == null) { block = 4; continue; }
                case 3:
                    ((api.java.util.List) o0).add(o3);
                case 4:
                    i2 = i2 + 1;
                    block = 1; continue;
                case 5:
                    return o0;
            }
        }
    }

    /** a(Ljava/lang/String;)Ljava/lang/Object; */
    public static Object a(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        o0 = ((api.m5.k) self).a;
        arg1 = ((api.m5.k$e) o0).a(arg1);
        return arg1;
    }
}
