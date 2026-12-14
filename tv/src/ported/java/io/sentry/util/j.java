package io.sentry.util;

/** HintUtils.java */
public final class j {
    private j() {}

    public static void a(io.sentry.ILogger iLogger, Object object, Class type) {
        io.sentry.util.j.m(iLogger, object, type);
    }

    public static void b(io.sentry.util.j$c item, Object object, Class type) {
        io.sentry.util.j.k(item, object, type);
    }

    public static void c(Object object, Class type) {
        io.sentry.util.j.l(object, type);
    }

    public static void d(Object object) {
        io.sentry.util.j.j(object);
    }

    public static io.sentry.C e(Object object) {
        io.sentry.C item = new io.sentry.C();
        io.sentry.util.j.t(item, object);
        return item;
    }

    public static io.sentry.hints.h f(io.sentry.C item) {
        Class type = io.sentry.hints.h.class;
        Object object = item.d("sentry:eventDropReason", type);
        return (io.sentry.hints.h) object;
    }

    public static Object g(io.sentry.C item) {
        return item.c("sentry:typeCheckHint");
    }

    public static boolean h(io.sentry.C item, Class type) {
        Object object = io.sentry.util.j.g(item);
        return type.isInstance(object);
    }

    public static boolean i(io.sentry.C item) {
        Boolean item2 = Boolean.TRUE;
        Class type = Boolean.class;
        Object object = item.d("sentry:isFromHybridSdk", type);
        return item2.equals(object);
    }

    public static void j(Object object) {

    }

    public static void k(io.sentry.util.j$c item, Object object, Class type) {
        item.accept(object);
    }

    public static void l(Object object, Class type) {

    }

    public static void m(io.sentry.ILogger iLogger, Object object, Class type) {
        io.sentry.util.n.a(type, object, iLogger);
    }

    public static void n(io.sentry.C item, Class type, io.sentry.util.j$c item2) {
        io.sentry.util.h item3 = new io.sentry.util.h();
        io.sentry.util.i item4 = new io.sentry.util.i(item2);
        io.sentry.util.j.p(item, type, (io.sentry.util.j$a) item3, (io.sentry.util.j$b) item4);
    }

    public static void o(io.sentry.C item, Class type, io.sentry.util.j$a item2) {
        io.sentry.util.f item3 = new io.sentry.util.f();
        io.sentry.util.j.p(item, type, item2, (io.sentry.util.j$b) item3);
    }

    public static void p(io.sentry.C item, Class type, io.sentry.util.j$a item2, io.sentry.util.j$b item3) {
        Object object = io.sentry.util.j.g(item);
        boolean flag = io.sentry.util.j.h(item, type);
        if (!flag) {
            item3.a(object, type);
            return;
        }
        if (object == null) {
            item3.a(object, type);
            return;
        }
        item2.accept(object);
    }

    public static void q(io.sentry.C item, Class type, io.sentry.ILogger iLogger, io.sentry.util.j$a item2) {
        io.sentry.util.g item3 = new io.sentry.util.g(iLogger);
        io.sentry.util.j.p(item, type, item2, (io.sentry.util.j$b) item3);
    }

    public static void r(io.sentry.C item, io.sentry.hints.h item2) {
        item.k("sentry:eventDropReason", (Object) item2);
    }

    public static void s(io.sentry.C item, String text) {
        boolean flag = text.startsWith("sentry.javascript");
        if (flag) {
            Boolean item2 = Boolean.TRUE;
            item.k("sentry:isFromHybridSdk", (Object) item2);
            return;
        }
        boolean flag2 = text.startsWith("sentry.dart");
        if (flag2) {
            Boolean item3 = Boolean.TRUE;
            item.k("sentry:isFromHybridSdk", (Object) item3);
            return;
        }
        boolean flag3 = text.startsWith("sentry.dotnet");
        if (!flag3) {
            return;
        }
        Boolean item4 = Boolean.TRUE;
        item.k("sentry:isFromHybridSdk", (Object) item4);
    }

    public static void t(io.sentry.C item, Object object) {
        item.k("sentry:typeCheckHint", object);
    }

    public static boolean u(io.sentry.C item) {
        Class type = io.sentry.hints.e.class;
        boolean flag = io.sentry.util.j.h(item, type);
        if (flag) {
            Class type2 = io.sentry.hints.b.class;
            boolean flag2 = io.sentry.util.j.h(item, type2);
            if (!flag2) {
                return false;
            }
            return true;
        }
        Class type3 = io.sentry.hints.c.class;
        boolean flag3 = io.sentry.util.j.h(item, type3);
        if (!flag3) {
            return true;
        }
        Class type4 = io.sentry.hints.b.class;
        boolean flag4 = io.sentry.util.j.h(item, type4);
        if (!flag4) {
            return false;
        }
        return true;
    }
}
