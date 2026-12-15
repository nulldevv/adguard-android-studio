package lowered.t8;

/** SubstituteLogger.java (t8.j) */
public final class SubstituteLogger {
    public String e;
    /** Lr8/c; */
    public volatile Object i;
    /** Ljava/lang/Boolean; */
    public Object j;
    /** Ljava/lang/reflect/Method; */
    public Object k;
    /** Ls8/a; */
    public Object l;
    /** Ljava/util/Queue; */
    public Object m;
    public boolean n;

    /** <init>(Ljava/lang/String;Ljava/util/Queue;Z)V */
    public static void initialize(Object self, Object arg1, Object arg2, int arg3) throws Throwable {
        ((api.java.lang.Object) self).$init();
        ((api.t8.SubstituteLogger) self).e = arg1;
        ((api.t8.SubstituteLogger) self).m = arg2;
        ((api.t8.SubstituteLogger) self).n = arg3;
        return;
    }

    /** a()Lr8/c; */
    public static Object a(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.t8.SubstituteLogger) self).i;
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    o0 = ((api.t8.SubstituteLogger) self).i;
                    return o0;
                case 2:
                    i0 = ((api.t8.SubstituteLogger) self).n;
                    if (i0 == 0) { block = 4; continue; }
                case 3:
                    o0 = api.t8.NOPLogger.i;
                    return o0;
                case 4:
                    o0 = ((api.t8.SubstituteLogger) self).b();
                    return o0;
            }
        }
    }

    /** b()Lr8/c; */
    public static Object b(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.t8.SubstituteLogger) self).l;
                    if (o0 != null) { block = 2; continue; }
                case 1:
                    o0 = api.s8.EventRecodingLogger.$allocate();
                    o1 = ((api.t8.SubstituteLogger) self).m;
                    ((api.s8.EventRecodingLogger) o0).$init(self, o1);
                    ((api.t8.SubstituteLogger) self).l = o0;
                case 2:
                    o0 = ((api.t8.SubstituteLogger) self).l;
                    return o0;
            }
        }
    }

    /** c()Z */
    public static int c(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i0 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.t8.SubstituteLogger) self).j;
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    i0 = ((api.java.lang.Boolean) o0).booleanValue();
                    return i0;
                case 2:
                    try {
                        o0 = ((api.t8.SubstituteLogger) self).i;
                        o0 = ((api.java.lang.Object) o0).$getClass();
                        o1 = "log";
                        o2 = api.s8.LoggingEvent.class;
                        o2 = new api.java.lang.Class[] {(api.java.lang.Class) o2};
                        o0 = ((api.java.lang.Class) o0).getMethod(o1, o2);
                        ((api.t8.SubstituteLogger) self).k = o0;
                        o0 = api.java.lang.Boolean.TRUE;
                        ((api.t8.SubstituteLogger) self).j = o0;
                    } catch (caught.api.java.lang.NoSuchMethodException error) {
                        caughtError = error;
                        block = 4; continue;
                    }
                case 3:
                    block = 5; continue;
                case 4:
                    o0 = api.java.lang.Boolean.FALSE;
                    ((api.t8.SubstituteLogger) self).j = o0;
                case 5:
                    o0 = ((api.t8.SubstituteLogger) self).j;
                    i0 = ((api.java.lang.Boolean) o0).booleanValue();
                    return i0;
            }
        }
    }

    /** d()Z */
    public static int d(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        o0 = ((api.t8.SubstituteLogger) self).i;
        i0 = (o0 instanceof api.t8.NOPLogger ? 1 : 0);
        return i0;
    }

    /** debug(Ljava/lang/String;)V */
    public static void debug(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        o0 = ((api.t8.SubstituteLogger) self).a();
        ((api.r8.Logger) o0).debug(arg1);
        return;
    }

    /** debug(Ljava/lang/String;Ljava/lang/Object;)V */
    public static void debug$2(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null;
        o0 = ((api.t8.SubstituteLogger) self).a();
        ((api.r8.Logger) o0).debug(arg1, arg2);
        return;
    }

    /** e()Z */
    public static int e(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.t8.SubstituteLogger) self).i;
                    if (o0 != null) { block = 2; continue; }
                case 1:
                    i0 = 1;
                    block = 3; continue;
                case 2:
                    i0 = 0;
                    o0 = null;
                case 3:
                    return i0;
            }
        }
    }

    /** equals(Ljava/lang/Object;)Z */
    public static int $equals(Object self, Object arg1) throws Throwable {
        Object o1 = null, o2 = null, o3 = null;
        int i0 = 0, i1 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = 1;
                    if (self != arg1) { block = 2; continue; }
                case 1:
                    return i0;
                case 2:
                    i1 = 0;
                    o1 = null;
                    if (arg1 == null) { block = 8; continue; }
                case 3:
                    o2 = ((api.java.lang.Object) self).$getClass();
                    o3 = ((api.java.lang.Object) arg1).$getClass();
                    if (o2 == o3) { block = 5; continue; }
                case 4:
                    block = 8; continue;
                case 5:
                    arg1 = bridge.Runtime.cast(arg1, api.t8.SubstituteLogger.class);
                    o2 = ((api.t8.SubstituteLogger) self).e;
                    arg1 = ((api.t8.SubstituteLogger) arg1).e;
                    iA1 = ((api.java.lang.String) o2).$equals(arg1);
                    if (iA1 != 0) { block = 7; continue; }
                case 6:
                    return i1;
                case 7:
                    return i0;
                case 8:
                    return i1;
            }
        }
    }

    /** error(Ljava/lang/String;)V */
    public static void error(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        o0 = ((api.t8.SubstituteLogger) self).a();
        ((api.r8.Logger) o0).error(arg1);
        return;
    }

    /** error(Ljava/lang/String;Ljava/lang/Throwable;)V */
    public static void error$2(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null;
        o0 = ((api.t8.SubstituteLogger) self).a();
        ((api.r8.Logger) o0).error(arg1, arg2);
        return;
    }

    /** f(Ls8/c;)V */
    public static void f(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.t8.SubstituteLogger) self).c();
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    try {
                        o0 = ((api.t8.SubstituteLogger) self).k;
                        o1 = ((api.t8.SubstituteLogger) self).i;
                        arg1 = new api.java.lang.Object[] {(api.java.lang.Object) arg1};
                        ((api.java.lang.reflect.Method) o0).invoke(o1, arg1);
                    } catch (caught.api.java.lang.IllegalAccessException error) {
                        caughtError = error;
                        block = 2; continue;
                    } catch (caught.api.java.lang.IllegalArgumentException error) {
                        caughtError = error;
                        block = 2; continue;
                    } catch (caught.api.java.lang.reflect.InvocationTargetException error) {
                        caughtError = error;
                        block = 2; continue;
                    }
                case 2:
                    return;
            }
        }
    }

    /** g(Lr8/c;)V */
    public static void g(Object self, Object arg1) throws Throwable {
        ((api.t8.SubstituteLogger) self).i = arg1;
        return;
    }

    /** getName()Ljava/lang/String; */
    public static Object getName(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.t8.SubstituteLogger) self).e;
        return o0;
    }

    /** hashCode()I */
    public static int $hashCode(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        o0 = ((api.t8.SubstituteLogger) self).e;
        i0 = ((api.java.lang.String) o0).$hashCode();
        return i0;
    }

    /** info(Ljava/lang/String;)V */
    public static void info(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        o0 = ((api.t8.SubstituteLogger) self).a();
        ((api.r8.Logger) o0).info(arg1);
        return;
    }

    /** trace(Ljava/lang/String;)V */
    public static void trace(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        o0 = ((api.t8.SubstituteLogger) self).a();
        ((api.r8.Logger) o0).trace(arg1);
        return;
    }

    /** warn(Ljava/lang/String;)V */
    public static void warn(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        o0 = ((api.t8.SubstituteLogger) self).a();
        ((api.r8.Logger) o0).warn(arg1);
        return;
    }
}
