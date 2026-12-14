package lowered.M5;

/** M5.a */
public final class a {
    /** LJ3/t; */
    public Object a;

    /** <init>(LJ3/t;)V */
    public static void initialize(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        o0 = "eventsManager";
        api.kotlin.jvm.internal.p.g(arg1, o0);
        ((api.M5.c) self).$init();
        ((api.M5.a) self).a = arg1;
        return;
    }

    /** a(LJ3/g;LJ3/k;)V */
    public static void a(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null;
        int iA2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "eventName";
                    api.kotlin.jvm.internal.p.g(arg1, o0);
                    o0 = ((api.M5.a) self).a;
                    o1 = api.J3.b.$allocate();
                    arg1 = ((api.J3.g) arg1).getTitle();
                    if (arg2 == null) { block = 2; continue; }
                case 1:
                    arg2 = ((api.J3.k) arg2).getTitle();
                    block = 3; continue;
                case 2:
                    iA2 = 0;
                    arg2 = null;
                case 3:
                    ((api.J3.b) o1).$init(arg1, arg2);
                    ((api.J3.t) o0).c(o1);
                    return;
            }
        }
    }

    /** b(LJ3/k;LJ3/k;)V */
    public static void b(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null;
        int iA2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "page";
                    api.kotlin.jvm.internal.p.g(arg1, o0);
                    o0 = ((api.M5.a) self).a;
                    o1 = api.J3.h.$allocate();
                    arg1 = ((api.J3.k) arg1).getTitle();
                    if (arg2 == null) { block = 2; continue; }
                case 1:
                    arg2 = ((api.J3.k) arg2).getTitle();
                    block = 3; continue;
                case 2:
                    iA2 = 0;
                    arg2 = null;
                case 3:
                    ((api.J3.h) o1).$init(arg1, arg2);
                    ((api.J3.t) o0).b(o1);
                    return;
            }
        }
    }
}
