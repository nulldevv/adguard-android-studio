package lowered.X2;

/** X2.c$d */
public final class c$d {
    /** Ljava/lang/Boolean; */
    public Object a;
    /** LX4/a; */
    public Object b;
    /** Ljava/util/List; */
    public Object c;
    /** Ljava/util/List; */
    public Object d;
    public String e;
    public boolean f;

    /** <init>(Ljava/lang/Boolean;LX4/a;Ljava/util/List;Ljava/util/List;Ljava/lang/String;Z)V */
    public static void initialize(Object self, Object arg1, Object arg2, Object arg3, Object arg4, Object arg5, int arg6) throws Throwable {
        ((api.java.lang.Object) self).$init();
        ((api.X2.c$d) self).a = arg1;
        ((api.X2.c$d) self).b = arg2;
        ((api.X2.c$d) self).c = arg3;
        ((api.X2.c$d) self).d = arg4;
        ((api.X2.c$d) self).e = arg5;
        ((api.X2.c$d) self).f = arg6;
        return;
    }

    /** <init>(Ljava/lang/Boolean;LX4/a;Ljava/util/List;Ljava/util/List;Ljava/lang/String;ZILkotlin/jvm/internal/h;)V */
    public static void initialize$2(Object self, Object arg1, Object arg2, Object arg3, Object arg4, Object arg5, int arg6, int arg7, Object arg8) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null, o8 = null;
        int i0 = 0, i7 = 0, i8 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = arg7 & 1;
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    i0 = 0;
                    o0 = null;
                    o2 = o0;
                    block = 3; continue;
                case 2:
                    o2 = arg1;
                case 3:
                    i8 = 0;
                    o8 = null;
                    o1 = self;
                    o3 = arg2;
                    o4 = arg3;
                    o5 = arg4;
                    o6 = arg5;
                    i7 = arg6;
                    ((api.X2.c$d) o1).$init(o2, o3, o4, o5, o6, i7, o8);
                    return;
            }
        }
    }

    /** <init>(Ljava/lang/Boolean;LX4/a;Ljava/util/List;Ljava/util/List;Ljava/lang/String;ZLkotlin/jvm/internal/h;)V */
    public static void initialize$3(Object self, Object arg1, Object arg2, Object arg3, Object arg4, Object arg5, int arg6, Object arg7) throws Throwable {
        ((api.X2.c$d) self).$init(arg1, arg2, arg3, arg4, arg5, arg6);
        return;
    }

    /** a()Ljava/util/List; */
    public static Object a(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.X2.c$d) self).c;
        return o0;
    }

    /** b()LX4/a; */
    public static Object b(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.X2.c$d) self).b;
        return o0;
    }

    /** c()Ljava/util/List; */
    public static Object c(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.X2.c$d) self).d;
        return o0;
    }

    /** d()Ljava/lang/Boolean; */
    public static Object d(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.X2.c$d) self).a;
        return o0;
    }

    /** e()Ljava/lang/String; */
    public static Object e(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.X2.c$d) self).e;
        return o0;
    }

    /** f()Z */
    public static int f(Object self) throws Throwable {
        int i0 = 0;
        i0 = ((api.X2.c$d) self).f;
        return i0;
    }
}
