package lowered.X4;

/** PrimitiveSet.java (X4.v$c) */
public final class PrimitiveSet$c {
    /** Ljava/lang/Object; */
    public Object a;
    /** Ljava/lang/Object; */
    public Object b;
    /** [B */
    public byte[] c;
    /** Lk5/F; */
    public Object d;
    /** Lk5/O; */
    public Object e;
    public int f;
    public String g;
    /** LX4/g; */
    public Object h;

    /** <init>(Ljava/lang/Object;Ljava/lang/Object;[BLk5/F;Lk5/O;ILjava/lang/String;LX4/g;)V */
    public static void initialize(Object self, Object arg1, Object arg2, Object arg3, Object arg4, Object arg5, int arg6, Object arg7, Object arg8) throws Throwable {
        int iA1 = 0;
        ((api.java.lang.Object) self).$init();
        ((api.X4.PrimitiveSet$c) self).a = arg1;
        ((api.X4.PrimitiveSet$c) self).b = arg2;
        iA1 = java.lang.reflect.Array.getLength(arg3);
        arg1 = api.java.util.Arrays.copyOf$5(arg3, iA1);
        ((api.X4.PrimitiveSet$c) self).c = arg1;
        ((api.X4.PrimitiveSet$c) self).d = arg4;
        ((api.X4.PrimitiveSet$c) self).e = arg5;
        ((api.X4.PrimitiveSet$c) self).f = arg6;
        ((api.X4.PrimitiveSet$c) self).g = arg7;
        ((api.X4.PrimitiveSet$c) self).h = arg8;
        return;
    }

    /** a()Ljava/lang/Object; */
    public static Object a(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.X4.PrimitiveSet$c) self).a;
        return o0;
    }

    /** b()[B */
    public static Object b(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.X4.PrimitiveSet$c) self).c;
                    if (o0 != null) { block = 2; continue; }
                case 1:
                    i0 = 0;
                    o0 = null;
                    return o0;
                case 2:
                    i1 = java.lang.reflect.Array.getLength(o0);
                    o0 = api.java.util.Arrays.copyOf$5(o0, i1);
                    return o0;
            }
        }
    }

    /** c()LX4/g; */
    public static Object c(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.X4.PrimitiveSet$c) self).h;
        return o0;
    }

    /** d()I */
    public static int d(Object self) throws Throwable {
        int i0 = 0;
        i0 = ((api.X4.PrimitiveSet$c) self).f;
        return i0;
    }

    /** e()Ljava/lang/String; */
    public static Object e(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.X4.PrimitiveSet$c) self).g;
        return o0;
    }

    /** f()Lk5/O; */
    public static Object f(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.X4.PrimitiveSet$c) self).e;
        return o0;
    }

    /** g()Ljava/lang/Object; */
    public static Object g(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.X4.PrimitiveSet$c) self).b;
        return o0;
    }

    /** h()Lk5/F; */
    public static Object h(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.X4.PrimitiveSet$c) self).d;
        return o0;
    }
}
