package lowered.r3;

/** r3.a */
public final class a {
    public int b;
    /** Lf7/h; */
    public Object c;

    /** <init>(I)V */
    public static void initialize(Object self, int arg1) throws Throwable {
        Object o0 = null;
        ((api.r3.b) self).$init();
        ((api.r3.a) self).b = arg1;
        o0 = api.f7.h.$allocate();
        ((api.f7.h) o0).$init(arg1);
        ((api.r3.a) self).c = o0;
        return;
    }

    /** a(Ljava/lang/Object;Ljava/lang/Object;)V */
    public static void a(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null;
        int i0 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "dataType";
                    api.kotlin.jvm.internal.p.g(arg1, o0);
                    ((api.r3.b) self).$parent$a(arg1, arg2);
                    arg1 = ((api.r3.a) self).c;
                    iA1 = ((api.f7.e) arg1).size();
                    i0 = ((api.r3.a) self).b;
                    if (iA1 < i0) { block = 2; continue; }
                case 1:
                    arg1 = ((api.r3.a) self).c;
                    i0 = 0;
                    o0 = null;
                    ((api.f7.e) arg1).remove(i0);
                case 2:
                    arg1 = ((api.r3.a) self).c;
                    ((api.f7.h) arg1).addLast(arg2);
                    return;
            }
        }
    }

    /** b(Ljava/lang/Object;Lkotlin/jvm/functions/Function2;)V */
    public static void b(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null;
        int i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "dataType";
                    api.kotlin.jvm.internal.p.g(arg1, o0);
                    o0 = "block";
                    api.kotlin.jvm.internal.p.g(arg2, o0);
                    ((api.r3.b) self).$parent$b(arg1, arg2);
                    o0 = ((api.r3.a) self).c;
                    o0 = ((api.java.lang.Iterable) o0).iterator();
                case 1:
                    i1 = ((api.java.util.Iterator) o0).hasNext();
                    if (i1 == 0) { block = 3; continue; }
                case 2:
                    o1 = ((api.java.util.Iterator) o0).next();
                    ((api.kotlin.jvm.functions.Function2) arg2).invoke(arg1, o1);
                    block = 1; continue;
                case 3:
                    return;
            }
        }
    }

    /** e()V */
    public static void e(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.r3.a) self).c;
        ((api.f7.h) o0).clear();
        return;
    }
}
