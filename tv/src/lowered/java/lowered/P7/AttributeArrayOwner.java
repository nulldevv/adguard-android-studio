package lowered.P7;

/** AttributeArrayOwner.kt (P7.e) */
public final class AttributeArrayOwner {
    /** LP7/c; */
    public Object e;

    /** <init>()V */
    public static void initialize(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = api.P7.ArrayMap$i.e;
        o1 = "null cannot be cast to non-null type org.jetbrains.kotlin.util.ArrayMap<T of org.jetbrains.kotlin.util.AttributeArrayOwner>";
        api.kotlin.jvm.internal.Intrinsics.d(o0, o1);
        ((api.P7.AttributeArrayOwner) self).$init(o0);
        return;
    }

    /** <init>(LP7/c;)V */
    public static void initialize$2(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        o0 = "arrayMap";
        api.kotlin.jvm.internal.Intrinsics.f(arg1, o0);
        ((api.P7.ArrayMapOwner$a) self).$init();
        ((api.P7.AttributeArrayOwner) self).e = arg1;
        return;
    }

    /** a()LP7/c; */
    public static Object a(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.P7.AttributeArrayOwner) self).e;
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
                    api.kotlin.jvm.internal.Intrinsics.f(arg1, o0);
                    o0 = "value";
                    api.kotlin.jvm.internal.Intrinsics.f(arg2, o0);
                    o0 = ((api.P7.ArrayMapOwner$a) self).b();
                    iA1 = ((api.P7.ArrayMapOwner$s) o0).d(arg1);
                    o0 = ((api.P7.AttributeArrayOwner) self).e;
                    i0 = ((api.P7.ArrayMap$c) o0).a();
                    if (i0 == 0) { block = 7; continue; }
                case 1:
                    i1 = 1;
                    if (i0 == i1) { block = 3; continue; }
                case 2:
                    block = 6; continue;
                case 3:
                    o0 = ((api.P7.AttributeArrayOwner) self).e;
                    o1 = "null cannot be cast to non-null type org.jetbrains.kotlin.util.OneElementArrayMap<T of org.jetbrains.kotlin.util.AttributeArrayOwner>";
                    api.kotlin.jvm.internal.Intrinsics.d(o0, o1);
                    o0 = bridge.Runtime.cast(o0, api.P7.ArrayMap$o.class);
                    i1 = ((api.P7.ArrayMap$o) o0).c();
                    if (i1 != iA1) { block = 5; continue; }
                case 4:
                    o0 = api.P7.ArrayMap$o.$allocate();
                    ((api.P7.ArrayMap$o) o0).$init(arg2, iA1);
                    ((api.P7.AttributeArrayOwner) self).e = o0;
                    return;
                case 5:
                    o1 = api.P7.ArrayMap$d.$allocate();
                    ((api.P7.ArrayMap$d) o1).$init();
                    ((api.P7.AttributeArrayOwner) self).e = o1;
                    i2 = ((api.P7.ArrayMap$o) o0).c();
                    o0 = ((api.P7.ArrayMap$o) o0).d();
                    ((api.P7.ArrayMap$c) o1).b(i2, o0);
                case 6:
                    o0 = ((api.P7.AttributeArrayOwner) self).e;
                    ((api.P7.ArrayMap$c) o0).b(iA1, arg2);
                    return;
                case 7:
                    o0 = api.P7.ArrayMap$o.$allocate();
                    ((api.P7.ArrayMap$o) o0).$init(arg2, iA1);
                    ((api.P7.AttributeArrayOwner) self).e = o0;
                    return;
            }
        }
    }
}
