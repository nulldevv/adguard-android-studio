package C3;

/** ThreadNameAwareLogger.kt */
public final class u$a {
    private u$a() {}

    public static void a(C3.u item, String message) {
        kotlin.jvm.internal.p.g((Object) message, "message");
        C3.u$a.o(item, message, (String) null, 2, (Object) null);
    }

    public static void b(C3.u item, String message, Throwable throwable) {
        kotlin.jvm.internal.p.g((Object) message, "message");
        C3.n$a.a((C3.n) item, message, throwable);
    }

    public static void c(C3.u item, t7.a messageGetter) {
        kotlin.jvm.internal.p.g((Object) messageGetter, "messageGetter");
        C3.n$a.b((C3.n) item, messageGetter);
    }

    public static void d(C3.u item, String message) {
        kotlin.jvm.internal.p.g((Object) message, "message");
        C3.u$a.p(item, message, (String) null, 2, (Object) null);
    }

    public static void e(C3.u item, String message, Throwable throwable) {
        kotlin.jvm.internal.p.g((Object) message, "message");
        C3.n$a.c((C3.n) item, message, throwable);
    }

    public static void f(C3.u item, String message) {
        kotlin.jvm.internal.p.g((Object) message, "message");
        C3.n$a.d((C3.n) item, message);
    }

    public static void g(C3.u item, String message, Throwable throwable) {
        kotlin.jvm.internal.p.g((Object) message, "message");
        C3.n$a.e((C3.n) item, message, throwable);
    }

    public static void h(C3.u item, t7.a messageGetter) {
        kotlin.jvm.internal.p.g((Object) messageGetter, "messageGetter");
        C3.n$a.f((C3.n) item, messageGetter);
    }

    public static void i(C3.u item, String message) {
        kotlin.jvm.internal.p.g((Object) message, "message");
        C3.u$a.q(item, message, (String) null, 2, (Object) null);
    }

    public static void j(C3.u item, String message, Throwable throwable) {
        kotlin.jvm.internal.p.g((Object) message, "message");
        C3.n$a.g((C3.n) item, message, throwable);
    }

    public static void k(C3.u item, String message) {
        kotlin.jvm.internal.p.g((Object) message, "message");
        C3.n$a.h((C3.n) item, message);
    }

    public static void l(C3.u item, Throwable throwable, t7.a messageGetter) {
        kotlin.jvm.internal.p.g((Object) messageGetter, "messageGetter");
        C3.n$a.i((C3.n) item, throwable, messageGetter);
    }

    public static void m(C3.u item, t7.a messageGetter) {
        kotlin.jvm.internal.p.g((Object) messageGetter, "messageGetter");
        C3.n$a.j((C3.n) item, messageGetter);
    }

    public static boolean n(C3.u item) {
        return C3.n$a.k((C3.n) item);
    }

    public static void o(C3.u item, String text, String text2, int value, Object object) {
        if (object != null) {
            UnsupportedOperationException unsupportedOperationException = new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: sendDebug");
            throw unsupportedOperationException;
        }
        int value2 = (value & 2);
        if (value2 == 0) {
            item.i(text, text2);
            return;
        }
        item.i(text, (String) null);
    }

    public static void p(C3.u item, String text, String text2, int value, Object object) {
        if (object != null) {
            UnsupportedOperationException unsupportedOperationException = new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: sendError");
            throw unsupportedOperationException;
        }
        int value2 = (value & 2);
        if (value2 == 0) {
            item.q(text, text2);
            return;
        }
        item.q(text, (String) null);
    }

    public static void q(C3.u item, String text, String text2, int value, Object object) {
        if (object != null) {
            UnsupportedOperationException unsupportedOperationException = new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: sendInfo");
            throw unsupportedOperationException;
        }
        int value2 = (value & 2);
        if (value2 == 0) {
            item.p(text, text2);
            return;
        }
        item.p(text, (String) null);
    }

    public static void r(C3.u item, String text, String text2, int value, Object object) {
        if (object != null) {
            UnsupportedOperationException unsupportedOperationException = new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: sendTrace");
            throw unsupportedOperationException;
        }
        int value2 = (value & 2);
        if (value2 == 0) {
            item.l(text, text2);
            return;
        }
        item.l(text, (String) null);
    }

    public static void s(C3.u item, String text, String text2, int value, Object object) {
        if (object != null) {
            UnsupportedOperationException unsupportedOperationException = new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: sendWarn");
            throw unsupportedOperationException;
        }
        int value2 = (value & 2);
        if (value2 == 0) {
            item.h(text, text2);
            return;
        }
        item.h(text, (String) null);
    }

    public static void t(C3.u item, String message) {
        kotlin.jvm.internal.p.g((Object) message, "message");
        C3.u$a.r(item, message, (String) null, 2, (Object) null);
    }

    public static void u(C3.u item, String message) {
        kotlin.jvm.internal.p.g((Object) message, "message");
        C3.u$a.s(item, message, (String) null, 2, (Object) null);
    }

    public static void v(C3.u item, String message, Throwable throwable) {
        kotlin.jvm.internal.p.g((Object) message, "message");
        C3.n$a.l((C3.n) item, message, throwable);
    }

    public static void w(C3.u item, String message) {
        kotlin.jvm.internal.p.g((Object) message, "message");
        C3.n$a.m((C3.n) item, message);
    }

    public static void x(C3.u item, String message, Throwable throwable) {
        kotlin.jvm.internal.p.g((Object) message, "message");
        C3.n$a.n((C3.n) item, message, throwable);
    }

    public static void y(C3.u item, t7.a messageGetter) {
        kotlin.jvm.internal.p.g((Object) messageGetter, "messageGetter");
        C3.n$a.o((C3.n) item, messageGetter);
    }
}
