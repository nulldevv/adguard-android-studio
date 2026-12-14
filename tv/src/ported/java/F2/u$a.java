package F2;

/** ThreadNameAwareLogger.kt */
public final class u$a {
    private u$a() {}

    public static void a(F2.u item, B6.a messageGetter) {
        kotlin.jvm.internal.p.f((Object) messageGetter, "messageGetter");
        F2.n$a.a((F2.n) item, messageGetter);
    }

    public static void b(F2.u item, String message) {
        kotlin.jvm.internal.p.f((Object) message, "message");
        F2.u$a.n(item, message, (String) null, 2, (Object) null);
    }

    public static void c(F2.u item, String message, Throwable throwable) {
        kotlin.jvm.internal.p.f((Object) message, "message");
        F2.n$a.b((F2.n) item, message, throwable);
    }

    public static void d(F2.u item, String message) {
        kotlin.jvm.internal.p.f((Object) message, "message");
        F2.u$a.o(item, message, (String) null, 2, (Object) null);
    }

    public static void e(F2.u item, String message, Throwable throwable) {
        kotlin.jvm.internal.p.f((Object) message, "message");
        F2.n$a.c((F2.n) item, message, throwable);
    }

    public static void f(F2.u item, B6.a messageGetter) {
        kotlin.jvm.internal.p.f((Object) messageGetter, "messageGetter");
        F2.n$a.d((F2.n) item, messageGetter);
    }

    public static void g(F2.u item, String message) {
        kotlin.jvm.internal.p.f((Object) message, "message");
        F2.n$a.e((F2.n) item, message);
    }

    public static void h(F2.u item, String message, Throwable throwable) {
        kotlin.jvm.internal.p.f((Object) message, "message");
        F2.n$a.f((F2.n) item, message, throwable);
    }

    public static void i(F2.u item, String message) {
        kotlin.jvm.internal.p.f((Object) message, "message");
        F2.u$a.p(item, message, (String) null, 2, (Object) null);
    }

    public static void j(F2.u item, String message, Throwable throwable) {
        kotlin.jvm.internal.p.f((Object) message, "message");
        F2.n$a.g((F2.n) item, message, throwable);
    }

    public static void k(F2.u item, String message) {
        kotlin.jvm.internal.p.f((Object) message, "message");
        F2.n$a.i((F2.n) item, message);
    }

    public static void l(F2.u item, Throwable throwable, B6.a messageGetter) {
        kotlin.jvm.internal.p.f((Object) messageGetter, "messageGetter");
        F2.n$a.j((F2.n) item, throwable, messageGetter);
    }

    public static boolean m(F2.u item) {
        return F2.n$a.k((F2.n) item);
    }

    public static void n(F2.u item, String text, String text2, int value, Object object) {
        if (object != null) {
            UnsupportedOperationException unsupportedOperationException = new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: sendDebug");
            throw unsupportedOperationException;
        }
        int value2 = (value & 2);
        if (value2 == 0) {
            item.h(text, text2);
            return;
        }
        item.h(text, (String) null);
    }

    public static void o(F2.u item, String text, String text2, int value, Object object) {
        if (object != null) {
            UnsupportedOperationException unsupportedOperationException = new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: sendError");
            throw unsupportedOperationException;
        }
        int value2 = (value & 2);
        if (value2 == 0) {
            item.o(text, text2);
            return;
        }
        item.o(text, (String) null);
    }

    public static void p(F2.u item, String text, String text2, int value, Object object) {
        if (object != null) {
            UnsupportedOperationException unsupportedOperationException = new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: sendInfo");
            throw unsupportedOperationException;
        }
        int value2 = (value & 2);
        if (value2 == 0) {
            item.m(text, text2);
            return;
        }
        item.m(text, (String) null);
    }

    public static void q(F2.u item, String text, String text2, int value, Object object) {
        if (object != null) {
            UnsupportedOperationException unsupportedOperationException = new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: sendTrace");
            throw unsupportedOperationException;
        }
        int value2 = (value & 2);
        if (value2 == 0) {
            item.j(text, text2);
            return;
        }
        item.j(text, (String) null);
    }

    public static void r(F2.u item, String text, String text2, int value, Object object) {
        if (object != null) {
            UnsupportedOperationException unsupportedOperationException = new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: sendWarn");
            throw unsupportedOperationException;
        }
        int value2 = (value & 2);
        if (value2 == 0) {
            item.g(text, text2);
            return;
        }
        item.g(text, (String) null);
    }

    public static void s(F2.u item, String message) {
        kotlin.jvm.internal.p.f((Object) message, "message");
        F2.u$a.q(item, message, (String) null, 2, (Object) null);
    }

    public static void t(F2.u item, String message) {
        kotlin.jvm.internal.p.f((Object) message, "message");
        F2.u$a.r(item, message, (String) null, 2, (Object) null);
    }

    public static void u(F2.u item, String message, Throwable throwable) {
        kotlin.jvm.internal.p.f((Object) message, "message");
        F2.n$a.l((F2.n) item, message, throwable);
    }

    public static void v(F2.u item, B6.a messageGetter) {
        kotlin.jvm.internal.p.f((Object) messageGetter, "messageGetter");
        F2.n$a.m((F2.n) item, messageGetter);
    }

    public static void w(F2.u item, String message) {
        kotlin.jvm.internal.p.f((Object) message, "message");
        F2.n$a.n((F2.n) item, message);
    }
}
