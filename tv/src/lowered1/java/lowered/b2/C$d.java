package lowered.b2;

/** b2.C$d */
public final class C$d {
    /** Lc2/a; */
    public Object e;
    /** Lb2/C; */
    public Object i;
    public String j;

    /** <init>(Lc2/a;Lb2/C;Ljava/lang/String;)V */
    public static void initialize(Object self, Object arg1, Object arg2, Object arg3) throws Throwable {
        int iA1 = 0;
        ((api.b2.C$d) self).e = arg1;
        ((api.b2.C$d) self).i = arg2;
        ((api.b2.C$d) self).j = arg3;
        iA1 = 0;
        arg1 = null;
        ((api.kotlin.jvm.internal.r) self).$init(iA1);
        return;
    }

    /** invoke()Ljava/lang/Object; */
    public static Object invoke(Object self) throws Throwable {
        Object o0 = null;
        ((api.b2.C$d) self).invoke();
        o0 = api.m6.E.a;
        return o0;
    }

    /** invoke()V */
    public static void invoke$2(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.b2.C$d) self).e;
                    o1 = api.b2.C$d$a.a;
                    i0 = ((api.java.lang.Enum) o0).ordinal();
                    i0 = ((int[]) o1)[i0];
                    i1 = 1;
                    if (i0 == i1) { block = 4; continue; }
                case 1:
                    i1 = 2;
                    if (i0 == i1) { block = 3; continue; }
                case 2:
                    block = 5; continue;
                case 3:
                    o0 = ((api.b2.C$d) self).i;
                    o0 = api.b2.C.a(o0);
                    o1 = ((api.b2.C$d) self).j;
                    ((api.w.b) o0).j0(o1);
                    block = 5; continue;
                case 4:
                    o0 = ((api.b2.C$d) self).i;
                    o0 = api.b2.C.b(o0);
                    o1 = ((api.b2.C$d) self).j;
                    ((api.com.adguard.android.management.filtering.a) o0).j0(o1);
                case 5:
                    o0 = ((api.b2.C$d) self).i;
                    o1 = ((api.b2.C$d) self).e;
                    api.b2.C.c(o0, o1);
                    return;
            }
        }
    }
}
