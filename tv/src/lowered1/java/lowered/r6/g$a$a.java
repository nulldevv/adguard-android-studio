package lowered.r6;

/** r6.g$a$a */
public final class g$a$a {
    /** Lr6/g$a$a; */
    public static Object e;

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        Object o0 = null;
        o0 = api.r6.g$a$a.$allocate();
        ((api.r6.g$a$a) o0).$init();
        api.r6.g$a$a.e = o0;
        return;
    }

    /** <init>()V */
    public static void initialize(Object self) throws Throwable {
        int i0 = 0;
        i0 = 2;
        ((api.kotlin.jvm.internal.r) self).$init(i0);
        return;
    }

    /** a(Lr6/g;Lr6/g$b;)Lr6/g; */
    public static Object a(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "acc";
                    api.kotlin.jvm.internal.p.f(arg1, o0);
                    o0 = "element";
                    api.kotlin.jvm.internal.p.f(arg2, o0);
                    o0 = ((api.r6.g$b) arg2).getKey();
                    arg1 = ((api.r6.g) arg1).minusKey(o0);
                    o0 = api.r6.h.e;
                    if (arg1 != o0) { block = 2; continue; }
                case 1:
                    block = 8; continue;
                case 2:
                    o1 = api.r6.e.h;
                    o2 = ((api.r6.g) arg1).get(o1);
                    o2 = bridge.Runtime.cast(o2, api.r6.e.class);
                    if (o2 != null) { block = 5; continue; }
                case 3:
                    o0 = api.r6.c.$allocate();
                    ((api.r6.c) o0).$init(arg1, arg2);
                case 4:
                    arg2 = o0;
                    block = 8; continue;
                case 5:
                    arg1 = ((api.r6.g) arg1).minusKey(o1);
                    if (arg1 != o0) { block = 7; continue; }
                case 6:
                    arg1 = api.r6.c.$allocate();
                    ((api.r6.c) arg1).$init(arg2, o2);
                    arg2 = arg1;
                    block = 8; continue;
                case 7:
                    o0 = api.r6.c.$allocate();
                    o1 = api.r6.c.$allocate();
                    ((api.r6.c) o1).$init(arg1, arg2);
                    ((api.r6.c) o0).$init(o1, o2);
                    block = 4; continue;
                case 8:
                    return arg2;
            }
        }
    }

    /** invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object; */
    public static Object invoke(Object self, Object arg1, Object arg2) throws Throwable {
        arg1 = bridge.Runtime.cast(arg1, api.r6.g.class);
        arg2 = bridge.Runtime.cast(arg2, api.r6.g$b.class);
        arg1 = ((api.r6.g$a$a) self).a(arg1, arg2);
        return arg1;
    }
}
