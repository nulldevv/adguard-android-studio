package X7;

/** CompletionState.kt */
public final class A {
    private A() {}

    public static final Object a(Object object, r6.d item) {
        boolean flag = object instanceof X7.w;
        if (!flag) {
            return m6.o.a(object);
        }
        m6.o$a item2 = m6.o.e;
        X7.w item3 = (X7.w) object;
        Throwable throwable = item3.a;
        Object object2 = m6.p.a(throwable);
        Object object3 = m6.o.a(object2);
        return object3;
    }

    public static final Object b(Object object, X7.l item) {
        Throwable throwable = m6.o.b(object);
        if (throwable != null) {
            X7.w item2 = new X7.w(throwable, false, 2, (kotlin.jvm.internal.h) null);
            return item2;
        }
        return object;
    }

    public static final Object c(Object object, kotlin.jvm.functions.Function1 function1) {
        Throwable throwable = m6.o.b(object);
        if (throwable != null) {
            X7.w item = new X7.w(throwable, false, 2, (kotlin.jvm.internal.h) null);
            return item;
        }
        if (function1 == null) {
            return object;
        }
        X7.x item2 = new X7.x(object, function1);
        return item2;
    }

    public static Object d(Object object, kotlin.jvm.functions.Function1 function1, int value, Object object2) {
        int value2 = (value & 1);
        if (value2 == 0) {
            return X7.A.c(object, function1);
        }
        return X7.A.c(object, (kotlin.jvm.functions.Function1) null);
    }
}
