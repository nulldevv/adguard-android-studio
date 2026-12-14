package lowered.z1;

/** z1.j$a */
public final class j$a {

    /** <init>()V */
    public static void initialize(Object self) throws Throwable {
        ((api.java.lang.Object) self).$init();
        return;
    }

    /** <init>(Lkotlin/jvm/internal/h;)V */
    public static void initialize$2(Object self, Object arg1) throws Throwable {
        ((api.z1.j$a) self).$init();
        return;
    }

    /** a(Lc4/a;)Ljava/lang/Object; */
    public static Object a(Object self, Object arg1) throws Throwable {
        arg1 = ((api.z1.j$a) self).b(arg1);
        return arg1;
    }

    /** b(Lc4/a;)Lz1/j; */
    public static Object b(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o4 = null, o5 = null, o6 = null;
        int i1 = 0, i3 = 0, i4 = 0, i6 = 0;
        long l2 = 0L;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "view";
                    api.kotlin.jvm.internal.p.g(arg1, o0);
                    o0 = "type";
                    o0 = ((api.c4.a) arg1).p(o0);
                    i1 = 0;
                    o1 = null;
                    if (o0 == null) { block = 6; continue; }
                case 1:
                    o2 = api.com.adguard.android.storage.LicenseExpirationPeriod.values();
                    i3 = java.lang.reflect.Array.getLength(o2);
                    i4 = 0;
                    o4 = null;
                case 2:
                    if (i4 >= i3) { block = 6; continue; }
                case 3:
                    o5 = ((Object[]) o2)[i4];
                    o6 = ((api.java.lang.Enum) o5).name();
                    i6 = api.kotlin.jvm.internal.p.b(o6, o0);
                    if (i6 == 0) { block = 5; continue; }
                case 4:
                    o1 = o5;
                    block = 6; continue;
                case 5:
                    i4 = i4 + 1;
                    block = 2; continue;
                case 6:
                    o0 = "time";
                    arg1 = ((api.c4.a) arg1).a(o0);
                    if (arg1 == null) { block = 8; continue; }
                case 7:
                    l2 = ((api.java.lang.Long) arg1).longValue();
                    block = 9; continue;
                case 8:
                    l2 = 0L;
                case 9:
                    arg1 = api.z1.j.$allocate();
                    ((api.z1.j) arg1).$init(o1, l2);
                    return arg1;
            }
        }
    }
}
