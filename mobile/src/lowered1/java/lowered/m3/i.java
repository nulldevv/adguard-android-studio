package lowered.m3;

/** m3.i */
public final class i {
    /** Lm3/e; */
    public Object a;
    /** Lm3/P; */
    public Object b;
    /** Ljava/lang/Object; */
    public volatile Object c;
    /** Ljava/lang/Throwable; */
    public volatile Object d;

    /** <init>(Lm3/e;Lm3/P;)V */
    public static void initialize(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null;
        o0 = "bus";
        api.kotlin.jvm.internal.p.g(arg1, o0);
        o0 = "executor";
        api.kotlin.jvm.internal.p.g(arg2, o0);
        ((api.java.lang.Object) self).$init();
        ((api.m3.i) self).a = arg1;
        ((api.m3.i) self).b = arg2;
        return;
    }

    /** a(Lm3/i;Ljava/lang/Object;)V */
    public static void a(Object arg1, Object arg2) throws Throwable {
        ((api.m3.i) arg1).c = arg2;
        return;
    }

    /** b(Lm3/i;Ljava/lang/Throwable;)V */
    public static void b(Object arg1, Object arg2) throws Throwable {
        ((api.m3.i) arg1).d = arg2;
        return;
    }

    /** c(J[Ljava/lang/Object;ZZLkotlin/jvm/functions/Function1;Lt7/a;)Ljava/lang/Object; */
    public static Object c(Object self, long arg1, Object arg2, int arg3, int arg4, Object arg5, Object arg6) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null, o8 = null, o9 = null, o10 = null, o13 = null, o14 = null;
        int i3 = 0, i4 = 0, i5 = 0, i6 = 0, i7 = 0, i10 = 0, i11 = 0, i12 = 0;
        long l4 = 0L;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = self;
                    o1 = arg2;
                    o2 = "eventTypes";
                    api.kotlin.jvm.internal.p.g(o1, o2);
                    o2 = api.java.util.ArrayList.$allocate();
                    ((api.java.util.ArrayList) o2).$init();
                    o3 = api.m3.k.$allocate();
                    i4 = 1;
                    ((api.m3.k) o3).$init(i4);
                    o4 = api.kotlin.jvm.internal.D.$allocate();
                    ((api.kotlin.jvm.internal.D) o4).$init();
                    i5 = java.lang.reflect.Array.getLength(o1);
                    i6 = 0;
                    o6 = null;
                    i7 = i6;
                case 1:
                    if (i7 >= i5) { block = 3; continue; }
                case 2:
                    o9 = ((Object[]) o1)[i7];
                    o8 = ((api.m3.i) o0).a;
                    o13 = api.m3.i$a.$allocate();
                    o14 = arg5;
                    ((api.m3.i$a) o13).$init(o3, self, o14, o4);
                    i10 = 0;
                    o10 = null;
                    i11 = arg3;
                    i12 = arg4;
                    o8 = ((api.m3.e) o8).b(o9, i10, i11, i12, o13);
                    ((api.java.util.List) o2).add(o8);
                    i7 = i7 + 1;
                    block = 1; continue;
                case 3:
                    o1 = ((api.m3.i) o0).b;
                    o4 = api.m3.i$b.$allocate();
                    o5 = arg6;
                    ((api.m3.i$b) o4).$init(o5, self);
                    ((api.m3.P) o1).d(o4);
                    o1 = ((api.m3.i) o0).d;
                    if (o1 != null) { block = 5; continue; }
                case 4:
                    l4 = arg1;
                    ((api.m3.k) o3).b(l4);
                    o1 = ((api.m3.i) o0).a;
                    i3 = 2;
                    i4 = 0;
                    o4 = null;
                    api.m3.e$a.c(o1, o2, i6, i3, o4);
                    o1 = ((api.m3.i) o0).c;
                    return o1;
                case 5:
                    ((api.m3.k) o3).c();
                    throw (Throwable) o1;
            }
        }
    }
}
