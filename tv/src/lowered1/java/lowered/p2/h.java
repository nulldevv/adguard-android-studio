package lowered.p2;

/** p2.h */
public final class h {
    /** Lp2/e; */
    public Object a;
    /** Lp2/O; */
    public Object b;
    /** Ljava/lang/Object; */
    public volatile Object c;
    /** Ljava/lang/Throwable; */
    public volatile Object d;

    /** <init>(Lp2/e;Lp2/O;)V */
    public static void initialize(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null;
        o0 = "bus";
        api.kotlin.jvm.internal.p.f(arg1, o0);
        o0 = "executor";
        api.kotlin.jvm.internal.p.f(arg2, o0);
        ((api.java.lang.Object) self).$init();
        ((api.p2.h) self).a = arg1;
        ((api.p2.h) self).b = arg2;
        return;
    }

    /** a(Lp2/h;Ljava/lang/Object;)V */
    public static void a(Object arg1, Object arg2) throws Throwable {
        ((api.p2.h) arg1).c = arg2;
        return;
    }

    /** b(Lp2/h;Ljava/lang/Throwable;)V */
    public static void b(Object arg1, Object arg2) throws Throwable {
        ((api.p2.h) arg1).d = arg2;
        return;
    }

    /** c(J[Ljava/lang/Object;ZZLkotlin/jvm/functions/Function1;LB6/a;)Ljava/lang/Object; */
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
                    api.kotlin.jvm.internal.p.f(o1, o2);
                    o2 = api.java.util.ArrayList.$allocate();
                    ((api.java.util.ArrayList) o2).$init();
                    o3 = api.p2.j.$allocate();
                    i4 = 1;
                    ((api.p2.j) o3).$init(i4);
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
                    o8 = ((api.p2.h) o0).a;
                    o13 = api.p2.h$a.$allocate();
                    o14 = arg5;
                    ((api.p2.h$a) o13).$init(o3, self, o14, o4);
                    i10 = 0;
                    o10 = null;
                    i11 = arg3;
                    i12 = arg4;
                    o8 = ((api.p2.e) o8).c(o9, i10, i11, i12, o13);
                    ((api.java.util.List) o2).add(o8);
                    i7 = i7 + 1;
                    block = 1; continue;
                case 3:
                    o1 = ((api.p2.h) o0).b;
                    o4 = api.p2.h$b.$allocate();
                    o5 = arg6;
                    ((api.p2.h$b) o4).$init(o5, self);
                    ((api.p2.O) o1).a(o4);
                    o1 = ((api.p2.h) o0).d;
                    if (o1 != null) { block = 5; continue; }
                case 4:
                    l4 = arg1;
                    ((api.p2.j) o3).b(l4);
                    o1 = ((api.p2.h) o0).a;
                    i3 = 2;
                    i4 = 0;
                    o4 = null;
                    api.p2.e$a.b(o1, o2, i6, i3, o4);
                    o1 = ((api.p2.h) o0).c;
                    return o1;
                case 5:
                    ((api.p2.j) o3).c();
                    throw (Throwable) o1;
            }
        }
    }
}
