package lowered.N4;

/** AbstractRecyclerPackager.kt (N4.a$e) */
public final class AbstractRecyclerPackager$e {
    /** LN4/a; */
    public Object e;
    /** LO4/e; */
    public Object i;
    /** LO4/e; */
    public Object j;

    /** <init>(LN4/a;LO4/e;LO4/e;)V */
    public static void initialize(Object self, Object arg1, Object arg2, Object arg3) throws Throwable {
        int iA1 = 0;
        ((api.N4.AbstractRecyclerPackager$e) self).e = arg1;
        ((api.N4.AbstractRecyclerPackager$e) self).i = arg2;
        ((api.N4.AbstractRecyclerPackager$e) self).j = arg3;
        iA1 = 0;
        arg1 = null;
        ((api.kotlin.jvm.internal.Lambda) self).$init(iA1);
        return;
    }

    /** a()LO4/e; */
    public static Object a(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.N4.AbstractRecyclerPackager$e) self).e;
                    o0 = api.N4.AbstractRecyclerPackager.e(o0);
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    o0 = ((api.N4.SearchHandlers$i) o0).l();
                    block = 3; continue;
                case 2:
                    i0 = 0;
                    o0 = null;
                case 3:
                    if (o0 == null) { block = 7; continue; }
                case 4:
                    i0 = ((api.java.lang.CharSequence) o0).length();
                    if (i0 != 0) { block = 6; continue; }
                case 5:
                    block = 7; continue;
                case 6:
                    o0 = ((api.N4.AbstractRecyclerPackager$e) self).j;
                    block = 8; continue;
                case 7:
                    o0 = ((api.N4.AbstractRecyclerPackager$e) self).i;
                case 8:
                    return o0;
            }
        }
    }

    /** invoke()Ljava/lang/Object; */
    public static Object invoke(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.N4.AbstractRecyclerPackager$e) self).a();
        return o0;
    }
}
