package lowered.u2;

/** u2.b */
public final class b {
    /** Ljava/util/HashMap; */
    public Object a;

    /** <init>()V */
    public static void initialize(Object self) throws Throwable {
        Object o0 = null;
        ((api.java.lang.Object) self).$init();
        o0 = api.java.util.HashMap.$allocate();
        ((api.java.util.HashMap) o0).$init();
        ((api.u2.b) self).a = o0;
        return;
    }

    /** a(Ljava/lang/Object;Ljava/lang/Object;)V */
    public static void a(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null;
        int i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "dataType";
                    api.kotlin.jvm.internal.p.f(arg1, o0);
                    o0 = ((api.u2.b) self).a;
                    o0 = ((api.java.util.Map) o0).entrySet();
                    o0 = ((api.java.util.Set) o0).iterator();
                case 1:
                    i1 = ((api.java.util.Iterator) o0).hasNext();
                    if (i1 == 0) { block = 3; continue; }
                case 2:
                    o1 = ((api.java.util.Iterator) o0).next();
                    o1 = bridge.Runtime.cast(o1, api.java.util.Map$Entry.class);
                    o1 = ((api.java.util.Map$Entry) o1).getValue();
                    o1 = bridge.Runtime.cast(o1, api.kotlin.jvm.functions.Function2.class);
                    ((api.kotlin.jvm.functions.Function2) o1).invoke(arg1, arg2);
                    block = 1; continue;
                case 3:
                    return;
            }
        }
    }

    /** b(Ljava/lang/Object;Lkotlin/jvm/functions/Function2;)V */
    public static void b(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null;
        o0 = "dataType";
        api.kotlin.jvm.internal.p.f(arg1, o0);
        arg1 = "block";
        api.kotlin.jvm.internal.p.f(arg2, arg1);
        return;
    }

    /** c(Lt2/b;Ljava/lang/Object;Lkotlin/jvm/functions/Function2;)Ls2/a; */
    public static Object c(Object self, Object arg1, Object arg2, Object arg3) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = "scheduler";
        api.kotlin.jvm.internal.p.f(arg1, o0);
        o0 = "dataType";
        api.kotlin.jvm.internal.p.f(arg2, o0);
        o0 = "block";
        api.kotlin.jvm.internal.p.f(arg3, o0);
        o0 = api.s2.a.$allocate();
        o1 = api.java.lang.String.valueOf(arg2);
        ((api.s2.a) o0).$init(o1);
        o1 = api.u2.b$a.$allocate();
        ((api.u2.b$a) o1).$init(arg1, arg3);
        arg1 = ((api.u2.b) self).a;
        ((api.java.util.Map) arg1).put(o0, o1);
        ((api.u2.b) self).b(arg2, o1);
        return o0;
    }

    /** d(Ls2/a;)V */
    public static void d(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        o0 = "subscription";
        api.kotlin.jvm.internal.p.f(arg1, o0);
        o0 = ((api.u2.b) self).a;
        ((api.java.util.HashMap) o0).remove(arg1);
        return;
    }
}
