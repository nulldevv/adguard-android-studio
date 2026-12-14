package c8;

/** ThreadContext.kt */
public final class J {
    public static final c8.F a;
    public static final kotlin.jvm.functions.Function2 b;
    public static final kotlin.jvm.functions.Function2 c;
    public static final kotlin.jvm.functions.Function2 d;

    private J() {}

    static {
        c8.F item = new c8.F("NO_THREAD_ELEMENTS");
        a = item;
        c8.J$a item2 = c8.J$a.e;
        b = item2;
        c8.J$b item3 = c8.J$b.e;
        c = item3;
        c8.J$c item4 = c8.J$c.e;
        d = item4;
    }

    public static final void a(r6.g item, Object object) {
        c8.F item2 = c8.J.a;
        if (object != item2) {
            boolean flag = object instanceof c8.P;
            if (!flag) {
                kotlin.jvm.functions.Function2 function2 = c8.J.c;
                Object object2 = item.fold((Object) null, function2);
                kotlin.jvm.internal.p.d(object2, "null cannot be cast to non-null type kotlinx.coroutines.ThreadContextElement<kotlin.Any?>");
                X7.G0 item3 = (X7.G0) object2;
                item3.v0(item, object);
                return;
            }
            c8.P item4 = (c8.P) object;
            item4.b(item);
            return;
        }
    }

    public static final Object b(r6.g item) {
        Integer integer = Integer.valueOf(0);
        kotlin.jvm.functions.Function2 function2 = c8.J.b;
        Object object = item.fold((Object) integer, function2);
        kotlin.jvm.internal.p.c(object);
        return object;
    }

    public static final Object c(r6.g item, Object object) {
        if (object != null) {
            Integer integer = Integer.valueOf(0);
            if (object != integer) {
                boolean flag = object instanceof Integer;
                if (!flag) {
                    kotlin.jvm.internal.p.d(object, "null cannot be cast to non-null type kotlinx.coroutines.ThreadContextElement<kotlin.Any?>");
                    X7.G0 item2 = (X7.G0) object;
                    return item2.S(item);
                }
                Number number = (Number) object;
                int value = number.intValue();
                c8.P item3 = new c8.P(item, value);
                kotlin.jvm.functions.Function2 function2 = c8.J.d;
                Object object2 = item.fold((Object) item3, function2);
                return object2;
            }
            c8.F item4 = c8.J.a;
            return item4;
        }
        Object object3 = c8.J.b(item);
        Integer integer2 = Integer.valueOf(0);
        if (object3 != integer2) {
            boolean flag2 = object3 instanceof Integer;
            if (!flag2) {
                kotlin.jvm.internal.p.d(object3, "null cannot be cast to non-null type kotlinx.coroutines.ThreadContextElement<kotlin.Any?>");
                X7.G0 item5 = (X7.G0) object3;
                return item5.S(item);
            }
            Number number2 = (Number) object3;
            int value2 = number2.intValue();
            c8.P item6 = new c8.P(item, value2);
            kotlin.jvm.functions.Function2 function22 = c8.J.d;
            Object object4 = item.fold((Object) item6, function22);
            return object4;
        }
        c8.F item7 = c8.J.a;
        return item7;
    }
}
