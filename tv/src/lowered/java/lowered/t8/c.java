package lowered.t8;

/** t8.c */
public final class c {
    /** Lt8/c; */
    public static Object d;
    public String a;
    /** Ljava/lang/Throwable; */
    public Object b;
    /** [Ljava/lang/Object; */
    public Object[] c;

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        Object o0 = null, o1 = null;
        int i1 = 0;
        o0 = api.t8.c.$allocate();
        i1 = 0;
        o1 = null;
        ((api.t8.c) o0).$init(o1);
        api.t8.c.d = o0;
        return;
    }

    /** <init>(Ljava/lang/String;)V */
    public static void initialize(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        i0 = 0;
        o0 = null;
        ((api.t8.c) self).$init(arg1, o0, o0);
        return;
    }

    /** <init>(Ljava/lang/String;[Ljava/lang/Object;Ljava/lang/Throwable;)V */
    public static void initialize$2(Object self, Object arg1, Object arg2, Object arg3) throws Throwable {
        ((api.java.lang.Object) self).$init();
        ((api.t8.c) self).a = arg1;
        ((api.t8.c) self).b = arg3;
        ((api.t8.c) self).c = arg2;
        return;
    }

    /** a()Ljava/lang/String; */
    public static Object a(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.t8.c) self).a;
        return o0;
    }

    /** b()Ljava/lang/Throwable; */
    public static Object b(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.t8.c) self).b;
        return o0;
    }
}
