package U8;

/** ThreadContext.kt */
public final class J {
    public static final U8.F a;
    public static final kotlin.jvm.functions.Function2 b;
    public static final kotlin.jvm.functions.Function2 c;
    public static final kotlin.jvm.functions.Function2 d;

    private J() {}

    static {
        U8.F item = new U8.F("NO_THREAD_ELEMENTS");
        a = item;
        U8.J$a item2 = U8.J$a.e;
        b = item2;
        U8.J$b item3 = U8.J$b.e;
        c = item3;
        U8.J$c item4 = U8.J$c.e;
        d = item4;
    }

    public static final void a(j7.g item, Object object) {
        U8.F item2 = U8.J.a;
        if (object != item2) {
            boolean flag = object instanceof U8.P;
            if (!flag) {
                kotlin.jvm.functions.Function2 function2 = U8.J.c;
                Object object2 = item.fold((Object) null, function2);
                kotlin.jvm.internal.p.e(object2, "null cannot be cast to non-null type kotlinx.coroutines.ThreadContextElement<kotlin.Any?>");
                P8.G0 item3 = (P8.G0) object2;
                item3.s0(item, object);
                return;
            }
            U8.P item4 = (U8.P) object;
            item4.b(item);
            return;
        }
    }

    public static final Object b(j7.g item) {
        Integer integer = Integer.valueOf(0);
        kotlin.jvm.functions.Function2 function2 = U8.J.b;
        Object object = item.fold((Object) integer, function2);
        kotlin.jvm.internal.p.d(object);
        return object;
    }

    public static final Object c(j7.g item, Object object) {
        if (object != null) {
            Integer integer = Integer.valueOf(0);
            if (object != integer) {
                boolean flag = object instanceof Integer;
                if (!flag) {
                    kotlin.jvm.internal.p.e(object, "null cannot be cast to non-null type kotlinx.coroutines.ThreadContextElement<kotlin.Any?>");
                    P8.G0 item2 = (P8.G0) object;
                    return item2.p(item);
                }
                Number number = (Number) object;
                int value = number.intValue();
                U8.P item3 = new U8.P(item, value);
                kotlin.jvm.functions.Function2 function2 = U8.J.d;
                Object object2 = item.fold((Object) item3, function2);
                return object2;
            }
            U8.F item4 = U8.J.a;
            return item4;
        }
        Object object3 = U8.J.b(item);
        Integer integer2 = Integer.valueOf(0);
        if (object3 != integer2) {
            boolean flag2 = object3 instanceof Integer;
            if (!flag2) {
                kotlin.jvm.internal.p.e(object3, "null cannot be cast to non-null type kotlinx.coroutines.ThreadContextElement<kotlin.Any?>");
                P8.G0 item5 = (P8.G0) object3;
                return item5.p(item);
            }
            Number number2 = (Number) object3;
            int value2 = number2.intValue();
            U8.P item6 = new U8.P(item, value2);
            kotlin.jvm.functions.Function2 function22 = U8.J.d;
            Object object4 = item.fold((Object) item6, function22);
            return object4;
        }
        U8.F item7 = U8.J.a;
        return item7;
    }
}
