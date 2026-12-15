package lowered.q6;

/** EngineFactory.java (q6.k) */
public final class EngineFactory {
    /** Lq6/k; */
    public static Object b;
    /** Lq6/k; */
    public static Object c;
    /** Lq6/k; */
    public static Object d;
    /** Lq6/k; */
    public static Object e;
    /** Lq6/k; */
    public static Object f;
    /** Lq6/k; */
    public static Object g;
    /** Lq6/k; */
    public static Object h;
    /** Lq6/k$e; */
    public Object a;

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        Object o0 = null, o1 = null;
        o0 = api.q6.EngineFactory.$allocate();
        o1 = api.q6.EngineWrapper$a.$allocate();
        ((api.q6.EngineWrapper$a) o1).$init();
        ((api.q6.EngineFactory) o0).$init(o1);
        api.q6.EngineFactory.b = o0;
        o0 = api.q6.EngineFactory.$allocate();
        o1 = api.q6.EngineWrapper$e.$allocate();
        ((api.q6.EngineWrapper$e) o1).$init();
        ((api.q6.EngineFactory) o0).$init(o1);
        api.q6.EngineFactory.c = o0;
        o0 = api.q6.EngineFactory.$allocate();
        o1 = api.q6.EngineWrapper$g.$allocate();
        ((api.q6.EngineWrapper$g) o1).$init();
        ((api.q6.EngineFactory) o0).$init(o1);
        api.q6.EngineFactory.d = o0;
        o0 = api.q6.EngineFactory.$allocate();
        o1 = api.q6.EngineWrapper$f.$allocate();
        ((api.q6.EngineWrapper$f) o1).$init();
        ((api.q6.EngineFactory) o0).$init(o1);
        api.q6.EngineFactory.e = o0;
        o0 = api.q6.EngineFactory.$allocate();
        o1 = api.q6.EngineWrapper$b.$allocate();
        ((api.q6.EngineWrapper$b) o1).$init();
        ((api.q6.EngineFactory) o0).$init(o1);
        api.q6.EngineFactory.f = o0;
        o0 = api.q6.EngineFactory.$allocate();
        o1 = api.q6.EngineWrapper$d.$allocate();
        ((api.q6.EngineWrapper$d) o1).$init();
        ((api.q6.EngineFactory) o0).$init(o1);
        api.q6.EngineFactory.g = o0;
        o0 = api.q6.EngineFactory.$allocate();
        o1 = api.q6.EngineWrapper$c.$allocate();
        ((api.q6.EngineWrapper$c) o1).$init();
        ((api.q6.EngineFactory) o0).$init(o1);
        api.q6.EngineFactory.h = o0;
        return;
    }

    /** <init>(Lq6/l;)V */
    public static void initialize(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    ((api.java.lang.Object) self).$init();
                    i0 = api.g6.TinkFipsUtil.c();
                    i1 = 0;
                    o1 = null;
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    o0 = api.q6.EngineFactory$d.$allocate();
                    ((api.q6.EngineFactory$d) o0).$init(arg1, o1);
                    ((api.q6.EngineFactory) self).a = o0;
                    block = 5; continue;
                case 2:
                    i0 = api.q6.SubtleUtil.b();
                    if (i0 == 0) { block = 4; continue; }
                case 3:
                    o0 = api.q6.EngineFactory$b.$allocate();
                    ((api.q6.EngineFactory$b) o0).$init(arg1, o1);
                    ((api.q6.EngineFactory) self).a = o0;
                    block = 5; continue;
                case 4:
                    o0 = api.q6.EngineFactory$c.$allocate();
                    ((api.q6.EngineFactory$c) o0).$init(arg1, o1);
                    ((api.q6.EngineFactory) self).a = o0;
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
        o0 = ((api.q6.EngineFactory) self).a;
        arg1 = ((api.q6.EngineFactory$e) o0).a(arg1);
        return arg1;
    }
}
