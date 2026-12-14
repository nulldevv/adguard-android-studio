package lowered.r8;

/** r8.e */
public final class e {
    /** Lv8/a; */
    public static Object a;

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i1 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    try {
                        o0 = api.r8.e.a();
                        api.r8.e.a = o0;
                    } catch (caught.api.java.lang.NoClassDefFoundError error) {
                        caughtError = error;
                        block = 3; continue;
                    } catch (caught.api.java.lang.Exception error) {
                        caughtError = error;
                        block = 2; continue;
                    }
                case 1:
                    block = 8; continue;
                case 2:
                    o0 = caughtError;
                    block = 4; continue;
                case 3:
                    o0 = caughtError;
                    block = 5; continue;
                case 4:
                    o1 = "MDC binding unsuccessful.";
                    api.t8.l.d(o1, o0);
                    block = 8; continue;
                case 5:
                    o1 = api.t8.h.$allocate();
                    ((api.t8.h) o1).$init();
                    api.r8.e.a = o1;
                    o1 = ((api.java.lang.Throwable) o0).getMessage();
                    if (o1 == null) { block = 9; continue; }
                case 6:
                    o2 = "StaticMDCBinder";
                    i1 = ((api.java.lang.String) o1).contains(o2);
                    if (i1 == 0) { block = 9; continue; }
                case 7:
                    o0 = "Failed to load class \"org.slf4j.impl.StaticMDCBinder\".";
                    api.t8.l.c(o0);
                    o0 = "Defaulting to no-operation MDCAdapter implementation.";
                    api.t8.l.c(o0);
                    o0 = "See http://www.slf4j.org/codes.html#no_static_mdc_binder for further details.";
                    api.t8.l.c(o0);
                case 8:
                    return;
                case 9:
                    throw (Throwable) o0;
            }
        }
    }

    /** a()Lv8/a; */
    public static Object a() throws Throwable {
        Object o0 = null;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    try {
                        o0 = api.u8.b.b();
                        o0 = ((api.u8.b) o0).a();
                    } catch (caught.api.java.lang.NoSuchMethodError error) {
                        caughtError = error;
                        block = 2; continue;
                    }
                case 1:
                    return o0;
                case 2:
                    o0 = api.u8.b.a;
                    o0 = ((api.u8.b) o0).a();
                    return o0;
            }
        }
    }

    /** b(Ljava/lang/String;)Ljava/lang/String; */
    public static Object b(Object arg1) throws Throwable {
        Object o0 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    if (arg1 == null) { block = 4; continue; }
                case 1:
                    o0 = api.r8.e.a;
                    if (o0 == null) { block = 3; continue; }
                case 2:
                    arg1 = ((api.v8.a) o0).get(arg1);
                    return arg1;
                case 3:
                    arg1 = api.java.lang.IllegalStateException.$allocate();
                    o0 = "MDCAdapter cannot be null. See also http://www.slf4j.org/codes.html#null_MDCA";
                    ((api.java.lang.IllegalStateException) arg1).$init(o0);
                    throw (Throwable) arg1;
                case 4:
                    arg1 = api.java.lang.IllegalArgumentException.$allocate();
                    o0 = "key parameter cannot be null";
                    ((api.java.lang.IllegalArgumentException) arg1).$init(o0);
                    throw (Throwable) arg1;
            }
        }
    }

    /** c()Lv8/a; */
    public static Object c() throws Throwable {
        Object o0 = null;
        o0 = api.r8.e.a;
        return o0;
    }
}
