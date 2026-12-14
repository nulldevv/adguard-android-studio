package lowered.o2;

/** o2.O$e */
public final class O$e {
    public int a;
    /** Ljava/util/List; */
    public Object b;

    /** <init>(ILjava/util/List;)V */
    public static void initialize(Object self, int arg1, Object arg2) throws Throwable {
        Object o0 = null;
        o0 = "args";
        api.kotlin.jvm.internal.p.g(arg2, o0);
        ((api.java.lang.Object) self).$init();
        ((api.o2.O$e) self).a = arg1;
        ((api.o2.O$e) self).b = arg2;
        return;
    }

    /** <init>(ILjava/util/List;ILkotlin/jvm/internal/h;)V */
    public static void initialize$2(Object self, int arg1, Object arg2, int arg3, Object arg4) throws Throwable {
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    arg3 = arg3 & 2;
                    if (arg3 == 0) { block = 2; continue; }
                case 1:
                    arg2 = api.f7.q.m();
                case 2:
                    ((api.o2.O$e) self).$init(arg1, arg2);
                    return;
            }
        }
    }

    /** a()Ljava/util/List; */
    public static Object a(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.o2.O$e) self).b;
        return o0;
    }

    /** b()I */
    public static int b(Object self) throws Throwable {
        int i0 = 0;
        i0 = ((api.o2.O$e) self).a;
        return i0;
    }
}
