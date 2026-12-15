package lowered.s7;

/** GeneratedMessageLite.java (s7.i$f) */
public final class GeneratedMessageLite$f {
    /** Ls7/q; */
    public Object a;
    /** Ljava/lang/Object; */
    public Object b;
    /** Ls7/q; */
    public Object c;
    /** Ls7/i$e; */
    public Object d;
    /** Ljava/lang/Class; */
    public Object e;
    /** Ljava/lang/reflect/Method; */
    public Object f;

    /** <init>(Ls7/q;Ljava/lang/Object;Ls7/q;Ls7/i$e;Ljava/lang/Class;)V */
    public static void initialize(Object self, Object arg1, Object arg2, Object arg3, Object arg4, Object arg5) throws Throwable {
        Object o0 = null, o1 = null;
        int iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    ((api.java.lang.Object) self).$init();
                    if (arg1 == null) { block = 9; continue; }
                case 1:
                    o0 = ((api.s7.GeneratedMessageLite$e) arg4).a();
                    o1 = api.s7.WireFormat$b.MESSAGE;
                    if (o0 != o1) { block = 5; continue; }
                case 2:
                    if (arg3 == null) { block = 4; continue; }
                case 3:
                    block = 5; continue;
                case 4:
                    arg1 = api.java.lang.IllegalArgumentException.$allocate();
                    arg2 = "Null messageDefaultInstance";
                    ((api.java.lang.IllegalArgumentException) arg1).$init(arg2);
                    throw (Throwable) arg1;
                case 5:
                    ((api.s7.GeneratedMessageLite$f) self).a = arg1;
                    ((api.s7.GeneratedMessageLite$f) self).b = arg2;
                    ((api.s7.GeneratedMessageLite$f) self).c = arg3;
                    ((api.s7.GeneratedMessageLite$f) self).d = arg4;
                    ((api.s7.GeneratedMessageLite$f) self).e = arg5;
                    arg1 = api.s7.Internal$a.class;
                    iA1 = ((api.java.lang.Class) arg1).isAssignableFrom(arg5);
                    if (iA1 == 0) { block = 7; continue; }
                case 6:
                    arg1 = api.java.lang.Integer.TYPE;
                    arg1 = new api.java.lang.Class[] {(api.java.lang.Class) arg1};
                    arg2 = "valueOf";
                    arg1 = api.s7.GeneratedMessageLite.j(arg5, arg2, arg1);
                    ((api.s7.GeneratedMessageLite$f) self).f = arg1;
                    block = 8; continue;
                case 7:
                    iA1 = 0;
                    arg1 = null;
                    ((api.s7.GeneratedMessageLite$f) self).f = arg1;
                case 8:
                    return;
                case 9:
                    arg1 = api.java.lang.IllegalArgumentException.$allocate();
                    arg2 = "Null containingTypeDefaultInstance";
                    ((api.java.lang.IllegalArgumentException) arg1).$init(arg2);
                    throw (Throwable) arg1;
            }
        }
    }

    /** a(Ljava/lang/Object;)Ljava/lang/Object; */
    public static Object a(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.s7.GeneratedMessageLite$f) self).d;
                    i0 = ((api.s7.GeneratedMessageLite$e) o0).isRepeated();
                    if (i0 == 0) { block = 7; continue; }
                case 1:
                    o0 = ((api.s7.GeneratedMessageLite$f) self).d;
                    o0 = ((api.s7.GeneratedMessageLite$e) o0).b();
                    o1 = api.s7.WireFormat$c.ENUM;
                    if (o0 != o1) { block = 6; continue; }
                case 2:
                    o0 = api.java.util.ArrayList.$allocate();
                    ((api.java.util.ArrayList) o0).$init();
                    arg1 = bridge.Runtime.cast(arg1, api.java.util.List.class);
                    arg1 = ((api.java.util.List) arg1).iterator();
                case 3:
                    i1 = ((api.java.util.Iterator) arg1).hasNext();
                    if (i1 == 0) { block = 5; continue; }
                case 4:
                    o1 = ((api.java.util.Iterator) arg1).next();
                    o1 = ((api.s7.GeneratedMessageLite$f) self).e(o1);
                    ((api.java.util.List) o0).add(o1);
                    block = 3; continue;
                case 5:
                    return o0;
                case 6:
                    return arg1;
                case 7:
                    arg1 = ((api.s7.GeneratedMessageLite$f) self).e(arg1);
                    return arg1;
            }
        }
    }

    /** b()Ls7/q; */
    public static Object b(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.s7.GeneratedMessageLite$f) self).a;
        return o0;
    }

    /** c()Ls7/q; */
    public static Object c(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.s7.GeneratedMessageLite$f) self).c;
        return o0;
    }

    /** d()I */
    public static int d(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        o0 = ((api.s7.GeneratedMessageLite$f) self).d;
        i0 = ((api.s7.GeneratedMessageLite$e) o0).getNumber();
        return i0;
    }

    /** e(Ljava/lang/Object;)Ljava/lang/Object; */
    public static Object e(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        int i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.s7.GeneratedMessageLite$f) self).d;
                    o0 = ((api.s7.GeneratedMessageLite$e) o0).b();
                    o1 = api.s7.WireFormat$c.ENUM;
                    if (o0 != o1) { block = 2; continue; }
                case 1:
                    o0 = ((api.s7.GeneratedMessageLite$f) self).f;
                    arg1 = bridge.Runtime.cast(arg1, api.java.lang.Integer.class);
                    arg1 = new api.java.lang.Object[] {(api.java.lang.Object) arg1};
                    i1 = 0;
                    o1 = null;
                    arg1 = api.s7.GeneratedMessageLite.k(o0, o1, arg1);
                case 2:
                    return arg1;
            }
        }
    }

    /** f(Ljava/lang/Object;)Ljava/lang/Object; */
    public static Object f(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        int iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.s7.GeneratedMessageLite$f) self).d;
                    o0 = ((api.s7.GeneratedMessageLite$e) o0).b();
                    o1 = api.s7.WireFormat$c.ENUM;
                    if (o0 != o1) { block = 2; continue; }
                case 1:
                    arg1 = bridge.Runtime.cast(arg1, api.s7.Internal$a.class);
                    iA1 = ((api.s7.Internal$a) arg1).getNumber();
                    arg1 = api.java.lang.Integer.valueOf(iA1);
                case 2:
                    return arg1;
            }
        }
    }
}
