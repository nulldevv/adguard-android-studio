package lowered.com.google.crypto.tink.shaded.protobuf;

/** com.google.crypto.tink.shaded.protobuf.s0$e */
public abstract class s0$e {
    /** Lsun/misc/Unsafe; */
    public Object a;

    /** c(Ljava/lang/Object;J)Z */
    public abstract boolean c(Object arg1, long arg2);

    /** d(Ljava/lang/Object;J)B */
    public abstract byte d(Object arg1, long arg2);

    /** e(Ljava/lang/Object;J)D */
    public abstract double e(Object arg1, long arg2);

    /** f(Ljava/lang/Object;J)F */
    public abstract float f(Object arg1, long arg2);

    /** k(Ljava/lang/Object;JZ)V */
    public abstract void k(Object arg1, long arg2, boolean arg3);

    /** l(Ljava/lang/Object;JB)V */
    public abstract void l(Object arg1, long arg2, byte arg3);

    /** m(Ljava/lang/Object;JD)V */
    public abstract void m(Object arg1, long arg2, double arg3);

    /** n(Ljava/lang/Object;JF)V */
    public abstract void n(Object arg1, long arg2, float arg3);

    /** <init>(Lsun/misc/Unsafe;)V */
    public static void initialize(Object self, Object arg1) throws Throwable {
        ((api.java.lang.Object) self).$init();
        ((api.com.google.crypto.tink.shaded.protobuf.s0$e) self).a = arg1;
        return;
    }

    /** a(Ljava/lang/Class;)I */
    public static int a(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int iA1 = 0;
        o0 = ((api.com.google.crypto.tink.shaded.protobuf.s0$e) self).a;
        iA1 = ((api.sun.misc.Unsafe) o0).arrayBaseOffset(arg1);
        return iA1;
    }

    /** b(Ljava/lang/Class;)I */
    public static int b(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int iA1 = 0;
        o0 = ((api.com.google.crypto.tink.shaded.protobuf.s0$e) self).a;
        iA1 = ((api.sun.misc.Unsafe) o0).arrayIndexScale(arg1);
        return iA1;
    }

    /** g(Ljava/lang/Object;J)I */
    public static int g(Object self, Object arg1, long arg2) throws Throwable {
        Object o0 = null;
        int iA1 = 0;
        o0 = ((api.com.google.crypto.tink.shaded.protobuf.s0$e) self).a;
        iA1 = ((api.sun.misc.Unsafe) o0).getInt(arg1, arg2);
        return iA1;
    }

    /** h(Ljava/lang/Object;J)J */
    public static long h(Object self, Object arg1, long arg2) throws Throwable {
        Object o0 = null;
        long lA1 = 0L;
        o0 = ((api.com.google.crypto.tink.shaded.protobuf.s0$e) self).a;
        lA1 = ((api.sun.misc.Unsafe) o0).getLong(arg1, arg2);
        return lA1;
    }

    /** i(Ljava/lang/Object;J)Ljava/lang/Object; */
    public static Object i(Object self, Object arg1, long arg2) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.google.crypto.tink.shaded.protobuf.s0$e) self).a;
        arg1 = ((api.sun.misc.Unsafe) o0).getObject(arg1, arg2);
        return arg1;
    }

    /** j(Ljava/lang/reflect/Field;)J */
    public static long j(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        long l0 = 0L;
        o0 = ((api.com.google.crypto.tink.shaded.protobuf.s0$e) self).a;
        l0 = ((api.sun.misc.Unsafe) o0).objectFieldOffset(arg1);
        return l0;
    }

    /** o(Ljava/lang/Object;JI)V */
    public static void o(Object self, Object arg1, long arg2, int arg3) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.google.crypto.tink.shaded.protobuf.s0$e) self).a;
        ((api.sun.misc.Unsafe) o0).putInt(arg1, arg2, arg3);
        return;
    }

    /** p(Ljava/lang/Object;JJ)V */
    public static void p(Object self, Object arg1, long arg2, long arg3) throws Throwable {
        Object o0 = null, o1 = null;
        long l2 = 0L, l4 = 0L;
        o0 = ((api.com.google.crypto.tink.shaded.protobuf.s0$e) self).a;
        o1 = arg1;
        l2 = arg2;
        l4 = arg3;
        ((api.sun.misc.Unsafe) o0).putLong(o1, l2, l4);
        return;
    }

    /** q(Ljava/lang/Object;JLjava/lang/Object;)V */
    public static void q(Object self, Object arg1, long arg2, Object arg3) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.google.crypto.tink.shaded.protobuf.s0$e) self).a;
        ((api.sun.misc.Unsafe) o0).putObject(arg1, arg2, arg3);
        return;
    }

    /** r()Z */
    public static int r(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null;
        int i0 = 0, i3 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.java.lang.Class.class;
                    o1 = api.java.lang.Object.class;
                    o2 = ((api.com.google.crypto.tink.shaded.protobuf.s0$e) self).a;
                    i3 = 0;
                    o3 = null;
                    if (o2 != null) { block = 2; continue; }
                case 1:
                    return i3;
                case 2:
                    try {
                        o2 = ((api.java.lang.Object) o2).$getClass();
                        o4 = "objectFieldOffset";
                        o5 = api.java.lang.reflect.Field.class;
                        o5 = new api.java.lang.Class[] {(api.java.lang.Class) o5};
                        ((api.java.lang.Class) o2).getMethod(o4, o5);
                        o4 = "arrayBaseOffset";
                        o5 = new api.java.lang.Class[] {(api.java.lang.Class) o0};
                        ((api.java.lang.Class) o2).getMethod(o4, o5);
                        o4 = "arrayIndexScale";
                        o0 = new api.java.lang.Class[] {(api.java.lang.Class) o0};
                        ((api.java.lang.Class) o2).getMethod(o4, o0);
                        o0 = "getInt";
                        o4 = api.java.lang.Long.TYPE;
                        o5 = new api.java.lang.Class[] {(api.java.lang.Class) o1, (api.java.lang.Class) o4};
                        ((api.java.lang.Class) o2).getMethod(o0, o5);
                        o0 = "putInt";
                        o5 = api.java.lang.Integer.TYPE;
                        o5 = new api.java.lang.Class[] {(api.java.lang.Class) o1, (api.java.lang.Class) o4, (api.java.lang.Class) o5};
                        ((api.java.lang.Class) o2).getMethod(o0, o5);
                        o0 = "getLong";
                        o5 = new api.java.lang.Class[] {(api.java.lang.Class) o1, (api.java.lang.Class) o4};
                        ((api.java.lang.Class) o2).getMethod(o0, o5);
                        o0 = "putLong";
                        o5 = new api.java.lang.Class[] {(api.java.lang.Class) o1, (api.java.lang.Class) o4, (api.java.lang.Class) o4};
                        ((api.java.lang.Class) o2).getMethod(o0, o5);
                        o0 = "getObject";
                        o5 = new api.java.lang.Class[] {(api.java.lang.Class) o1, (api.java.lang.Class) o4};
                        ((api.java.lang.Class) o2).getMethod(o0, o5);
                        o0 = "putObject";
                        o1 = new api.java.lang.Class[] {(api.java.lang.Class) o1, (api.java.lang.Class) o4, (api.java.lang.Class) o1};
                        ((api.java.lang.Class) o2).getMethod(o0, o1);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 4; continue;
                    }
                case 3:
                    i0 = 1;
                    return i0;
                case 4:
                    o0 = caughtError;
                    api.com.google.crypto.tink.shaded.protobuf.s0.a(o0);
                    return i3;
            }
        }
    }

    /** s()Z */
    public static int s(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null;
        int i0 = 0, i1 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.google.crypto.tink.shaded.protobuf.s0$e) self).a;
                    i1 = 0;
                    o1 = null;
                    if (o0 != null) { block = 2; continue; }
                case 1:
                    return i1;
                case 2:
                    try {
                        o0 = ((api.java.lang.Object) o0).$getClass();
                        o2 = "objectFieldOffset";
                        o3 = api.java.lang.reflect.Field.class;
                        o3 = new api.java.lang.Class[] {(api.java.lang.Class) o3};
                        ((api.java.lang.Class) o0).getMethod(o2, o3);
                        o2 = "getLong";
                        o3 = api.java.lang.Object.class;
                        o4 = api.java.lang.Long.TYPE;
                        o3 = new api.java.lang.Class[] {(api.java.lang.Class) o3, (api.java.lang.Class) o4};
                        ((api.java.lang.Class) o0).getMethod(o2, o3);
                        o0 = api.com.google.crypto.tink.shaded.protobuf.s0.b();
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 6; continue;
                    }
                case 3:
                    if (o0 != null) { block = 5; continue; }
                case 4:
                    return i1;
                case 5:
                    i0 = 1;
                    return i0;
                case 6:
                    o0 = caughtError;
                    api.com.google.crypto.tink.shaded.protobuf.s0.a(o0);
                    return i1;
            }
        }
    }
}
