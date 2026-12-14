package P8;

/** CompletionState.kt */
public final class A {
    private A() {}

    public static final Object a(Object object, j7.d item) {
        boolean flag = object instanceof P8.w;
        if (!flag) {
            return e7.o.a(object);
        }
        e7.o$a item2 = e7.o.e;
        P8.w item3 = (P8.w) object;
        Throwable throwable = item3.a;
        Object object2 = e7.p.a(throwable);
        Object object3 = e7.o.a(object2);
        return object3;
    }

    public static final Object b(Object object, P8.l item) {
        Throwable throwable = e7.o.b(object);
        if (throwable != null) {
            P8.w item2 = new P8.w(throwable, false, 2, (kotlin.jvm.internal.h) null);
            return item2;
        }
        return object;
    }

    public static final Object c(Object object, kotlin.jvm.functions.Function1 function1) {
        Throwable throwable = e7.o.b(object);
        if (throwable != null) {
            P8.w item = new P8.w(throwable, false, 2, (kotlin.jvm.internal.h) null);
            return item;
        }
        if (function1 == null) {
            return object;
        }
        P8.x item2 = new P8.x(object, function1);
        return item2;
    }

    public static Object d(Object object, kotlin.jvm.functions.Function1 function1, int value, Object object2) {
        int value2 = (value & 1);
        if (value2 == 0) {
            return P8.A.c(object, function1);
        }
        return P8.A.c(object, (kotlin.jvm.functions.Function1) null);
    }
}
