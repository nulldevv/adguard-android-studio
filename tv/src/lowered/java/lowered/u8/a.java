package lowered.u8;

/** u8.a */
public final class a {
    public static String d;
    /** Lu8/a; */
    public static Object e;
    /** Ljava/lang/Object; */
    public static Object f;
    public boolean a;
    /** Lch/qos/logback/classic/LoggerContext; */
    public Object b;
    /** Lch/qos/logback/classic/util/ContextSelectorStaticBinder; */
    public Object c;

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        Object o0 = null, o1 = null;
        o0 = api.u8.a.$allocate();
        ((api.u8.a) o0).$init();
        api.u8.a.e = o0;
        o1 = api.java.lang.Object.$allocate();
        ((api.java.lang.Object) o1).$init();
        api.u8.a.f = o1;
        ((api.u8.a) o0).d();
        return;
    }

    /** <init>()V */
    public static void initialize(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0;
        ((api.java.lang.Object) self).$init();
        i0 = 0;
        o0 = null;
        ((api.u8.a) self).a = i0;
        o0 = api.ch.qos.logback.classic.LoggerContext.$allocate();
        ((api.ch.qos.logback.classic.LoggerContext) o0).$init();
        ((api.u8.a) self).b = o0;
        o0 = api.ch.qos.logback.classic.util.ContextSelectorStaticBinder.getSingleton();
        ((api.u8.a) self).c = o0;
        o0 = ((api.u8.a) self).b;
        o1 = "default";
        ((api.ch.qos.logback.classic.LoggerContext) o0).setName(o1);
        return;
    }

    /** c()Lu8/a; */
    public static Object c() throws Throwable {
        Object o0 = null;
        o0 = api.u8.a.e;
        return o0;
    }

    /** a()Lr8/a; */
    public static Object a(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.u8.a) self).a;
                    if (i0 != 0) { block = 2; continue; }
                case 1:
                    o0 = ((api.u8.a) self).b;
                    return o0;
                case 2:
                    o0 = ((api.u8.a) self).c;
                    o0 = ((api.ch.qos.logback.classic.util.ContextSelectorStaticBinder) o0).getContextSelector();
                    if (o0 == null) { block = 4; continue; }
                case 3:
                    o0 = ((api.u8.a) self).c;
                    o0 = ((api.ch.qos.logback.classic.util.ContextSelectorStaticBinder) o0).getContextSelector();
                    o0 = ((api.ch.qos.logback.classic.selector.ContextSelector) o0).getLoggerContext();
                    return o0;
                case 4:
                    o0 = api.java.lang.IllegalStateException.$allocate();
                    o1 = "contextSelector cannot be null. See also http://logback.qos.ch/codes.html#null_CS";
                    ((api.java.lang.IllegalStateException) o0).$init(o1);
                    throw (Throwable) o0;
            }
        }
    }

    /** b()Ljava/lang/String; */
    public static Object b(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.u8.a) self).c;
        o0 = ((api.java.lang.Object) o0).$getClass();
        o0 = ((api.java.lang.Class) o0).getName();
        return o0;
    }

    /** d()V */
    public static void d(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i0 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    try {
                        o0 = api.ch.qos.logback.classic.util.ContextInitializer.$allocate();
                        o1 = ((api.u8.a) self).b;
                        ((api.ch.qos.logback.classic.util.ContextInitializer) o0).$init(o1);
                        ((api.ch.qos.logback.classic.util.ContextInitializer) o0).autoConfig();
                    } catch (caught.api.ch.qos.logback.core.joran.spi.JoranException error) {
                        caughtError = error;
                        block = 3; continue;
                    } catch (caught.api.java.lang.Exception error) {
                        caughtError = error;
                        block = 2; continue;
                    }
                case 1:
                    block = 5; continue;
                case 2:
                    o0 = caughtError;
                    block = 9; continue;
                case 3:
                    o0 = caughtError;
                case 4:
                    try {
                        o1 = "Failed to auto configure default logger context";
                        api.t8.Util.d(o1, o0);
                    } catch (caught.api.java.lang.Exception error) {
                        caughtError = error;
                        block = 2; continue;
                    }
                case 5:
                    try {
                        o0 = ((api.u8.a) self).b;
                        i0 = api.ch.qos.logback.core.status.StatusUtil.contextHasStatusListener(o0);
                        if (i0 != 0) { block = 7; continue; }
                    } catch (caught.api.java.lang.Exception error) {
                        caughtError = error;
                        block = 2; continue;
                    }
                case 6:
                    try {
                        o0 = ((api.u8.a) self).b;
                        api.ch.qos.logback.core.util.StatusPrinter.printInCaseOfErrorsOrWarnings(o0);
                    } catch (caught.api.java.lang.Exception error) {
                        caughtError = error;
                        block = 2; continue;
                    }
                case 7:
                    try {
                        o0 = ((api.u8.a) self).c;
                        o1 = ((api.u8.a) self).b;
                        o2 = api.u8.a.f;
                        ((api.ch.qos.logback.classic.util.ContextSelectorStaticBinder) o0).init(o1, o2);
                        i0 = 1;
                        ((api.u8.a) self).a = i0;
                    } catch (caught.api.java.lang.Exception error) {
                        caughtError = error;
                        block = 2; continue;
                    }
                case 8:
                    block = 10; continue;
                case 9:
                    o1 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o1).$init();
                    o2 = "Failed to instantiate [";
                    ((api.java.lang.StringBuilder) o1).append(o2);
                    o2 = api.ch.qos.logback.classic.LoggerContext.class;
                    o2 = ((api.java.lang.Class) o2).getName();
                    ((api.java.lang.StringBuilder) o1).append(o2);
                    o2 = "]";
                    ((api.java.lang.StringBuilder) o1).append(o2);
                    o1 = ((api.java.lang.StringBuilder) o1).$toString();
                    api.t8.Util.d(o1, o0);
                case 10:
                    return;
            }
        }
    }
}
