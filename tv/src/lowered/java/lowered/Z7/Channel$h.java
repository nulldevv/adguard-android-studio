package lowered.Z7;

/** Channel.kt (Z7.h) */
public final class Channel$h {
    /** LZ7/h$b; */
    public static Object b;
    /** LZ7/h$c; */
    public static Object c;
    /** Ljava/lang/Object; */
    public Object holder;

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        Object o0 = null, o1 = null;
        int i1 = 0;
        o0 = api.Z7.Channel$b.$allocate();
        i1 = 0;
        o1 = null;
        ((api.Z7.Channel$b) o0).$init(o1);
        api.Z7.Channel$h.b = o0;
        o0 = api.Z7.Channel$c.$allocate();
        ((api.Z7.Channel$c) o0).$init();
        api.Z7.Channel$h.c = o0;
        return;
    }

    /** <init>(Ljava/lang/Object;)V */
    public static void initialize(Object self, Object arg1) throws Throwable {
        ((api.java.lang.Object) self).$init();
        ((api.Z7.Channel$h) self).holder = arg1;
        return;
    }

    /** a()LZ7/h$c; */
    public static Object a() throws Throwable {
        Object o0 = null;
        o0 = api.Z7.Channel$h.c;
        return o0;
    }

    /** b(Ljava/lang/Object;)LZ7/h; */
    public static Object b(Object arg1) throws Throwable {
        Object o0 = null;
        o0 = api.Z7.Channel$h.$allocate();
        ((api.Z7.Channel$h) o0).$init(arg1);
        return o0;
    }

    /** c(Ljava/lang/Object;)Ljava/lang/Object; */
    public static Object c(Object holder) throws Throwable {
        return holder;
    }

    /** d(Ljava/lang/Object;Ljava/lang/Object;)Z */
    public static int d(Object arg1, Object arg2) throws Throwable {
        Object o1 = null;
        int i0 = 0, i1 = 0, iA0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = (arg2 instanceof api.Z7.Channel$h ? 1 : 0);
                    i1 = 0;
                    o1 = null;
                    if (i0 != 0) { block = 2; continue; }
                case 1:
                    return i1;
                case 2:
                    arg2 = bridge.Runtime.cast(arg2, api.Z7.Channel$h.class);
                    arg2 = ((api.Z7.Channel$h) arg2).k();
                    iA0 = api.kotlin.jvm.internal.Intrinsics.a(arg1, arg2);
                    if (iA0 != 0) { block = 4; continue; }
                case 3:
                    return i1;
                case 4:
                    iA0 = 1;
                    return iA0;
            }
        }
    }

    /** e(Ljava/lang/Object;)Ljava/lang/Throwable; */
    public static Object e(Object arg1) throws Throwable {
        Object o1 = null;
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = (arg1 instanceof api.Z7.Channel$a$h$a ? 1 : 0);
                    i1 = 0;
                    o1 = null;
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    arg1 = bridge.Runtime.cast(arg1, api.Z7.Channel$a$h$a.class);
                    block = 3; continue;
                case 2:
                    arg1 = o1;
                case 3:
                    if (arg1 == null) { block = 5; continue; }
                case 4:
                    o1 = ((api.Z7.Channel$a$h$a) arg1).a;
                case 5:
                    return o1;
            }
        }
    }

    /** f(Ljava/lang/Object;)Ljava/lang/Object; */
    public static Object f(Object arg1) throws Throwable {
        int i0 = 0, iA0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = (arg1 instanceof api.Z7.Channel$c ? 1 : 0);
                    if (i0 != 0) { block = 2; continue; }
                case 1:
                    block = 3; continue;
                case 2:
                    iA0 = 0;
                    arg1 = null;
                case 3:
                    return arg1;
            }
        }
    }

    /** g(Ljava/lang/Object;)I */
    public static int g(Object arg1) throws Throwable {
        int iA0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    if (arg1 != null) { block = 2; continue; }
                case 1:
                    iA0 = 0;
                    arg1 = null;
                    block = 3; continue;
                case 2:
                    iA0 = ((api.java.lang.Object) arg1).$hashCode();
                case 3:
                    return iA0;
            }
        }
    }

    /** h(Ljava/lang/Object;)Z */
    public static int isClosed(Object arg1) throws Throwable {
        int iA0 = 0;
        iA0 = (arg1 instanceof api.Z7.Channel$a$h$a ? 1 : 0);
        return iA0;
    }

    /** i(Ljava/lang/Object;)Z */
    public static int isSuccess(Object arg1) throws Throwable {
        int iA0 = 0;
        iA0 = (arg1 instanceof api.Z7.Channel$c ? 1 : 0);
        iA0 = iA0 ^ 1;
        return iA0;
    }

    /** j(Ljava/lang/Object;)Ljava/lang/String; */
    public static Object j(Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0, iA0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = (arg1 instanceof api.Z7.Channel$a$h$a ? 1 : 0);
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    arg1 = bridge.Runtime.cast(arg1, api.Z7.Channel$a$h$a.class);
                    arg1 = ((api.Z7.Channel$a$h$a) arg1).$toString();
                    block = 3; continue;
                case 2:
                    o0 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o0).$init();
                    o1 = "Value(";
                    ((api.java.lang.StringBuilder) o0).append(o1);
                    ((api.java.lang.StringBuilder) o0).append$2(arg1);
                    iA0 = 41;
                    ((api.java.lang.StringBuilder) o0).append$2(iA0);
                    arg1 = ((api.java.lang.StringBuilder) o0).$toString();
                case 3:
                    return arg1;
            }
        }
    }

    /** equals(Ljava/lang/Object;)Z */
    public static int $equals(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int iA1 = 0;
        o0 = ((api.Z7.Channel$h) self).holder;
        iA1 = api.Z7.Channel$h.d(o0, arg1);
        return iA1;
    }

    /** hashCode()I */
    public static int $hashCode(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        o0 = ((api.Z7.Channel$h) self).holder;
        i0 = api.Z7.Channel$h.g(o0);
        return i0;
    }

    /** k()Ljava/lang/Object; */
    public static Object k(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.Z7.Channel$h) self).holder;
        return o0;
    }

    /** toString()Ljava/lang/String; */
    public static Object $toString(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.Z7.Channel$h) self).holder;
        o0 = api.Z7.Channel$h.j(o0);
        return o0;
    }
}
