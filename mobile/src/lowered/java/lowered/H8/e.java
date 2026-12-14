package lowered.H8;

/** H8.e */
public final class e {
    /** LH8/c; */
    public Object e;

    /** <init>()V */
    public static void initialize(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = api.H8.i.e;
        o1 = "null cannot be cast to non-null type org.jetbrains.kotlin.util.ArrayMap<T of org.jetbrains.kotlin.util.AttributeArrayOwner>";
        api.kotlin.jvm.internal.p.e(o0, o1);
        ((api.H8.e) self).$init(o0);
        return;
    }

    /** <init>(LH8/c;)V */
    public static void initialize$2(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        o0 = "arrayMap";
        api.kotlin.jvm.internal.p.g(arg1, o0);
        ((api.H8.a) self).$init();
        ((api.H8.e) self).e = arg1;
        return;
    }

    /** a()LH8/c; */
    public static Object a(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.H8.e) self).e;
        return o0;
    }

    /** c(Ljava/lang/String;Ljava/lang/Object;)V */
    public static void c(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0, i1 = 0, i2 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "keyQualifiedName";
                    api.kotlin.jvm.internal.p.g(arg1, o0);
                    o0 = "value";
                    api.kotlin.jvm.internal.p.g(arg2, o0);
                    o0 = ((api.H8.a) self).b();
                    iA1 = ((api.H8.s) o0).d(arg1);
                    o0 = ((api.H8.e) self).e;
                    i0 = ((api.H8.c) o0).a();
                    if (i0 == 0) { block = 7; continue; }
                case 1:
                    i1 = 1;
                    if (i0 == i1) { block = 3; continue; }
                case 2:
                    block = 6; continue;
                case 3:
                    o0 = ((api.H8.e) self).e;
                    o1 = "null cannot be cast to non-null type org.jetbrains.kotlin.util.OneElementArrayMap<T of org.jetbrains.kotlin.util.AttributeArrayOwner>";
                    api.kotlin.jvm.internal.p.e(o0, o1);
                    o0 = bridge.Runtime.cast(o0, api.H8.o.class);
                    i1 = ((api.H8.o) o0).c();
                    if (i1 != iA1) { block = 5; continue; }
                case 4:
                    o0 = api.H8.o.$allocate();
                    ((api.H8.o) o0).$init(arg2, iA1);
                    ((api.H8.e) self).e = o0;
                    return;
                case 5:
                    o1 = api.H8.d.$allocate();
                    ((api.H8.d) o1).$init();
                    ((api.H8.e) self).e = o1;
                    i2 = ((api.H8.o) o0).c();
                    o0 = ((api.H8.o) o0).d();
                    ((api.H8.c) o1).b(i2, o0);
                case 6:
                    o0 = ((api.H8.e) self).e;
                    ((api.H8.c) o0).b(iA1, arg2);
                    return;
                case 7:
                    o0 = api.H8.o.$allocate();
                    ((api.H8.o) o0).$init(arg2, iA1);
                    ((api.H8.e) self).e = o0;
                    return;
            }
        }
    }
}
