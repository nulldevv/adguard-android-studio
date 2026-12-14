package lowered.G7;

/** G7.e */
public final class e {
    /** LG7/e$b; */
    public static Object h;
    /** Le7/g; */
    public static Object i;

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        Object o0 = null, o1 = null;
        int i1 = 0;
        o0 = api.G7.e$b.$allocate();
        i1 = 0;
        o1 = null;
        ((api.G7.e$b) o0).$init(o1);
        api.G7.e.h = o0;
        o0 = api.G7.e$a.e;
        o0 = api.e7.h.b(o0);
        api.G7.e.i = o0;
        return;
    }

    /** <init>()V */
    public static void initialize(Object self) throws Throwable {
        Object o1 = null, o2 = null;
        int i0 = 0, i1 = 0, i2 = 0;
        i0 = 1;
        i1 = 0;
        o1 = null;
        i2 = 0;
        o2 = null;
        ((api.G7.e) self).$init(i2, i0, o1);
        return;
    }

    /** <init>(Z)V */
    public static void initialize$2(Object self, int arg1) throws Throwable {
        Object o0 = null, o1 = null, oA1 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.z8.f.$allocate();
                    o1 = "DefaultBuiltIns";
                    ((api.z8.f) o0).$init(o1);
                    ((api.G7.h) self).$init(o0);
                    if (arg1 == 0) { block = 2; continue; }
                case 1:
                    arg1 = 0;
                    oA1 = null;
                    ((api.G7.h) self).f(arg1);
                case 2:
                    return;
            }
        }
    }

    /** <init>(ZILkotlin/jvm/internal/h;)V */
    public static void initialize$3(Object self, int arg1, int arg2, Object arg3) throws Throwable {
        int iA3 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    iA3 = 1;
                    arg2 = arg2 & iA3;
                    if (arg2 == 0) { block = 2; continue; }
                case 1:
                    arg1 = iA3;
                case 2:
                    ((api.G7.e) self).$init(arg1);
                    return;
            }
        }
    }

    /** F0()Le7/g; */
    public static Object F0() throws Throwable {
        Object o0 = null;
        o0 = api.G7.e.i;
        return o0;
    }
}
