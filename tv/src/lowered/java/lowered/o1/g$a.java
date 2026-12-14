package lowered.o1;

/** o1.g$a */
public final class g$a {

    /** <init>()V */
    public static void initialize(Object self) throws Throwable {
        ((api.java.lang.Object) self).$init();
        return;
    }

    /** <init>(Lkotlin/jvm/internal/h;)V */
    public static void initialize$2(Object self, Object arg1) throws Throwable {
        ((api.o1.g$a) self).$init();
        return;
    }

    /** a(Lf3/a;)Ljava/lang/Object; */
    public static Object a(Object self, Object arg1) throws Throwable {
        arg1 = ((api.o1.g$a) self).b(arg1);
        return arg1;
    }

    /** b(Lf3/a;)Lo1/g; */
    public static Object b(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null;
        int i0 = 0, i7 = 0;
        long l0 = 0L, l8 = 0L;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "view";
                    api.kotlin.jvm.internal.p.f(arg1, o0);
                    o0 = "name";
                    o0 = ((api.f3.a) arg1).o(o0);
                    o1 = "";
                    if (o0 != null) { block = 2; continue; }
                case 1:
                    o3 = o1;
                    block = 3; continue;
                case 2:
                    o3 = o0;
                case 3:
                    o0 = "url";
                    o4 = ((api.f3.a) arg1).o(o0);
                    o0 = "sourcePath";
                    o0 = ((api.f3.a) arg1).o(o0);
                    if (o0 != null) { block = 5; continue; }
                case 4:
                    o5 = o1;
                    block = 6; continue;
                case 5:
                    o5 = o0;
                case 6:
                    o0 = "metaPath";
                    o0 = ((api.f3.a) arg1).o(o0);
                    if (o0 != null) { block = 8; continue; }
                case 7:
                    o6 = o1;
                    block = 9; continue;
                case 8:
                    o6 = o0;
                case 9:
                    o0 = "enabled";
                    o0 = ((api.f3.a) arg1).g(o0);
                    if (o0 == null) { block = 12; continue; }
                case 10:
                    i0 = ((api.java.lang.Boolean) o0).booleanValue();
                case 11:
                    i7 = i0;
                    block = 13; continue;
                case 12:
                    i0 = 0;
                    o0 = null;
                    block = 11; continue;
                case 13:
                    o0 = "lastUpdateTime";
                    arg1 = ((api.f3.a) arg1).a(o0);
                    if (arg1 == null) { block = 16; continue; }
                case 14:
                    l0 = ((api.java.lang.Long) arg1).longValue();
                case 15:
                    l8 = l0;
                    block = 17; continue;
                case 16:
                    l0 = 0L;
                    block = 15; continue;
                case 17:
                    arg1 = api.o1.g.$allocate();
                    o2 = arg1;
                    ((api.o1.g) o2).$init(o3, o4, o5, o6, i7, l8);
                    return arg1;
            }
        }
    }
}
