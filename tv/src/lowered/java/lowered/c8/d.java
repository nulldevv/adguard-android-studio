package lowered.c8;

/** c8.d */
public final class d {
    /** Lc8/F; */
    public static Object a;

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        Object o0 = null, o1 = null;
        o0 = api.c8.F.$allocate();
        o1 = "CLOSED";
        ((api.c8.F) o0).$init(o1);
        api.c8.d.a = o0;
        return;
    }

    /** a()Lc8/F; */
    public static Object a() throws Throwable {
        Object o0 = null;
        o0 = api.c8.d.a;
        return o0;
    }

    /** b(Lc8/e;)Lc8/e; */
    public static Object b(Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.c8.e.a(arg1);
                    o1 = api.c8.d.a();
                    if (o0 != o1) { block = 2; continue; }
                case 1:
                    return arg1;
                case 2:
                    o0 = bridge.Runtime.cast(o0, api.c8.e.class);
                    if (o0 != null) { block = 5; continue; }
                case 3:
                    i0 = ((api.c8.e) arg1).j();
                    if (i0 == 0) { block = 0; continue; }
                case 4:
                    return arg1;
                case 5:
                    arg1 = o0;
                    block = 0; continue;
            }
        }
    }

    /** c(Lc8/C;JLkotlin/jvm/functions/Function2;)Ljava/lang/Object; */
    public static Object c(Object arg1, long arg2, Object arg3) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0, i1 = 0;
        long l0 = 0L, l2 = 0L;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    l0 = ((api.c8.C) arg1).j;
                    i0 = Long.compare(l0, arg2);
                    if (i0 < 0) { block = 4; continue; }
                case 1:
                    i0 = ((api.c8.C) arg1).h();
                    if (i0 == 0) { block = 3; continue; }
                case 2:
                    block = 4; continue;
                case 3:
                    arg1 = api.c8.D.a(arg1);
                    return arg1;
                case 4:
                    o0 = api.c8.e.a(arg1);
                    o1 = api.c8.d.a();
                    if (o0 != o1) { block = 6; continue; }
                case 5:
                    arg1 = api.c8.d.a;
                    arg1 = api.c8.D.a(arg1);
                    return arg1;
                case 6:
                    o0 = bridge.Runtime.cast(o0, api.c8.e.class);
                    o0 = bridge.Runtime.cast(o0, api.c8.C.class);
                    if (o0 == null) { block = 8; continue; }
                case 7:
                    arg1 = o0;
                    block = 0; continue;
                case 8:
                    l0 = ((api.c8.C) arg1).j;
                    l2 = 1L;
                    l0 = l0 + l2;
                    o0 = api.java.lang.Long.valueOf(l0);
                    o0 = ((api.kotlin.jvm.functions.Function2) arg3).invoke(o0, arg1);
                    o0 = bridge.Runtime.cast(o0, api.c8.C.class);
                    i1 = ((api.c8.e) arg1).l(o0);
                    if (i1 == 0) { block = 0; continue; }
                case 9:
                    i1 = ((api.c8.C) arg1).h();
                    if (i1 == 0) { block = 7; continue; }
                case 10:
                    ((api.c8.e) arg1).k();
                    block = 7; continue;
            }
        }
    }
}
